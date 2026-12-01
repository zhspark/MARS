    public class VampireNumber {   
        public static void main(String[] args) {   
            for(int num = 1000; num<=9999; num++){   
                for(int i=10; i<100; i++){   
                    if(num%i == 0){   
                        int j = num/i;   
                        String str = Integer.toString(num) + Integer.toString(i) + Integer.toString(j);   
                        if(isVampire(str)){   
                            System.out.println(num);   
                            break;   
                        }   
                    }   
                }   
            }   
        }   
        public static boolean isVampire(String str){   
            char[] arr = str.toCharArray();   
            Arrays.sort(arr);   
            String sorted = new String(arr);   
            for(int i=0; i<10; i++){   
                String pattern = "(?i).*"+i+".*"+i+".*";   
                if(!sorted.matches(pattern))   
                    return false;   
            }   
            return true;   
        }   
    }   


