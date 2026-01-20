public class University {
    static String universityName;
    final int studentID;
    String studentName;

    static {
        universityName = "СПБГУ";
    }

    public University (int someStudentID, String someStudentName) {
        this.studentID = someStudentID;
        this.studentName = someStudentName;
    }

    public static void changeUniversityName(String newName) {
        universityName = newName;
    }

    public String getStudentName () {
        return this.studentName;
    }

    public void printStudentInfo() {
        System.out.println("Имя студента: " + this.studentName);
        System.out.println("ID студента: " + this.studentID);
        System.out.println("Название универсистета: " + University.universityName);
        System.out.println();
    }
}
