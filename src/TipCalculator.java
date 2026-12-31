//Making a tip calculator class to calc the tip ad return true if the bill is over $0
public class TipCalculator{
    public static double calculateTip(double bill, int percent){
        double tip; //this will hold the tip
        tip = bill * (percent / 100.0);
        return tip;
    }
    public static boolean isValidBill(double bill) {
        return bill > 0;
    }

    public static void main(String[] args){
        double bill = 50.2;
        if(isValidBill(bill)){
            System.out.println(bill);
            int[] perc = {15,20,25};
            for(int p : perc){
                double tip = calculateTip(bill,p);
                System.out.println("Percent: " + p);
                System.out.println("Tip: " + tip);
                System.out.println("Total: " + (bill + tip));
            }
        }
        else{
            System.out.println("Invalid Bill");
        }
    }
}
