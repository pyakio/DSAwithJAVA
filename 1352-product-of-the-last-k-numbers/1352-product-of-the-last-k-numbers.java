class ProductOfNumbers {
    List<Integer> pre_prod;

    public ProductOfNumbers() {
        pre_prod = new ArrayList<>();
        pre_prod.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            pre_prod = new ArrayList<>();
            pre_prod.add(1);
        } else {
            pre_prod.add(pre_prod.get(pre_prod.size() - 1) * num);
        }
    }

    public int getProduct(int k) {
        int n = pre_prod.size();

        if (k >= n) {
            return 0;
        }
        
        return pre_prod.get(n - 1) / pre_prod.get(n - k - 1);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */