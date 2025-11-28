import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int test_case = 1; test_case <= T; test_case++) {
            int N = sc.nextInt();
            int M = sc.nextInt();
            int K = sc.nextInt();
            int dbl = M/K-(N-M);

            if(dbl<0){
                System.out.println("#"+test_case+" " + M);
            }else{
                int answer =0;
                int cnt = 0;
                for(int i=0; i<N; i++){
                    if(cnt>=K && dbl>0){
                        answer*=2;
                        cnt=0;
                        dbl--;
                    }else{
                        cnt++;
                        answer++;
                    }
                }
                if(cnt==K && dbl>0){
                    answer*=2;
                }
                System.out.println("#"+test_case+" " +answer);
            }
        }
    }
}
