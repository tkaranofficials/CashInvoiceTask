package com.example.cashinvoice.camel;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.jackson.JacksonDataFormat;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumerRoute extends RouteBuilder {

    private final JacksonDataFormat orderJacksonDataFormat;

    public OrderConsumerRoute(JacksonDataFormat orderJacksonDataFormat) {
        this.orderJacksonDataFormat = orderJacksonDataFormat;
    }

    @Override
    public void configure() {

        from("activemq:queue:ORDER.CREATED.QUEUE")
                .unmarshal(orderJacksonDataFormat)
                .log("Order processed | OrderId=${body.orderId} | CustomerId=${body.customerId} | Amount=${body.amount}");
    }
}
