class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> mp = new HashMap<>();
    int customerNumber = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerNumber += 1;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += mp.get(product[i]) * amount[i];
        }

        if (customerNumber == n) {
            customerNumber = 0;
            bill = bill * ((100 - discount) / 100.0); 
        }

        return bill;
    }
}
/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
