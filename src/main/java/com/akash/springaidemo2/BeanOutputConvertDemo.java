package com.akash.springaidemo2;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController

public class BeanOutputConvertDemo {

    private ChatClient chatClient;

    public BeanOutputConvertDemo(ChatClient.Builder builder) {
        this.chatClient = builder.build();


    }


    public Movie getMovie(String name) {

        String message = """
                Give me the details of the movie {name}
                {format}
                """;

        BeanOutputConverter<Movie> converter = new BeanOutputConverter<>(Movie.class);
         PromptTemplate template= new PromptTemplate(message);
         Prompt prompt= template.create(Map.of("name", name, "format", converter.getFormat()));
         return converter.convert(chatClient.prompt(prompt)
                 .call()
                 .content());

     }
}
