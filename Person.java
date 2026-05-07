package tuto;

class Person {

    private String name;
    private int age;

    Person(String n,int a){
        name = n;
        age = a;
    }

    String getName(){
        return name;
    }

    int getAge(){
        return age;
    }

    void setName(String n){
        name = n;
    }

    void setAge(int a){
        age = a;
    }

    public String toString(){
        return name + " " + age;
    }
}
