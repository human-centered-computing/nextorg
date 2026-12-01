package org.hcc.nextorg;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
class ManagementErrors {
    @ExceptionHandler({ObjectOptimisticLockingFailureException.class,DataIntegrityViolationException.class})
    ResponseEntity<ProblemDetail> conflict(Exception ignored) {
        return ResponseEntity.status(HttpStatus.CONFLICT).cacheControl(CacheControl.noStore())
            .body(ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,"Record changed or has dependent records"));
    }
}
