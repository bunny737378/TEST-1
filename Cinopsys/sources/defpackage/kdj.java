package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kdj {
    public static final jdj Companion = new jdj();
    public final gdj a;
    public final afj b;

    public /* synthetic */ kdj(int i, gdj gdjVar, afj afjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = gdjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = afjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kdj)) {
            return false;
        }
        kdj kdjVar = (kdj) obj;
        return e77.i(this.a, kdjVar.a) && e77.i(this.b, kdjVar.b);
    }

    public final int hashCode() {
        gdj gdjVar = this.a;
        int iHashCode = (gdjVar == null ? 0 : gdjVar.hashCode()) * 31;
        afj afjVar = this.b;
        return iHashCode + (afjVar != null ? afjVar.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrCommentInteractions(counter=" + this.a + ", user=" + this.b + ")";
    }
}
