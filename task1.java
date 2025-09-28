

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


class Student {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private LocalDate birthDate;
    private String address;
    private String phone;
    private String faculty;
    private int course;
    private String group;

    public Student() {
    }

    public Student(int id, String lastName, String firstName, String middleName, 
                  LocalDate birthDate, String address, String phone, 
                  String faculty, int course, String group) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.address = address;
        this.phone = phone;
        this.faculty = faculty;
        this.course = course;
        this.group = group;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }

    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name=%s %s %s, birthDate=%s, faculty=%s, course=%d, group=%s}",
                id, lastName, firstName, middleName, birthDate, faculty, course, group);
    }
}


class StudentValidator {
    
    public static boolean validate(Student student) {
        return student != null &&
               validateId(student.getId()) &&
               validateName(student.getLastName()) &&
               validateName(student.getFirstName()) &&
               validateName(student.getMiddleName()) &&
               validateBirthDate(student.getBirthDate()) &&
               validateAddress(student.getAddress()) &&
               validatePhone(student.getPhone()) &&
               validateFaculty(student.getFaculty()) &&
               validateCourse(student.getCourse()) &&
               validateGroup(student.getGroup());
    }
    
    private static boolean validateId(int id) {
        return id > 0;
    }
    
    private static boolean validateName(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("[A-Za-zА-Яа-я\\s-]+");
    }
    
    private static boolean validateBirthDate(LocalDate birthDate) {
        if (birthDate == null) return false;
        LocalDate now = LocalDate.now();
        java.time.Period age = java.time.Period.between(birthDate, now);
        return age.getYears() >= 16 && age.getYears() <= 80 && birthDate.isBefore(now);
    }
    
    private static boolean validateAddress(String address) {
        return address != null && address.length() >= 5;
    }
    
    private static boolean validatePhone(String phone) {
        return phone != null && phone.matches("\\+?[0-9\\s-()]+") && phone.replaceAll("[^0-9]", "").length() >= 7;
    }
    
    private static boolean validateFaculty(String faculty) {
        return faculty != null && !faculty.trim().isEmpty();
    }
    
    private static boolean validateCourse(int course) {
        return course >= 1 && course <= 6;
    }
    
    private static boolean validateGroup(String group) {
        return group != null && group.length() >= 2;
    }
}


class StudentFactory {
    
    public static Student createStudent(int id, String lastName, String firstName, String middleName,
                                       LocalDate birthDate, String address, String phone,
                                       String faculty, int course, String group) {
        Student student = new Student(id, lastName, firstName, middleName, birthDate, address, phone, faculty, course, group);
        
        if (!StudentValidator.validate(student)) {
            throw new IllegalArgumentException("Invalid student data");
        }
        
        return student;
    }
}


class StudentService {
    private List<Student> students;

    public StudentService() {
        this.students = new ArrayList<>();
    }

    public StudentService(List<Student> students) {
        this.students = new ArrayList<>(students);
    }

    public void addStudent(Student student) {
        if (student != null) {
            students.add(student);
        }
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

   
    public List<Student> getStudentsByFaculty(String faculty) {
        return students.stream()
                .filter(student -> student.getFaculty().equalsIgnoreCase(faculty))
                .collect(Collectors.toList());
    }

    
    public List<Student> getStudentsByFacultyAndCourse(String faculty, int course) {
        return students.stream()
                .filter(student -> student.getFaculty().equalsIgnoreCase(faculty) && student.getCourse() == course)
                .collect(Collectors.toList());
    }

    
    public List<Student> getStudentsBornAfterYear(int year) {
        return students.stream()
                .filter(student -> student.getBirthDate().getYear() > year)
                .collect(Collectors.toList());
    }

    
    public List<Student> getStudentsByGroup(String group) {
        return students.stream()
                .filter(student -> student.getGroup().equalsIgnoreCase(group))
                .collect(Collectors.toList());
    }

    
    public void printStudentsByFacultiesAndCourses() {
        students.stream()
                .map(Student::getFaculty)
                .distinct()
                .forEach(faculty -> {
                    System.out.println("=== Факультет: " + faculty + " ===");
                    for (int course = 1; course <= 6; course++) {
                        final int currentCourse = course;
                        List<Student> courseStudents = students.stream()
                                .filter(s -> s.getFaculty().equals(faculty) && s.getCourse() == currentCourse)
                                .collect(Collectors.toList());
                        if (!courseStudents.isEmpty()) {
                            System.out.println("Курс " + course + ":");
                            courseStudents.forEach(student -> 
                                System.out.println("  - " + student.getLastName() + " " + student.getFirstName() + " (гр. " + student.getGroup() + ")"));
                        }
                    }
                    System.out.println();
                });
    }
}


public class StudentApplication {
    public static void main(String[] args) {
        
        StudentService studentService = new StudentService();

        
        try {
            Student student1 = StudentFactory.createStudent(
                1, "Иванов", "Иван", "Иванович",
                LocalDate.of(2000, 5, 15), "ул. Ленина, 123", "+375291234567",
                "ММФ", 3, "ВЕБ-301"
            );

            Student student2 = StudentFactory.createStudent(
                2, "Петрова", "Мария", "Сергеевна",
                LocalDate.of(2001, 8, 22), "ул. Советская, 45", "+375297654321",
                "ММФ", 2, "ВЕБ-202"
            );

            Student student3 = StudentFactory.createStudent(
                3, "Сидоров", "Алексей", "Петрович",
                LocalDate.of(1999, 3, 10), "пр. Мира, 67", "+375293334455",
                "Экономический факультет", 4, "ЭК-401"
            );

            Student student4 = StudentFactory.createStudent(
                4, "Козлова", "Елена", "Владимировна",
                LocalDate.of(2002, 11, 5), "ул. Гагарина, 89", "+375295556677",
                "ММФ", 3, "ВЕБ-301"
            );

            Student student5 = StudentFactory.createStudent(
                5, "Смирнов", "Дмитрий", "Олегович",
                LocalDate.of(2000, 12, 30), "ул. Центральная, 56", "+375291112233",
                "Экономический факультет", 1, "ЭК-101"
            );

            
            studentService.addStudent(student1);
            studentService.addStudent(student2);
            studentService.addStudent(student3);
            studentService.addStudent(student4);
            studentService.addStudent(student5);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания студента: " + e.getMessage());
            return;
        }

        

        System.out.println("ВСЕ СТУДЕНТЫ:");
        studentService.getAllStudents().forEach(System.out::println);
        System.out.println();

        
        System.out.println("=== a) Студенты факультета ММФ ===");
        List<Student> itStudents = studentService.getStudentsByFaculty("ММФ");
        itStudents.forEach(System.out::println);
        System.out.println();

        
        System.out.println("=== b) Студенты по факультетам и курсам ===");
        studentService.printStudentsByFacultiesAndCourses();

       
        System.out.println("=== c) Студенты, родившиеся после 2000 года ===");
        List<Student> youngStudents = studentService.getStudentsBornAfterYear(2000);
        youngStudents.forEach(System.out::println);
        System.out.println();

        
        System.out.println("=== d) Студенты группы ВЕБ-301 ===");
        List<Student> groupStudents = studentService.getStudentsByGroup("ВЕБ-301");
        groupStudents.forEach(System.out::println);
        System.out.println();

        
        System.out.println("=== Студенты экономического факультета, 1 курс ===");
        List<Student> econFirstYear = studentService.getStudentsByFacultyAndCourse("Экономический факультет", 1);
        econFirstYear.forEach(System.out::println);
    }
}


class StudentTest {
    public static void main(String[] args) {
        testStudentCreation();
        testStudentValidation();
        testStudentService();
        System.out.println("Все тесты пройдены успешно!");
    }

