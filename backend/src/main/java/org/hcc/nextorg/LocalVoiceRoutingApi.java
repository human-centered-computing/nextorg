package org.hcc.nextorg;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/** Optional host-provisioned read-only link for the isolated local Compose profile. */
@RestController
@ConditionalOnProperty(name="NEXTORG_LOCAL_VOICE_ENABLED",havingValue="true")
class LocalVoiceRoutingApi {
    private final UnitCatalog catalog;
    private final UUID institution;
    private final byte[] credential;

    record Target(String id,String name,String parentId,boolean active,boolean selectable,String category,String kind) {}
    record Directory(String institutionId,List<Target> units) {}

    LocalVoiceRoutingApi(UnitCatalog catalog,
            @Value("${nextorg.institution-id}") UUID institution,
            @Value("${NEXTORG_LOCAL_VOICE_KEY:}") String credential) {
        if(!credential.matches("[A-Za-z0-9_-]{43}"))throw new IllegalArgumentException("Invalid local routing credential");
        this.catalog=catalog;this.institution=institution;this.credential=credential.getBytes(StandardCharsets.US_ASCII);
    }

    @GetMapping("/internal/nextvoice/nextorg-routing-targets")
    ResponseEntity<Directory> targets(@RequestHeader(name=HttpHeaders.AUTHORIZATION,required=false) String authorization,
            @RequestParam UUID institutionId) {
        if(authorization==null||!authorization.matches("Bearer [A-Za-z0-9_-]{43}")||
            !MessageDigest.isEqual(credential,authorization.substring(7).getBytes(StandardCharsets.US_ASCII)))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        if(!institution.equals(institutionId))throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        // Keep parent categories for breadcrumb search, but omit source URLs and all other data.
        var targets=catalog.directory(institution).units().stream().filter(u->u.active() && Set.of("UNIT","PROGRAM","CATEGORY").contains(u.kind()))
            .map(u->new Target(u.id(),u.name(),u.parentId(),u.active(),u.selectable(),u.category(),u.kind())).toList();
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(new Directory(institution.toString(),targets));
    }
}
