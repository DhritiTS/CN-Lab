import java.util.*;
public class BellmanFord {
    private static int n;
    private static int[][] graph;
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of edges");
        n=sc.nextInt();
        graph=new int[n][n];
        System.out.println("Enter the graph values");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                graph[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the source: ");
        int src=sc.nextInt();
        bellmanford(src-1);
        sc.close();
    }
    private static void bellmanford(int src){
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src]=0;
        for(int i=0;i<n;i++){
            for(int u=0;u<n;u++){
                for(int v=0;v<n;v++){
                    if(graph[u][v]!=0 && dist[u]!=Integer.MAX_VALUE && dist[u]+graph[u][v]<dist[v]){
                        dist[v]=dist[u]+graph[u][v];
                    }
                }
            }
        }
        for(int u=0;u<n;u++){
            for(int v=0;v<n;v++){
                if(graph[u][v]!=0 && dist[u]!=Integer.MAX_VALUE && dist[u]+graph[u][v]<dist[v]){
                    System.out.println("-ve weight cycle detected!!!");
                    return;
                }
            }
        }
        System.out.println("Vertex \t Distance from Source");
        for(int i=0;i<n;i++){
            System.out.println((i+1)+"\t"+dist[i]);
        }
    }
}
