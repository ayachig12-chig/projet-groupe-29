
package com.example.textapi;

public class TextResponse {
    private String original;
    private String result;
    private String action;

    public TextResponse(String original, String result, String action) {
        this.original = original;
        this.result = result;
        this.action = action;
    }
    public String getOriginal() { return original; }
    public String getResult() { return result; }
    public String getAction() { return action; }
}