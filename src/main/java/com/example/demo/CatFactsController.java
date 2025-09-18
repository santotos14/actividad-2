package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/cat")
public class CatFactsController {

    final String API_URL = "https://catfact.ninja/fact";
    final String transalateApi = "https://10.34.32.1:5000/translate";

    @GetMapping("/fact")
    public String getFact() {
        RestTemplate restTemplate = new RestTemplate();
        CatFact fact = restTemplate.getForObject(API_URL, CatFact.class);
        return fact.getFact();
    }

    @GetMapping("/limited-fact/{lenght}")
    public String getLimitedFact(@PathVariable int lenght) {
        RestTemplate restTemplate = new RestTemplate();
        String urlWithString = API_URL + "?max_lenght=" + lenght;
        CatFact fact = restTemplate.getForObject(urlWithString, CatFact.class);
        return fact.getFact();
    }

    @GetMapping("/tranlate-fact")
    public String getTranslateFact() {
        RestTemplate restTemplate = new RestTemplate();
        TranslateRequest request = new TranslateRequest();
        request.setQ(fact.getFact());
        request.setSource("en");
        request.setTarget("es");
        request.setFormat("text");

        restTemplate.postForObject(transalateApi, request, String.class);

        CatFact fact = restTemplate.getForObject(API_URL, CatFact.class);
        return fact.getFact();
    }
}
