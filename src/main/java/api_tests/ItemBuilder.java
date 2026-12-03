package api_tests;


public class ItemBuilder {

    private final Item item;

    public ItemBuilder() {
        this.item = new Item();
    }

    public ItemBuilder setName(String name) {
        item.setName(name);
        return this;
    }

    public ItemBuilder setPrice(Double price) {
        item.setPrice(price);
        return this;
    }

    public Item build() {
        return item;
    }

}
