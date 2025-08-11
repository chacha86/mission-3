// WiseSayingRepository.java (새로 생성할 파일)

package org.example;

import org.example.enums.ReturnCodeSet;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    public List<WiseSaying> WiseSayingList = new ArrayList<>();
    public Integer currentLastQuoteId = 0;
    String result = "";
    ReturnCodeSet success = ReturnCodeSet.SUCCESS;
    ReturnCodeSet fail = ReturnCodeSet.FAIL;
    ReturnCodeSet error = ReturnCodeSet.ERROR;
    public Repository() {
        WiseSayingList = new ArrayList<>();
        loadQuotesFromFile();
    }

    public void loadQuotesFromFile() {
        String baseDir = "./db/wiseSaying/";
        int lastQuoteId = -1;

        Path lastIdPath = Paths.get(baseDir, "lastId.txt");
        if (Files.exists(lastIdPath)) {
            try (BufferedReader reader = new BufferedReader(new FileReader(lastIdPath.toFile()))) {
                lastQuoteId = Integer.parseInt(reader.readLine());
            } catch (IOException | NumberFormatException e) {
                lastQuoteId = -1;
            }
        }

        for (int i = 0; i <= lastQuoteId; i++) {
            Path filePath = Paths.get(baseDir, i + ".json");

            if (!Files.exists(filePath)) {
                continue;
            }

            WiseSaying wiseSaying = Util.jsonReader(i);
            if (wiseSaying.isFlag()) {
                WiseSayingList.add(wiseSaying);
                currentLastQuoteId = lastQuoteId;
            }
        }
    }


    public String viewQuote() {
        StringBuilder sb = new StringBuilder();
        if(WiseSayingList.isEmpty()) {
            result = fail.getMessage();
            return result;
        }
        for (WiseSaying wiseSaying : WiseSayingList) {
            if (wiseSaying.isFlag()) {
                sb.append(wiseSaying.getId()+1 + " / ")
                        .append(wiseSaying.getQuote())
                        .append(" / ")
                        .append(wiseSaying.getAuthor())
                        .append("\n");
            }
        }
        return sb.toString();
    }

    public String deleteQuote(int id) {

        int index = id - 1;

        for(WiseSaying wiseSaying : WiseSayingList) {
            if (wiseSaying.getId() == index) {
                break;
            }else {
                result = error.getMessage();
                return  result;
            }
        }
        WiseSaying wiseSayingToDelete = WiseSayingList.get(index);
        if (wiseSayingToDelete.isFlag()) {
            wiseSayingToDelete.setFlag(false);
            result = success.getMessage();
        } else {
            result = fail.getMessage();
        }
        return result;
    }

    public String updateQuote(int id,String quote) {
        int index = id - 1;

        if (index < 0 || index >= WiseSayingList.size()) {
            result = error.getMessage();
            return result;
        }

        WiseSaying wiseSayingToUpdate = WiseSayingList.get(index);

        if (!wiseSayingToUpdate.isFlag()) {
            result = fail.getMessage();
            return result;
        }

        wiseSayingToUpdate.setQuote(quote);
        result = success.getMessage();
        return result;
    }

    public String buildQuote() {
        String absolutePath = "./db/wiseSaying/data.json";
        try {
            Path filePath = Paths.get(absolutePath);
            if (Files.exists(filePath)) {
                Files.delete(filePath);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(absolutePath);
            String word = Util.jsonBuilderToList(WiseSayingList);
            byte b[] = word.getBytes();
            fileOutputStream.write(b);
            fileOutputStream.close();
            result =success.getMessage();
            return result;
        } catch (Exception e) {
            result = "ERROR: " + e.getMessage();
            return result;
        }
    }

    public void makeJsonFile() {
        String absolutePath = "./db/wiseSaying/";
        try {
            if(!WiseSayingList.isEmpty()){
                for(WiseSaying wiseSaying : WiseSayingList) {
                    FileOutputStream fileOutputStream = new FileOutputStream(absolutePath+wiseSaying.getId()+".json");
                    String word = Util.jsonBuilder(wiseSaying);
                    byte b[] = word.getBytes();
                    fileOutputStream.write(b);
                    fileOutputStream.close();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(absolutePath+"lastId.txt");
                String word = currentLastQuoteId.toString();
                byte b[] = word.getBytes();
                fileOutputStream.write(b);
                fileOutputStream.close();
            }
        } catch (Exception e) {
        }
    }

    public void CurrentLastQuoteIdPlus() {
        currentLastQuoteId++;
    }

    public String addWiseSayingList(WiseSaying wiseSaying) {
        WiseSayingList.add(wiseSaying);
        result = success.getMessage();
        return result;
    }
}