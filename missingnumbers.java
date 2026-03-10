package monday;

public class missingnumbers {
    public static void main(String[] args) {
        int n = 10;
        int[] arr = {1, 2, 4, 6, 7, 9};

        System.out.print("Missing numbers: ");
        for (int i = 1; i <= n; i++) {
            boolean found = false;
            for (int num : arr) {
                if (num == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.print(i + " ");
            }
        }
    }
}