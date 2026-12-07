package semester1.practice11.homework;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
public class Task3ListHierarchyAndSafeIterator {
    public static void demonstrateFailFastCrash(List<String> logs) {
        try {
            for (String log : logs) {
                if (log != null && log.contains("CORRUPTED")) {
                    logs.remove(log);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Помилка ConcurrentModificationException при видаленні в for-each");
        }
    }
    public static int purgeLogsByKeywordSafely(List<String> logs, String keyword) {
        int removed = 0;
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            String current = it.next();
            if (current == null || current.trim().isEmpty() || current.contains(keyword)) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public static void enrichCriticalLogsWithListIterator(List<String> logs) {
        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String s = listIt.next().trim();
            listIt.set(s);
            if (s.startsWith("ERROR:")) {
                listIt.add("[ALERT-TRIGGERED]");
            }
        }
    }
    public static List<String> collectReverseOrder(List<String> logs) {
        List<String> reversed = new ArrayList<>();
        ListIterator<String> listIt = logs.listIterator(logs.size());
        while (listIt.hasPrevious()) {
            reversed.add(listIt.previous());
        }
        return reversed;
    }
    public static void main(String[] args) {
        List<String> rawLogs = new ArrayList<>();
        rawLogs.add("INFO: Auth OK");
        rawLogs.add("CORRUPTED_PACKET_01");
        rawLogs.add("  ERROR: DB Timeout  ");
        rawLogs.add("DEBUG: Ping");
        rawLogs.add("CORRUPTED_PACKET_02");
        rawLogs.add(null);
        rawLogs.add("ERROR: Disk Full");
        rawLogs.add("INFO: Logout");
        System.out.println("Початковий список: " + rawLogs);
        demonstrateFailFastCrash(new ArrayList<>(rawLogs));
        List<String> arrayLogs = new ArrayList<>(rawLogs);
        int count1 = purgeLogsByKeywordSafely(arrayLogs, "CORRUPTED");
        System.out.println("Видалено з ArrayList: " + count1);
        enrichCriticalLogsWithListIterator(arrayLogs);
        System.out.println("ArrayList після обробки: " + arrayLogs);
        List<String> linkedLogs = new LinkedList<>(rawLogs);
        int count2 = purgeLogsByKeywordSafely(linkedLogs, "CORRUPTED");
        System.out.println("Видалено з LinkedList: " + count2);
        enrichCriticalLogsWithListIterator(linkedLogs);
        System.out.println("LinkedList після обробки: " + linkedLogs);
        System.out.println("Списки однакові: " + arrayLogs.equals(linkedLogs));
        System.out.println("У зворотному порядку: " + collectReverseOrder(arrayLogs));
    }
}
