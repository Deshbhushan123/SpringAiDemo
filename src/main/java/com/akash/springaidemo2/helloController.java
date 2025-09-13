package com.akash.springaidemo2;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {
   private  OpenAiChatModel openAiChatModel;

    public helloController(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

    @GetMapping("/hello/{message}")
    public String hello(@PathVariable String message) {

            String result = openAiChatModel.call(message);
            return result;

    }




}
