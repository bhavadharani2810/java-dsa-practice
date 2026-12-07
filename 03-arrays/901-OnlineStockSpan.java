public class Main {

    public static void Solution(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            int span = 1;

            for (int j = i - 1; j >= 0; j--) {

                if (arr[j] <= arr[i]) {
                    span++;
                } else {
                    break;
                }
            }

            System.out.print(span + " ");
        }
    }

    public static void main(String[] args) {

        int[] arr = {100, 80, 60, 70, 60, 75, 85};

        Solution(arr);
    }
}
