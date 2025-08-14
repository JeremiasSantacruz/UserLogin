package com.santacruz.user.config.encrypt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EncryptConfig {

    @Bean
    public AESEncryptor aesEncryptor(
            @Value("${encrypt.key}") String key,
            @Value("${encrypt.vector}") String iv) {
        return new AESEncryptor(key, iv);
    }
}
