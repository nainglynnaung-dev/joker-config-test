package com.ly.first.joker;

import com.jokerdb.mm.constant.DbType;
import com.jokerdb.mm.custom.JokerDbConfig;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@JokerDbConfig(
        type = DbType.POSTGRES,
        name = "postgres",
        username = "postgres",
        password = "123"
)
public class JokerApplication {

    @Bean
    public ApplicationRunner runner(){
        return  new ApplicationRunner() {
            @Override
            public void run(ApplicationArguments args) throws Exception {
                System.out.println("Hello World");
            }
        };
    }


    public static void main(String[] args) {
        SpringApplication.run(JokerApplication.class, args);
    }

}
