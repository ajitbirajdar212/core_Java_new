package FlowControlStatements;


public class SwitchCaseMonth {
    public static void main(String[] args) {


    int Month = 5;
    String MonthName;
    switch (Month) {
        case 1:
        System.out.println("january");
        break;
        case 2:
        System.out.println("February");
        break;
        case 3:
        System.out.println("March");
        break;
        case 4:
        System.out.println("April");
        break;
        case 5:
        System.out.println("May");
        break;
        case 6:
        System.out.println("June");
        break;
        case 7:
        System.out.println("july");
        break;
        case 8:
        System.out.println("August");
        break;
        case 9:
        System.out.println("September");
        break;
        case 10:
        System.out.println("Octomber");
        break;
        case 11:
        System.out.println("November");
        break;
        case 12:
        System.out.println("December");
        break;

        default:
            MonthName = "InvalidMonth";
        }
        System.out.println("Month is" +Month);

    }
}
