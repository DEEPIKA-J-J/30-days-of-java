class Billing{
    static void generatebill(double price, int quantity){
        System.out.println("Subtotal:"+(price*quantity));

    }

    // 2: return subtoal
    static double generatebill(int quantity, double price){
        return quantity*price;
    }
     static double generatebill(double price){
        return price/100 *12;

     }
    public static void main(String args[]){
        generatebill(35.5,5);
        System.out.println("Subtotal:"+generatebill(5,35.5));
        System.out.println("Tax amount:"+generatebill(35.5));
    }
}