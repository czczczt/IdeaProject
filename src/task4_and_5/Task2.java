package task4_and_5;

public class Task2 {

    static class Task {
        String name;
        String description;
        int priority;
        int days;
        String status;

        Task(String name, String description, int priority, int days, String status) {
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
    }

    static class StudyTask extends Task {
        String subject;

        StudyTask(String name, String description, int priority, int days, String status, String subject) {
            super(name, description, priority, days, status);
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
        String project;

        WorkTask(String name, String description, int priority, int days, String status, String project) {
            super(name, description, priority, days, status);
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

    static class PersonalTask extends Task {
        String location;

        PersonalTask(String name, String description, int priority, int days, String status, String location) {
            super(name, description, priority, days, status);
            this.location = location;
        }

        @Override
        public String getDescription() {
            return super.getDescription() + ", " + location;
        }

        @Override
        public String toString() {
            return super.toString() + ", " + location;
        }
    }

    public static void main(String[] args) {
        Task study = new StudyTask("Задача1", "Сдать отчёт", 3, 5, "В работе", "Алгоритмы");
        Task study2 = new StudyTask("Задача1", "Отчёт сдать", 1, 10, "Новая", "Математика");
        Task work = new WorkTask("Задача1", "Проверить сборку", 5, 2, "Открыта", "Проект");
        Task personal = new PersonalTask("Продукты", "Купить продукты", 2, 1, "Новая", "Дом");

        System.out.println(study.getDescription());
        System.out.println(work.getDescription());
        System.out.println(personal.getDescription());

        System.out.println(study);

        System.out.println(study.equals(study2));
        System.out.println(study.equals(work));

        System.out.println(work.hashCode());
    }
}




// Создайте иерархию Task → StudyTask, WorkTask, PersonalTask.
//
//В базовом классе разместите название, описание, приоритет, срок и статус.
//Добавьте в наследников собственные параметры.
//Реализуйте общий метод getDescription().
//Реализуйте toString(), equals() и hashCode() в базовом классе.
//В производных классах переопределяйте эти методы только при необходимости учитывать дополнительные поля.
//Создайте экземпляры всех производных классов и сохраните их в переменных родительского типа.
//Покажите, что результат общего метода зависит от фактического типа объекта.
//Если используется расчётная формула, выберите её самостоятельно и укажите в описании программы.