package com.example.textapi;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/text")
@CrossOrigin(origins = "http://localhost:3000")
public class TextController {

    private final TextService textService;

    public TextController(TextService textService) {
        this.textService = textService;
    }

    @PostMapping("/correct")
    public TextResponse correct(@RequestBody TextRequest req) {
        String result = textService.correct(req.getText());
        return new TextResponse(req.getText(), result, "correct");
    }

    @PostMapping("/rewrite")
    public TextResponse rewrite(@RequestBody TextRequest req) {
        String result = textService.rewrite(req.getText(), req.getTone());
        return new TextResponse(req.getText(), result, "rewrite-" + req.getTone());
    }

    @PostMapping("/translate")
    public TextResponse translate(@RequestBody TextRequest req) {
        String result = textService.translate(req.getText(), req.getTargetLang());
        return new TextResponse(req.getText(), result, "translate-" + req.getTargetLang());
    }

    @GetMapping("/health")
    public String health() {
        return "API Textapi Groupe 29 - OK";
    }
}