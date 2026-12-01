class Cashier {
    int count = 0;
    int x;
    Map<Integer,Integer> mp;
    int dis;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        x = n;
        mp = new HashMap<>();
        dis=discount;
        for(int i = 0;i<products.length;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for(int i = 0;i<product.length;i++){
            bill+=mp.get(product[i])*amount[i];
        }
        if(count%x==0){
            bill=bill*(double)((100-dis)/100.00);
        }
        return bill;
    }
}