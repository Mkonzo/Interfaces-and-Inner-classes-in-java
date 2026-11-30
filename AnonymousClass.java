public class AnonymousClass {
    public void makeSound(){
        System.out.println("Animal sound");
    }
}
public class Main{
    public static void main(String[] args){
        //anonymous class that overrides makeSound()
        Animal myAnimal = new Animal(){
            public void makeSound(){
                System.out.println("woof woof");
                
            }
      }
            myAnimal.makeSound();
    
    }
}
//interface 
interface Greeting {
    void sayHello();
}
public class Mian{
    public static void main(String[] args){
        //anonymous class that implements greeting
        Greeting greet = new Greeting(){
            public void sayHello(){
                System.out.println("Hello ,World!");
            };
            greet.sayHello();
        }
            }
