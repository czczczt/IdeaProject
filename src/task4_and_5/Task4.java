package task4_and_5;

public class Task4 {
    public static void main(String[] args) {
        Task2.Task study = new Task2.StudyTask("Задача1", "Сдать отчёт", 3, 5, "В работе", "Алгоритмы");
        Task2.Task study2 = new Task2.StudyTask("Задача1", "Отчёт сдать", 1, 10, "Новая", "Математика");
        Task2.Task work = new Task2.WorkTask("Задача1", "Проверить сборку", 5, 2, "Открыта", "Проект");
        Task2.Task work2 = new Task2.WorkTask("Задача2", "Исправить ошибку", 5, 2, "Новая", "Пп");
        Task2.Task personal = new Task2.PersonalTask("Продукты", "Купить продукты", 2, 1, "Новая", "Дом");
        Task2.Task personal2 = new Task2.PersonalTask("Уборка", "Убрать комнату", 1, 2, "Новая", "Квартира");

        Task2.Task[] tasks = {study, study2, work, work2, personal, personal2};

        int total = 0;

        for (int i = 0; i < tasks.length; i++) {
            System.out.println(tasks[i].getDescription());
            System.out.println(tasks[i].toString());
            System.out.println();
            total += tasks[i].days;
        }
        System.out.println("total:" + total);
    }
}

//Используйте иерархию классов, созданную во втором задании.
//
//Создайте массив родительского типа.
//Разместите в нём минимум по два объекта каждого производного класса.
//Обработайте весь массив одним циклом.
//Вызовите внутри цикла общий переопределённый метод.
//Выведите объекты через toString().
//Вычислите общий результат выбранной предметной области и укажите способ его расчёта в описании программы.