package wiseSaying;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class WiseSayingControllerTest {
    @BeforeEach
    void beforeEach() {
        AppTest.clear();
    }

    @Test
    @DisplayName("등록")
    void t1() {
        String out = AppTest.run("""
                등록
                인생은 짧고 예술은 길다.
                히포크라테스
                종료
                """);

        assertThat(out)
                .contains("명언 :")
                .contains("작가 :")
                .contains("1번 명언이 등록되었습니다.");
    }
    @Test
    @DisplayName("목록")
    void t2() {
        String out = AppTest.run("""
                등록
                명언1
                작가1
                등록
                명언2
                작가2
                목록
                종료
                """);

        assertThat(out)
                .contains("번호 / 작가 / 명언")
                .contains("1 / 작가1 / 명언1")
                .contains("2 / 작가2 / 명언2");
    }
    @Test
    @DisplayName("삭제")
    void t3() {
        String out = AppTest.run("""
                등록
                명언1
                작가1
                등록
                명언2
                작가2
                등록
                명언3
                작가3
                목록
                삭제?id=2
                삭제?id=2
                종료
                """);

        assertThat(out)
                .contains("2 / 작가2 / 명언2")
                .contains("2번 명언이 삭제되었습니다")
                .contains("2번 명언은 존재하지 않습니다.");
    }
    @Test
    @DisplayName("수정")
    void t4() {
        String out = AppTest.run("""
                등록
                명언1
                작가1
                등록
                명언2
                작가2
                등록
                명언3
                작가3
                수정?id=3
                명언4
                작가4
                목록
                종료
                """);

        assertThat(out)
                .contains("명언(기존) : 명언3")
                .contains("작가(기존) : 작가3")
                .contains("명언 :")
                .contains("작가 :")
                .contains("3번 명언이 수정되었습니다.")
                .contains("3 / 작가4 / 명언4");
    }
    @Test
    @DisplayName("빌드")
    void t5() {
        String out = AppTest.run("""
                빌드
                종료
                """);

        assertThat(out)
                .contains("data.json 파일의 내용이 갱신되었습니다.");
    }
}
