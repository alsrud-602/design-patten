package ex00;

abstract class Car{ //abstract(추상화 : 본체가 없음,존재하않는다 존재하지 않는거는 heap에 올릴수없다. : 없으니까 자식에 뭐가 있어야함)
    abstract void run();
}

class Genesis extends Car{
    //재정의
    void run(){
        System.out.println("Genesis run");
    }
}

class Sonata extends Car{
    // 재정의(오버라이드)
    void run(){ // 부모(car)의 run을 재정의
        System.out.println("Sonata run");
    }
}

public class mem02 {

    static void start(Car s){
        s.run();
    }
    public static void main(String[] args) {
        Car car1  = new Sonata();  // new를 하면 heap에 sonata,car 두개 생긴다
        car1.run();  //동적바인딩 : 상속해서 재정의할때만 일어남 : 부모의 run이 무효화 되고 자식의 run이 실행됐을때

        Car car2 = new Genesis();
        car2.run();

        start(car1);
        start(car2);
    }
}
