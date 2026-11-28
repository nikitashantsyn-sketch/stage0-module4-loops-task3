package school.mjc.stage0.loops.task3;

public class DigitsSum {
    public void printDigitsSum(int t){
        int sum = 0 ;
        t = Math.abs(t);
        int div  = 10;
        while(t > 0){
            sum += t % 10;
            t= t /10;

        }
        System.out.println(sum);
    }
}
