//부모 클래스
public class HomeAppliance extends ElectronicDevice {
    String location;
    String serialNum;

    public HomeAppliance(String brand, String location, String serialNum) {
        super(brand); // 조부모(ElectronicDevice)의 생성자를 호출
        this.location = location;
        this.serialNum = serialNum;
    }

    // 세탁기의 위치를 출력하는 메서드
    public void showLocation() {
        System.out.println("현재 기기는 [" + location + "]에 있습니다.");
    }

    //세탁기의 점검상태를 출력하는 메서드
    public void checkSafety() {
        System.out.println("안전 점검을 실시합니다. 이상이 없습니다.");
    }
}
