package com.harshit.Graph;

import java.util.ArrayList;

public class DetectCycle {
    static class edges{
        int src;
        int des;
        public edges(int s,int des)
        {
            this.src=s;
            this.des=des;
        }
    }
    static void createGraph(ArrayList<edges> graphs[])
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new edges(0,1));
        graphs[0].add(new edges(0,2));
        graphs[0].add(new edges(0,3));

        graphs[1].add(new edges(1,0));
        graphs[1].add(new edges(1,2));

        graphs[2].add(new edges(2,0));
        graphs[2].add(new edges(2,1));

        graphs[3].add(new edges(3,0));
        graphs[3].add(new edges(3,4));

        graphs[4].add(new edges(4,3));

    }
    public static boolean detectCycle(ArrayList<edges>[] graphs)
    {
        boolean vis[] =new boolean[graphs.length];
        for(int i=0;i<graphs.length;i++)
        {
            if(!vis[i])
            {
                if(detectCycleUtil(graphs,vis,i,-1))
                    return true;
            }
        }
        return false;
    }
    public static boolean detectCycleUtil(ArrayList<edges>[] graph,boolean[] vis,int curr,int parent)
    {
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++)
        {
            edges e =graph[curr].get(i);
            //case:3
            if(!vis[e.des]) {
                if (detectCycleUtil(graph, vis, e.des, curr))
                    return true;
            }
            //case:1
            else if(vis[e.des] && parent!=e.des)
                return true;
            //case:2 -> do noththing ->contiue
        }
        return false;
    }
    public static void main(String[] args) {
        int v =5;
        ArrayList<edges> graphs[] =new ArrayList[v];
        createGraph(graphs);
        System.out.println(detectCycle(graphs));
    }
}
