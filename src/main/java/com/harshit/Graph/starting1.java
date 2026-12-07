package com.harshit.Graph;

import java.util.ArrayList;

public class starting1 {
    class edges{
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
    }
}
