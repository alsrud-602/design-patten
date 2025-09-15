package ex04;

public class Doorman {

    public static Doorman instance = new Doorman(); // 싱글톤 : main시작전에 하나 띄욱 실행 instance : Doorman의 정보의 주소를 가지고 있음

    private Doorman(){

    }
    
    // 객체의 책임(메소드)
    public void 쫓아내(Animal a){
        System.out.println(a.getName() + "나가!!");
    }
}                        
