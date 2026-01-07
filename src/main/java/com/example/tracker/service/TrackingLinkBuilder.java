package com.example.tracker.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.example.tracker.config.TrackingProperties;
import com.example.tracker.dto.TrackingSnippet;

@Component
public class TrackingLinkBuilder {

  private final TrackingProperties properties;

  public TrackingLinkBuilder(TrackingProperties properties) {
    this.properties = properties;
  }

  public TrackingSnippet build(UUID messageId, String targetUrl) {
    String base = properties.getBaseUrl();
    String pixelUrl = String.format("%s/api/track/pixel/%s.gif", base, messageId);
    String clickUrl = String.format("%s/api/track/click/%s?url=%s", base, messageId, encode(targetUrl));
    String htmlSnippet = "<a href=\"" + clickUrl + "\"><img src=\"" + pixelUrl
        + "\" alt=\"tracker\" width=\"1\" height=\"1\" style=\"display:none\"/></a>";
    return new TrackingSnippet(pixelUrl, clickUrl, htmlSnippet);
  }

  private String encode(String value) {
    if (value == null || value.isBlank()) {
      return "";
    }
    return URLEncoder.encode(value, StandardCharsets.UTF_8);
  }
}
