import edu.princeton.cs.algs4.WeightedQuickUnionUF;


public class Percolation {
    // to store the order of row
    private final int n;

    // to store the status of sites
    private final boolean[][] sites;

    // to count no of open sites
    private int openSites = 0;

    // weighted quick union object
    private final WeightedQuickUnionUF obj;

    private final boolean[] fullSite;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        // exception handling
        if (n <= 0)
            throw new IllegalArgumentException("n should be greater than or equal to 0");

        // create a UF object with n squared + 2 (virtual top and bottom) sites
        obj = new WeightedQuickUnionUF(n*n+2);
        this.n = n;
        sites = new boolean[n + 1][n + 1]; // to avoid confusion extra row and column are added.
        fullSite = new boolean[n];
        
        // connecting the top row with virtual top and bottom row with virtual bottom sites.
        for (int i = 1; i <= n; i++) {
            obj.union(index(1, i), 0);
            obj.union(index(n, i), n*n + 1);
        }

    }

    // returns the equivalent index of given row and column
    private int index(int row, int col) {
        return (row - 1) * n + col;
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        // exception handling
        if (row < 1 || col < 1 || row > n || col > n) 
            throw new IllegalArgumentException("Site not available");

        // checks if already open
        if (!isOpen(row, col))
            openSites++;

        // opens the site
        sites[row][col] = true;

        // general case
        if (row > 1 && isOpen(row-1, col))
            obj.union(index(row-1, col), index(row, col));
        if (row < n && isOpen(row+1, col))
            obj.union(index(row+1, col), index(row, col));
        if (col > 1 && isOpen(row, col-1))
            obj.union(index(row, col-1), index(row, col));
        if (col < n && isOpen(row, col+1))
            obj.union(index(row, col+1), index(row, col));

        // if (row == n && isFull(row, col))
        //     obj.union(index(row, col), n*n + 1);
        
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        // exception handling
        if (row < 1 || col < 1 || row > n || col > n) 
            throw new IllegalArgumentException("Site not available");

        return sites[row][col];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        // exception handling
        if (row < 1 || col < 1 || row > n || col > n) 
            throw new IllegalArgumentException("Site not available");

        return isOpen(row, col) && (obj.find(index(row, col)) == obj.find(0));
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return openSites;
    }

    // does the system percolate?
    public boolean percolates() {
        // corner case
        if (n == 1 && !isOpen(1, 1))
            return false;
        // for (int col = 1; col <= n; col++){
        //     if(isOpen(n, col) && (obj.find(index(n, col)) == obj.find(0)))
        //         return true;
        // }
        return obj.find(0) == obj.find(n*n + 1); 
    }

    // test client (optional)
    // public static void main(String[] args) {

    // }
}
