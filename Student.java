public class Student {
package Project;

class Student {
    private String name;
    private String grade;
    private String branch;

    public Student(String name, String grade, String branch) {
        this.name = name;
        this.grade = grade;
        this.branch = branch;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }
}

public class Student {
    public static void main(String[] args) {
        Student student1 = new Student("Praks", "A", "CSE");
        Student student2 = new Student("Mahij", "B", "ECE");

        student1.setName("Praks");
        student1.setGrade("A+");
        student1.setBranch("Computer Science");
        
        student2.setName("Mahij");
        student2.setGrade("A");
        student2.setBranch("Electronics");

        System.out.println("Student 1 - Name: " + student1.getName() + 
                         ", Grade: " + student1.getGrade() + 
                         ", Branch: " + student1.getBranch());
        
        System.out.println("Student 2 - Name: " + student2.getName() + 
                         ", Grade: " + student2.getGrade() + 
                         ", Branch: " + student2.getBranch());
    }
}
}

