package task4_and_5;

public class Task5 {

    abstract static class Task implements Comparable<Task> {
        private String name;
        private String description;
        private int priority;
        private int days;
        private String status;

        static void check(String x) {
            if (x.length() == 0) {
                throw new IllegalArgumentException("Параметр не может быть пустым");
            }
        }

        Task(String name, String description, int priority, int days, String status) {
            check(name);
            check(description);
            check(status);
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Приоритет должен быть от 1 до 5");
            }
            if (days < 1) {
                throw new IllegalArgumentException("Срок должен быть не меньше 1 дня");
            }

            this.name = name;
            this.description = description;
            this.priority = priority;
            this.days = days;
            this.status = status;
        }

        public String getDescription() {
            return name + ", " + description;
        }

        @Override
        public String toString() {
            return name + ", " + description + ", " + priority + ", " + days + ", " + status;
        }

        @Override
        public boolean equals(Object other) {
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            Task otherTask = (Task) other;
            return java.util.Objects.equals(name, otherTask.name);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(name);
        }

        @Override
        public int compareTo(Task otherTask) {
            return Integer.compare(otherTask.priority, priority);
        }
    }

    static class StudyTask extends Task {
        private String subject;

        StudyTask(String name, String description, int priority, int days, String status, String subject) {
            super(name, description, priority, days, status);
            check(subject);
            this.subject = subject;
        }

        @Override
        public String getDescription() {
            return super.getDescription() + ", " + subject;
        }

        @Override
        public String toString() {
            return super.toString() + ", " + subject;
        }
    }

    static class WorkTask extends Task {
        private String project;

        WorkTask(String name, String description, int priority, int days, String status, String project) {
            super(name, description, priority, days, status);
            check(project);
            this.project = project;
        }

        @Override
        public String getDescription() {
            return super.getDescription() + ", " + project;
        }

        @Override
        public String toString() {
            return super.toString() + ", " + project;
        }
    }

    public static void main(String[] args) {
        Task study = new StudyTask("Задача1", "Сдать код", 3, 5, "В работе", "Алгоритмы");
        Task work = new WorkTask("Задача2", "Исправить ошибку", 5, 2, "Новая", "Пп");
        Task study2 = new StudyTask("Задача3", "Выучить тему", 2, 3, "Новая", "Физика");

        Task[] tasks = {study, work, study2};

        for (int i = 0; i < tasks.length; i++) {
            System.out.println(tasks[i].getDescription());
        }

        java.util.Arrays.sort(tasks);
        System.out.println("сортировка");
        for (int i = 0; i < tasks.length; i++) {
            System.out.println(tasks[i]);
        }
    }
}

//
//Продолжаем работу над собственным проектом из предыдущих практических работ:
//
//Создать иерархию минимум из абстрактного базового класса и двух конкретных наследников либо создать собственный интерфейс и реализовать его минимум в двух классах.
//Обработать объекты через общий тип: ссылку абстрактного класса или интерфейса, массив либо список общего типа.
//Выбрать и реализовать один интерфейс: Comparable<T> — чтобы сортировать объекты стандартными средствами Java по осмысленному критерию, или Iterable<T> — чтобы собственную коллекцию объектов можно было обходить через for-each.
//Показать запуск программы и объяснить, за что отвечают абстрактный класс или выбранный интерфейс в этой модели.
//
//