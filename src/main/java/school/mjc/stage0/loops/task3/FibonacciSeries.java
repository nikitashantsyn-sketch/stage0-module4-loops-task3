package school.mjc.stage0.loops.task3;

public class FibonacciSeries {
    public void printFibonacci(int lastFibonacci) {
        int[]arr = new int[lastFibonacci];
        for (int i = 0; i < lastFibonacci; i++) {
            if(i-2 <0)
            arr[i] = i;
            else arr[i] = arr[i-1] + arr[i-2];
            System.out.println(arr[i]);
        }
    }
}
