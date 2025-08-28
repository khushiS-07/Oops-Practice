    import java.util.List;
    public class Student {
        private int studentId;
        private String studentName;
        private List<Double> marks;

        public Student(int studentId, String studentName, List<Double> marks) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.marks = marks;
        }

        public Student() {
        }

        public int getStudentId() {
            return studentId;
        }

        public void setStudentId(int studentId) {
            this.studentId = studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public void setStudentName(String studentName) {
            this.studentName = studentName;
        }

        public List<Double> getMarks() {
            return marks;
        }

        public void setMarks(List<Double> marks) {
            this.marks = marks;
        }

        // working methods :
        public double average()
        {
            double sum = 0;
            int length = marks.size();
            for(double value : marks)
            {
                sum = sum + value;
            }

            return sum / length;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "studentId=" + studentId +
                    ", studentName='" + studentName + '\'' +
                    ", marks=" + marks +
                    '}';
        }

}
