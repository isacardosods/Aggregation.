package lutadores;

public class Main {
    static void main(String[] args) {
        Lutador l[] = new Lutador[6];

        l[0] = new Lutador("Marcao", "Sergipe", 18, 1.90f, 80.3f, 10, 1, 8);
        l[1] = new Lutador("Christian", "SP", 19, 1.70f, 69.3f, 10, 1, 8);
        l[2] = new Lutador("Renato", "Floripa", 23, 1.79f, 90.3f, 10, 1, 8);
        l[3] = new Lutador("Julio", "Amazonas", 30, 1.88f, 102.3f, 10, 1, 8);
        l[4] = new Lutador("Ronaldo", "Curitiba", 38, 1.78f, 85.3f, 10, 1, 8);
        l[5] = new Lutador("Zé", "Bahia", 25, 1.93f, 90.3f, 10, 1, 8);

        Luta f1 = new Luta();
        f1.marcarLuta(l[2], l[5]);
        f1.lutar();
    }
}
