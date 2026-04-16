import task1.Calculator;
import task1.OnTaskDoneListener;
import task1.Worker;
import task2.Education;
import task2.Person;
import task2.Sex;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        //task1
        //ex1
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);
        int b = calc.minus.apply(1, 1);
        int c = calc.divide.apply(a, b);

        calc.println.accept(c);

        //ex2
        OnTaskDoneListener listener = System.out::println;

        Worker worker = new Worker(listener);
        worker.start();

        //task2
        //ex1
        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        Iterator<Integer> iterator = intList.iterator();
        List<Integer> list = new ArrayList<>();
        while (iterator.hasNext()) {
            int i = iterator.next();
            if (i > 0 && i % 2 == 0) {
                list.add(i);
            }
        }

        list.sort(Comparator.naturalOrder());
        for (Integer i : list) {
            System.out.println(i);
        }

        //ex2
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
        for (int i = 0; i < 10_000_000; i++) {
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }

        //1
        Integer illegalPersonsAmount = (int) persons.stream()
                .filter(x -> x.getAge() < 18)
                .count();
        System.out.println(illegalPersonsAmount);
        //2
        List<String> lastNamesList = persons.stream()
                .filter(x -> x.getSex().equals(Sex.MAN))
                .filter(x -> x.getAge() >= 18 && x.getAge() <= 27)
                .map(Person::getFamily)
                .collect(Collectors.toList());

        //3
        List<Person> workAblePersonsList = persons.stream()
                .filter(x -> x.getEducation().equals(Education.HIGHER))
                .filter(x -> x.getAge() >= 18)
                .filter(x -> (x.getSex().equals(Sex.MAN) && x.getAge() <= 65)
                        || (x.getSex().equals(Sex.WOMAN) && x.getAge() <= 60))
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());
    }
}
