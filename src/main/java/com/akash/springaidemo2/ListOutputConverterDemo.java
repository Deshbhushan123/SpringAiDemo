package com.akash.springaidemo2;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ListOutputConverterDemo {

    private ChatClient chatClient;
    public ListOutputConverterDemo(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public List<String> getList(@RequestParam String name) {

        String message = """
                List top 5 movies of {name}
                {format}
                """;

        ListOutputConverter converter = new ListOutputConverter(new DefaultConversionService());
        PromptTemplate template= new PromptTemplate(message);
        Prompt prompt= template.create(Map.of("name", name, "format", converter.getFormat()));
        return converter.convert(chatClient.prompt(prompt)
                .call()
                .content());
     }
    }
