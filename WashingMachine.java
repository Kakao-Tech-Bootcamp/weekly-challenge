public class WashingMachine extends HomeAppliance {
    int progress;
    String mode;
    int waterLevel;

    public WashingMachine(String brand, String location, String serialNum) {
        super(brand, location, serialNum);
        this.progress = 0;
        this.mode = "표준";
        this.waterLevel = 1;
    }

    // 세탁 모드를 설정
    public void selectMode(String mode, int waterLevel) {
        this.mode = mode;
        this.waterLevel = waterLevel;
        System.out.println("[" + brand + "] 모드가 " + mode + "(수위 " + waterLevel + "L)로 설정되었습니다.");
    }

    // 세탁 시작
    public void startWashing() {
        if (!isOn) {
            System.out.println("[경고] 먼저 전원을 켜주세요");
            return;
        }

        System.out.println("[" + brand + "] " + mode + " 코스로 세탁을 시작합니다");
        // 실시간으로 시간이 흐르게 하는 스레드
        Thread washingThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (progress < 100) {
                    progress += 20; // 1초마다 20% 진행률 증가
                    if (progress > 100) progress = 100;

                    printProgress(); // 진행 상황 출력

                    try {
                        Thread.sleep(500); // 1초 동안 대기
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                System.out.println("\n[완료] 세탁이 완료되었습니다.");
                powerOff(); // 조부모의 전원 끄기 호출하여 종료
            }
        });

        washingThread.start(); // 스레드 시작

        // 세탁 스레드 종료까지 메인 스레드를 대기
        try {
            washingThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // 실시간으로 진행 상황을 출력
    public void printProgress() {
        System.out.println("\r [세탁중]" + progress + "%");
        for (int i = 0; i < progress /10; i++) {
            System.out.print("■");
        }
        for (int i = progress / 10; i < 10; i++) {
            System.out.print("□");
        }
    }
}
