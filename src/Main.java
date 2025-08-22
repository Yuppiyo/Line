//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("задача 1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        System.out.println("задача 2");
        String upperCaseName = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperCaseName);

        System.out.println("задача 3");
        String fullName2 = "Иванов Семён Семёнович";
        String correctedName = fullName2.replace('ё', 'e');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedName);
    }
}