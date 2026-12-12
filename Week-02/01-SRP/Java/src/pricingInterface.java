import java.util.HashMap;
import java.util.Map;

@FunctionalInterface
interface Policy{
    int price(int fee);
}

class Pricing{
    private final Map<String, Policy> plans = new HashMap<>();

    void register(String plan, Policy rule){
        plans.put(plan, rule);
    }
}