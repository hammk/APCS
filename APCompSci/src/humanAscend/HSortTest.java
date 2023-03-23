package humanAscend;

import java.util.ArrayList;

public class HSortTest {

    public static void main(String[] args) {

        ArrayList<Person> list = new ArrayList<Person>();

        list.add(new Person("Somos"));
        list.add(new Person("Gordon", "Freeman"));
        list.add(new Person("Supa Hot", "Fire"));
        list.add(new Person("Max", "Payne"));
        list.add(new Person("Kanye", "West"));
        list.add(new Person("Steam", "Deck"));
        list.add(new Person("Door"));
        list.add(new Person("Fedora", "Linux"));
        
        System.out.println(list);
        
        InsertionSorter iS = new InsertionSorter(list);
        iS.sort();
        
        System.out.println(list);
        
    }

}
