    import java.math.BigInteger;   
    public class Kolakoski {   
        public static void main(String[] args) {   
            int[] sequence = {1, 2, 2};   
            BigInteger numerator = BigInteger.ONE;   
            BigInteger denominator = BigInteger.ONE;   
            StringBuilder binary = new StringBuilder("0.");   
            int count = 0;   
            for (int i = 0; i < 1000; ++i) {   
                int length = sequence[i % sequence.length];   
                binary.append(count % 2);   
                if (count % 2 == 0) {   
                    numerator = numerator.multiply(BigInteger.valueOf(length));   
                } else {   
                    denominator = denominator.multiply(BigInteger.valueOf(length));   
                }   
                if (++count == length) {   
                    count = 0;   
                    ++i;   
                    sequence = new int[]{sequence[1], sequence[0] == 1 ? 2 : 1};   
                }   
            }   
            BigInteger gcd = numerator.gcd(denominator);   
            BigInteger simplifiedNumerator = numerator.divide(gcd);   
            BigInteger simplifiedDenominator = denominator.divide(gcd);   
            String fraction = simplifiedNumerator.toString() + "/" + simplifiedDenominator.toString();   
            System.out.println(binary);   
        }   
    }   


