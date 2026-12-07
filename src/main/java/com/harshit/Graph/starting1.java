package com.harshit.Graph;

import java.util.ArrayList;

public class starting1 {
    static class edges{
        int src;
        int des;
        int weight;
        public edges(int s,int des,int w)
        {
            this.src=s;
            this.des=des;
            this.weight=w;
        }
    }

    public static void main(String[] args) {
        int v=5;
        ArrayList<edges>[] graphs=new ArrayList[v];  //null-->empty arraylist
        for(int i=0;i<v;i++)
        {
            graphs[i]=new ArrayList<>();
        }
        graphs[0].add(new edges(2,1,5));

        graphs[1].add(new edges(1,2,1));
        graphs[1].add(new edges(1,3,3));
        graphs[1].add(new edges(1,0,5));

        graphs[2].add(new edges(2,1,1));
        graphs[2].add(new edges(2,3,1));
        graphs[2].add(new edges(2,4,2));

        graphs[3].add(new edges(3,1,3));
        graphs[3].add(new edges(3,2,1));

        graphs[4].add(new edges(4,2,3));

        //2's neighbour
        for(int i=0;i<graphs[2].size();i++)
        {
            edges e =graphs[2].get(i);
            System.out.println(e.des);
        }
    }
}
