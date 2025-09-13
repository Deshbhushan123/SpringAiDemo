package com.akash.springaidemo2;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ImageGencontroller {


    private ChatClient chatclient;
    private OpenAiImageModel openAiImageModel;


    public ImageGencontroller(ChatClient.Builder builder, OpenAiImageModel openAiImageModel) {
       this.chatclient =  builder.build();
       this.openAiImageModel = openAiImageModel;
    }


    @GetMapping("/image/{prompt}")
    public String generateImage(@PathVariable String prompt) {
        ImagePrompt prompt1 = new ImagePrompt(prompt, OpenAiImageOptions.builder()
                .quality("hd")
                .height(1024)
                .width(1024)
                .build());
        ImageResponse response= openAiImageModel.call(prompt1);
        return response.getResult().getOutput().getUrl();

    }


//    @PostMapping("/image/describe")
//    public String descImage(@RequestParam String query , @RequestParam MultipartFile file){
//       return  chatclient.prompt()
//                .user(us -> us.text(query).media(MimeTypeUtils.IMAGE_JPEG,file.getResource())))
//                 .call()
//                .content();
//    }



}
