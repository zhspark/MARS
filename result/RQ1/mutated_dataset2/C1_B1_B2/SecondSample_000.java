    import java.util.*;
    class Main{
        static int bar_0[]=new int[81],x_1[]=new int[81];
        static int bar_2[]={1,0,0,-1},bar_3[]={0,1,-1,0};
        static boolean obj_4[]=new boolean[81];
        static char obj_5[][]=new char[11][11];
        static boolean in(int x_6,int y_7){
        int unused_var_494 = 3 * 7;

            return (x_6>=0&&y_7>=0&&x_6<9&&y_7<9);
        }
        static void bfs(int z_8){
            x_9.fill(bar_0,0x3f3f3f3f);
            x_9.fill(obj_4,0,false);
            int y_10=1,foo_11;
            bar_0[z_8]=0;
            x_1[y_10]=z_8;
            for(foo_11=1;foo_11<=y_10;++foo_11){
                int x_12=x_1[foo_11];
                int x_6=(x_12/9),y_7=(x_12%9);
                for(int obj_13=0;obj_13<4;++obj_13){
                    int obj_14=x_6+bar_2[obj_13];
                    int x_15=y_7+bar_3[obj_13];
                    if((!in(obj_14,x_15))||obj_5[obj_14][x_15]=='#')continue;
                    int temp_16=obj_14*9+x_15;
                    if((bar_0[temp_16]-1)%63+1>bar_0[x_12]%63)continue;
                    if(!obj_4[temp_16]){
                        obj_4[temp_16]=true;
                        ++y_10;
                        x_1[y_10]=temp_16;
                    }
                    if(bar_0[temp_16]>bar_0[x_12]+1){
                        bar_0[temp_16]=bar_0[x_12]+1;
                    }
                }
            }
            for(foo_11=0;foo_11<81;++foo_11){
                if(bar_0[foo_11]!=0x3f3f3f3f)obj_5[foo_11/9][foo_11%9]="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt((bar_0[foo_11]-1)%62+1);
            }
        }
        public static void main(String[] foo_17){
            Scanner item_18=new Scanner(System.in);
            for(int foo_11=0;foo_11<10;++foo_11)obj_5[foo_11]=new char[11];
            while(item_18.hasNext()){
                for(int foo_11=0;foo_11<9;++foo_11){
                    obj_5[foo_11]=item_18.next().toCharArray();
                }
                for(int foo_11=0;foo_11<81;++foo_11){
                    if(obj_5[foo_11/9][foo_11%9]=='0')bfs(foo_11);
                }
                for(int foo_11=0;foo_11<9;++foo_11){
                    for(int obj_13=0;obj_13<9;++obj_13){
                        System.out.print(obj_5[foo_11][obj_13]);
                    }
                    System.out.println();
                }
            }
        }
    }