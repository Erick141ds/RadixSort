import java.io.*;
import java.util.*;

public class RadixSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ruta del archivo con enteros: ");
        String path = sc.nextLine();
        try {
            int[] nums = readIntsFromFile(path);
            radixSort(nums);
            System.out.println("Array ordenado: " + Arrays.toString(nums));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    static int[] readIntsFromFile(String path) throws Exception {
        ArrayList<Integer> list = new ArrayList<>();
        try (Scanner f = new Scanner(new File(path))) {
            while (f.hasNextInt()) list.add(f.nextInt());
        }
        int[] a = new int[list.size()];
        for (int i = 0; i < list.size(); i++) a[i] = list.get(i);
        return a;
    }

    // Radix sort for integers (handles negatives by separating)
    static void radixSort(int[] a) {
        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> pos = new ArrayList<>();
        for (int v : a) {
            if (v < 0) neg.add(-v); else pos.add(v);
        }
        int[] posArr = pos.stream().mapToInt(i->i).toArray();
        int[] negArr = neg.stream().mapToInt(i->i).toArray();
        radixPositive(posArr);
        radixPositive(negArr);
        // rebuild a: negatives in reverse order (because -largest positive -> smallest negative)
        int idx = 0;
        for (int i = negArr.length - 1; i >= 0; i--) a[idx++] = -negArr[i];
        for (int v : posArr) a[idx++] = v;
    }

    static void radixPositive(int[] a) {
        if (a.length == 0) return;
        int max = Arrays.stream(a).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(a, exp);
        }
    }

    static void countingSortByDigit(int[] a, int exp) {
        int n = a.length;
        int[] output = new int[n];
        int[] count = new int[10];
        for (int i = 0; i < n; i++) count[(a[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            int d = (a[i] / exp) % 10;
            output[--count[d]] = a[i];
        }
        System.arraycopy(output, 0, a, 0, n);
    }
}
