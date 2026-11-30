package com.example.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
@Service
public class DemoService {
 private static final Logger log = LoggerFactory.getLogger(DemoService.class);
 public String execute() {
  log.debug("Service DEBUG: processing request");
  log.info("Service INFO: request processed");
  return "Logging task successful";
 }
}
