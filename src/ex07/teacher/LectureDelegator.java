package ex07.teacher;

import java.util.ArrayList;
import java.util.List;

public class LectureDelegator {
    private List<Teacher> teachers = new ArrayList<>();

    public LectureDelegator() {
        teachers.add(new HistoryTeacher());
        teachers.add(new MathTeacher());
    }

    public void delegate(LectureType lectureType) {
        // 공통 코드
        for (Teacher teacher : teachers) {
            if (teacher.isSameLecture(lectureType)) {
                teacher.doLecture();
            }
        }
    }
}