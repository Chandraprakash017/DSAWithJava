class Cashier {
private:
    int n;
    int discount;
    int customerCount;
    int priceMap[201];

public:
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = discount;
        this->customerCount = 0;
        for (int i = 0; i < 201; ++i) {
            priceMap[i] = 0;
        }
        for (size_t i = 0; i < products.size(); ++i) {
            priceMap[products[i]] = prices[i];
        }
    }
    
    double getBill(vector<int> product, vector<int> amount) {
        ++customerCount;
        long long bill = 0;
        for (size_t j = 0; j < product.size(); ++j) {
            bill += 1LL * priceMap[product[j]] * amount[j];
        }
        double total = static_cast<double>(bill);
        if (customerCount % n == 0) {
            total = total * (100.0 - discount) / 100.0;
        }
        return total;
    }
};

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier* obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj->getBill(product,amount);
 */