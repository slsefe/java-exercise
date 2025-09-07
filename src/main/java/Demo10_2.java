public class Demo10_2 {
    public static void main(String[] args) {
        final Student student = new Student();
        changeName(student);
        System.out.println(student.name);
    }

    private static void changeName(Student student) {
        student.name = "new";
    }

}

class Student {
    protected String name;
}
