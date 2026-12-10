package com.harshit.Graph;

import java.util.ArrayList;

public class DetectCycle_DirectedGraph {
    static class edges{
        int src;
        int des;
        public edges(int s,int d)
        {
            this.src=s;
            this.des=d;
        }
    }
    public static void createGraph(ArrayList<edges>[] graphs)
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new edges(0,2));
        graphs[1].add(new edges(1,0));
        graphs[2].add(new edges(2,3));
        graphs[3].add(new edges(3,0));
    }
    public static boolean detectGraph(ArrayList<edges>[] graphs)
    {
        boolean[] vist=new boolean[graphs.length];
        boolean[] stack=new boolean[graphs.length];
        for(int i=0;i<graphs.length;i++) {
            if(!vist[i])
            {
                if (detectgraphUtil(graphs, i, vist, stack)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean detectgraphUtil(ArrayList<edges>[] graph,int curr,boolean[] vist,boolean[] stack)
    {
        vist[curr]=true;
        stack[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
            edges e=graph[curr].get(i);
            if(stack[e.des]==true)
            {
                return true;
            }
            if(!vist[e.des])
            {
                if(detectgraphUtil(graph,e.des,vist,stack))
                {
                    return true;
                }
            }
        }
        stack[curr]=false;
        return false;
    }
    public static void main(String[] args) {
        int v=4;
        ArrayList<edges>[] graphs=new ArrayList[4];
        createGraph(graphs);
        System.out.println(detectGraph(graphs));
    }
}
