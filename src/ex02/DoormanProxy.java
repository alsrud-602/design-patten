package ex02;

public class DoormanProxy {
    private Doorman doorman; //has 가졌다 컴퍼지션(결합)한거

    public DoormanProxy(Doorman doorman) {  // 생성자 주입  컴퍼지션(결합)한거 alt+insert
        this.doorman = doorman;
    }

    public void 쫓아내(Animal animal){
        System.out.println("안녕");
        doorman.쫓아내(animal);
    }
}
