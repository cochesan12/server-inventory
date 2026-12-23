import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Inventory {
    static final Path FILE = Path.of("inventario.tsv");
    static final String[] FIELDS = {"Nombre", "CPU", "RAM", "Discos", "SO", "Ubicación"};

    public static void main(String[] args) throws IOException {
        Map<String, String[]> db = new TreeMap<>();
        if (Files.exists(FILE))
            for (String row : Files.readAllLines(FILE)) {
                String[] f = row.split("\t", -1);
                if (f.length == FIELDS.length) db.put(f[0], f);
            }
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("\n1 Registrar/editar  2 Buscar  3 Eliminar  0 Salir: ");
            if (!in.hasNextLine()) return;
            switch (in.nextLine().trim()) {
                case "1" -> {
                    String[] f = new String[FIELDS.length];
                    for (int i = 0; i < f.length; i++) f[i] = ask(in, FIELDS[i]);
                    if (f[0].isEmpty()) System.out.println("El nombre es obligatorio");
                    else db.put(f[0], f);
                }
                case "2" -> {
                    String q = ask(in, "Texto (vacío = todos)").toLowerCase();
                    for (String[] f : db.values())
                        if (String.join(" | ", f).toLowerCase().contains(q)) System.out.println(String.join(" | ", f));
                }
                case "3" -> System.out.println(db.remove(ask(in, "Nombre")) != null ? "Eliminado" : "No existe");
                case "0" -> { return; }
                default -> System.out.println("Opción inválida");
            }
            Files.write(FILE, db.values().stream().map(f -> String.join("\t", f)).toList());
        }
    }

    static String ask(Scanner in, String label) {
        System.out.print(label + ": ");
        return in.hasNextLine() ? in.nextLine().replace('\t', ' ').trim() : "";
    }
}
