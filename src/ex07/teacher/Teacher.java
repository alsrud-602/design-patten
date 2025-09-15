package ex07.teacher;

public interface Teacher {
    void doLecture();

    boolean isSameLecture(LectureType lectureType); // 위임할때 결정해주는 함수
}
