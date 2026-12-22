package org.hcc.nextorg;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties={"NEXTORG_LOCAL_VOICE_ENABLED=true","NEXTORG_LOCAL_VOICE_KEY=AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"})
@AutoConfigureMockMvc @ActiveProfiles("test") @Import(DirectoryApiTests.Tokens.class)
class LocalVoiceRoutingApiTests {
    static final String PATH="/internal/nextvoice/nextorg-routing-targets";
    static final String SCOPE="bffb3544-1500-49ab-9e11-c3b4c5271736";
    static final String KEY="Bearer "+"A".repeat(43);
    @Autowired MockMvc mvc;

    @Test void limitedToDedicatedCredentialGetAndConfiguredScope() throws Exception {
        mvc.perform(get(PATH).param("institutionId",SCOPE)).andExpect(status().isUnauthorized());
        mvc.perform(get(PATH).param("institutionId",SCOPE).header("Authorization","Bearer "+"B".repeat(43)))
            .andExpect(status().isUnauthorized());
        mvc.perform(get(PATH).param("institutionId",UUID.randomUUID().toString()).header("Authorization",KEY))
            .andExpect(status().isForbidden());
        mvc.perform(post(PATH).param("institutionId",SCOPE).header("Authorization",KEY))
            .andExpect(status().isForbidden());
        mvc.perform(get(PATH).param("institutionId",SCOPE).header("Authorization",KEY))
            .andExpect(status().isOk()).andExpect(header().string("Cache-Control","no-store"))
            .andExpect(jsonPath("$.institutionId").value(SCOPE))
            .andExpect(jsonPath("$.units[1].id").value("synthetic-unit"))
            .andExpect(jsonPath("$.units[*].sourceUrl").doesNotExist());
        mvc.perform(get("/api/nextorg/units").header("Authorization",KEY))
            .andExpect(status().isUnauthorized());
    }
}
