public class Main {
    public static void main(String[] args) {

        int currentBalance = 100;
        int depositAmount = 1100;
        int bonuses = 0;

        if (depositAmount > 1000) {
            bonuses = depositAmount / 100;
        }

        int finalBalance = currentBalance + depositAmount + bonuses;

        System.out.println("Итоговая сумма на счету: " + finalBalance + " руб.");
        System.out.println("Бонусные равен: " + bonuses + " руб.");
    }
}