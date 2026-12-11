package com.example.textapi;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TextService {

    private final ChatClient chatClient;

    public TextService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String correct(String text) {
        String prompt = "Tu es un correcteur de français SMS. Ta mission est de corriger le texte en séparant les mots collés et en développant les abréviations. Exemples : 'salu cv' -> 'Salut, ça va ?', 'comment tuvas' -> 'Comment tu vas ?', 'bjr stp' -> 'Bonjour, s\\'il te plaît', 'tkt' -> 'Ne t\\'inquiète pas'. Règles : Sépare toujours les mots collés (tuvas = tu vas). Développe toujours cv = ça va. Ne rajoute rien, ne supprime rien. Donne uniquement le texte corrigé, avec ponctuation correcte. Texte à corriger : " + text;
        return chatClient.prompt().user(prompt).call().content();
    }

    public String rewrite(String text, String tone) {
        if (tone == null) tone = "formel";
        String prompt = "Tu es un expert en rédaction. Reformule ce texte avec un ton " + tone + ". D'abord comprends le langage SMS (salu = salut, cv = ça va, tuvas = tu vas, bjr = bonjour). Garde le même sens. N'invente rien. Donne uniquement le texte reformulé, sans explication. Texte : " + text;
        return chatClient.prompt().user(prompt).call().content();
    }

    public String translate(String text, String lang) {
        if (lang == null) lang = "en";
        String langName = lang.equals("ar") ? "arabe" : lang.equals("fr") ? "français" : "anglais";
        String prompt = "Tu es un traducteur professionnel. Traduis ce texte en " + langName + ". D'abord comprends le langage SMS (salu = salut, cv = ça va). Donne uniquement la traduction, sans explication. Texte : " + text;
        return chatClient.prompt().user(prompt).call().content();
    }
}