public class Student{
    private String firstName;
    private String surName;
    private String gender;
    private  int id;
    private int age;

    public Student(String firstName, String surName, String gender, int id, int age) {
        this.firstName = firstName;
        this.surName = surName;
        this.gender = gender;
        this.id = id;
        this.age = age;
    }

    public int getId(){
        return id;
    }

    @Override
    public String toString() {
        if(gender.equals("F")){ // female
            return String.format("%s %s(%d) is a female of age %d.", firstName, surName, id, age);
        }
        else{ // male
            return String.format("%s %s(%d) is a male of age %d.", firstName, surName, id, age);
        }
    }

    public String toUnenrollString() { // unenroll string
        return String.format("%s %s(%d) is unenrolled.", firstName, surName, id);
    }

}



