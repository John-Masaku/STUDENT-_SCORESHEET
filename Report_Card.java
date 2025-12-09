import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Schoolname, Teachername, grade, Year;
        System.out.println("Enter School Name : ");
        Schoolname = input.nextLine();

        System.out.println("Enter Teacher Name: ");
        Teachername = input.nextLine();

        System.out.println("Enter Grade : ");
        grade = input.nextLine();

        System.out.println("Enter Year : ");
        Year = input.nextLine();

        float totalEng = 0, totalMath = 0, totalHist = 0, totalGeo = 0, totalSci = 0, totalProg = 0, totalTotal = 0;
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        String[] Names = new String[15];
        float[] Math = new float[15];
        float[] English = new float[15];
        float[] History = new float[15];
        float[] Geography = new float[15];
        float[] Programming = new float[15];
        float[] Science = new float[15];
        float[] Total = new float[15];
        String[] Rank = new String[15];


        for (int index = 0; index < 15; index++) {
            Scanner sn = new Scanner(System.in);
            System.out.println("Enter Student's Names : ");
            Names[index] = sn.nextLine();
            System.out.println("Enter Student's English : ");
            English[index] = sn.nextFloat();
            System.out.println("Enter Student's maths Score : ");
            Math[index] = sn.nextFloat();
            System.out.println("Enter Student's History : ");
            History[index] = sn.nextFloat();
            System.out.println("Enter Student's Geography : ");
            Geography[index] = sn.nextFloat();
            System.out.println("Enter Student's Science : ");
            Science[index] = sn.nextFloat();
            System.out.println("Enter Student's Programming : ");
            Programming[index] = sn.nextFloat();
            Total[index] = English[index] + Math[index] + Science[index] + History[index] + Geography[index] + Programming[index];

            if (Total[index] >= 540) {
                Rank[index] = "A";
                countA++;
            } else if ( Total[index]>=480.0) {
                Rank[index] = "B";
                countB++;
            } else if ( Total[index]>=420) {
                Rank[index] = "C";
                countC++;
            } else if (Total[index]>=360) {
                Rank[index] = "D";
                countD++;
            } else {
                Rank[index] = "F";
                countF++;
            }
            totalEng += English[index];
            totalMath += Math[index];
            totalHist += History[index];
            totalGeo += Geography[index];
            totalSci += Science[index];
            totalProg += Programming[index];
            totalTotal += Total[index];
        }
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\tSchool Name: " + Schoolname);
        System.out.println("\t\t\t\t\t\t\t\tTeacher: " + Teachername);
        System.out.println("\t\t\t\t\t\t\t\t Grade : " + grade);
        System.out.println("\t\t\t\t\t\t\t\t  Year : " + Year);
        System.out.println("=========================================================================================================");
        System.out.printf("%-20s %-10s %-10s %-10s %-12s %-10s %-15s %-10s %-5s\n",
                "Student Name", "English", "Math", "History", "Geography",
                "Science", "Programming", "Total", "Rank");
        System.out.println("==========================================================================================================");
        for (int index = 0; index < 15; index++) {
            System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-12.2f %-10.2f %-15.2f %-10.2f %-5s\n",
                    Names[index], English[index], Math[index], History[index],Geography[index], Science[index], Programming[index],Total[index], Rank[index]);
        }
        System.out.println("------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-12.2f %-10.2f %-15.2f %-10.2f\n",
                " ",totalEng, totalMath, totalHist, totalGeo, totalSci, totalProg, totalTotal);
        System.out.println("------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-12.2f %-10.2f %-15.2f %-10.2f\n",
                " ",totalEng/15, totalMath/15, totalHist/15, totalGeo/15,totalSci/15, totalProg/15, totalTotal/15);

        System.out.println("==========================================================================================================");
        System.out.println("\t\t\t\t\tRanks\tA's: " + countA + "   B's: " + countB + "   C's: " + countC +
                "   D's: " + countD + "   F's: " + countF);


        }
    }

