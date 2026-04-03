class Item {
    int weight;
    int value;

    Item(int w, int v) {
        weight = w;
        value = v;
    }
}

public class f {

    public static void main(String[] args) {

        Item items[] = {
            new Item(10, 60),
            new Item(20, 100),
            new Item(30, 120)
        };

        int capacity = 50;

        

        double totalValue = 0.0;

        for(int i = 0; i < items.length; i++) {

            if(capacity >= items[i].weight) {
                capacity -= items[i].weight;
                totalValue += items[i].value;
            }
            else {
                
                break;
            }
        }

        System.out.println("Maximum Value = " + totalValue);
    }
}