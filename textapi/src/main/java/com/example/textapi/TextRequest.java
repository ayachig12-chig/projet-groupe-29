package com.example.textapi;

public class TextRequest {
    private String text;
    private String tone; // formel, simple, marketing, professionnel
    private String targetLang; // fr, en, ar

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getTone() { return tone; }
    public void setTone(String tone) { this.tone = tone; }
    public String getTargetLang() { return targetLang; }
    public void setTargetLang(String targetLang) { this.targetLang = targetLang; }
}