package cn.bugstack.types.annotations;

import java.lang.annotation.*;


/**
 * DCCValue
 *
 * @author wadecrack
 * @since 2025-12-15 19:41
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented

public @interface DCCValue {
    String value() default "";
}
