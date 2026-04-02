package banksystem_project;

public class BankSystem_Project {

    public static void main(String[] args) {
        // إنشاء كائن برصيد ابتدائي 1000
        BankAccount account = new BankAccount(1000);

        // إيداع 500
        account.deposit(500);

        // سحب 200
        account.withdraw(200);
        account.withdraw(300);

        // طباعة الرصيد النهائي - أضفنا الفاصلة المنقوطة في نهاية السطر
        System.out.println("Current Balance: " + account.getBalance()); 
    }
}