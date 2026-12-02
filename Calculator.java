//Method overloading
public class Calculator {
    int add(int a,int b){
        return a+b;
    }
    //Adds three numbers
    int add(int a,int b,int c){
        return a+b+c;
    }
 public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println(calc.add(10,15));
        System.out.println(calc.add(20,50,90));
 }
}
