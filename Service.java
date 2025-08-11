package org.example;

import org.example.enums.ReturnCodeSet;

public class Service {
    Repository repository;
    String result;

    public Service() {
        this.repository = new Repository();
    }


    public String register(String quote, String author) {
        WiseSaying wiseSaying = new WiseSaying(repository.currentLastQuoteId, quote, author, true);
        repository.CurrentLastQuoteIdPlus();
        viewQuote();
        result = repository.addWiseSayingList(wiseSaying);
        return result;
    }

    public String viewQuote() {
        result =repository.viewQuote();
        return result;
    }

    public String updateQuote(int id, String quote) {
        result = repository.updateQuote(id, quote);
        return result;
    }

    public String deleteQuote(int id) {
        result = repository.deleteQuote(id);
        return result;
    }

    public String buildQuote() {
        result = repository.buildQuote();
        return result;
    }

    public void makeJsonFile() {
        repository.makeJsonFile();
    }

}