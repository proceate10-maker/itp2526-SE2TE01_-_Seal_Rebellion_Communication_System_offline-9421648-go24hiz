package de.tum.cit.aet;

public class Message {
    private long id;
    private String sender;
    private int priority;
    private String content;

    public Message(long id, String sender, int priority, String content) {
        this.id = id;
        this.sender = sender;
        this.priority = priority;
        this.content = content;
    }

    public long getId() { return id; }

    public String getSender() { return sender; }

    public int getPriority() { return priority; }

    public String getContent() { return content; }
}