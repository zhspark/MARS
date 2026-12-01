    import java.util.*;   
    class Main{   
        static int f[]=new int[81],q[]=new int[81];   
        static int dx[]={1,0,0,-1},dy[]={0,1,-1,0};   
        static boolean v[]=new boolean[81];   
        static char a[][]=new char[11][11];   
        static boolean in(int x,int y){   
            return (x>=0&&y>=0&&x<9&&y<9);   
        }   
        static void bfs(int s){   
            Arrays.fill(f,0x3f3f3f3f);   
            Arrays.fill(v,0,false);   
            int tp=1,i;   
            f[s]=0;   
            q[tp]=s;   
            for(i=1;i<=tp;++i){   
                int u=q[i];   
                int x=(u/9),y=(u%9);   
                for(int j=0;j<4;++j){   
                    int nx=x+dx[j];   
                    int ny=y+dy[j];   
                    if((!in(nx,ny))||a[nx][ny]=='#')continue;   
                    int nv=nx*9+ny;   
                    if((f[nv]-1)%63+1>f[u]%63)continue;   
                    if(!v[nv]){   
                        v[nv]=true;   
                        ++tp;   
                        q[tp]=nv;   
                    }   
                    if(f[nv]>f[u]+1){   
                        f[nv]=f[u]+1;   
                    }   
                }   
            }   
            for(i=0;i<81;++i){   
                if(f[i]!=0x3f3f3f3f)a[i/9][i%9]="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt((f[i]-1)%62+1);   
            }   
        }   
        public static void main(String[] args){   
            Scanner cin=new Scanner(System.in);   
            for(int i=0;i<10;++i)a[i]=new char[11];   
            while(cin.hasNext()){   
                for(int i=0;i<9;++i){   
                    a[i]=cin.next().toCharArray();   
                }   
                for(int i=0;i<81;++i){   
                    if(a[i/9][i%9]=='0')bfs(i);   
                }   
                for(int i=0;i<9;++i){   
                    for(int j=0;j<9;++j){   
                        System.out.print(a[i][j]);   
                    }   
                    System.out.println();   
                }   
            }   
        }   
    }   


