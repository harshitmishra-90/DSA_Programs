package com.harshit.Graph;

import java.util.ArrayList;
import java.util.Stack;

public class ToplogicalSorting {
    static class edges{
        int src;
        int des;
        public edges(int src, int des)
        {
            this.src=src;
            this.des=des;
        }
    }

    public static void toplogicalSorting(ArrayList<edges>[] graphs)
    {
        Stack<Integer> stack =new Stack<>();
        boolean vist[]=new boolean[graphs.length];
        for(int i=0;i<graphs.length;i++)
        {
            if(!vist[i])
            {
                toplogicalSortingUtil(graphs,i,vist,stack);
            }
        }
        while(!stack.isEmpty())
        {
            System.out.print(stack.pop()+" ");
        }
    }
    public static void toplogicalSortingUtil(ArrayList<edges>[] graphs,int curr,boolean[] vist,Stack<Integer> stack)
    {
        vist[curr]=true;
        for(int i=0;i<graphs[curr].size();i++)
        {
            edges e =graphs[curr].get(i);
            if(!vist[e.des])
            {
                toplogicalSortingUtil(graphs,e.des,vist,stack);
            }

        }
        stack.push(curr);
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
    public static void main(String[] args) {

        int v =6;
        ArrayList<edges> graphs[]=new ArrayList[v];

        createGraphs(graphs);
        toplogicalSorting(graphs);
    }
}
