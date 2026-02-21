package com.springcore.withOutXML;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan(basePackages = "com.springcore.withOutXML")
public class Config {
    @Bean
    public Samosa getMessage(){
        return new Samosa();
    }
    @Bean
    public Food getFood(){ // getFood is bean name
        return new Food(getMessage());
    }
}
