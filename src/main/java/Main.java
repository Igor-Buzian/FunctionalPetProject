import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    static Predicate<Integer> isDivideBy2 = num -> num % 2 == 0;
    static Predicate<String> isLongerThan3 = s -> s.length() > 3;

    static Function<String, Integer> nameLength = String::length;
    static Function<Map.Entry<String, Integer>, String> formatPersonInfo = people -> {
        String name = people.getKey();
        Integer age = people.getValue();
        Integer nameCountLetter = nameLength.apply(name);
        return "Name: " + name +
                "\nAge: " + age +
                "\nLetters in name: " + nameCountLetter
                + "\n";
    };


    static Consumer<Map.Entry<String, Integer>> printPeople =
            printPerson -> {
                System.out.println("\nPerson name: " + printPerson.getKey() + " and age: " + printPerson.getValue());
            };

    static Consumer<Map.Entry<String, Integer>> countCalls = new Consumer<Map.Entry<String, Integer>>() {
        private AtomicLong inducesCounts = new AtomicLong(0);

        @Override
        public void accept(Map.Entry<String, Integer> stringIntegerMap) {
            System.out.println("Counts so far: " + inducesCounts.getAndIncrement());
        }
    };


    public static void main(String[] args) {
        printAllNames();
        printEvenNumbers();
        printNamesStartingWith("C");
        printSumOfNumbers();
        printAverageAge();
        findOldestPerson();
        newFormatPerson();
        consumerInfo();
    }

    private static void consumerInfo() {
        System.out.println("Consumer Example:");
        SumAgesConsumer sumAgesConsumer = new SumAgesConsumer();

        Consumer<Map.Entry<String, Integer>> consumer =
                printPeople.andThen(countCalls).andThen(sumAgesConsumer);

        DataStore.nameToAge
                .entrySet().stream()
                .forEach(consumer);

        System.out.println("\nTotal sum of ages: " + sumAgesConsumer.getTotalAge());
    }


    private static void newFormatPerson() {
        System.out.println("\nNew Format Person:");
        DataStore.nameToAge
                .entrySet().stream()
                .map(formatPersonInfo)
                .forEach(System.out::println);
    }


    private static void findOldestPerson() {
        String oldestPerson = DataStore.nameToAge
                .entrySet().stream()
                .max(Comparator.comparingInt(value -> value.getValue()))
                .map(entry -> entry.getKey() + " (" + entry.getValue() + "years old)")
                .orElse("Not found");

        System.out.println("\nOldest person: " + oldestPerson);
    }

    private static void printAverageAge() {
        double average = DataStore.nameToAge
                .values()
                .stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        System.out.println("Average age: " + average);
    }

    private static void printSumOfNumbers() {
        int sum = DataStore.numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("\nSum of numbers: " + sum);
    }

    private static void printNamesStartingWith(String prefix) {
        System.out.println("\nNames starting with \"" + prefix + "\":");
        Predicate<String> startWith = s -> s.startsWith(prefix);
        DataStore.names.stream()
                .filter(startWith)
                .map(
                        s -> {
                            return "Hello dude with name: " + s.toUpperCase();
                        }
                )
                .forEach(System.out::println);
    }

    private static void printEvenNumbers() {
        System.out.println("\nPrint even number, which divide by 2");
        DataStore.numbers.stream()
                .filter(isDivideBy2)
                .map(
                        number ->
                        {
                            return "Info: " + number;
                        })
                .forEach(System.out::println);
    }

    private static void printAllNames() {
        System.out.println("Print all men");

        AtomicInteger count = new AtomicInteger(1);
        DataStore.names.stream()
                .filter(isLongerThan3)
                .map(s -> "Hello (" + count.getAndIncrement() + ") " + s.trim().toUpperCase())
                .forEach(System.out::println);
    }

}
