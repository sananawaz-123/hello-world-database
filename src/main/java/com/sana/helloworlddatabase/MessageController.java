package com.sana.helloworlddatabase;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {
    private final MessageRepository messageRepository;
    public MessageController(MessageRepository messageRepository){
        this.messageRepository = messageRepository;
    }
    @PostMapping
    public Message addMessage(@RequestBody Message message){
        return messageRepository.save(message);
    }
    @GetMapping
    public List<Message> getMessage(){
        return messageRepository.findAll();
    }

}
