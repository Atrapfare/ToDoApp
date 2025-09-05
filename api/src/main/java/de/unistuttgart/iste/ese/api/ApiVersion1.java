package de.unistuttgart.iste.ese.api;

import org.springframework.core.annotation.AliasFor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

import java.lang.annotation.*;

/**
 * This annotation sets the base URL for API endpoints to /api/v1
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
@RequestMapping("/api/v1")
public @interface ApiVersion1 {

    /**
     * Alias for the component name of the annotated class.
     *
     * @return the component name
     */
    @AliasFor(annotation = Component.class)
    String value() default "";
}
