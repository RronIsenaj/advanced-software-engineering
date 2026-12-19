package lab;

import java.util.*;

class Pricing {
    private final Map<String, Policy> plans = new HashMap<>();

    void register(String plan, Policy rule) {
        plans.put(plan, rule);
    }

    int price(String plan, int fee) {
        Policy rule = plans.getOrDefault(plan, c -> c);
        return rule.price(fee);
    }
}
