class Swtichcase{
    public static void main(String args[]) {
        // Swtichcase

        String day = "Monday";
        switch (day) {
            case "Monday" :
                System.out.println("Working day 1");
                break;
            case "Tuesday" :
                System.out.println("Working day 2");
                break;
            case "Wednesday" :
                System.out.println("Working day 3");
                break;
            case "Thursday" :
                System.out.println("Working day 4");
                break;
            case "Friday" :
                System.out.println("Working day 5");
                break;
            case "Saturday" :
                System.out.println("Working day 6");
                break;
            case "Sunday" :
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid Input");
                break;
        }
    }
}

    // Input Giviing usinf scanner

 public static void main(String args[]) {
        // Swtichcase    
        Scanner sc = new Scanner(System.in);
        String day = sc.next();
        switch (day) {
            case "Monday" :
                System.out.println("Working day 1");
                break;
            case "Tuesday" :
                System.out.println("Working day 2");
                break;
            case "Wednesday" :
                System.out.println("Working day 3");
                break;
            case "Thursday" :
                System.out.println("Working day 4");
                break;
            case "Friday" :
                System.out.println("Working day 5");
                break;
            case "Saturday" :
                System.out.println("Working day 6");
                break;
            case "Sunday" :
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid Input");
                break;
        }
    }
