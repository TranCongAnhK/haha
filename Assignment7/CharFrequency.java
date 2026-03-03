/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment7;

import java.util.Scanner;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in)
        String text = scanner.nextLine().toLowerCase();
        int[] frequency = new int[26];
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                frequency[c - 'a']++;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (frequency[i] > 0) {
                System.out.println((char)('a' + i) + ": " + frequency[i]);
            }
        }
        scanner.close();
    }
}

