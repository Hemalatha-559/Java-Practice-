package OPPS;

import java.util.*;

// Renamed from Collections to CollectionsPractice so it doesn't clash with java.util.Collections
public class CollectionsPractice {
    public static void main(String[] args) {

        // Problem 1
        System.out.println("---------Problem 1---------");
        ArrayList<String> studentNames = new ArrayList<>();
        studentNames.add("Aarav");
        studentNames.add("Meera");
        studentNames.add("Rohan");
        studentNames.add("Ananya");
        studentNames.add("Vikram");

        for (String name : studentNames) {
            System.out.println(name);
        }

        studentNames.add(2, "Kabir");
        System.out.println("After Updation: " + studentNames);

        studentNames.set(4, "Diya");
        System.out.println("After Updation: " + studentNames);

        studentNames.remove("Aarav");
        System.out.println("After Updation: " + studentNames);

        System.out.println(studentNames.contains("Harika"));
        System.out.println(studentNames.size());
        System.out.println();

        // Problem 2
        System.out.println("---------Problem 2---------");
        LinkedList<String> musicPlayList = new LinkedList<>();
        musicPlayList.add("Song 1");
        musicPlayList.add("Song 2");
        musicPlayList.add("Song 3");
        musicPlayList.add("Song 4");
        musicPlayList.add("Song 5");

        System.out.println(musicPlayList);

        musicPlayList.addFirst("Song 6");
        musicPlayList.addLast("Song 7");
        System.out.println("Updated playlist: " + musicPlayList);

        System.out.println("First song: " + musicPlayList.getFirst());
        System.out.println("Last song: " + musicPlayList.getLast());

        musicPlayList.removeFirst();
        musicPlayList.removeLast();
        System.out.println("Updated playlist: " + musicPlayList);

        for (String song : musicPlayList) {
            System.out.println(song);
        }
        System.out.println();

        // Problem 3
        System.out.println("---------Problem 3---------");
        ArrayList<String> books = new ArrayList<>();
        books.add("Book 1");
        books.add("ABook 2");
        books.add("GBook 3");
        books.add("HBook 4");
        books.add("MBook 5");

        System.out.println(books);
        System.out.println(books.contains("GBook 3"));

        books.set(2, "CBook 7");
        System.out.println("Updated: " + books);

        books.remove("Book 1");
        System.out.println("Updated: " + books);

        System.out.println(books.size());

        Collections.sort(books);
        Iterator<String> bookIterator = books.iterator();
        while (bookIterator.hasNext()) {
            System.out.println(bookIterator.next());
        }

        books.clear();
        System.out.println(books.isEmpty());
    }
}
