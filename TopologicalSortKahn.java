import java.util.*;
// Name : عبد المعين فرج المرامي
// ID : 3153018
public class TopologicalSortKahn { // BFS

    public static List<String> topologicalSort(
            Map<String, List<String>> adj) {

        // Collect every vertex in the graph.
        // Some vertices may appear only as neighbors, not as map keys.
        Set<String> vertices = new LinkedHashSet<>(adj.keySet());
        for (List<String> neighbors : adj.values()) {
            vertices.addAll(neighbors);
        }

        // Indegree = number of incoming edges to a vertex.
        // Kahn's algorithm starts by finding vertices with indegree 0:
        // they have no prerequisites and can be placed first.
        Map<String, Integer> inDegree = new LinkedHashMap<>();
        for (String vertex : vertices) {
            inDegree.put(vertex, 0);
        }

        // Count incoming edges.
        // For each edge u -> v, v's indegree increases by 1.
        for (List<String> neighbors : adj.values()) {
            for (String neighbor : neighbors) {
                inDegree.put(neighbor, inDegree.get(neighbor) + 1);
            }
        }

        // Add every vertex with no incoming edges to the queue.
        Queue<String> queue = new LinkedList<>();
        for (String vertex : vertices) {
            if (inDegree.get(vertex) == 0) {
                queue.offer(vertex);
            }
        }

        // This list will hold the topological ordering.
        List<String> result = new ArrayList<>();

        // Kahn's algorithm:
        // 1. Take a zero-indegree vertex from the queue.
        // 2. Add it to the ordering.
        // 3. Remove its outgoing edges by reducing its neighbors' indegrees.
        // 4. If a neighbor's indegree becomes 0, it is ready to be processed.
        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);

            // Process each outgoing edge: current -> neighbor.
            for (String neighbor : adj.getOrDefault(
                    current, Collections.emptyList())) {

                int newDegree = inDegree.get(neighbor) - 1;
                inDegree.put(neighbor, newDegree);

                // This neighbor has no remaining prerequisites.
                if (newDegree == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // If not all vertices were processed, some vertices are part of
        // a cycle (or depend on one). A graph with a cycle has no
        // topological ordering.
        if (result.size() != vertices.size()) {
            System.out.println(
                    "No topological ordering: the graph contains a cycle.");
            return Collections.emptyList();
        }

        return result;
    }

    public static void main(String[] args) {
        // Each map entry represents outgoing edges:
        // "CS101" -> ["CS201"] means CS101 is a prerequisite for CS201.
        Map<String, List<String>> adj = new LinkedHashMap<>();

        adj.put("CS101", Arrays.asList("CS201"));
        adj.put("CS102", Arrays.asList("CS201", "CS202"));
        adj.put("CS201", Arrays.asList("CS301"));
        adj.put("CS202", Arrays.asList("CS301"));
        adj.put("CS301", Collections.emptyList());

        List<String> order = topologicalSort(adj);

        if (!order.isEmpty()) {
            System.out.println("Topological order: " + order);
        }
    }
}
