package com.spring.aws.config;

import com.spring.aws.domain.Character;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
 @Configuration
public class AwsLambdaConfig {
    @Bean
     public Supplier<String> greeting () {
        return  ()-> "Hello World!";
     };

    @Bean
    public Consumer<String> print () {
        return (param)->{
            System.out.println(param);
        };
    };

    @Bean
    public Function<String, String >receive () {
        return (param)-> {
            String name = param.toUpperCase();
            return name;
        };
    };

    @Bean
    public Supplier<Map<String, Object>> createCharacter  () {
        return ()->{
            Map<String, Object> character = new HashMap<>();
            character.put("name", "Goku");
            character.put("poder","todo");
            character.put("edad",30);
            character.put("date", LocalDate.now());
            return character;
        };
    };
    //Receive JSON return String
     @Bean
     public Function<Map<String, Object>,String> receiveCharacter  () {
        return (param)->{
           param.forEach((key, value) -> System.out.println(key + ": " + value.toString()));
            return  "character received";
        };
     };

     //Receive Object ,return Object
     @Bean
     public Function<Character,Character> receiveObject  () {
         return (param)-> param;
     };
     //Receive JSON ,return JSON
     @Bean
     public Function <Map<String, Object>,Map<String, Object>> precessCharacter  () {
        return (param)-> {
             Map<String, Object> mapCharacter = param;
             mapCharacter.forEach((key, value) -> System.out.println(key + ": " + value.toString()));
             Map<String, Object> newCharacter  = new HashMap<>();
             newCharacter.put("name", "Goku");
             newCharacter.put("healthPoints",47478);
             newCharacter.put("skills",new String[]{"llaaaa"});
             return newCharacter;
        };
     };
 }
