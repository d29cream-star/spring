package com.kh.semi.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

	@Bean
	ChatClient chatClient(ChatClient.Builder builder) {
		return builder.
			   defaultSystem(
					  """
					  
					  질문에 대한 답변은 
					  해요체 사용
			   		  구체적 예시 사용
					  		
					  		
					  		
					  		
					  		
					  """
					  ).build();
	}
	
	
	
}
