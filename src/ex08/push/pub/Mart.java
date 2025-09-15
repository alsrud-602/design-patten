package ex08.push.pub;

import ex08.push.sub.Customer;

public interface Mart { //Publisher
     //구독과 출판 책임을 두개다 가지고 있음 Custom은 구독을 요청하는것
    
    //1. 구독 : 제일 중요한것
    void add(Customer customer);
    
    // 2. 구독취소
    void remove(Customer customer);
    
    //3. 출판
    void received();

    //4. 알림
    void notify(String msg);
}
