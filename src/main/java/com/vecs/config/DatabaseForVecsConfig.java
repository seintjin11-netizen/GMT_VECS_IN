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
		annotationClass=ConnForVecsMapper.class,
		sqlSessionFactoryRef="vecsSqlSessionFactory")
@PropertySource("classpath:/application.properties")
public class DatabaseForVecsConfig {
	final String MAPPER_LOCATIONS_PATH 	= "classpath:mappers/**/*Mapper.xml";
	final String CONFIG_PATH       		= "classpath:mybatis-config.xml";


	@Autowired
    private ApplicationContext context;

    @Bean(name="vecsHikariConfig")
	@ConfigurationProperties(prefix = "spring.vecs.datasource.hikari")
	public HikariConfig hikariConfig() {
		return new HikariConfig();
	}

    @Bean(name="vecsDataSource")
	public HikariDataSource hikariDataSource(@Autowired @Qualifier("vecsHikariConfig") HikariConfig hikariConfig) throws Exception {
        HikariDataSource dataSource = new HikariDataSource(hikariConfig());
        return dataSource;
	}

	@Bean(name="vecsSqlSessionFactory")
    public SqlSessionFactory sqlSessionFactoryBean(@Autowired @Qualifier("vecsDataSource") DataSource dataSource) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setTypeAliasesPackage("com.vecs.domain");
        factoryBean.setMapperLocations(context.getResources(MAPPER_LOCATIONS_PATH));
        factoryBean.setConfigLocation(context.getResource(CONFIG_PATH));
        return factoryBean.getObject();
    }

	@Bean(name="vecsSqlSession")
    public SqlSessionTemplate sqlSession(@Autowired @Qualifier("vecsSqlSessionFactory") SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }

    @Bean(name="vecsTransactionManager")
    public PlatformTransactionManager gicomsTx(@Qualifier("vecsDataSource") DataSource ds) {
    	return new DataSourceTransactionManager(ds);
    }

}
