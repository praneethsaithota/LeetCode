class Cashier {
    final int cus,s,dis;
    int curr=1;
    Map<Integer,Integer> h = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.cus=n;
        this.s=products.length;
        this.dis=discount;
        for(int i=0;i<s;i++){
            h.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double d=0;
        if(curr%cus==0) d=(double) dis/100;
        curr++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=amount[i] * h.get(product[i]);
        }
        bill=bill-bill*d;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */