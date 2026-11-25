import java.util.*;

class Main {
    private int number;
    private String result = "";
    private Scanner sc = new Scanner(System.in);
    private int sum = 0;



    public void sumAndMultiply(int number) {
        String str = Integer.toString(number);
        // String result = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != '0') {
                result += str.charAt(i);
            }
        }

        System.out.println("ur number is " + result);
    }

    public int sum(){
      for (char c : result.toCharArray()) {
         sum += Character.getNumericValue(c);
        }

        return sum;
      //convert string to int


    }

    public double multiply(){
      return sum*10;
    }


    public static void main(String[] args) {
        Main m = new Main();
        m.sumAndMultiply(1000);
        System.out.println(m.sum());
        System.out.println(m.multiply());
    }
}
