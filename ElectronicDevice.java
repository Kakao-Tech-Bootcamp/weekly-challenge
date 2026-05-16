// 조부모 클래스
public class ElectronicDevice {
    String brand;
    boolean isOn;

    public ElectronicDevice(String brand){
        this.brand = brand;
        this.isOn = false; // 처음에는 꺼진 상태
    }

    // 세탁기의 전원을 켜는 메서드
    public void powerOn() {
        if (this.isOn) {
            System.out.println("[알림] 이미 전원이 켜져있습니다.");
            return;
        }

        this.isOn = true;
        System.out.println("[" + brand + "] 전원이 켜졌습니다.");
    }

    // 세탁기의 전원을 끄는 메서드
    public void powerOff() {
        if (!this.isOn) {
            System.out.println("[알림] 이미 전원이 꺼져있습니다.");
            return;
        }

        this.isOn = false;
        System.out.println("[" + brand + "] 전원이 꺼졌습니다.");
    }
}
