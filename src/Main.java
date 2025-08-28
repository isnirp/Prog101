import com.coding101.bank.BankAccount;
import com.coding101.oop.abs.Circle;
import com.coding101.oop.abs.DemoShape;
import com.coding101.oop.abs.MyShape;
import com.coding101.oop.abs.Square;
import com.coding101.pet.Dog;
import com.coding101.pet.Duck;

import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!\n\n");

        /*Square square = new Square();
        square.draw();
        Circle circle = new Circle();
        circle.draw();*/

        MyShape shape = new Square();
        new DemoShape(shape);
//        MyShape shape2 = new Circle();
//        shape2.draw();

        /*Dog bruno = new Dog();
        bruno.bark();
        bruno.eat();

        Duck donald = new Duck();
        donald.eat();*/

       /* // creating 1st bankAccount object
        BankAccount bankAccount1 = new BankAccount("1234567");
        System.out.printf(" bankAccount1 has account number: {%s} \n\n", bankAccount1.getAccountNumber());
        // creating a 2nd bankAccount object
        BankAccount bankAccount2 = new BankAccount("7654321");
        System.out.printf(" bankAccount2 has account number: {%s} ", bankAccount2.getAccountNumber());*/
    }
}

// JVM Java virtual machine
//- enables your computer to run Java programs

// memory
// - heap
// - stack