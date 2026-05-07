package tuto;

class Manager extends Employee {

    private double bonus;

    Manager(String n,double s,double b){
        super(n,s);
        bonus = b;
    }

    double getTotalSalary(){
        return getSalary() + bonus;
    }

    public String toString(){
        return super.toString() + " " + bonus + " " + getTotalSalary();
    }
}