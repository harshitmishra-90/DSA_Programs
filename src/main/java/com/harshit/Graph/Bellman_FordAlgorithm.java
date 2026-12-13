package com.harshit.Graph;

import java.util.ArrayList;

public class Bellman_FordAlgorithm {
    static class Edges{
        int src;
        int des;
        int wt;
        public Edges(int s,int d,int w)
        {
            this.src=s;
            this.des=d;
            this.wt=w;
        }
    }
    public static void createGraph(ArrayList<Edges>[] graphs)
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new Edges(0,1,2));
        graphs[0].add(new Edges(0,2,4));

        graphs[1].add(new Edges(1,2,-4));

        graphs[2].add(new Edges(2,3,2));

        graphs[3].add(new Edges(3,4,4));

        graphs[4].add(new Edges(4,1,-1));
    }
    public static void bellmanFord(ArrayList<Edges>[] graphs,int src)
    {
        int dist[]=new int[graphs.length];
        for(int i=0;i< graphs.length;i++)
        {
            if(i!=src)
            {
                dist[i]= Integer.MAX_VALUE;
            }
        }
        int V=graphs.length;
        for(int i=0;i<V-1;i++)
        {
            for(int j=0;j<graphs.length;j++)
            {
                for(int k=0;k<graphs[j].size();k++)
                {
                    Edges e =graphs[j].get(k);
                    int u=e.src;
                    int v=e.des;
                    int wt=e.wt;
                    if(dist[u]+wt<dist[v])
                    {
                        dist[v]=dist[u]=wt;
                    }
                }
            }
        }
        for(int i=0;i<dist.length;i++)
        {
            System.out.print(dist[i]+" ");
        }
    }
    public static void main(String[] args) {
        int v=5;
        ArrayList<Edges> graphs[]=new ArrayList[v];
        createGraph(graphs);
        bellmanFord(graphs,0);
    }
}