    static void testStudentCreation() {
        System.out.println("=== Тест создания студентов ===");
        
        
        Student student = StudentFactory.createStudent(
            1, "Иванов", "Иван", "Иванович",
            LocalDate.of(2000, 1, 1), "ул. Тестовая, 1", "+375291111111",
            "ММФ", 1, "ГР-101"
        );
        assert student.getId() == 1 : "ID должен быть 1";
        assert student.getLastName().equals("Иванов") : "Фамилия должна быть Иванов";
        System.out.println("✓ Создание валидного студента - ОК");

        
        try {
            StudentFactory.createStudent(
                -1, "Иванов", "Иван", "Иванович",
                LocalDate.of(2000, 1, 1), "ул. Тестовая, 1", "+375291111111",
                "ММФ", 1, "ГР-101"
            );
            assert false : "Должно быть исключение для отрицательного ID";
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Валидация отрицательного ID - ОК");
        }

        
        try {
            StudentFactory.createStudent(
                2, "Иванов", "Иван", "Иванович",
                LocalDate.now().plusDays(1), "ул. Тестовая, 1", "+375291111111",
                "ММФ", 1, "ГР-101"
            );
            assert false : "Должно быть исключение для даты в будущем";
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Валидация даты рождения - ОК");
        }
    }

    static void testStudentValidation() {
        System.out.println("\n=== Тест валидации ===");
        
        Student validStudent = new Student(1, "Петров", "Петр", "Петрович",
            LocalDate.of(2000, 1, 1), "ул. Длинная улица, 123", "+375291234567",
            "ММФ", 3, "ВЕБ-301");

        assert StudentValidator.validate(validStudent) : "Валидный студент должен проходить валидацию";

        Student invalidStudent = new Student(-1, "", "Петр", "Петрович",
            LocalDate.of(2000, 1, 1), "ул. Длинная улица, 123", "+375291234567",
            "ММФ", 3, "ВЕБ-301");

        assert !StudentValidator.validate(invalidStudent) : "Невалидный студент не должен проходить валидацию";
        System.out.println("✓ Валидация студентов - ОК");
    }

    static void testStudentService() {
        System.out.println("\n=== Тест сервиса ===");
        
        StudentService service = new StudentService();
        
        Student s1 = StudentFactory.createStudent(1, "Иванов", "Иван", "Иванович",
            LocalDate.of(2000, 5, 15), "ул. Ленина, 123", "+375291234567",
            "ММФ", 3, "ВЕБ-301");
            
        Student s2 = StudentFactory.createStudent(2, "Петрова", "Мария", "Сергеевна",
            LocalDate.of(2001, 8, 22), "ул. Советская, 45", "+375297654321",
            "ММФ", 2, "ВЕБ-202");
            
        Student s3 = StudentFactory.createStudent(3, "Сидоров", "Алексей", "Петрович",
            LocalDate.of(1999, 3, 10), "пр. Мира, 67", "+375293334455",
            "Эконом", 4, "ЭК-401");

        service.addStudent(s1);
        service.addStudent(s2);
        service.addStudent(s3);

        
        assert service.getStudentsByFaculty("ММФ").size() == 2 : "Должно быть 2 студента ММФ";
        
        
        assert service.getStudentsByFacultyAndCourse("ММФ", 3).size() == 1 : "Должен быть 1 студент ММФ 3 курс";
        
        
        assert service.getStudentsBornAfterYear(2000).size() == 1 : "Должен быть 1 студент родившийся после 2000";
        
        
        assert service.getStudentsByGroup("ВЕБ-301").size() == 1 : "Должен быть 1 студент в группе ВЕБ-301";

        System.out.println("✓ Все операции сервиса - ОК");
    }
}
