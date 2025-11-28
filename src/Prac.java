import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Prac{
    public static void main(String[] args) {
        int sum = 0;
        int seed = 0;
        for(int i=0; i<5; i++){
            for(int j=0; j<2; j++) {
                seed += 900;
                sum += 900;
                sum *= 1.1;
//                System.out.println("sum : " + sum);
            }
        }
        System.out.println("Total sum : " + sum);
        System.out.println("seed : " + seed);
    }
}
