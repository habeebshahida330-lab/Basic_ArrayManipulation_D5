
public class MinimumDistance {
    public static void main(String[] args) {

        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int X = 5;
        int Y = 6;

        int posX = -1;
        int posY = -1;

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == X) {
                posX = i;
            }

            if (arr[i] == Y) {
                posY = i;
            }

            if (posX != -1 && posY != -1) {

                int distance = Math.abs(posX - posY);

                if (distance < min) {
                    min = distance;
                }
            }
        }

        if (min == Integer.MAX_VALUE) {
            System.out.println("Distance not possible");
        } else {
            System.out.println(min);
        }
    }
}
