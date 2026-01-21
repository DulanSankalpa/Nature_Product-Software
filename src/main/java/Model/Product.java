package Model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Product {
    private int id;
    private String name;
    private int qty;
    private String Shopname;
    private String date;

    public Product(String name, int qty, String shopname, String date) {
        this.name = name;
        this.qty = qty;
        Shopname = shopname;
        this.date = date;
    }
}
