package Assigmnet_Stack;

import java.util.EmptyStackException;
import java.util.Arrays;

public class SadaamC1230196 {

    // Your renamed "main" method is now at the top
    public static void main(String[] args) {
        SadaamC1230196 obj = new SadaamC1230196();
        obj.insert('S');
        obj.insert('A');
        obj.insert('D');
        obj.display();
        System.out.println("Top character: " + obj.checkTop());
        System.out.println("Removed: " + obj.takeOut());
        obj.display();
    }

    private Character[] data;
    private int pointer;
    private static final int START = 3;

    // Constructor without arguments
    public SadaamC1230196() {
        this(START);
    }

    // Constructor with given capacity
    public SadaamC1230196(int capacity) {
        data = new Character[capacity];
        pointer = 0;
    }

    // Add a new character to the stack
    public void insert(char ch) {
        if (pointer == data.length) {
            expand();
        }
        data[pointer] = ch;
        pointer++;
    }

    // Remove and return the top character
    public char takeOut() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        pointer--;
        char temp = data[pointer];
        data[pointer] = null;
        return temp;
    }

    // Show the top character without removing it
    public char checkTop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data[pointer - 1];
    }

    // Return number of items in the stack
    public int total() {
        return pointer;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return pointer == 0;
    }

    // Expand the array when full
    private void expand() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    // Display all items
    public void display() {
        System.out.print("Stack: ");
        for (int i = 0; i < pointer; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
