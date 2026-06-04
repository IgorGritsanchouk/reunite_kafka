package com.reunite.producer.functions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Slf4j
@Configuration
public class FunctionsClass {

    @Bean
    public Function<String, String> uppercase(){
        // return value -> value.toUpperCase();
        log.info("uppercase spring clous function call. ");
        return String::toUpperCase;
    }

}
