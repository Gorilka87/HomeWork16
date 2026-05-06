import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ПРИМЕР 1 ===");
        example1();

        System.out.println("\n=== ПРИМЕР 2 ===");
        example2();

        System.out.println("\n=== ПРИМЕР 3 ===");
        example3();

        System.out.println("\n=== ПРИМЕР 4 ===");
        example4();

        System.out.println("\n=== ПРИМЕР 5 ===");
        example5();

        System.out.println("\n=== ПРИМЕР 6 ===");
        example6();

        System.out.println("\nFinished! Thanks!");
    }

    // Пример 1: int
    public static void example1() {
        int value = 33;
        changeValue1(value);
        System.out.println("value = " + value);
    }
    public static void changeValue1(int value) {
        value = 22;
    }
    //1. В main создаётся примитивная переменная int value = 33.
    //2. Вызывается метод changeValue(value). Туда передаётся копия значения (33).
    //3. Внутри метода параметр value получает значение 33, затем ему присваивается 22.
    //   Это никак не влияет на переменную value в main.
    //4. После возврата из метода в main печатается исходная переменная value, которая осталась равна 33.


    // Пример 2: Integer
    public static void example2() {
        Integer value = 33;
        changeValue2(value);
        System.out.println("value = " + value);
    }
    public static void changeValue2(Integer value) {
        value = 22;
    }
    //1. В main создаётся объект Integer value = 33. Ссылка на этот объект хранится в переменной value.
    //2. Вызывается changeValue(value). Передаётся копия ссылки на тот же объект Integer со значением 33.
    //3. Внутри метода параметр value переназначается на новый объект Integer со значением 22.
    //4. Исходная ссылка в main по-прежнему указывает на старый объект 33.
    //5. Печатается значение исходного объекта — 33.


    // Пример 3: массив, пере присваивание ссылки
    public static void example3() {
        Integer[] value = {3, 4};
        changeValue3(value);
        System.out.println("value = " + Arrays.toString(value));
    }
    public static void changeValue3(Integer[] value) {
        value = new Integer[]{1, 2};
    }
    //1. В main создаётся массив {3, 4}. Переменная value хранит ссылку на этот массив.
    //2. Вызывается changeValue(value). Передаётся копия ссылки на массив.
    //3. Внутри метода параметр value переназначается на новый массив {1, 2}.
    //4. Исходная переменная в main продолжает указывать на старый массив {3, 4}.
    //5. Печатается исходный массив.

    // Пример 4: массив, изменение содержимого
    public static void example4() {
        Integer[] value = {3, 4};
        changeValue4(value);
        System.out.println("value = " + Arrays.toString(value));
    }
    public static void changeValue4(Integer[] value) {
        value[0] = 99;
    }
    //1. В main создаётся массив {3, 4}. Переменная value хранит ссылку на этот массив.
    //2. Вызывается changeValue(value). Передаётся копия ссылки на тот же массив.
    //3. Внутри метода по этой ссылке изменяется содержимое массива: value[0] = 99.
    //4. Исходная переменная в main ссылается на тот же самый массив, поэтому изменение видно.
    //5. Печатается изменённый массив [99, 4].

    // Пример 5: объект Person, пере присваивание ссылки
    public static void example5() {
        Person person = new Person("Fedor", "Dostoevsky");
        changePerson5(person);
        System.out.println("person = " + person);
    }
    public static void changePerson5(Person person) {
        person = new Person("Lev", "Tolstoy");
    }
    //1. В main создаётся объект Person с именем "Fedor" и фамилией "Dostoevsky".
    //   Переменная person хранит ссылку на него.
    //2. Вызывается changePerson(person). Передаётся копия ссылки на объект.
    //3. Внутри метода параметр person переназначается на новый объект Person с "Lev" "Tolstoy".
    //4. Исходная переменная в main продолжает указывать на старый объект "Fedor Dostoevsky".
    //5. Печатается исходный объект.

    // Пример 6: объект Person, изменение полей
    public static void example6() {
        Person person = new Person("Fedor", "Dostoevsky");
        changePerson6(person);
        System.out.println("person = " + person);
    }
    public static void changePerson6(Person person) {
        person.name = "Lev";
        person.surname = "Tolstoy";
    }
    //1. В main создаётся объект Person с "Fedor" "Dostoevsky". Переменная person хранит ссылку на него.
    //2. Вызывается changePerson(person). Передаётся копия ссылки на тот же объект.
    //3. Внутри метода по этой ссылке изменяются поля существующего объекта: person.name = "Lev",
    //   person.surname = "Tolstoy".
    //4. Исходная переменная в main ссылается на тот же самый объект, поэтому изменения видны.
    //5. Печатается изменённый объект.
}

class Person {
    public String name;
    public String surname;
    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }
    @Override
    public String toString() {
        return this.name + " " + this.surname;
    }
    // Создаем класс Person для примеров 5 и 6
}
