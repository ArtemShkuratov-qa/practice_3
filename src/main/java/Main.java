public class Main {
    static void main(String[] args) {
        // Создание объектов класса Company
        Company employee1 = new Company(1, "Сергей");
        Company employee2 = new Company(2, "Иван");

        Company.printCompanyName();
        Company.companyName = "ООО 'Старт'";
        Company.printCompanyName();

        //employee2.employeeID = 3;

        //Выводим на экран площадь круга и длину окружности
        System.out.println("Площадь круга: " + MathConstants.calculateCircleArea(3));
        System.out.println("Длина окружности: " + MathConstants.calculateCircumference(7));
        System.out.println();

        //Создаем объект класса Library
        Library book1 = new Library();

        //Проверка прямого доступа к полям
        //System.out.println(book1.bookTitle);
        System.out.println(book1.author);
        System.out.println(book1.year);
        System.out.println(book1.category);

        System.out.println();

        //Установка и получение значения поля bookTitle
        book1.setBookTitle("Книга1");
        System.out.println("Название книги: " + book1.getBookTitle());

        //Установка и получение значения поля author
        book1.setAuthor("Автор");
        System.out.println("Автор книги: " + book1.getAuthor());

        //Установка и получение значения поля year
        book1.setYear(1990);
        System.out.println("Год книги: " + book1.getYear());

        //Установка и получение значения поля category
        book1.setCategory("Жанр");
        System.out.println("Жанр книги: " + book1.getBookTitle());

        System.out.println();

        //Создание объектов класса University
        University student1 = new University(1, "Иван");
        University student2 = new University(2, "Сергей");
        University student3 = new University(3, "Петр");

        System.out.println("Дефолтное значение имени университета: " + University.universityName);
        System.out.println();

        University.changeUniversityName("Политехнический университет");
        student1.printStudentInfo();
        student2.printStudentInfo();
        student3.printStudentInfo();

        //Создание объекта GameSettings
        GameSettings game1 = new GameSettings("Игра №1", 20);
        GameSettings game2 = new GameSettings("Игра №2", 10);

        System.out.println("Текущее значение максимального количества игроков: " + GameSettings.maxPlayers);
        System.out.println();

        GameSettings.setMaxPlayers(15);
        System.out.println("Измененное значение максимального количества игроков: " + GameSettings.maxPlayers);
        System.out.println();

        game1.addPlayer();
        game2.addPlayer();

        game1.printGameStatus();
        game2.printGameStatus();

        //Создание объектов класа Person
        Person person1 = new Person("Иван", "Тестов", "123-45-6789");
        Person person2 = new Person("Сергей", "Тестов", "111-33-6733");
        Person person3 = new Person("Олег", "Тестов", "555-99-6711");

        System.out.println("Текущее имя: " + person1.getFirstName());
        System.out.println();

        person1.setFirstName("Дмитрий");

        person1.printPersonInfo();
        person2.printPersonInfo();
        person3.printPersonInfo();
    }
}
