package lab;

@FunctionalInterface
interface Policy {
    int price(int fee);
}
