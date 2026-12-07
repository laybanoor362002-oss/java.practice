class Animal {
    void eat() {
        System.out.println("animal is eating");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("dog is barking");
    }
}
class Puppy extends Dog{
void weep(){
System.out.println("Puppy weeps");}
}
public class Main {
    public static void main(String[] args) {
        Puppy P= new Puppy();
       P.eat();
 P.sound();
P.weep();
    }
}
