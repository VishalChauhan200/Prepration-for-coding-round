//Recall that arr is a mountain array if and only if:
public class mountain_arr {
    public static void main(String[] args) {
        int arr[] = {0, 1, 2, 4, 2, 1};

        boolean result = isMountain(arr);
        System.out.println(result);
    }

    public static boolean isMountain(int[] arr) {
        int n = arr.length;
        int i = 0;

        while (i + 1 < n && arr[i] < arr[i + 1]) {
            i++;
        }

        if (i == 0 || i == n - 1) {
            return false;
        }

        while (i + 1 < n && arr[i] > arr[i + 1]) {
            i++;
        }

        return i == n - 1;
    }
}