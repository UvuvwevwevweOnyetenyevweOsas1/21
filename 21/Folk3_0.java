import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Folk3_0 {

    public static void mergeSort(int[] array, int left, int right, boolean ascending) {

        if (left < right) {

            int middle = (left + right) / 2;

            mergeSort(array, left, middle, ascending);

            mergeSort(array, middle + 1, right, ascending);

            merge(array, left, middle, right, ascending);
        }
    }

    private static void merge(int[] array,
                              int left,
                              int middle,
                              int right,
                              boolean ascending) {

        int n1 = middle - left + 1;
        int n2 = right - middle;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = array[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = array[middle + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            boolean condition = ascending
                    ? leftArray[i] <= rightArray[j]
                    : leftArray[i] >= rightArray[j];

            if (condition) {

                array[k] = leftArray[i];
                i++;

            } else {

                array[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {

            array[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {

            array[k] = rightArray[j];
            j++;
            k++;
        }
    }

    public static void countingSort(int[] array, boolean ascending) {

        int min = array[0];
        int max = array[0];

        for (int number : array) {

            if (number < min) {
                min = number;
            }

            if (number > max) {
                max = number;
            }
        }

        int range = max - min + 1;

        int[] count = new int[range];

        for (int number : array) {
            count[number - min]++;
        }

        int index = 0;

        if (ascending) {

            for (int i = 0; i < range; i++) {

                while (count[i] > 0) {

                    array[index] = i + min;

                    index++;

                    count[i]--;
                }
            }

        } else {

            for (int i = range - 1; i >= 0; i--) {

                while (count[i] > 0) {

                    array[index] = i + min;

                    index++;

                    count[i]--;
                }
            }
        }
    }

    public static void printArray(int[] array) {

        for (int number : array) {

            System.out.print(number + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        try {

            System.out.print("Введіть розмір масиву: ");

            int size = scanner.nextInt();

            if (size <= 0) {

                throw new IllegalArgumentException(
                        "Розмір масиву має бути більше 0.");
            }

            System.out.print("Введіть мінімальне значення: ");

            int min = scanner.nextInt();

            System.out.print("Введіть максимальне значення: ");

            int max = scanner.nextInt();

            if (min > max) {

                throw new IllegalArgumentException(
                        "Мінімальне значення більше максимального.");
            }

            System.out.println("Оберіть спосіб сортування:");

            System.out.println("1 - За зростанням");

            System.out.println("2 - За спаданням");

            int choice = scanner.nextInt();

            if (choice != 1 && choice != 2) {

                throw new IllegalArgumentException(
                        "Невірний вибір.");
            }

            boolean ascending = (choice == 1);


            int[] original = new int[size];

            for (int i = 0; i < size; i++) {

                original[i] = random.nextInt(max - min + 1) + min;
            }

            System.out.println("\nПочатковий масив:");

            printArray(original);


            int[] mergeArray = Arrays.copyOf(original, size);

            int[] countingArray = Arrays.copyOf(original, size);


            LocalTime start = LocalTime.now();

            mergeSort(
                    mergeArray,
                    0,
                    mergeArray.length - 1,
                    ascending
            );

            LocalTime end = LocalTime.now();

            Duration mergeTime =
                    Duration.between(start, end);


            start = LocalTime.now();

            countingSort(
                    countingArray,
                    ascending
            );

            end = LocalTime.now();

            Duration countingTime =
                    Duration.between(start, end);


            System.out.println(
                    "\nСортування злиттям:"
            );

            printArray(mergeArray);

            System.out.println(
                    "Час: "
                            + mergeTime.toMillis()
                            + " мс ("
                            + mergeTime.toNanos()
                            + " нс)"
            );

            System.out.println(
                    "\nСортування підрахунком:"
            );

            printArray(countingArray);

            System.out.println(
                    "Час: "
                            + countingTime.toMillis()
                            + " мс ("
                            + countingTime.toNanos()
                            + " нс)"
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Помилка: "
                            + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Помилка введення даних."
            );

        } finally {

            scanner.close();
        }
    }
}