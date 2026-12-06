import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class BranchRouteGraph {

    private static final Graph GRAPH = createDefaultGraph();

    public static void run(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\nRUTE DISTRIBUSI ANTAR-CABANG");
            System.out.println("1. Tampilkan Peta Cabang & Jalur Distribusi");
            System.out.println("2. Tambah Jalur Antar-Cabang");
            System.out.println("3. Hitung Rute Optimal (MST Kruskal)");
            System.out.println("4. Cek Keterhubungan Jalur Cabang (BFS/DFS)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    showGraph();
                    break;
                case "2":
                    addRoute(scanner);
                    break;
                case "3":
                    showMinimumSpanningTree();
                    break;
                case "4":
                    checkConnection(scanner);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }
        }
    }

    private static Graph createDefaultGraph() {
        Graph graph = new Graph();
        graph.addRoute("Jakarta", "Bandung", 150);
        graph.addRoute("Jakarta", "Semarang", 450);
        graph.addRoute("Bandung", "Yogyakarta", 390);
        graph.addRoute("Semarang", "Yogyakarta", 130);
        graph.addRoute("Semarang", "Surabaya", 350);
        graph.addRoute("Yogyakarta", "Surabaya", 330);
        graph.addRoute("Bandung", "Surabaya", 700);
        return graph;
    }

    private static void showGraph() {
        System.out.println("\nCabang terdaftar: " + GRAPH.branches.size());
        if (GRAPH.branches.isEmpty()) {
            System.out.println("Belum ada cabang atau jalur.");
            return;
        }

        for (Branch branch : GRAPH.branches.values()) {
            System.out.println("- " + branch.name);
        }

        System.out.println("Jalur distribusi:");
        List<Branch> branches = new ArrayList<>(GRAPH.branches.values());
        boolean hasRoute = false;
        for (int i = 0; i < branches.size(); i++) {
            Branch from = branches.get(i);
            for (int j = i + 1; j < branches.size(); j++) {
                Branch to = branches.get(j);
                Integer distance = from.neighbors.get(to.key);
                if (distance != null) {
                    System.out.println("- " + from.name + " <-> " + to.name + ": " + distance + " km");
                    hasRoute = true;
                }
            }
        }
        if (!hasRoute) {
            System.out.println("Belum ada jalur distribusi.");
        }
    }

    private static void addRoute(Scanner scanner) {
        String from = readBranchName(scanner, "Nama cabang asal: ");
        String to = readBranchName(scanner, "Nama cabang tujuan: ");
        if (from.equalsIgnoreCase(to)) {
            System.out.println("[!] Cabang asal dan tujuan harus berbeda.");
            return;
        }

        int distance = readPositiveInteger(scanner, "Jarak (km, bilangan positif): ");
        boolean updated = GRAPH.addRoute(from, to, distance);
        if (updated) {
            System.out.println("[i] Jalur sudah ada; jaraknya diperbarui menjadi " + distance + " km.");
        } else {
            Branch fromBranch = GRAPH.findBranch(from);
            Branch toBranch = GRAPH.findBranch(to);
            System.out.println("[+] Jalur " + fromBranch.name + " <-> " + toBranch.name
                    + " ditambahkan (" + distance + " km).");
        }
    }

    private static void showMinimumSpanningTree() {
        List<Edge> edges = GRAPH.getEdges();
        List<String> branchKeys = new ArrayList<>(GRAPH.branches.keySet());
        Map<String, Integer> indexes = new HashMap<>();
        for (int i = 0; i < branchKeys.size(); i++) {
            indexes.put(branchKeys.get(i), i);
        }

        Collections.sort(edges, Comparator.comparingInt((Edge edge) -> edge.distance)
                .thenComparing(edge -> GRAPH.branches.get(edge.from).name)
                .thenComparing(edge -> GRAPH.branches.get(edge.to).name));

        DisjointSet sets = new DisjointSet(branchKeys.size());
        List<Edge> selected = new ArrayList<>();
        long totalDistance = 0;
        for (Edge edge : edges) {
            if (sets.union(indexes.get(edge.from), indexes.get(edge.to))) {
                selected.add(edge);
                totalDistance += edge.distance;
            }
        }

        System.out.println("\nRUTE OPTIMAL (Kruskal)");
        if (branchKeys.isEmpty()) {
            System.out.println("Belum ada cabang yang terdaftar.");
            return;
        }
        if (branchKeys.size() == 1) {
            System.out.println("Hanya ada satu cabang; tidak diperlukan jalur penghubung (total 0 km).");
            return;
        }
        if (selected.size() != branchKeys.size() - 1) {
            System.out.println("[!] Graf tidak terhubung, sehingga MST untuk semua cabang tidak tersedia.");
            System.out.println("Forest minimum yang menghubungkan setiap komponen:");
        }
        for (Edge edge : selected) {
            System.out.println("- " + GRAPH.branches.get(edge.from).name + " <-> "
                    + GRAPH.branches.get(edge.to).name + ": " + edge.distance + " km");
        }
        System.out.println("Total jarak " + (selected.size() == branchKeys.size() - 1 ? "MST" : "forest")
                + ": " + totalDistance + " km");
    }

    private static void checkConnection(Scanner scanner) {
        String fromName = readBranchName(scanner, "Nama cabang asal: ");
        String toName = readBranchName(scanner, "Nama cabang tujuan: ");
        Branch from = GRAPH.findBranch(fromName);
        Branch to = GRAPH.findBranch(toName);
        if (from == null || to == null) {
            String missing = from == null ? fromName : toName;
            System.out.println("[!] Cabang \"" + missing + "\" belum terdaftar. Tambahkan jalur terlebih dahulu.");
            return;
        }

        String method;
        while (true) {
            System.out.println("Pilih metode pencarian:");
            System.out.println("1. BFS");
            System.out.println("2. DFS");
            System.out.print("Pilihan: ");
            method = scanner.nextLine().trim();
            if (method.equals("1") || method.equals("2")) {
                break;
            }
            System.out.println("[!] Pilihan harus 1 (BFS) atau 2 (DFS).");
        }

        List<String> path = GRAPH.findPath(from.key, to.key, method.equals("1"));
        if (path == null) {
            System.out.println("[!] Tidak ada jalur dari " + from.name + " ke " + to.name + ".");
            return;
        }

        String algorithm = method.equals("1") ? "BFS" : "DFS";
        System.out.println("[+] Terhubung menggunakan " + algorithm + ".");
        System.out.print("Jalur: ");
        long distance = 0;
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                String previous = path.get(i - 1);
                String current = path.get(i);
                distance += GRAPH.branches.get(previous).neighbors.get(current);
                System.out.print(" -> ");
            }
            System.out.print(GRAPH.branches.get(path.get(i)).name);
        }
        System.out.println("\nJarak pada jalur yang ditemukan: " + distance + " km");
    }

    private static String readBranchName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("[!] Nama cabang tidak boleh kosong.");
        }
    }

    private static int readPositiveInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {

            }
            System.out.println("[!] Masukkan jarak berupa bilangan bulat positif.");
        }
    }

    private static class Graph {
        private final LinkedHashMap<String, Branch> branches = new LinkedHashMap<>();

        private boolean addRoute(String fromName, String toName, int distance) {
            String fromKey = normalize(fromName);
            String toKey = normalize(toName);
            if (fromKey.equals(toKey)) {
                throw new IllegalArgumentException("Cabang asal dan tujuan harus berbeda.");
            }
            Branch from = branches.get(fromKey);
            Branch to = branches.get(toKey);
            if (from == null) {
                from = new Branch(fromKey, fromName.trim());
                branches.put(fromKey, from);
            }
            if (to == null) {
                to = new Branch(toKey, toName.trim());
                branches.put(toKey, to);
            }

            boolean updated = from.neighbors.containsKey(toKey);
            from.neighbors.put(toKey, distance);
            to.neighbors.put(fromKey, distance);
            return updated;
        }

        private Branch findBranch(String name) {
            return branches.get(normalize(name));
        }

        private List<Edge> getEdges() {
            List<Edge> edges = new ArrayList<>();
            List<Branch> branchList = new ArrayList<>(branches.values());
            for (int i = 0; i < branchList.size(); i++) {
                Branch from = branchList.get(i);
                for (int j = i + 1; j < branchList.size(); j++) {
                    Branch to = branchList.get(j);
                    Integer distance = from.neighbors.get(to.key);
                    if (distance != null) {
                        edges.add(new Edge(from.key, to.key, distance));
                    }
                }
            }
            return edges;
        }

        private List<String> findPath(String start, String destination, boolean breadthFirst) {
            return breadthFirst ? findPathBfs(start, destination) : findPathDfs(start, destination);
        }

        private List<String> findPathBfs(String start, String destination) {
            ArrayDeque<String> queue = new ArrayDeque<>();
            Set<String> visited = new HashSet<>();
            Map<String, String> previous = new HashMap<>();
            queue.addLast(start);
            visited.add(start);

            while (!queue.isEmpty()) {
                String current = queue.removeFirst();
                if (current.equals(destination)) {
                    return reconstructPath(destination, previous);
                }

                for (String neighbor : branches.get(current).neighbors.keySet()) {
                    if (visited.add(neighbor)) {
                        previous.put(neighbor, current);
                        queue.addLast(neighbor);
                    }
                }
            }
            return null;
        }

        private List<String> findPathDfs(String start, String destination) {
            // Track parent alongside each node and mark visited on pop so DFS explores deep branches first.
            ArrayDeque<String[]> stack = new ArrayDeque<>();
            Set<String> visited = new HashSet<>();
            Map<String, String> previous = new HashMap<>();
            stack.push(new String[] { start, null });

            while (!stack.isEmpty()) {
                String[] entry = stack.pop();
                String current = entry[0];
                String parent = entry[1];
                if (!visited.add(current)) {
                    continue;
                }
                if (parent != null) {
                    previous.put(current, parent);
                }
                if (current.equals(destination)) {
                    return reconstructPath(destination, previous);
                }

                List<String> neighbors = new ArrayList<>(branches.get(current).neighbors.keySet());
                Collections.reverse(neighbors);
                for (String neighbor : neighbors) {
                    if (!visited.contains(neighbor)) {
                        stack.push(new String[] { neighbor, current });
                    }
                }
            }
            return null;
        }

        private List<String> reconstructPath(String destination, Map<String, String> previous) {
            List<String> path = new ArrayList<>();
            for (String current = destination; current != null; current = previous.get(current)) {
                path.add(current);
            }
            Collections.reverse(path);
            return path;
        }

        private static String normalize(String name) {
            return name.trim().toLowerCase(Locale.ROOT);
        }
    }

    private static class Branch {
        private final String key;
        private final String name;
        private final LinkedHashMap<String, Integer> neighbors = new LinkedHashMap<>();

        private Branch(String key, String name) {
            this.key = key;
            this.name = name;
        }
    }

    private static class Edge {
        private final String from;
        private final String to;
        private final int distance;

        private Edge(String from, String to, int distance) {
            this.from = from;
            this.to = to;
            this.distance = distance;
        }
    }

    private static class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        private DisjointSet(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        private int find(int value) {
            if (parent[value] != value) {
                parent[value] = find(parent[value]);
            }
            return parent[value];
        }

        private boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return false;
            }
            if (rank[firstRoot] < rank[secondRoot]) {
                parent[firstRoot] = secondRoot;
            } else if (rank[firstRoot] > rank[secondRoot]) {
                parent[secondRoot] = firstRoot;
            } else {
                parent[secondRoot] = firstRoot;
                rank[firstRoot]++;
            }
            return true;
        }
    }


    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }
}
