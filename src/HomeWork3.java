public class HomeWork3 {
    public static void main(String[] args) {

        double[] arr = {8.0, 5.5, -2.0, -4.0, 2.0, 3.0, 6.0, -7.0, 1.5, -3.5, 4.5, 2.2, -1.1, 3.3, 5.0};

        boolean firstNegativeFound = false;
        double sum = 0;
        int count = 0;


        for (double number : arr) {
            if (!firstNegativeFound) {
                if (number < 0) {
                    firstNegativeFound = true;
                }
            } else {
                if (number > 0) { // только положительные
                    sum += number;
                    count++;
                }
            }
        }

        if (count > 0) {
            double average = sum / count;
            System.out.println("Среднее арифметическое: " + average);
        } else {
            System.out.println("Положительных чисел после первого отрицательного нет");
        }
    }
}