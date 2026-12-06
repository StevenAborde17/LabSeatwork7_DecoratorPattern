public class Brewtiful {
    public static void main(String[] args) {
        // Order 1: Regular Black Coffee
        Coffee blackCoffee = new BlackCoffee();
        System.out.println("Order 1: " + blackCoffee.getDescription() + " | Cost: ₱" + String.format("%.2f", blackCoffee.getCost()));

        // Order 2: Black Coffee with Milk
        Coffee coffeeWithMilk = new Milk(new BlackCoffee());
        System.out.println("Order 2: " + coffeeWithMilk.getDescription() + " | Cost: ₱" + String.format("%.2f", coffeeWithMilk.getCost()));

        // Order 3: Black Coffee with Caramel Syrup
        Coffee coffeeWithCaramelSyrup = new CaramelSyrup(new BlackCoffee());
        System.out.println("Order 3: " + coffeeWithCaramelSyrup.getDescription() + " | Cost: ₱" + String.format("%.2f", coffeeWithCaramelSyrup.getCost()));
        
        // Order 4: Black Coffee with Milk and Caramel Syrup
        Coffee coffeeWithMilkAndCaramel = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println("Order 4: " + coffeeWithMilkAndCaramel.getDescription() + " | Cost: ₱" + String.format("%.2f", coffeeWithMilkAndCaramel.getCost()));

        // Order 5: Black Coffee with Double Milk
        Coffee coffeeWithDoubleMilk = new Milk(new Milk(new BlackCoffee()));
        System.out.println("Order 5: " + coffeeWithDoubleMilk.getDescription() + " | Cost: " + String.format("%.2f", coffeeWithDoubleMilk.getCost()));

        // Order 6: Black Coffee with Double Caramel Syrup
        Coffee coffeeWithDoubleCaramel = new CaramelSyrup(new CaramelSyrup(new BlackCoffee()));
        System.out.println("Order 5: " + coffeeWithDoubleCaramel.getDescription() + " | Cost: " + String.format("%.2f", coffeeWithDoubleCaramel.getCost()));
    }
}