package com.harshit.Graph;

import java.util.ArrayList;

public class PathSrcToDes {
    static class edges{
        int src;
        int des;
        public edges(int src,int des)
        {
            this.src=src;
            this.des=des;
        }
    }
    public static void pathFromSrcToDes(ArrayList<edges>[] graphs,int src,int des,String path)
    {
        if(src==des)
        {
            System.out.print(path+des);
            return ;
        }
        for(int i=0;i<graphs[src].size();i++)
        {
            edges e = graphs[src].get(i);
            pathFromSrcToDes(graphs, e.des, des, path+src);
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

    public static void main(String[] args) {
        int v=6;
        ArrayList<edges> graphs[]=new ArrayList[v];
        createGraphs(graphs);
        pathFromSrcToDes(graphs,5,1,"");
    }
}
