package com.akash.springaidemo2;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatclientController {

    @Autowired
    private  EmbeddingModel embeddingModel;
    private ChatClient chatClient;
    @Autowired
    private VectorStore vectorStore;
//    public ChatclientController(OpenAiChatModel openAiChatModel) {
//        this.chatClient =  ChatClient.create(openAiChatModel);
//    }



    public ChatclientController(ChatClient.Builder builder, ChatMemory chatMemory, EmbeddingModel embeddingModel) {
       this.chatClient =  builder
               .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                         .build();
        this.embeddingModel = embeddingModel;
    }

    @GetMapping("/Chat/{message}")
    public ResponseEntity<String> hello(@PathVariable String message) {

        String result = chatClient
                .prompt(message)
                .call()
                .content();
        return ResponseEntity.ok(result);

    }

@PostMapping("/similarity")
    public double getsimilarity(@RequestParam String message1, @RequestParam String message2) {
        float[]embeding1= embeddingModel.embed(message1);
        float[]embeding2= embeddingModel.embed(message2);

        double dotProduct=0.0;
        double normA=0.0;
        double normB=0.0;

        for(int i=0;i<embeding1.length;i++) {
            dotProduct+= embeding1[i]*embeding2[i];
            normA+= Math.pow(embeding1[i],2);
            normB+= Math.pow(embeding2[i],2);
        	System.out.println(embeding1[i]+" "+embeding2[i]);
        }

        return dotProduct/(Math.sqrt(normA)*Math.sqrt(normB));


    }


   @PostMapping("/ask/question")
    public  String getAnwerwithRag(@RequestParam String message){

        return  chatClient
                .prompt(message)
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .call()
                .content();

    }



}
