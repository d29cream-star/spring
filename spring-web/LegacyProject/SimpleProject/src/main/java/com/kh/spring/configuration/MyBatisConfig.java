package com.kh.spring.configuration;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan({"com.kh.spring.member.model.dao"})
public class MyBatisConfig {

	
	
}
