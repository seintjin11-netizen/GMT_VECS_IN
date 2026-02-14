package com.vecs.config;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
@EnableTransactionManagement
@MapperScan(
		value="com.vecs.mapper",
		annotationClass=ConnForGicomsMapper.class,
		sqlSessionFactoryRef="gicomsSqlSessionFactory")
@PropertySource("classpath:/application.properties")
public class DatabaseForGicomsConfig {

	final String MAPPER_LOCATIONS_PATH 	= "classpath:mappers/**/*Mapper.xml";
	final String CONFIG_PATH       		= "classpath:mybatis-config.xml";

	@Autowired
    private ApplicationContext context;


    @Bean(name="gicomsHikariConfig")
	@ConfigurationProperties(prefix = "spring.gicoms.datasource.hikari")
	public HikariConfig hikariConfig() {
		return new HikariConfig();
	}

    @Bean(name="gicomsDataSource")
	public HikariDataSource hikariDataSource(@Autowired @Qualifier("gicomsHikariConfig") HikariConfig hikariConfig) throws Exception {
        HikariDataSource dataSource = new HikariDataSource(hikariConfig());
        return dataSource;
	}

    @Bean(name="gicomsSqlSessionFactory")
    public SqlSessionFactory sqlSessionFactoryBean(@Autowired @Qualifier("gicomsDataSource") DataSource dataSource) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setTypeAliasesPackage("com.vecs.domain");
        factoryBean.setMapperLocations(context.getResources(MAPPER_LOCATIONS_PATH));
        factoryBean.setConfigLocation(context.getResource(CONFIG_PATH));
        return factoryBean.getObject();
    }

    @Bean(name="gicomsSqlSession")
    public SqlSessionTemplate sqlSession(@Autowired @Qualifier("gicomsSqlSessionFactory") SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }

    @Bean(name="gicomsTransactionManager")
    public PlatformTransactionManager gicomsTx(@Qualifier("gicomsDataSource") DataSource ds) {
    	return new DataSourceTransactionManager(ds);
    }

}
