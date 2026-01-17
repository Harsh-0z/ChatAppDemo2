package com.harsh.chatappdemo2.controllers;

import com.harsh.chatappdemo2.dtos.SendMessageRequestDTO;
import com.harsh.chatappdemo2.dtos.SendMessageResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@Slf4j
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate template;

    @MessageMapping("/messages/send")
    public void sendMessage(SendMessageRequestDTO requestDTO) {
        log.info("Received message content: {}, sender: {}", requestDTO.getContent(), requestDTO.getSender());

        SendMessageResponseDTO responseDTO = SendMessageResponseDTO.builder().
                content(requestDTO.getContent()).
                sender(requestDTO.getSender()).
                build();


        template.convertAndSend("/topic/cool-chat", responseDTO);
    }





}
