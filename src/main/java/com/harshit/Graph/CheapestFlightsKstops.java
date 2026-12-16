package com.harshit.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CheapestFlightsKstops {
    static class edges{
        int src;
        int des;
        int wt;
        public edges(int src,int dest,int wt)
        {
            this.src=src;
            this.des=dest;
            this.wt=wt;
        }
    }

    public static void createGraphs(ArrayList<edges>[] graphs,int [][] flights)
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        for(int i=0;i< flights.length;i++)
        {
            int src=flights[i][0];
            int dest=flights[i][1];
            int wt=flights[i][2];

            edges e =new edges(src,dest,wt);
            graphs[src].add(e);
        }
    }
    static class Info{
        int v;
        int cost;
        int stops;
        public Info(int v,int cost,int stops)
        {
            this.v=v;
            this.cost=cost;
            this.stops=stops;
        }
    }
    public static int cheapestFlights(ArrayList<edges>[] graphs ,int flights[][],int src,int dest,int k)
    {
        createGraphs(graphs,flights);
        int[] dist=new int[graphs.length];
        for(int i=0;i<dist.length;i++)
        {
            if(i!=src)
            {
                dist[i]= Integer.MAX_VALUE;
            }
        }
        Queue<Info> q=new LinkedList<>();
        q.add(new Info(src,0,0));

        while(!q.isEmpty())
        {
            Info curr=q.remove();
            if(curr.stops>k)
            {
                break;
            }

            for(int i=0;i<graphs[curr.v].size();i++)
            {
                edges e = graphs[curr.v].get(i);
                int u= e.src;
                int v=e.des;
                int wt=e.wt;
               // if(dist[u]!=Integer.MAX_VALUE&& dist[u]+wt<dist[v] && curr.stops<=k)
                if(curr.cost+wt<dist[v] && curr.stops<=k)
                {
                    dist[v]=curr.cost+wt;
                    q.add(new Info(v,dist[v],curr.stops+1 ));
                }
            }
        }
        if(dist[dest]==Integer.MAX_VALUE)
        {
            return -1;
        }
        else {
            return dist[dest];
        }
    }
    public static void main(String[] args) {
        int v=4;
        ArrayList<edges>[] graphs=new ArrayList[v];
        int flights[][]={{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};

        System.out.println(cheapestFlights(graphs,flights,0,3,1));

    }
}
