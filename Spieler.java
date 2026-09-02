public class Spieler {
    private String name;
    private int lebenspunkte;
    private int level;
    private int gold;

    public Spieler(String name, int lebenspunkte, int level, int gold) {
        this.name = name;
        this.lebenspunkte = lebenspunkte;
        this.level = level;
        this.gold = gold;
    }

    public void zeigeStatus() {
        System.out.println("Name: " + name + " | Lebenspunkte: " + lebenspunkte + " | Level: " + level + " | Gold: " + gold);
    }

    public void findeGold(int menge) {
        gold += menge;
    }

    public void erhalteSchaden(int schaden) {
        lebenspunkte -= schaden;
        if (lebenspunkte < 0) {
            lebenspunkte = 0;
        }
    }

    public void heilen(int punkte) {
        lebenspunkte += punkte;
        if (lebenspunkte > 100) {
            lebenspunkte = 100;
        }
    }

    public String getName() {
        return name;
    }

    public int getLebenspunkte() {
        return lebenspunkte;
    }

    public int getLevel() {
        return level;
    }

    public int getGold() {
        return gold;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        if (level > 1 && level < 100) {
            this.level = level;
        } else {
            System.out.println("Level ist ungültig: " + level);
        }
    }

    public void setLebenspunkte(int lebenspunkte) {
        if (lebenspunkte > 0 && lebenspunkte < 100) {
            this.lebenspunkte = lebenspunkte;
        } else {
            System.out.println("Leben ist ungültig: " + lebenspunkte);
        }
    }

    public static void main(String[] args) {
        Spieler Kurt = new Spieler("Kurt", 100, 1, 50);
        Spieler Luna = new Spieler("Luna", 80, 3, 120);

        Kurt.zeigeStatus();
        Luna.zeigeStatus();
        System.out.println();

        Kurt.findeGold(25);
        Kurt.erhalteSchaden(30);
        Kurt.heilen(10);
        Kurt.zeigeStatus();
        System.out.println();

        Kurt.erhalteSchaden(200);
        Kurt.zeigeStatus();
        System.out.println();

        Kurt.heilen(500);
        Kurt.zeigeStatus();
        System.out.println();

        Luna.findeGold(80);
        Luna.erhalteSchaden(15);
        Luna.heilen(50);
        Luna.zeigeStatus();
        System.out.println();

        System.out.println(Kurt.getName());
        System.out.println(Kurt.getLebenspunkte());
        System.out.println(Kurt.getLevel());
        System.out.println(Kurt.getGold());
        System.out.println();

        Kurt.setName("Cobain");
        Kurt.setLevel(5);
        Kurt.setLebenspunkte(60);
        Kurt.zeigeStatus();
        System.out.println();
        
        Kurt.setLevel(0);
        Kurt.setLevel(150);
        Kurt.setLebenspunkte(0);
        Kurt.setLebenspunkte(120);
        Kurt.zeigeStatus();       
    }
}
