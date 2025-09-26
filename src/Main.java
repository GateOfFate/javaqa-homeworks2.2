//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int amount = 333; // Начальный баланс
        int refill = 2500; // Сумма пополнения
        int bonus = 1; // Размер бонуса за каждые 100 рублей
        if (refill > 1000) {
            bonus = refill / 100; // Условие сумма пополнения больше 1000 рублей
        } else {
            bonus = 0;
        }
        int summary = amount + bonus; // Конечный баланс
        System.out.println(bonus);
        System.out.println(summary);
    }
}