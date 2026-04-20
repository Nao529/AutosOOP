package main;

public class Auto {

    private boolean beinditva;
    private boolean uzemanyag;

     // üres konstruktor
    public Auto() {
        this.beinditva = false;
        this.uzemanyag = false;
    }
    // csak üzemanyaggal indul
    public Auto(boolean uzemanyag) {
        this.beinditva = false;
        this.uzemanyag = uzemanyag;
    }
    // beinditva + üzemanyag
    public Auto(boolean beinditva, boolean uzemanyag) {
        this.beinditva = beinditva;
        this.uzemanyag = uzemanyag;
    }

    public void setBeindit(boolean beindit) {
        this.beinditva = beindit;
    }
    
    public boolean getBeinditva() {
        return beinditva;
    }
    public boolean getUzemanyag() {
        return uzemanyag;
    }
    
    public void megy() {
        if (beinditva && uzemanyag) {
            System.out.println("🚗>✔");
            uzemanyag = false;
        } else {
            System.out.println("❌ Nem lehet menni! (⛽>❌ / 🔑>❌)");
        }
    }
    public void tankol() {
        if (!beinditva) {
            uzemanyag = true;
            System.out.println("⛽ > ✔");
        } else {
            System.out.println("❌ Nem lehet tankolni! (🔑>✔)");
        }
    }
    public void allapot() {
        System.out.println("⛽:" + (uzemanyag ? "✔" : "❌"));
        System.out.println("🔑:" + (beinditva ? "✔" : "❌"));
        System.out.println("~~~~~~~~~~~~~");
    }

    @Override
    public String toString() {
        return "Auto{" + "beinditva=" + beinditva + ", uzemanyag=" + uzemanyag + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 83 * hash + (this.beinditva ? 1 : 0);
        hash = 83 * hash + (this.uzemanyag ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Auto other = (Auto) obj;
        if (this.beinditva != other.beinditva) {
            return false;
        }
        return this.uzemanyag == other.uzemanyag;
    }
}