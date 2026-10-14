package ua.opnu;

public class Main {
    public static void main(String[] args) {
        TimeSpan timeSpan = new TimeSpan(160);
        TimeSpan timeSpan1 = new TimeSpan(timeSpan);
        timeSpan1.add(4, 123);
        System.out.println(timeSpan1.getTotalHours());
        timeSpan1.scale(3);


        Person person = new Person("Олегович", "Олег", 45);
        Student student1 = new Student("Подопригора", "Тарас", 19, "УП-251", 78478);
        Student student2 = new Student("Зеленський", "Олександр", 18, "УП-252", 89953);
        Lecturer lecturer = new Lecturer("Годовиченко", "Микола", 40, "Штучний інтелект та аналіз даних", 30000);
        Person[] people = {person, student1, student2, lecturer};
        for (Person p : people) {
            System.out.println(p.toString());
        }
    }
}


