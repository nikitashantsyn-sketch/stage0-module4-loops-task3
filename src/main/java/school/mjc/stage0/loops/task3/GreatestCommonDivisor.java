package school.mjc.stage0.loops.task3;

public class GreatestCommonDivisor {
    public void printGCD(int first, int second) {
        int min = Math.min(first, second);
        int div  = min;
        for (int i = 1; i <= min; i++) {
            if(first % i == 0 && second % i == 0){
               // System.out.println(i);
                div = i;
            }
        }
        if(first == 0 || second == 0){
            div = Math.max(first,second);
        }
        System.out.println(div);
    }
}
