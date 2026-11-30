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
    }
}
