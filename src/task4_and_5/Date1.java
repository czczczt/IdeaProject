package task4_and_5;

public class Date1 {
    private int day;
    private int month;
    private int year;

    public Date1(int day, int month, int year) {
        if (!isValid(day, month, year)) {
            throw new IllegalArgumentException("Некорректная дата");
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0); // || или && и
    }

    public void isLeapYear() { // перегрузка
        System.out.println(isLeapYear(year));
    }

    public boolean isValid(int day, int month, int year) {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }
        int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int max = days[month];
        if (month == 2 && isLeapYear(year)) {
            max = 29;
        }
        if (day > max) {
            return false;
        }
        return true;
    }

    public void isValid() { // перегрузка
        System.out.println(isValid(day, month, year));
    }


    public static void main(String[] args) {
        Date1 d1 = new Date1(29, 2, 2024);
        d1.isLeapYear();
        d1.isValid();

        Date1 d2 = new Date1(15, 6, 2021);
        d2.isLeapYear();

        Date1 d3 = new Date1(40, 2, 2024);
    }
}





//Создайте класс Date.
//Объявите закрытые поля day, month и year. +
//Реализуйте проверку корректности даты. +
//Добавьте метод isLeapYear(). +
//При некорректной дате выбрасывайте стандартное исключение Java. Например:
//throw new IllegalArgumentException("Некорректная дата"); +
//Создайте несколько объектов и продемонстрируйте работу каждого метода.