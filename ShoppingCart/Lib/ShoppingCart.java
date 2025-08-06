package Lib;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<CartItem> items;
    private PricingService pricingService;
    private ProductCatalog productCatalog;

    public ShoppingCart(PricingService pricingService, ProductCatalog productCatalog){
        this.pricingService = pricingService;
        this.productCatalog = productCatalog;
        this.items = new ArrayList<>();
        checkRep();
    }
    public void addItem(String productId, int quantity){
        if(quantity <= 0) return;
        Product product = productCatalog.findById(productId);
        if (product == null) return;

        for (CartItem item : items){
            if (item.getProduct().getProductId().equals(productId)) {
                item.increasesQuantity(quantity);
                checkRep();
                return;
            }
        }
        items.add(new CartItem(product, quantity));
        checkRep();
    }
    public void removeItem(String productId){
        items.removeIf(item -> item.getProduct().getProductId().equals(productId));
    }
    public void clearCart() {
        items.clear();
        checkRep();
    }
    public double getTotalPrice(){
        double total =0 ;
        for (CartItem item : items){
            total +=pricingService.calculateItemPrice(item);
        }
        return total;
    }
    public int getItemCount() {
        return items.size();
    }

    public void checkRep(){
        assert items != null : "items ต้องไม่เป็น null";

        for(int i=0; i < items.size(); i++){
            for (int j=i+1; j<items.size(); j++){
                assert !items.get(i).getProduct().getProductId().equals(items.get(j).getProduct().getProductId()) : "Product ซ้ำกันใน CartItem!";
            }
        }
    }
}