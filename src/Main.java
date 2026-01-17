import java.time.LocalDate;

public class Main {
    //Task1
    public static void checkLeapYear(int year) {
        if (year % 400 == 0 || year % 100 != 0 && year % 4 == 0){
            System.out.println(year + " год - високостный год.");
        } else {
            System.out.println(year + " год - не високостный год.");
        }
    }

    public static void suggestAppVersion(int deviceOs, int deviceYear) {
        // Task2
        int currentYear = LocalDate.now().getYear();
        if (deviceOs == 0 && deviceYear < currentYear) {
            System.out.println("Установите облегченную версию для IOS приложения по ссылке");
        } else if (deviceOs == 0) {
            System.out.println("Установите IOS приложение по ссылке");
        } else if (deviceOs == 1 && deviceYear < currentYear) {
            System.out.println("Установите облегченную версию для Android приложения по ссылке");
        } else if (deviceOs == 1) {
            System.out.println("Установите Android приложение по ссылке");
        }
    }



    public static int calculateDeliveryDays(int distance) {
        // Task3
        int days = 1;
        if (distance > 20){
            days++;
        }
        if (distance > 60) {
            days++;
        }
        if (distance > 100) {
            return -1;
        }
        return days;
    }

    public static void main(String[] args1) {
        System.out.println("Task1");
        int targetYear = 1432;
        checkLeapYear(targetYear);


        System.out.println();
        System.out.println("Task2");
        int deviceOS = 0;
        int currentYear = 2025;
        suggestAppVersion(deviceOS, currentYear);



        System.out.println();
        System.out.println("Task3");
        int deliveryDistance = 95;
        int days = calculateDeliveryDays(deliveryDistance);
        if (days == -1){
            System.out.println("Доставки нет.");
        }else {
            System.out.println("Потребуется дней " + days);
        }
    }
}