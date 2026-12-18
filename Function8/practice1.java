package Function8;

public class practice1 {
    // return type data type
    int add(int a, int b) {
        int sum = a + b;
        return sum;
    }

    // non return type
    static void isEven(int n) {
        if (n % 2 == 0) {
            System.out.println("isEven");
        } else {
            System.out.println("isOdd");
        }
    }

    public static void main(String[] args) {
        practice1 obj = new practice1();
        int ans = obj.add(4, 6);
        System.out.println(ans);

        isEven(4);

    }

}
