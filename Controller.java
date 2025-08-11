package org.example;

import org.example.enums.ModSet;

public class Controller {
    Service service;
    int stateCode;

    public Controller() {
        this.service = new Service();
    }

    private String processQuoteRegistration(int level) {
        Util.showMessage("명언을 입력해주세요.");
        String quote = Util.getUserInput();
        Util.showMessage("명언 :" + quote);

        Util.showMessage("작가를 입력해주세요.");
        String author = Util.getUserInput();
        Util.showMessage("작가 :" + author);
        return service.register(quote, author);
    }

    private String processQuoteUpdate() {
        String result;
        int id;

        try {
            Util.showMessage("수정하실 명언 번호를 입력해주세요.");
            id = Integer.parseInt(Util.getUserInput());
            Util.showMessage("수정할 명언 번호 :" + id);
        } catch (NumberFormatException e) {
            result = "숫자만 입력할 수 있습니다.";
            return result;
        }

        Util.showMessage("수정하실 명언 내용을 입력해주세요.");
        String quote = Util.getUserInput();
        Util.showMessage("수정할 명언 :" + quote);

        if (quote == null || quote.trim().isEmpty()) {
            result = "명언 내용은 비워둘 수 없습니다.";
            return result;
        }

        return service.updateQuote(id, quote);
    }

    private String processQuoteDelete() {
        String result;
        int id;
        try {
            Util.showMessage("삭제하실 명언 번호를 입력해주세요.");
            id = Integer.parseInt(Util.getUserInput());
            Util.showMessage("삭제하실 명언 번호:"+ (id));
        } catch (NumberFormatException e) {
            result = "숫자만 입력할 수 있습니다.";
            return result;
        }
        return service.deleteQuote(id);
    }

    public void runWishSay(int level , int mod) {
        if (mod == ModSet.MAIN.getValue()) {
            Util.showAppHeader();
        }

        while(true) {
            Util.showMessage("다음 명령을 내려주세요.");
            Util.showMenuCommands("1.등록 2.조회 3.수정 4.삭제 5.빌드 6.종료"); // 루프 안에서 매번 출력
            int commandType = -1;
            try{
                commandType = Util.getCommendInput();
            } catch (NullPointerException e){
                continue;
            }
            Util.showUserCommand(commandType);

            switch (commandType) {
                case 1:
                    Util.showMessage(processQuoteRegistration(level));
                    break;
                case 2:
                    Util.showMessage(service.viewQuote());
                    break;
                case 3:
                    Util.showMessage(processQuoteUpdate());
                    break;
                case 4:
                    Util.showMessage(processQuoteDelete());
                    break;
                case 5:
                    Util.showMessage(service.buildQuote());
                    break;
                case 6:
                    Util.closeScanner();
                    service.makeJsonFile();
                    return;
            }
        }
    }
}