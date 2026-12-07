
public class Main {

    public static void Solution(int[] num1, int[] num2) {

        for (int i = 0; i < num1.length; i++) {

            int fill = -1;
            int position = 0;

            for (int j = 0; j < num2.length; j++) {
                if (num2[j] == num1[i]) {
                    position = j;
                    break;
                }
            }

            for (int j = position + 1; j < num2.length; j++) {
                if (num2[j] > num1[i]) {
                    fill = num2[j];
                    break;
                }
            }

            System.out.print(fill + " ");
        }
    }

    public static void main(String[] args) {

        int[] num1 = {4, 1, 2};
        int[] num2 = {1, 3, 4, 2};

        Solution(num1, num2);
    }
}
