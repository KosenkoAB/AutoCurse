package api_tests;


import lombok.Data;

@Data
public class Item {
    String name;
    Double price;


    public static ItemBuilder builder(){
        return new ItemBuilder();
    }
}
