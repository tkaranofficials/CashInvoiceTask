package com.example.cashinvoice.camel;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.jackson.JacksonDataFormat;
import org.springframework.stereotype.Component;

@Component
public class FileToQueueRoute extends RouteBuilder {

    private final JacksonDataFormat orderJacksonDataFormat;

    public FileToQueueRoute(JacksonDataFormat orderJacksonDataFormat) {
        this.orderJacksonDataFormat = orderJacksonDataFormat;
    }

    @Override
    public void configure() {

        onException(Exception.class)
                .handled(true)
                .log("Error processing file: ${file:name} | Reason: ${exception.message}")
                .to("file:error/orders");

        from("file:input/orders?delete=true")
                .routeId("file-to-queue-route")
                .log("Picked file: ${file:name}")
                .unmarshal(orderJacksonDataFormat)
                .choice()
                .when(simple(
                        "${body.orderId} != null && " +
                                "${body.customerId} != null && " +
                                "${body.amount} > 0"))
                .log("Sending Order ${body.orderId} to queue")

                .marshal(orderJacksonDataFormat)
                .to("activemq:queue:ORDER.CREATED.QUEUE")
                .otherwise()
                .log("Invalid order file: ${file:name}")
                .to("file:error/orders")
                .end();
    }
}
