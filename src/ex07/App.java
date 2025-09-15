package ex07;

import ex07.teacher.LectureDelegator;
import ex07.teacher.LectureType;

// 델리게이트 (위임)
public class App {
    public static void main(String[] args) {
        LectureDelegator lectureDelegator = new LectureDelegator();

        // 1. 수학
        lectureDelegator.delegate(LectureType.MATH);

        // 2. 역사
        lectureDelegator.delegate(LectureType.HISTORY);
    }
}