package ex06.notification;

public class EmailNotifier implements Notifier{

    private Notifier notifier; // 알림이 알림은 컴퍼지션,재기적

    public EmailNotifier(Notifier notifier) { // 받는 생성자 주입
        this.notifier = notifier;
    }
    public EmailNotifier(){

    };

    public void send(){
        System.out.println("이메일 알림");
        if(notifier != null) notifier.send();
    }
}
