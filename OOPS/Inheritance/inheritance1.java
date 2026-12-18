package OOPS.Inheritance;

import OOPSAnother.*;
//inheritance using public access mofier ke help se another package se teacher inherit krr paa rha hai

class Teacher extends OOPSAnother.Employee {

}
public class inheritance1 {

    public class inheritance {
        public static void main(String[] args) {
            Teacher obj = new Teacher();
            obj.name = "Sagun";
            obj.age = 24;
            obj.output();

        }

    }

}
