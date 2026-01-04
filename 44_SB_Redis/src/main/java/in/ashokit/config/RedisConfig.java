package in.ashokit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;

import in.ashokit.binding.User;

@Configuration
public class RedisConfig {
	
	/*
	* for remote redis machine
	* 
	* @Bean
	* JedisConnectionFactory jedisConnectionFactory(){
	* JedisConnectionFactory jcf = new JedisConnectionFactory();
	* jcf.setHostName(hostName);
	* jcf.setPassword(password);
	* jcf.setPort(port);
	* return jcf;
	* }
	
	*/
	
	// for local redis machine
	
	@Bean
	JedisConnectionFactory jedisConnectionFactory(){
		JedisConnectionFactory jcf = new JedisConnectionFactory();
		return jcf;
	}
	
	@Bean
	RedisTemplate<String, User> redisTemplate(){
		RedisTemplate<String, User> redisTemplate = new RedisTemplate<>();
		redisTemplate.setConnectionFactory(jedisConnectionFactory());
		
		// Key serializer
		redisTemplate.setKeySerializer(new StringRedisSerializer());
		redisTemplate.setHashKeySerializer(new StringRedisSerializer());

        // Value serializer (JSON)
		 GenericJackson2JsonRedisSerializer jsonSerializer =
	                new GenericJackson2JsonRedisSerializer();

        redisTemplate.setValueSerializer(jsonSerializer);
        redisTemplate.setHashValueSerializer(jsonSerializer);

       
		return redisTemplate;
	}
}
