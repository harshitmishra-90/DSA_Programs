package com.harshit.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class KahnAlgorithm {
    static class edges{
        int src;
        int des;
        public edges(int src, int des)
        {
            this.src=src;
            this.des=des;
        }
    }
    public static void inDegree(ArrayList<edges>[] graphs,int index[])
    {
        for(int i=0;i<graphs.length;i++)
        {
            int v=i;
            for(int j=0;j<graphs[v].size();j++)
            {
                edges e = graphs[v].get(j);
                index[e.des]++;
            }
        }
    }
    public static void createGraphs(ArrayList<edges>[] graphs)
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
       graphs[2].add(new edges(2,3));
        graphs[3].add(new edges(3,1));

        graphs[4].add(new edges(4,0));
        graphs[4].add(new edges(4,1));

        graphs[5].add(new edges(5,0));
        graphs[5].add(new edges(5,2));

    }
    public static void toplogicalSorting(ArrayList<edges>[] graphs)
    {
        int []index=new int[graphs.length];
        inDegree(graphs,index);
        Queue<Integer> queue=new LinkedList<>();
        for(int i=0;i<index.length;i++)
        {
            if(index[i]==0)
            {
                queue.add(i);
            }
        }

        while(!queue.isEmpty())
        {
            int q=queue.remove();
            System.out.println(q+" ");
            for(int i=0;i<graphs[q].size();i++)
            {
                edges e=graphs[q].get(i);
                index[e.des]--;
                if(index[e.des]==0)
                {
                    queue.add(e.des);
                }
            }
        }

    }
    public static void main(String[] args) {
        int v =6;
        ArrayList<edges> graphs[]=new ArrayList[v];

        createGraphs(graphs);
        toplogicalSorting(graphs);
    }
}
