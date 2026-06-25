package com.joda.demo.controller;

import com.joda.demo.event.builder.AvroEventBuilder;
import com.joda.demo.kafka.producer.AvroEventProducer;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping(path = "/demo/send/avro")
@AllArgsConstructor
public class AvroDemoController {

  private AvroEventProducer avroEventProducer;

  @PostMapping(value = "/user-command")
  public String sendUserCommand() {
    log.info("Endpoint: [/demo/send/avro/user-command]");
    avroEventProducer.send(AvroEventBuilder.getUserCommand());
    return "OK";
  }

  @PostMapping(value = "/user-request")
  public String sendUserRequest() {
    log.info("Endpoint: [/demo/send/avro/user-request]");
    avroEventProducer.send(AvroEventBuilder.getUserRequest());
    return "OK";
  }
}
