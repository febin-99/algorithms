import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;


public class PercolationStats {

    private static final double CONFIDENCE_95 = 1.96;
    private final double[] openSiteFraction;
    private final int t;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        // exception handling
        if (n <= 0 || trials <= 0)
            throw new IllegalArgumentException("Invalid arguments");

        t = trials;
        openSiteFraction = new double[trials];
        while (trials > 0) {
            Percolation obj = new Percolation(n);
            while (!obj.percolates()) {
                int row = StdRandom.uniform(1, n+1);
                int col = StdRandom.uniform(1, n+1);
                obj.open(row, col);
            }
            openSiteFraction[--trials] = (double) obj.numberOfOpenSites()/(n*n);
        }
    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(openSiteFraction);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(openSiteFraction);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        double result = mean() - (CONFIDENCE_95 * stddev() / Math.sqrt(t));
        return result;                          
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        double result = mean() + (CONFIDENCE_95 * stddev() / Math.sqrt(t));
        return result;
    }

   // test client (see below)
   public static void main(String[] args) {
       int n = Integer.parseInt(args[0]);
       int trials = Integer.parseInt(args[1]);
       PercolationStats ps = new PercolationStats(n, trials);
       System.out.println("mean                    = " + ps.mean());
       System.out.println("stddev                  = " + ps.stddev());
       System.out.println("95% confidence interval = [" + ps.confidenceLo() + ", " + ps.confidenceHi() + "]");
   }

}       
