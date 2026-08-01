package DSA.Array.union;
import java.util.*;
public class optimal {public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    int a=input.nextInt();
    int b=input.nextInt();
    int n[]=new int[a];
    int m[]=new int [b];

    //array element
    for(int i=0;i<n.length;i++){
        n[i]=input.nextInt();
    }

    //for second array 
    for(int i=0;i<m.length;i++){
        m[i]=input.nextInt();
    }
    int i=0;
    int j=0;
    ArrayList<Integer> union =new ArrayList<>();
    while(i<n.length && j<m.length){
        if(n[i]<=m[j]){
            if(union.size()==0  || union.get(union.size()-1) !=n[i]){
                union.add(n[i]);
            }
            else{
                if(union.size()==0 || union.get(union.size()-1)!= m[j]){
                    union.add(m[j]);
                }
              j++;

            }
        }
        // remaining element of a
        while(i<n.length){
            if(union.size()==0 || union.size()-1 !=m[i]){
                union.add(m[j]);

            }
            i++;
        }
        while(j<m.length){
            if(union.size()==0 || union.get(union.size()-1)!=m[j]){
                union.add(m[j]);
            }
            j++;
        }
    }
            System.out.println(union);

}
    
}
