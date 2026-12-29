import java.util.*;

public class TopologicalSortKahn { // BFS

    public static List<String> topologicalSort(
            Map<String, List<String>> adj) {

        // إنشاء قائمة بكل العقد، بما فيها العقد التي تظهر كوجهة فقط
        Set<String> vertices = new LinkedHashSet<>(adj.keySet());
        for (List<String> neighbors : adj.values()) {
            vertices.addAll(neighbors);
        }

        // حساب درجة الدخول لكل عقدة
        Map<String, Integer> inDegree = new LinkedHashMap<>();
        for (String vertex : vertices) {
            inDegree.put(vertex, 0);
        }

        for (List<String> neighbors : adj.values()) {
            for (String neighbor : neighbors) {
                inDegree.put(neighbor, inDegree.get(neighbor) + 1);
            }
        }

        // إضافة العقد ذات درجة الدخول صفر إلى الطابور
        Queue<String> queue = new LinkedList<>();
        for (String vertex : vertices) {
            if (inDegree.get(vertex) == 0) {
                queue.offer(vertex);
            }
        }

        // تنفيذ خوارزمية Kahn
        List<String> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);

            for (String neighbor : adj.getOrDefault(
                    current, Collections.emptyList())) {
                int newDegree = inDegree.get(neighbor) - 1;
                inDegree.put(neighbor, newDegree);

                if (newDegree == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // إذا لم تُعالج جميع العقد، فالرسم يحتوي على دورة
        if (result.size() != vertices.size()) {
            System.out.println("لا يوجد ترتيب طوبولوجي: الرسم يحتوي على دورة.");
            return Collections.emptyList();
        }

        return result;
    }

    public static void main(String[] args) {
        Map<String, List<String>> adj = new LinkedHashMap<>();

        adj.put("A", Arrays.asList("C"));
        adj.put("B", Arrays.asList("C", "D"));
        adj.put("C", Arrays.asList("E"));
        adj.put("D", Arrays.asList("E"));
        adj.put("E", Collections.emptyList());

        List<String> order = topologicalSort(adj);

        if (!order.isEmpty()) {
            System.out.println("الترتيب الطوبولوجي (Kahn): " + order);
        }
    }
}
