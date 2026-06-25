package com.joda.demo.controller;

import com.joda.demo.event.builder.EventBuilder;
import com.joda.demo.kafka.producer.EventProducer;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping(path = "/demo/send")
@AllArgsConstructor
public class DemoController {

  private EventProducer eventProducer;

  @PostMapping(value = "/action")
  public String sendAction() {
    log.info("Endpoint: [/demo/send/action]");
    eventProducer.send(EventBuilder.getAction());
    return "OK";
  }

  @PostMapping(value = "/activity")
  public String sendActivity() {
    log.info("Endpoint: [/demo/send/activity]");
    eventProducer.send(EventBuilder.getActivity());
    return "OK";
  }

  @PostMapping(value = "/command")
  public String sendCommand() {
    log.info("Endpoint: [/demo/send/command]");
    eventProducer.send(EventBuilder.getCommand());
    return "OK";
  }

  @PostMapping(value = "/operation")
  public String sendOperation() {
    log.info("Endpoint: [/demo/send/operation]");
    eventProducer.send(EventBuilder.getOperation());
    return "OK";
  }

  @PostMapping(value = "/notification")
  public String sendNotification() {
    log.info("Endpoint: [/demo/send/notification]");
    eventProducer.send(EventBuilder.getNotification());
    return "OK";
  }

  @PostMapping(value = "/request")
  public String sendRequest() {
    log.info("Endpoint: [/demo/send/request]");
    eventProducer.send(EventBuilder.getRequest());
    return "OK";
  }
}
