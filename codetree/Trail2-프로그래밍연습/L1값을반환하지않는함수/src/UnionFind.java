import java.util.Scanner;
public class UnionFind {
	
	static int[] uf;
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // n은 정수의 개수
        int m = sc.nextInt();
        int[][] edges = new int[m][3];
        uf = new int[n+1]; // 반복문 위에 만들어야 매번 배열이 새로 만들어지지 않아 메모리 절약됨
        
        for (int i = 0; i < m; i++) { // m은 연산의 횟수
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
            edges[i][2] = sc.nextInt();
            
            for (int j=1; j<=n; j++) 
            	uf[j] = j; // 초기에는 자기 자신을 가리킴
            
            if (edges[i][0]==0) 
            	union(edges[i][1], edges[i][2]);
            
            else if (edges[i][0]==1) 
            	find(edges[i][1], edges[i][2]);
   
        } // m번 반복
        
        
        
        sc.close();
    } // main
    
    static void union(int a, int b) {
    	if (uf[a] == uf[b]) return; // 종료 조건
    	uf[b] = uf[a]; // 우측 수가 좌측 수의 집합에 포함되도록
    } // union
    
    static void find(int a, int b) {
    	if (uf[a] == uf[b]) System.out.println(1);
    	else System.out.println(0);
    } // find
    
} // Main