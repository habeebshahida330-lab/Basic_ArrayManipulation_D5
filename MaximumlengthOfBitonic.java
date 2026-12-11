
public class MaximumlengthOfBitonic {
    public static void main(String[] args) {

        int[] arr = {12, 4, 78, 90, 45, 23};

        int inc = 1;
        int dec = 1;
        int max = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > arr[i - 1]) {
                inc = dec + 1;
                dec = 1;
            }
            else if (arr[i] < arr[i - 1]) {
                dec++;
            }
            else {
                inc = 1;
                dec = 1;
            }

            max = Math.max(max, inc + dec - 1);
        }

        System.out.println(max);
    }
}
