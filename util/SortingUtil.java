package util;

import model.Patient;

public class SortingUtil {

    public static void bubbleSort(Patient[] arr) {
        for (int i = 0; i < arr.length; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j].getAge() > arr[j + 1].getAge()) {
                    Patient temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    public static void selectionSort(Patient[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j].getAge() < arr[min].getAge())
                    min = j;
            Patient temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }
}
