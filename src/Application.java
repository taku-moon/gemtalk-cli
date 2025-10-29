import service.GeminiService;
import java.util.Scanner;

public class Application {

    private static final Scanner sc = new Scanner(System.in);
    private static final GeminiService gemini = new GeminiService();

    public static void main(String[] args) {
        System.out.println(">> 챗봇 구동 시작 <<");
        System.out.println("대화를 종료하려면 'exit'를 입력하세요.");

        while (true) {
            String input = getUserInput();
            if (isExit(input)) {
                break;
            }

            String response = handleChat(input);
            System.out.println("💬 AI: " + response);
        }

        shutdown();
    }

    private static String getUserInput() {
        System.out.print("🤖 질문을 입력해주세요: ");
        return sc.nextLine().trim();
    }

    private static boolean isExit(String input) {
        if (input.equalsIgnoreCase("exit")) {
            System.out.println(">> 챗봇 구동 종료 <<");
            return true;
        }
        return false;
    }

    private static String handleChat(String input) {
        try {
            return gemini.chatWithMemory(input);
        } catch (Exception e) {
            return "오류가 발생했습니다: " + e.getMessage();
        }
    }

    private static void shutdown() {
        sc.close();
        System.out.println("프로그램이 안전하게 종료되었습니다.");
    }
}
