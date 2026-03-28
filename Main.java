import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);

        int number1 =  Integer.parseInt(myObj.nextLine());
        int number2 = Integer.parseInt(myObj.nextLine());
        int number3 = Integer.parseInt(myObj.nextLine());

        int largest = Math.max(number1, Math.max(number2, number3));
        if(number1 == number2 & number2 == number3 & number3 == number1)
        {
            System.out.println("all numbers are equal");
        }
        else{
            System.out.println("The largest number : " + largest);
        }

    }



}


