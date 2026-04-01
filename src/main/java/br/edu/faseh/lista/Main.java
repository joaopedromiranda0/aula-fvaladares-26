package br.edu.faseh.lista;

public class Main {
    public static void main(String[] args) {

        FasehList<Integer> myList = new FasehList<>();

        // Inserindo no início
        for (int i = 0; i < 5; i++) {
            myList.insertAtBeginning(i + 1);
        }

        System.out.println("Lista inicial:");
        System.out.println(myList);

        // Inserindo no fim
        myList.insertAtEnd(100);
        myList.insertAtEnd(200);

        System.out.println("\nApós inserir no fim:");
        System.out.println(myList);

        // Teste contains
        System.out.println("\nContém 3? " + myList.contains(3));
        System.out.println("Contém 999? " + myList.contains(999));

        // Remover último
        myList.removeAtEnd();
        System.out.println("\nApós remover último:");
        System.out.println(myList);

        // Remover por valor
        myList.removeByValue(3);
        System.out.println("\nApós remover valor 3:");
        System.out.println(myList);

        // Remover início
        myList.removeAtBeginning();
        System.out.println("\nApós remover início:");
        System.out.println(myList);
    }
}