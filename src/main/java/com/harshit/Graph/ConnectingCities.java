package com.harshit.Graph;

import java.util.PriorityQueue;

public class ConnectingCities {
    static class edges implements Comparable<edges>{
        int des;
        int wt;
        public edges(int v,int wt)
        {
            this.des=v;
            this.wt=wt;
        }
        @Override
        public int compareTo(edges e)
        {
            return this.wt-e.wt;
        }
    }
    public static int connectingCities(int[][] cities)
    {
        PriorityQueue<edges> pq =new PriorityQueue<>();
        boolean vist[] =new boolean[cities.length];
        pq.add(new edges(0,0));
        int finalCost =0;
        while(!pq.isEmpty())
        {
            edges curr =pq.remove();
            if(!vist[curr.des])
            {
                vist[curr.des]=true;
                finalCost+=curr.wt;
                for(int i=0;i<cities[curr.des].length;i++)
                {
                    if(cities[curr.des][i]!=0)  //edges exist karta hai
                    pq.add(new edges(i,cities[curr.des][i]));
                }
            }
        }
        return finalCost;
    }
    public static void main(String[] args) {
        int cities[][]={{0,1,2,3,4},{1,0,5,0,7},{2,5,0,6,0},{3,0,6,0,0},{4,7,0,0,0}};
        System.out.println(connectingCities(cities));
    }
}
