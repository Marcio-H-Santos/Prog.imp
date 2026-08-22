import java.util.Scanner;
public class vetor {

    public static void main(String[] args) {
         
        Scanner s = new Scanner(System.in);

        // int [] ve = {1,2,3,4,5}; // estatico
        
        // int [] vd = new int [5]; // dinamico
        // for (int i = 0; i<=4; i++){
        //     vd[i] = s.next.Int();
        // }

        int []v = new int[10];
        
        for(int i =0; i < 10; i++){
            v[i] = s.nextInt(); 
        }

        for(int i = 0; i< 10; i++){
           if(v[i] % 2 == 0)  
            System.out.print(v[i] + " ");
        }
    }
}