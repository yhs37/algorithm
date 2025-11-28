import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[][] answer = new int[N][2];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0; i<N; i++){
            answer[i][0] = Integer.parseInt(st.nextToken());
        }
        answer = new int[N][2];
        answer[0][1]=answer[0][0];
        System.out.println("1row : " + answer[0][0] + " 2row: " + answer[0][1]+ " max: " + answer[0][0]);

        int max = answer[0][1];

        for(int i=0; i<N-1; i++){
            if(answer[i][0]<answer[i+1][0]){
                answer[i+1][0] = answer[i+1][0];
                answer[i+1][1] = answer[i][1]+answer[i+1][0];
            }else{
                int n=i;
                while(answer[n][0]>answer[i+1][0]){
                    if(n==0){
                        break;
                    }
                    n--;
                }
                answer[i+1][0] = answer[i+1][0];
                answer[i+1][1] = answer[i+1][0];
            }
            if (max < answer[i+1][1]) {
                max = answer[i+1][1];
            }
            System.out.println("1row : " + answer[i+1][0] + " 2row: " + answer[i+1][1]+ " max: " + max);
        }
        System.out.println(max);
    }
}
