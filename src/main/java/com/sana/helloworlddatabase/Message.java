package com.sana.helloworlddatabase;
import jakarta.persistence.*;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Message(){
    }
    public Long getId(){
        return id;
    }
    public String getMessage(){
        return message;
    }
    public User getUser(){
        return user;
    }
    public void setMessage(String message){
        this.message = message;
    }
    public void setUser(User user){
        this.user = user;
    }
}
