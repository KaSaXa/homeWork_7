public class Main {
    public static void main(String[] args) {

//task 1

        int firstFriday = 5;
        for (int d = 1; d <= 31; d++) {
            if (d >= firstFriday && (d - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + d + "-е число. Необходимо подготовить отчёт.");

            }
        }
//task 2 do-while

        int finalDistace = 42195;
        int distance = 0;
        do {
            int remain = finalDistace - distance;
            System.out.println("Держитесь! Осталось " + remain + " метров");
            distance = distance + 500;
        }
        while (distance <= finalDistace);

//task 2 for

        for (int dist = 0; dist <= 42195; dist = dist + 500) {
            int remain = 42195 - dist;
            System.out.println("Держитесь! Осталось " + remain + " метров");
        }

//task 3

        int budget = 1000;
        int pricePerDay = 100;

        System.out.println("Бюджет: " + budget + " ₽");
        System.out.println("Стоимость дня: " + pricePerDay + " ₽");
        System.out.println("Каждый 5-й день - Бесплатно!");
        System.out.println();

        //Версия с while
        int money = budget;
        int day = 1;
        int paidDays = 0;

        while (money >= pricePerDay) {
            if (day % 5 == 0) {
                System.out.println("День " + day + " - Бесплатно!");
                day++;
                continue;
            }
            money = money - pricePerDay;
            paidDays++;
            System.out.println("День " + day + " - оплачено " + pricePerDay + " ₽, осталось: " + money + " ₽");
            day++;
        }

        System.out.println("Всего дней: " + (day - 1));
        System.out.println("Платных дней: " + paidDays);
        System.out.println("Бесплатных дней: " + ((day - 1) - paidDays));

        // Версия с for
        money = budget;
        int totalDays = 0;
        paidDays = 0;

        for (int d = 1; money >= pricePerDay; d++) {
            if (d % 5 == 0) {
                System.out.println("День " + d + " - БЕСПЛАТНО!");
                totalDays = d;
                continue;
            }
            money = money - pricePerDay;
            paidDays++;
            totalDays = d;
            System.out.println("День " + d + " - оплачено " + pricePerDay + " ₽, осталось: " + money + " ₽");
        }

        System.out.println("Всего дней: " + totalDays);
        System.out.println("Платных дней: " + paidDays);
        System.out.println("Бесплатных дней: " + (totalDays - paidDays));


//task 4
        int month = 0;
        long total = 0;
        int monthlyDeposit = 15000;
        int target = 12000000;

        while (true) {
            month++;

            total = total + monthlyDeposit;

            if (month % 6 == 0) {
                long percent = (long)(total * 0.07);
                total = total + percent;
                System.out.println("Месяц " + month + " - пополнение: " + monthlyDeposit +
                        " ₽, начислено 7%: " + percent + " ₽, итого: " + total + " ₽");
            } else {
                System.out.println("Месяц " + month + " - пополнение: " + monthlyDeposit +
                        " ₽, итого: " + total + " ₽");
            }

            if (total >= target) {
                System.out.println("Цель достигнута!");
                System.out.println("Понадобилось месяцев: " + month);
                break;
            }
        }
// task 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 ==0) {
                overheats++;
                System.out.println("Перегрев! Пауза на 2 минуты. Перегрев " + overheats + " на минуте " + minute);
                if (overheats >= 3) {
                    System.out.println("Зарядка прекращена. Текующий заряд: " + charge);
                    break;
                }
                minute = minute + 2;
                System.out.println("Зарядка возобновлена.");
            }
            charge = charge +2;
            System.out.println("Минута " + minute + " - заряд: " + charge + "%");
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}


