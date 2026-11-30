package com.example.controller;
import com.example.service.DemoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
@RestController
public class DemoController {
 private static final Logger log = LoggerFactory.getLogger(DemoController.class);
 private final DemoService service;
 public DemoController(DemoService service) { this.service = service; }
 @GetMapping("/api/logs")
 public String logs() {
  log.debug("Controller DEBUG: this should not appear");
  log.info("Controller INFO: request received");
  return service.execute();
 }
}
