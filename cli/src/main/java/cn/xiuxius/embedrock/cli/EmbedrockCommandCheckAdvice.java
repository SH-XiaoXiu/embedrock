package cn.xiuxius.embedrock.cli;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@Aspect
public class EmbedrockCommandCheckAdvice {

    @Pointcut("@annotation(cn.xiuxius.embedrock.cli.EbrockEnvValidate)")
    public void ebrockEnvValidateAnno() {
    }


    @Before("ebrockEnvValidateAnno()")
    public void validateEnv() {
        System.out.println("beforeAdvice...");
    }

}
