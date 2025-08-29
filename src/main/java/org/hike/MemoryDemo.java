package org.hike;

public class MemoryDemo {

    static class Data{
        int[] arr = new int[1_00_000]; // this is the big object

    }

    public static void main(String[] args){
        int x = 1024;
        String s = "SampleString"; // Heap allocation
        Data d = createData();

        System.gc();System.out.println("Done and dusted");
    }
    private static Data createData(){
        return new Data();
    }
}
