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
        list.add(new Person("Trollface"));
        list.add(new Person("Micheal", "P"));
        list.add(new Person("Jeck"));
        list.add(new Person("The", "Courier"));
        list.add(new Person("Alyx", "Vance"));
        list.add(new Person("Steve", "Jobs"));
        list.add(new Person("Neo"));
        list.add(new Person("Remy"));
        list.add(new Person("JBGuy"));
        list.add(new Person("Downward", "Spiral"));
        list.add(new Person("Tic", "Tacs"));
        list.add(new Person("The", "Medic"));
        list.add(new Person("Gingerbread", "Man"));
        list.add(new Person("V1"));
        list.add(new Person("John", "Tanner"));
        
        System.out.println(list);
        
        InsertionSorter iS = new InsertionSorter(list);
        iS.sort();
        
        System.out.println(list);
        
    }

}
