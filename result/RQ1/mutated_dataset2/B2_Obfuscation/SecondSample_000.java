    import java.util.*;
    class Main{
        static int bar_0[]=new int[81],x_1[]=new int[81];
        static int y_2[]={1,0,0,-1},z_3[]={0,1,-1,0};
        static boolean data_4[]=new boolean[81];
        static char item_5[][]=new char[11][11];
        static boolean in(int y_6,int bar_7){
            return (y_6>=0&&bar_7>=0&&y_6<9&&bar_7<9);
        }
        static void bfs(int x_8){
            x_9.fill(bar_0,0x3f3f3f3f);
            x_9.fill(data_4,0,false);
            int data_10=1,foo_11;
            bar_0[x_8]=0;
            x_1[data_10]=x_8;
            for(foo_11=1;foo_11<=data_10;++foo_11){
                int x_12=x_1[foo_11];
                int y_6=(x_12/9),bar_7=(x_12%9);
                for(int bar_13=0;bar_13<4;++bar_13){
                    int bar_14=y_6+y_2[bar_13];
                    int data_15=bar_7+z_3[bar_13];
                    if((!in(bar_14,data_15))||item_5[bar_14][data_15]=='#')continue;
                    int temp_16=bar_14*9+data_15;
                    if((bar_0[temp_16]-1)%63+1>bar_0[x_12]%63)continue;
                    if(!data_4[temp_16]){
                        data_4[temp_16]=true;
                        ++data_10;
                        x_1[data_10]=temp_16;
                    }
                    if(bar_0[temp_16]>bar_0[x_12]+1){
                        bar_0[temp_16]=bar_0[x_12]+1;
                    }
                }
            }
            for(foo_11=0;foo_11<81;++foo_11){
                if(bar_0[foo_11]!=0x3f3f3f3f)item_5[foo_11/9][foo_11%9]="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt((bar_0[foo_11]-1)%62+1);
            }
        }
        public static void main(String[] foo_17){
            Scanner foo_18=new Scanner(System.in);
            for(int foo_11=0;foo_11<10;++foo_11)item_5[foo_11]=new char[11];
            while(foo_18.hasNext()){
                for(int foo_11=0;foo_11<9;++foo_11){
                    item_5[foo_11]=foo_18.next().toCharArray();
                }
                for(int foo_11=0;foo_11<81;++foo_11){
                    if(item_5[foo_11/9][foo_11%9]=='0')bfs(foo_11);
                }
                for(int foo_11=0;foo_11<9;++foo_11){
                    for(int bar_13=0;bar_13<9;++bar_13){
                        System.out.print(item_5[foo_11][bar_13]);
                    }
                    System.out.println();
                }
            }
        }
    }