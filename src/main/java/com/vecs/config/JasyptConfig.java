package com.vecs.config;

import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.ulisesbocchio.jasyptspringboot.configuration.EnableEncryptablePropertiesConfiguration;

@Configuration
@Import(EnableEncryptablePropertiesConfiguration.class)
public class JasyptConfig {

    @Value("${jasypt.encryptor.password}")
	private String jasyptPassword;

    @Value("${jasypt.encryptor.algorithm}")
    private String algorithm;

    @Bean("jasyptStringEncryptor")
    public StringEncryptor stringEncryptor() {
        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();
        config.setPassword(jasyptPassword); 										// 암호화할 때 사용하는 키
        config.setAlgorithm(algorithm); 											// 암호화 알고리즘
        config.setKeyObtentionIterations("1000"); 									// 반복할 해싱 회수
        config.setPoolSize("1"); 													// 인스턴스 pool
        config.setProviderName("SunJCE");
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator"); 	// salt 생성 클래스 지정
        config.setStringOutputType("base64"); 										// 인코딩 방식
        encryptor.setConfig(config);
        return encryptor;
    }
}
