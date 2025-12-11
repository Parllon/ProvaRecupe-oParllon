package com.senac.rabbitmqproject.controller;

import com.senac.rabbitmqproject.dto.MensagemDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/mensagem")
public class MensagemController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/enviarmensagem")
    public void enviarMensagem(MensagemDTO mensagemDTO){
        rabbitTemplate.convertAndSend("filasaida", mensagemDTO);
    }
}
