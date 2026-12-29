package Disjoint;

public class DisjointUnionSet {
    int[] parent;
    int[] rank;

    DisjointUnionSet(int n){
        parent = new int[n];
        rank = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }
    }

    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
//    private int findy(int y){
//        if(parent[y] != y){
//            parent[y] = findy(parent[y]);
//        }
//        return parent[y];
//    }

    public void union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB){
            return;
        }
        if(rank[rootA] > rank[rootB]){
            parent[rootB] = rootA;
        }
        else if (rank[rootB] > rank[rootA]) {
            parent[rootA] = rootB;
        }else{
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
    public static void main(String[] args){
        DisjointUnionSet dsu = new DisjointUnionSet(5);
        dsu.union(2,3);
        dsu.union(1,4);
        dsu.union(2,4);
        dsu.union(2,1);
        dsu.union(2,1);
    }
}
