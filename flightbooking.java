import java.util.*;
public class flightbooking{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.In);
        boolean flight[][]={new boolean[3],
                            new boolean[4],
                            new boolean[5]};

       System.out.println("Welcome to flight seat booking");
       for(int i=0;i<flight.length;i++){
        System.out.print(i==0?"Buisness (1-"+flight[i].length+"):":)
        (i==1?"First (1-+flight[i].length+"):":"Economy(1-"+flight[i].length");

        for(int j=0;j<flight.length[i].length;j++){
            System.out.print("["+(flight[i][j]?"x":" ")+");
        }
        System.out,println("1.Business\n2.First\n3.Economy\n4.Exit");

        int row=sc.nextInt();
        if(row==4){
        System.out.println("Thank you")
        retuen;
        }

        if(row||row>4){
        System.out.println("Invalid row num...);
        continue;

        }
        System.out.println("Enter seat no between (1"+flight[row-1].length)
        int col=sc.nextInt();
        flight[row-1][col-1]=true;
       }                                 
    }
}