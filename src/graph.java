import java.util.*;
//adjacency list

public class graph {
    static class edge{
        int src;
        int dest;
        int weight;
        public edge(int s,int d,int w){
            this.src=s;
            this.dest=d;
            this.weight=w;

        }
    }
    public static void creategraph(ArrayList<edge> graph[]){
    for(int i=0;i<graph.length;i++){
graph[i] =new ArrayList<edge>();
    }
    graph[0].add(new edge(0,2,4));
    graph[1].add(new edge(1,2,5));
    graph[1].add(new edge(1,3,7));
    graph[2].add(new edge(2,0,8));
        graph[2].add(new edge(2,1,6));

    }
    //O(v*e)
    public static void bfs(ArrayList<edge> graph[],int v){
        Queue<Integer> q=new LinkedList<>();
        boolean vis[] =new boolean[v];
        q.add(0);
        while(!q.isEmpty()){
            int curr=q.remove();
            if(vis[curr]==false){
                System.out.println(curr+" ");
                vis[curr]=true;
                for(int i=0;i<graph[curr].size();i++){
                    edge e=graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }
    //O(v*e)
    public static void dfs(ArrayList<edge> graph[],int curr,boolean vis[]){
        System.out.println(curr+" ");
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            edge e=graph[curr].get(i);
            if(vis[e.dest]==false) {
                dfs(graph, e.dest, vis);
            }
        }

    }
    //O(v^v)
    public static void printAllPaths(ArrayList<edge> graph[],boolean vis[],int curr,String path,int tar){
        if(curr==tar){
            System.out.println(path);
            return;
        }
        for(int i=0;i<graph[curr].size();i++){
            edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                vis[curr]=true;
                printAllPaths(graph,vis,e.dest,path+e.dest,tar);
                vis[curr]=false;
            }
        }
    }
    public static void main(String[] args) {
        int v=4;
ArrayList<edge> graph[]=new ArrayList[v];
creategraph(graph);
        boolean vis[] =new boolean[v];
//bfs(graph,v);
        System.out.println();
//dfs(graph,0,vis);
int tar=3;
int src=0;
printAllPaths(graph,vis,src,"0",tar);
//        System.out.print("Neighbors of 2: ");
//        for (edge e : graph[2]) {
//            System.out.println(e.dest + " "+ "wight  "+e.weight);
//        }
    }
}


