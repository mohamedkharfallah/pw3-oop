package tuto;

public class TestStudent {

    public static void main(String[] args) {

        Student s = new Student("Mohamed",19,12);

        System.out.println(s);

        if(s.isPassed()){
            System.out.println("passed");
        }else{
            System.out.println("failed");
        }
    }
}