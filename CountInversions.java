import java.util.Arrays;

public class CountInversions {

    static long mergeSort(int[] a, int left, int right) {

        long count = 0;

        if (left < right) {

            int mid = left + (right - left) / 2;

            count += mergeSort(a, left, mid);

            count += mergeSort(a, mid + 1, right);

            count += merge(a, left, mid, right);
        }

        return count;
    }

    static long merge(int[] a, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        long count = 0;

        while (i <= mid && j <= right) {

            if (a[i] <= a[j]) {

                temp[k] = a[i];
                i++;
            }

            else {

                temp[k] = a[j];
                j++;

                count += mid - i + 1;
            }

            k++;
        }

        // Copy remaining left elements
        while (i <= mid) {

            temp[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining right elements
        while (j <= right) {

            temp[k] = a[j];
            j++;
            k++;
        }

        // Copy sorted elements back
        for (int x = 0; x < temp.length; x++) {

            a[left + x] = temp[x];
        }

        return count;
    }

    public static void main(String[] args) {

        int[] a = {2, 4, 1, 3, 5};

        long result = mergeSort(a, 0, a.length - 1);

        System.out.println("Inversions: " + result);

        System.out.println("Sorted Array: " + Arrays.toString(a));
    }
}