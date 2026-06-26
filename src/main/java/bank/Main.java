package bank;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount1 = new BankAccount("Liza");
        BankAccount bankAccount2 = new BankAccount("Dima");

        System.out.println("Создание счетов:");
        System.out.println(bankAccount1);
        System.out.println(bankAccount2);
        System.out.println();

        System.out.println("Пополнение счета 1 на 1000");
        System.out.println("Результат: " + bankAccount1.deposit(1000));
        System.out.println(bankAccount1);
        System.out.println();

        System.out.println("Снятие со счета 1 500");
        System.out.println("Результат: " + bankAccount1.withdraw(500));
        System.out.println(bankAccount1);
        System.out.println();

        System.out.println("Попытка снятия со счета 2 10 (недостаточно средств)");
        System.out.println("Результат: " + bankAccount2.withdraw(10));
        System.out.println(bankAccount2);
        System.out.println();

        System.out.println("Перевод 100 со счета 1 на счет 2");
        System.out.println("Результат: " + bankAccount1.transfer(bankAccount2, 100));
        System.out.println("Счет 1: " + bankAccount1);
        System.out.println("Счет 2: " + bankAccount2);
        System.out.println();

        System.out.println("Попытка перевода 1000 со счета 1 на счет 2 (недостаточно средств)");
        System.out.println("Результат: " + bankAccount1.transfer(bankAccount2, 1000));
        System.out.println("Счет 1: " + bankAccount1);
        System.out.println("Счет 2: " + bankAccount2);
    }
}