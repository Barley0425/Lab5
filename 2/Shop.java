
import java.util.ArrayList;
import java.util.List;

class Item {
    private final String name;
    private final double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Bill {
    // два параллельных списка: товары и количество
    protected List<Item> items = new ArrayList<>();
    protected List<Integer> counts = new ArrayList<>();

    public void addItem(Item item, int quantity) {
        // проверяем, есть ли уже такой товар
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equals(item.getName())) {
                counts.set(i, counts.get(i) + quantity);
                return;
            }
        }
        // если товара нет — добавляем новый
        items.add(item);
        counts.add(quantity);
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total += items.get(i).getPrice() * counts.get(i);
        }
        return total;
    }
}

class DiscountBill extends Bill {
    private final double discount; // процент скидки

    public DiscountBill(double discount) {
        this.discount = discount;
    }

    public double getDiscountPercent() {
        return discount;
    }

    public double getDiscountAmount() {
        double total = super.getTotal(); //используем родительский getTotal, потому что потом Override сделает для DiscountBill свою версию
        return total * (discount / 100.0);
    }

    @Override
    public double getTotal() {
        double total = super.getTotal();
        double discountValue = getDiscountAmount();
        return total - discountValue;
    }
}

public class Shop {
    public static void main(String[] args) {
        Item apple = new Item("Apple", 10);
        Item banana = new Item("Banana", 15);

        Bill bill = new Bill();
        bill.addItem(apple, 3);
        bill.addItem(banana, 2);
        bill.addItem(apple, 1); // добавим еще одно яблоко
        System.out.println("Regular bill: " + bill.getTotal());

        DiscountBill discountBill = new DiscountBill(10); // скидка 10%
        discountBill.addItem(apple, 3);
        discountBill.addItem(banana, 2);
        System.out.println("Bill without sale: " + (discountBill.getTotal() + discountBill.getDiscountAmount()));
        System.out.println("Sale: " + discountBill.getDiscountAmount());
        System.out.println("Bill with sale: " + discountBill.getTotal());
    }
}