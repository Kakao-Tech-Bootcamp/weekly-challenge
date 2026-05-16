import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 세탁기 객체를 생성
        WashingMachine washer = new WashingMachine("Beaspoke", "세탁실", "GL1364W1F23B");

        System.out.println("┌──────────────────────────────────────┐\n");
        System.out.println("             Laundry Program            \n");
        System.out.println("────────────────────────────────────────\n");

        // 세탁기의 위치와 상태를 출력
        washer.showLocation();
        washer.checkSafety();

        boolean isRunning = true;

        // 사용자가 종료를 선택할 때까지 반복
        while (isRunning) {
            System.out.println("1. 전원켜기 | 2. 모드설정 | 3. 세탁시작 | 4. 종료");
            System.out.print("선택할 동작번호를 입력하세요: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: // 전원켜기
                    washer.powerOn();
                    System.out.println("\n────────────────────────────────────────\n");
                    break;

                case 2: // 모드선택
                    if(!washer.isOn) {
                        System.out.println("[오류] 전원이 꺼져 있습니다. 전원을 켜주세요.");
                        System.out.println("\n────────────────────────────────────────\n");
                        break;
                    }

                    System.out.print("세탁모드를 입력하세요 (울 / 데님 / 이불): ");
                    String inputMode = scanner.nextLine();

                    System.out.print("수위를 입력하세요 (1-10): ");
                    int inputWater = scanner.nextInt();

                    washer.selectMode(inputMode, inputWater);
                    System.out.println("\n────────────────────────────────────────\n");
                    break;

                case 3: // 세탁시작
                    washer.startWashing();

                    System.out.println("\n            프로그램을 종료합니다             \n");
                    System.out.println("└──────────────────────────────────────┘");
                    isRunning = false;
                    break;

                case 4: // 종료
                    System.out.println("\n            프로그램을 종료합니다             \n");
                    System.out.println("└──────────────────────────────────────┘");
                    isRunning = false;
                    break;

                default:
                    System.out.println("[오류] 잘못된 번호입니다. 1-4 사이의 숫자를 입력해주세요.");
            }
        }

        // 자원반납
        scanner.close();

    }
}
