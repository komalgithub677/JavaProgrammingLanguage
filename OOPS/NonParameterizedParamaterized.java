public class NonParameterizedParamaterized {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Shradhha");
        Student s3 = new Student(123);
    }

}

class student {
    String name;
    int roll;
    public String password;
    public char[][] marks;

    public student(Student s1) {
        //TODO Auto-generated constructor stub
    }

    void Student() {
        System.out.println("constructor is called");
    }

    void Student(String name) {
        this.name = name;

    }

    void Student(int roll) {
        this.roll = roll;
    }
}
