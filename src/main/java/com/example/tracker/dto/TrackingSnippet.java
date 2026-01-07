package com.example.tracker.dto;

public class TrackingSnippet {

  private String openPixelUrl;
  private String clickTrackingUrl;
  private String htmlSnippet;

  public TrackingSnippet(String openPixelUrl, String clickTrackingUrl, String htmlSnippet) {
    this.openPixelUrl = openPixelUrl;
    this.clickTrackingUrl = clickTrackingUrl;
    this.htmlSnippet = htmlSnippet;
  }

  public String getOpenPixelUrl() {
    return openPixelUrl;
  }

  public String getClickTrackingUrl() {
    return clickTrackingUrl;
  }

  public String getHtmlSnippet() {
    return htmlSnippet;
  }
}
