package com.harshit.Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BipartiteGraph {
    static class edges{
        int src;
        int des;
        public edges(int s,int d)
        {
            this.src=s;
            this.des=d;
        }
    }
    public static void createGraph(ArrayList<edges> graphs[])
    {
        for(int i=0;i<graphs.length;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new edges(0,1));
        graphs[0].add(new edges(0,2));

        graphs[1].add(new edges(1,0));
        graphs[1].add(new edges(1,3));

        graphs[2].add(new edges(2,0));
        graphs[2].add(new edges(2,4));

        graphs[3].add(new edges(4,2));
        graphs[3].add(new edges(4,3));

    }

    public static boolean bipartiteGraph(ArrayList<edges> graphs[])
    {
        int[] col=new int[graphs.length];
        Arrays.fill(col,-1);
        Queue<Integer> q =new LinkedList<>();
        for(int i=0;i<graphs.length;i++) {
            if(col[i]==-1)
            {
                q.add(i);
                col[i]=0;//yellow color
                while(!q.isEmpty())
                {
                    int curr=q.remove();
                    for(int j=0;j<graphs[i].size();j++)
                    {
                        edges e =graphs[curr].get(j);
                        if(col[e.des]==-1)
                        {
                            int nextCol= col[j]==0 ? 1 : 0;
                            col[j]=nextCol;
                            q.add(e.des);
                        } else if (col[e.des]==col[j]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
//    public static boolean bipartiteGraphUtil(ArrayList<edges>[] graphs,int curr,int[] vist)
//    {
//
//    }
    public static void main(String[] args) {
        int v=4;
        ArrayList<edges> graphs[]=new ArrayList[v];
        createGraph(graphs);
        System.out.println(bipartiteGraph(graphs));
    }
}
