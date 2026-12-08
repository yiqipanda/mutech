import java.util.concurrent.atomic.AtomicLong;

public class InventoryRecord {
    private static final AtomicLong primary_key = new AtomicLong();

    private final long assigned_key;
    private final String store_name;
    private final String item_name;
    private final int count;

    public InventoryRecord(String store_name, String item_name, int count) {
        if (!validRecord(store_name, item_name, count)) {
            throw new IllegalArgumentException("Invalid inventory record");
        }

        this.store_name = store_name;
        this.item_name = item_name;
        this.count = count;
        this.assigned_key = primary_key.getAndIncrement();
    }

    public static boolean validRecord(String store_name, String item_name, int count) {
        return store_name != null
                && !store_name.trim().isEmpty()
                && item_name != null
                && !item_name.trim().isEmpty()
                && count >= 0;
    }

    public long getAssignedKey() { return assigned_key; }
    public String getStoreName() { return store_name; }
    public String getItemName() { return item_name; }
    public int getCount() { return count; }
}
