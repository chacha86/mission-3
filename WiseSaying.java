package org.example;

public class WiseSaying {
    int id;
    String quote;
    String author;
    boolean flag;

    public WiseSaying(int id, String quote, String author, boolean flag) {
        this.id = id;
        this.quote = quote;
        this.author = author;
        this.flag = flag;
    }

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }
}
