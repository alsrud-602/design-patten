package ex08.polling;

public class App {
    public static void main(String[] args) {
        LotteMart lotteMart = new LotteMart();
        Customer1 customer1 = new Customer1();

        // 1. 마트는 입고 준비
        new Thread(() -> {
            lotteMart.received(); // 5초
        }).start();


        // 2. 입고 확인(데몬)
        while(true){
            try {
                Thread.sleep(1000);//얘를 안쓰면 메인이 풀파워로 일 하기 때문에 10번줄이 스레드를 중간에 가져가서 일을 못한다.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(lotteMart.getValue() != null){ // request(폴링)
                customer1.update(lotteMart.getValue()+"가 들어왔습니다.");
                break;
            }else {
                System.out.println("상품이 아직 들어오지 않았어요");
            }
        }
    }
}