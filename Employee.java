package tuto;

class Employee {

    private String name;
    private double salary;

    Employee(String n,double s){
        name = n;
        salary = s;
    }

    String getName(){
        return name;
    }

    double getSalary(){
        return salary;
    }

    void setName(String n){
        name = n;
    }

    void setSalary(double s){
        salary = s;
    }

    public String toString(){
        return name + " " + salary;
    }
}