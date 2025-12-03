package JAVA;
public class ARRAY {
    public static void main(String[] args) {

//          int mark1 = 40;
//          int mark2 =28;
//          int marks3 = 17;
//         int marks4 = 16;
// ""
//       System.out.println(mark1 + mark2 + marks3 + marks4);


        //Array operations
        // int[] marks = new int[4];
        // marks[0] = 40;
        // marks[1] = 28;   
        // marks[2] = 17;
        // marks[3] = 16;

        // int[] ages = {40, 28, 17, 16};

       //  System.out.println("marks are: " + marks[0] + ", " + marks[1] + ", " + marks[2] + ", " + marks[3]);
       // System.out.println("ages are: " + ages[0] + ", " + ages[1] + ", " + ages[2] + ", " + ages[3]);

        // for(int index = 0; index<=3; index++){

        //      //System.out.println(index);
        //     System.out.println(ages[index]);
        // }

        int[ ] qty = {4, 10, 9, 10};
        String[] items = {"pencil", "duster", "pens", "crayons"};
        int[] price = {20, 50, 30, 80};
        int[] amount = new int[4];
        //  = {80, 500, 270, 800};

        // double totol = price[0]  * qty[0];
        // System.out.println("Total amount is: " + totol);

        System.out.print("Qty\t\tItem Details\tPrice\t\tAmount\n");

        for(int i = 0; i<4; i++){
            int sum = qty[i] * price[i];
            amount[i] = sum;

            System.out.print("" + qty[i] + "\t\t" + items[i] + "\t\t" + price[i] + "\t\t" + amount[i] +"\n" );


        }


        // System.out.println("Quantity are: " + qty[0] + ", " + qty[1] + ", " + qty[2] + ", " + qty[3]);
        // System.out.println("Items are: " + items[0] + ", " + items[1] + ", " + items[2] + ", " + items[3]);
        // System.out.println("Prices are: " + price[0] + ", " + price[1] + ", " + price[2] + ", " + price[3]);
        // System.out.println("Amounts are: " + amount[0] + ", " + amount[1] + ", " + amount[2] + ", " + amount[3]);
    }
}