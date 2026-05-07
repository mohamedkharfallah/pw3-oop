package tuto;

class Student extends Person {

    private double grade;

    Student(String n,int a,double g){
        super(n,a);
        grade = g;
    }

    boolean isPassed(){
        if(grade >= 10){
            return true;
        }else{
            return false;
        }
    }

    public String toString(){
        return super.toString() + " " + grade;
    }
}