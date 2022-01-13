import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdRandom;

public class RandomWord {
    public static void main(String[] args){
        String champion = "";
        int i = 1;
        while(!StdIn.isEmpty()){
            String read = StdIn.readString();
            double p = (float)1/i;
            if(StdRandom.bernoulli(p)){
                champion = read;
            }
            i++;
        }
        System.out.println(champion);
    }
}
