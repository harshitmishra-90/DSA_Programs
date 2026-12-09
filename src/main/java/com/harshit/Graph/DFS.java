package com.harshit.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class DFS {
    static class edges{
        int src;
        int des;
        int weight;
        public edges(int s,int d,int w)
        {
            this.src=s;
            this.des=d;
            this.weight=w;
        }
    }
    public static void dfs(ArrayList<edges>[] graphs,int curr,boolean[] vist)
    {
        System.out.print(curr+" ");
        vist[curr]=true;
        for(int i=0;i<graphs[curr].size();i++)
        {
            edges e=graphs[curr].get(i);
            if(!vist[e.des])
            {
                dfs(graphs,e.des,vist);
            }
        }
    }

    public static boolean hasPath(ArrayList<edges>[] graphs ,int curr,int des,boolean[] vist)
    {
        if(curr==des)
        {
            return true;
        }
            vist[curr] = true;
            for (int i = 0; i < graphs[curr].size(); i++) {
                edges e = graphs[curr].get(i);
                if (!vist[e.des] && hasPath(graphs, e.des, des, vist))
                {
                    return true;
                }
            }
            return false ;
    }
    public static void main(String[] args) {

        ArrayList<edges>[] graphs=new ArrayList[7];
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new edges(0, 1, 1));
        graphs[0].add(new edges(0, 2, 1));

        graphs[1].add(new edges(1, 0, 1));
        graphs[1].add(new edges(1, 3, 1));

        graphs[2].add(new edges(2, 0, 1));
        graphs[2].add(new edges(2, 4, 1));

        graphs[3].add(new edges(3, 1, 1));
        graphs[3].add(new edges(3, 4, 1));
        graphs[3].add(new edges(3, 5, 1));

        graphs[4].add(new edges(4, 2, 1));
        graphs[4].add(new edges(4, 3, 1));
        graphs[4].add(new edges(4, 5, 1));

        graphs[5].add(new edges(5, 3, 1));
        graphs[5].add(new edges(5, 4, 1));
        graphs[5].add(new edges(5, 6, 1));

        graphs[6].add(new edges(6, 5, 1));

        boolean[] vist=new boolean[graphs.length];
        System.out.println(hasPath(graphs,0,7,vist));

    }
}
