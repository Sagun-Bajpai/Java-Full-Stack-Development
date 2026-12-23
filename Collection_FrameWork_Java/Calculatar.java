package Collection_FrameWork_Java;
/*Exercise 6:- You have a create a custom calculator with following operation:
* 1. Addition
* 2. Subtraction
* 3. Multiplication
* 4. Division
* which throws the follwing exceptions:
* 1. Invalid input Exception ex 8$9.
* 2. Cannot divide by 0 Exception
* 3. Max Input Exception if any of the Inputs  is grater than 100000.
* 4. Max Multiplier Reached -Don't allow any multiplication input to be greaterthan 7000. */

class InputInvalidException extends Exception{
    @Override
    public String toString(){
        return "return can not add 8 and 9";
    }
    @Override
    public String getMessage(){
        return "I am getmessage";
    }
}

class MaxInputException extends Exception {
    @Override
    public String toString() {
        return "it is not greater than 100000";
    }

    @Override
    public String getMessage() {
        return "I am getmessage";
    }
}

class CanNotDivideByZeroException extends Exception {
    @Override
    public String toString() {
        return "can not divide by zero";
    }

    @Override
    public String getMessage() {
        return "I am getmessage";
    }
}

class MaxMultiplyException extends Exception {
    @Override
    public String toString() {
        return "it is not greater than 7000";
    }

    @Override
    public String getMessage() {
        return "I am getmessage";
    }
}



class CustomCalculator{

    double add(double a,double b) throws InputInvalidException, MaxInputException{
        if(a>=100000 || b>=100000){
            throw new MaxInputException();
        }
        if(a==8 || b==9){
            throw new InputInvalidException();
        }
        return a + b;
    }
    double subtract(double a,double b) throws MaxInputException{
        if(a>=100000 || b>=100000){
            throw new MaxInputException();
        }
        return a - b;
    }
    double multiply(double a,double b) throws MaxInputException,MaxMultiplyException{

        if(a>=100000 || b>=100000){
            throw new MaxInputException();
        }else if(a>=7000 || b>=7000){
            throw new MaxMultiplyException();
        }
        return a * b;
    }
    double divide(double a,double b) throws CanNotDivideByZeroException,MaxInputException{
        if(a>=100000 || b>=100000){
            throw new MaxInputException();
        }
        if ( b==0){
            throw new CanNotDivideByZeroException();
        }
        return a / b;
    }

}
public class Calculatar {

    public static void main(String[]args) throws InputInvalidException, CanNotDivideByZeroException,MaxInputException,MaxMultiplyException{
        CustomCalculator c=new CustomCalculator();
        //c.add(8,9);
        //c.divide(600000000,100000000);
        c.multiply(8000,9000);

    }
}
