package school.mjc.stage0.loops.task3;

public class NinesSum {
    public void calculateSum(int lengthOfLastNumber) {
        int sum = 0;
        if(lengthOfLastNumber > 0){
            int []arr = new int[lengthOfLastNumber];
            arr[0]=9;
            sum += arr[0];

            for (int i = 1; i < lengthOfLastNumber; i++) {
                arr[i] = (int) (Math.pow(10,i) * 9) + arr[i-1];
               // System.out.println(arr[i]);
                sum += arr[i];
            }
        }

        System.out.println(sum);
    }
}
