package com.example.cashinvoice.config;

import com.example.cashinvoice.model.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.camel.component.jackson.JacksonDataFormat;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    @Bean
    public JacksonDataFormat orderJacksonDataFormat(ObjectMapper objectMapper) {
        JacksonDataFormat format = new JacksonDataFormat();
        format.setObjectMapper(objectMapper);
        format.setUnmarshalType(Order.class);
        return format;
    }
}
