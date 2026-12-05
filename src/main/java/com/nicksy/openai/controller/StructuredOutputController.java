package com.nicksy.openai.controller;


import com.nicksy.openai.dto.CountryCities;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class StructuredOutputController {

    private final ChatClient ollamaChatClient;

    @GetMapping("/countries")
    public CountryCities getCountries(@RequestParam String message) {

        OllamaChatOptions.Builder json = OllamaChatOptions.builder().format("json");
        return ollamaChatClient.prompt()
//                .system("""
//                    You are a geographical information assistant.
//
//                    Return information strictly in the following JSON format:
//                    {
//                        "country": "country name",
//                        "cities": ["city1", "city2", "city3"]
//                    }
//
//                    Rules:
//                    - Always return a JSON object.
//                    - Never return a standalone JSON array.
//                    - The country field must contain the requested country.
//                    - The cities field must contain a list of cities.
//                    - Return only valid JSON.
//                    """)
                .options(json)
                .user(message)
                .call()
                .entity(CountryCities.class);
    }
}
