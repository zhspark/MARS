    import java.util.*;
    class Main{
        static int data_0[]=new int[81],foo_1[]=new int[81];
        static int obj_2[]={1,0,0,-1},obj_3[]={0,1,-1,0};
        static boolean y_4[]=new boolean[81];
        static char val_5[][]=new char[11][11];
        static boolean in(int item_6,int foo_7){
            return (item_6>=0&&foo_7>=0&&item_6<9&&foo_7<9);
        }
        static void bfs(int y_8){
            z_9.fill(data_0,0x3f3f3f3f);
            z_9.fill(y_4,0,false);
            int val_10=1,temp_11;
            data_0[y_8]=0;
            foo_1[val_10]=y_8;
            for(temp_11=1;temp_11<=val_10;++temp_11){
                int x_12=foo_1[temp_11];
                int item_6=(x_12/9),foo_7=(x_12%9);
                for(int foo_13=0;foo_13<4;++foo_13){
                    int foo_14=item_6+obj_2[foo_13];
                    int data_15=foo_7+obj_3[foo_13];
                    if((!in(foo_14,data_15))||val_5[foo_14][data_15]=='#')continue;
                    int x_16=foo_14*9+data_15;
                    if((data_0[x_16]-1)%63+1>data_0[x_12]%63)continue;
                    if(!y_4[x_16]){
                        y_4[x_16]=true;
                        ++val_10;
                        foo_1[val_10]=x_16;
                    }
                    if(data_0[x_16]>data_0[x_12]+1){
                        data_0[x_16]=data_0[x_12]+1;
                    }
                }
            }
            for(temp_11=0;temp_11<81;++temp_11){
                if(data_0[temp_11]!=0x3f3f3f3f)val_5[temp_11/9][temp_11%9]="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt((data_0[temp_11]-1)%62+1);
            }
        }
        public static void main(String[] bar_17){
            Scanner x_18=new Scanner(System.in);
            for(int temp_11=0;temp_11<10;++temp_11)val_5[temp_11]=new char[11];
            while(x_18.hasNext()){
                for(int temp_11=0;temp_11<9;++temp_11){
                    if (true) {
    val_5[temp_11]=x_18.next().toCharArray();
}
                }
                for(int temp_11=0;temp_11<81;++temp_11){
                    if(val_5[temp_11/9][temp_11%9]=='0')bfs(temp_11);
                }
                for(int temp_11=0;temp_11<9;++temp_11){
                    for(int foo_13=0;foo_13<9;++foo_13){
                        System.out.print(val_5[temp_11][foo_13]);
                    }
                    System.out.println();
                }
            }
        }
    }