package OOPS.Ploymorfisum;

public class Main {

    public static void main(String[] args) {

        // Developers d = new Developers("Sagun", 23, 30000);
        // d.show();

        // compile tile polymorfisum same method name different parameter that is
        // overloading
        Employee E = new Employee("Sagun", 22, 56000);
        E.show();

        // runtime polymorfisum
        Employee obj = new Developers();
        obj.show();

    }

}
