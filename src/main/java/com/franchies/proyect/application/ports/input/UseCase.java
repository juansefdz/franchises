package com.franchies.proyect.application.ports.input;

import java.lang.annotation.*;

/**
 * Annotation to mark Use Case implementations.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@org.springframework.stereotype.Service
public @interface UseCase {
}
