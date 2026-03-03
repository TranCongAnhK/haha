/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment7;

import java.util.ArrayList;
import java.util.Arrays;

public class Conversion {
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String item : arr) {
            list.add(item);
        }
        return list;
    }

    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        String[] namesArray = {"An", "Binh"};
        ArrayList<String> namesList = arrayToArrayList(namesArray);
        System.out.println(namesList);

        ArrayList<String> citiesList = new ArrayList<>(Arrays.asList("Khoa", "Phuong"));
        String[] citiesArray = arrayListToArray(citiesList);
        System.out.println(Arrays.toString(citiesArray));
    }
}
