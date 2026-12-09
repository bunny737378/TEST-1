package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xtj {
    public static final wtj Companion = new wtj();
    public final Double a;
    public final String b;

    public /* synthetic */ xtj(int i, Double d, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final String a() {
        return this.b;
    }

    public final Double b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xtj)) {
            return false;
        }
        xtj xtjVar = (xtj) obj;
        return e77.i(this.a, xtjVar.a) && e77.i(this.b, xtjVar.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrOwnerScore(rating=" + this.a + ", ratedAt=" + this.b + ")";
    }
}
