public class Tester {
    public static void main (String [] args){
        Dog MyDog = new Dog();
        MyDog.name = "rocky";
        MyDog.age = 3;
        MyDog.printDetail();
        System.out.println("----------------------");


        Circle MyCircle = new Circle();
        MyCircle.radius = 4.4;
        MyCircle.calc();
        System.out.println("----------------------");


        Book MyBook = new Book();
        MyBook.title = "Diary of a wimpy kid";
        MyBook.pages = 335;
        MyBook.printDetail2();
        System.out.println("----------------------");

        BankAcoount MyBankAcoount = new BankAcoount();
        MyBankAcoount.Owner = "Toleen";
        MyBankAcoount.balance = 3500.35;
        MyBankAcoount.deposit(300);
        MyBankAcoount.Withdraw(1000);
        System.out.println("----------------------");


        Classroom myClassroom  =new Classroom();
        myClassroom.student = new String[]{"Toleen", "linoy"};
        myClassroom.printDetail();
        System.out.println("----------------------");

        Light myLight = new Light();
        myLight.isOn = false;
        myLight.turnOn();
        myLight.turnOf();
        myLight.print();
        System.out.println("----------------------");

        Counter myCounter = new Counter();
        myCounter.count= 9 ;
        myCounter.increase();
        myCounter.decrease();
        myCounter.print();
        System.out.println("----------------------");

    }
}
