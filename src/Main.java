public class Main {
    public static void main(String[] args) {
        //Exercise 1
        System.out.println("***Задача 1***");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //Exercise 2
        System.out.println("***Задача 2***");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        //Exercise 3
        System.out.println("***Задача 3***");
        for (int i = 0; i <= 17; i = i + 2) {
            System.out.println(i);
        }
        //Exercise 4
        System.out.println("***Задача 4***");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        //Exercise 5
        System.out.println("***Задача 5***");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i);
        }
        //Exercise 6
        System.out.println("***Задача 6***");
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println(i);
        }
        //Exercise 7
        System.out.println("***Задача 7***");
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println(i);
        }
        //Exercise 8
        int can = 0;
        int money = 29000;
        System.out.println("***Задача 8***");
        for (int i = 1; i <= 12; i++) {
            can = can + money;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + can + " рублей.");
        }
        //Exercise 9
        System.out.println("***Задача 9***");
        int account = 0;
        int addMoney = 29000;
        for (int i = 1; i <= 12; i++) {
            account = account + account / 100;
            account = account + addMoney;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + account + " рублей.");
        }
        //Exercise 10
        int number = 2;
        System.out.println("***Задача 10***");
        for (int i = 1; i <= 10; i++) {
            int total = number * i;
            System.out.println(number + "*" + i + "=" + total);
        }
    }
}