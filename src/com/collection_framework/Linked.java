package com.collection_framework;

import java.util.LinkedList;
import java.util.Scanner;

public class Linked {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();
        list.add("Priya");
        list.add("Rajesh");
        list.add("Narmada");
        list.add("Ganga");
        list.add("Sindhu");

        System.out.println("The size of the list is " + list.size());

        int index = sc.nextInt();
        System.out.println("The element is " + list.get(index));

       // int t1 = sc.nextInt();
       System.out.println("The first element is " +  list.get(0));
       System.out.println("The last element is " +  list.get(list.size()-1));


       String name =  sc.next();
    list.addFirst(name);
    System.out.println("The updated is " + list);

    String name2 =  sc.next();
    list.addLast(name2);
    System.out.println("The updated is " + list);

    list.isEmpty();
 //   list.removeFirst();
   //  System.out.println("The updated is " + list);

    }
}
