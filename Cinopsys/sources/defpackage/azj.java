package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class azj {
    public static final zyj Companion = new zyj();
    public final izj a;
    public final izj b;
    public final dzj c;
    public final String d;

    public /* synthetic */ azj(int i, izj izjVar, izj izjVar2, dzj dzjVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = izjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = izjVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = dzjVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azj)) {
            return false;
        }
        azj azjVar = (azj) obj;
        return e77.i(this.a, azjVar.a) && e77.i(this.b, azjVar.b) && e77.i(this.c, azjVar.c) && e77.i(this.d, azjVar.d);
    }

    public final int hashCode() {
        izj izjVar = this.a;
        int iHashCode = (izjVar == null ? 0 : Long.hashCode(izjVar.a)) * 31;
        izj izjVar2 = this.b;
        int iHashCode2 = (iHashCode + (izjVar2 == null ? 0 : Long.hashCode(izjVar2.a))) * 31;
        dzj dzjVar = this.c;
        int iHashCode3 = (iHashCode2 + (dzjVar == null ? 0 : dzjVar.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrScrobbleBody(movie=" + this.a + ", show=" + this.b + ", episode=" + this.c + ", appVersion=" + this.d + ")";
    }

    public azj(izj izjVar, izj izjVar2, dzj dzjVar, String str, int i) {
        izjVar = (i & 1) != 0 ? null : izjVar;
        izjVar2 = (i & 2) != 0 ? null : izjVar2;
        dzjVar = (i & 4) != 0 ? null : dzjVar;
        this.a = izjVar;
        this.b = izjVar2;
        this.c = dzjVar;
        this.d = str;
    }
}
