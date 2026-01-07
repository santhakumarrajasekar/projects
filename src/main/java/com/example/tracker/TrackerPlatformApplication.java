package com.example.tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.example.tracker.config.TrackingProperties;

@SpringBootApplication
@EnableConfigurationProperties(TrackingProperties.class)
public class TrackerPlatformApplication {

  public static void main(String[] args) {
    SpringApplication.run(TrackerPlatformApplication.class, args);
  }
}
