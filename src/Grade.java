public class Grade {
    class GradeEntry {
        private Students student;
        private course course;
        private int score;
        private String grade;
        private double point;
        private boolean passed;

        GradeEntry(Students student, course course, int score, String grade, double point, boolean passed) {
            this.student = student;
            this.course = course;
            this.score = score;
            this.grade = grade;
            this.point = point;
            this.passed = passed;
        }
}
