import java.util.Scanner;
public class BellmanFord{
    int d[];
    int numVer;

    public BellmanFord(int numVer){
        this.numVer = numVer;
        d = new int[numVer+1];
    }
    public void BFEvaluation(int source , int a[][]){

        //set everything as infinity 
        for(int i =1 ; i<=numVer; i++){
            d[i]=999;
        }
        d[source]=0;

        //checking cycle 

        for(int i =1; i<=numVer-1; i++){
            for(int j =1; j<=numVer; j++){
                for(int k =1; k<=numVer; k++){
                    if(a[j][k]!=999){
                        if(d[k]>d[j]+a[j][k]){
                            d[k]=d[j]+a[j][k];
                        }
                    }
                }
            }
        }

        //checking for -ve cycle there or not 

        for(int j = 1; j<=numVer; j++){
            for(int k =1; k<=numVer; k++){
                if(a[j][k]!=999){
                        if(d[k]>d[j]+a[j][k]){
                            System.out.println("The graph contains -ve weight cycle !!!!");
                        }
                    }
            }
        }

        //shortest distance from the vertex
        for(int i =1; i<=numVer; i++){
            System.out.println(" Distance from source "+source+" to "+ i +" is equal to: " + d[i]);
        } 
    }

    public static void main(String[] args){
        int numVer = 0;
        int source ; 

        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of vertices is there in the graph :");
        numVer = in.nextInt();

        int a[][] = new int [numVer+1][numVer+1];

        System.out.println("Enter the Adjacency Matrix: ");
        for(int i =1; i<=numVer; i++){
            for(int j =1; j<=numVer; j++){
                a[i][j]= in.nextInt();

                if(i == j){
                    a[i][j]=0;
                    continue;
                }

                if(a[i][j] == 0){
                    a[i][j] = 999;
                }
            }
        }

        System.out.println("enter the source vertex: ");
        source = in.nextInt();

        BellmanFord b = new BellmanFord(numVer);

        b.BFEvaluation(source, a);

        in.close();
    }
}