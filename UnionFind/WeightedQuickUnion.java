import edu.princeton.cs.algs4.StdOut;
import java.util.Scanner;
import java.util.Arrays;

public class WeightedQuickUnion {
    private int[] id;
    private int[] size;
    private int[] max;

    public WeightedQuickUnion(int N){
        id = new int[N];
        size = new int[N];
        max = new int[N];

        for (int i=0; i<N; i++){
            id[i] = i;
            size[i] = 1;
            max[i] = i;
        }

    }

    private int root(int i){
        while (i != id[i]){
            i = id[i];
        }
        return i;
    }

    public void connected(int p, int q){
        if (root(p) == root(q)){
            StdOut.println("Conectado");
        }else{
            StdOut.println("Nao Conectado");
        }
    }

    public void union(int p, int q){
        int rootp = root(p);
        int rootq = root(q);

        if (rootp == rootq) return;

        if(size[rootp] < size[rootq]){
            id[rootp] = rootq;
            size[rootq] += size[rootp];
            max[rootq]= Math.max(max[rootp], max[rootq]);
        }else{
            id[rootq] = rootp;
            size[rootp] += size[rootq];
            max[rootp] = Math.max(max[rootp], max[rootq]);
        }
    }
    public int find(int i){
        int value = root(i);
        return max[value];
    }

    public int[] showArray(){
        return id;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        StdOut.println("Digire o tamanho da Rede: ");
        int N = scanner.nextInt();

        WeightedQuickUnion wqn = new WeightedQuickUnion(N);

        wqn.union(1,2);
        wqn.union(1,3);
        wqn.union(5,4);
        wqn.union(1,5);
        wqn.union(4,6);

        StdOut.println(wqn.find(3));
        StdOut.println(Arrays.toString(wqn.showArray()));


    }
}