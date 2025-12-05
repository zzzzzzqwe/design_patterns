package org.example;

import java.util.ArrayList;
import java.util.List;

/*

Book
int id;
String name;
String genre;


Author
int id;
String name;

 */
public class Main {

    public static boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (!(arr[i] == arr[arr.length - i - 1])) {
                return false;
            }
        }
        return true;
    }

    public static void maximum(int[] arr) {
        int index = 0;
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Max number: " + max);
//        System.out.println("Indexes of ");


    }

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        int[] arr = {3,7,8,-1,2};

        maximum(arr);
    }
}