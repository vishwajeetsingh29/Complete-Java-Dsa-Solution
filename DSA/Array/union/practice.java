package DSA.Array.union;
import java.util.*;


public class practice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int n[]=new int[a];
        int m[]=new int [b];
        for(int i=0;i<n.length;i++){
            n[i]=input.nextInt();
        }
        for(int i=0;i<m.length;i++){
            m[i]=input.nextInt();
        }
        ArrayList<Integer>union =new ArrayList<>();

        int i=0;
        int j=0;
        while(i<n.length && j<m.length){
            if(n[i]<m[j]){
                if(union.size()==0 || union.get(union.size()-1) !=n[i]){
                    union.add(n[i]);
                }
                i++;
            }
             else if(m[j]<n[i]){
                    if(union.size()==0 || union.get(union.size()-1)!=m[j]){
                        union.add(m[j]);
                    }
                    j++;
                }
                else {
                    if(union.size()==0 || union.get(union.size()-1) !=n[i]){
                        union.add(n[i]);
                        
                    }
                    i++;
                    j++;
                }


            }
            while(i<n.length){
                if(union.size() == 0 || union.get(union.size()-1) !=n[i]){
                    union.add(n[i]);
                }
                i++;
            }
            while(j<m.length){
                if(union.size() == 0 || union.get(union.size()-1) !=m[j]){
                    union.add(m[j]);
                }
                j++;
            }
            System.out.println(union);
        }


    }
    

