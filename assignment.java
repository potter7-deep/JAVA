package JAVA;
import java.util.Scanner;

public class assignment {

    public static void main(String[] args) {


        System.out.println("                                                                 Dedan Kimathi University of technology");
        System.out.println("                                                                    School of Computer Science and IT");
        System.out.println("                                                                      Department of Computer Science");
        System.out.println("                                                                        Academic Year: 2024/2025");
        System.out.println("                                                                STUDENT MARKSHEET(SECOND YEAR RESULTS)");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        Scanner scanner = new Scanner(System.in);

        // String stud1_name;
        // System.out.print("Enter Student Full Name: ");
        // stud1_name = sc.nextLine();

        // System.out.print("\nEnter Student Registration Number: ");
        // String stud1_regNo = sc.nextLine();


        System.out.println("********STUDENT 1*********** ");
        System.out.print("Enter Registration Number: ");
        String regNo = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Object Oriented Programming: ");
        int oop = scanner.nextInt();
        System.out.print("Enter Computer Networks: ");
        int cn = scanner.nextInt();
        System.out.print("Enter Computer Graphics: ");
        int cg = scanner.nextInt();
        System.out.print("Enter Vector Analysis: ");
        int va = scanner.nextInt();
        System.out.print("Enter Knowledge Representation and Reasoning: ");
        int krr = scanner.nextInt();
        System.out.print("Enter Communication Skills: African Technology: ");
        int csa = scanner.nextInt();
        System.out.print("Enter Internet Application Programming: ");
        int iap = scanner.nextInt();

        double sum = oop + cn + cg + va + krr + csa + iap;
        double ave = sum / 7.0;

        System.out.println("\n********STUDENT 2*********** ");
        System.out.print("Enter Registration Number: ");
        String regNo1 = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter Object Oriented Programming: ");
        int oop1 = scanner.nextInt();
        System.out.print("Enter Computer Networks: ");
        int cn1 = scanner.nextInt();
        System.out.print("Enter Computer Graphics: ");
        int cg1 = scanner.nextInt();
        System.out.print("Enter Vector Analysis: ");
        int va1 = scanner.nextInt();
        System.out.print("Enter Knowledge Representation and Reasoning: ");
        int krr1 = scanner.nextInt();
        System.out.print("Enter Communication Skills: African Technology: ");
        int csa1 = scanner.nextInt();
        System.out.print("Enter Internet Application Programming: ");
        int iap1 = scanner.nextInt();


        double sum1 = oop1 + cn1 + cg1 + va1 + krr1 + csa1 + iap1;
        double ave1 = sum1 / 7.0;

        System.out.println("\n2STUDENT 3 ");
        System.out.print("Enter Registration Number: ");
        String regNo2 = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name2 = scanner.nextLine();
        System.out.print("Enter Object Oriented Programming: ");
        int oop2 = scanner.nextInt();
        System.out.print("Enter Computer Networks: ");
        int cn2 = scanner.nextInt();
        System.out.print("Enter Computer Graphics: ");
        int cg2 = scanner.nextInt();
        System.out.print("Enter Vector Analysis: ");
        int va2 = scanner.nextInt();
        System.out.print("Enter Knowledge Representation and Reasoning: ");
        int krr2 = scanner.nextInt();
        System.out.print("Enter Communication Skills: African Technology: ");
        int csa2 = scanner.nextInt();
        System.out.print("Enter Internet Application Programming: ");
        int iap2 = scanner.nextInt();


        double sum2 = oop2 + cn2 + cg2 + va2 + krr2 + csa2 + iap2;
        double ave2 = sum2 / 7.0;

        System.out.println("\n2STUDENT 4 ");
        System.out.print("Enter Registration Number: ");
        String regNo3 = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name3 = scanner.nextLine();
        System.out.print("Enter Object Oriented Programming: ");
        int oop3 = scanner.nextInt();
        System.out.print("Enter Computer Networks: ");
        int cn3 = scanner.nextInt();
        System.out.print("Enter Computer Graphics: ");
        int cg3 = scanner.nextInt();
        System.out.print("Enter Vector Analysis: ");
        int va3 = scanner.nextInt();
        System.out.print("Enter Knowledge Representation and Reasoning: ");
        int krr3 = scanner.nextInt();
        System.out.print("Enter Communication Skills: African Technology: ");
        int csa3 = scanner.nextInt();
        System.out.print("Enter Internet Application Programming: ");
        int iap3 = scanner.nextInt();


        double sum3 = oop3 + cn3 + cg3 + va3 + krr3 + csa3 + iap3;
        double ave3 = sum3 / 7.0;

        System.out.println("\n2STUDENT 5 ");
        System.out.print("Enter Registration Number: ");
        String regNo4 = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name4 = scanner.nextLine();
        System.out.print("Enter Object Oriented Programming: ");
        int oop4 = scanner.nextInt();
        System.out.print("Enter Computer Networks: ");
        int cn4 = scanner.nextInt();
        System.out.print("Enter Computer Graphics: ");
        int cg4 = scanner.nextInt();
        System.out.print("Enter Vector Analysis: ");
        int va4 = scanner.nextInt();
        System.out.print("Enter Knowledge Representation and Reasoning: ");
        int krr4 = scanner.nextInt();
        System.out.print("Enter Communication Skills: African Technology: ");
        int csa4 = scanner.nextInt();
        System.out.print("Enter Internet Application Programming: ");
        int iap4 = scanner.nextInt();


        double sum4 = oop4 + cn4 + cg4 + va4 + krr4 + csa4 + iap4;
        double ave4 = sum4 / 7.0;




        System.out.println("\nReg No.            || Full Name             || CCS 2207  || SMA 2215  || CCS 2208  || CCS 2209  || CCS 2210  || CCS 2211  || IGS 2202  || TOTAL  || AVERAGE  ||");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(regNo+"  ||" +name+"||" + oop + "         ||" + cn + "         ||" + cg + "         ||" + va + "         ||" + krr + "         ||" + csa + "         ||" + iap + "         ||" + sum + "     ||" + ave );
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(regNo1+"  ||" +name1+"||" + oop1 + "         ||" + cn1 + "         ||" + cg1 + "         ||" + va1 + "         ||" + krr1 + "         ||" + csa1 + "         ||" + iap1 + "         ||" + sum1 + "     ||" + ave1 );
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(regNo2+"  ||" +name2+"||" + oop2 + "         ||" + cn2 + "         ||" + cg2 + "         ||" + va2 + "         ||" + krr2 + "         ||" + csa2 + "         ||" + iap2 + "         ||" + sum2 + "     ||" + ave2 );
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(regNo3+"  ||" +name3+"||" + oop3 + "         ||" + cn3 + "         ||" + cg3 + "         ||" + va3 + "         ||" + krr3 + "         ||" + csa3 + "         ||" + iap3 + "         ||" + sum3 + "     ||" + ave3 );
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println(regNo4+"  ||" +name4+"||" + oop4 + "         ||" + cn4 + "         ||" + cg4 + "         ||" + va4 + "         ||" + krr4 + "         ||" + csa4 + "         ||" + iap4 + "         ||" + sum4 + "     ||" + ave4 );
    
    }
}