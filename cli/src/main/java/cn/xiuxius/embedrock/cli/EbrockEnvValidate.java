package cn.xiuxius.embedrock.cli;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface EbrockEnvValidate {
    EbrockEnvType[] value() default {EbrockEnvType.NONE};
}
