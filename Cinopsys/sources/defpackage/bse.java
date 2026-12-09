package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bse {
    public final String a;
    public final int b;

    public bse(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bse)) {
            return false;
        }
        bse bseVar = (bse) obj;
        return e77.i(this.a, bseVar.a) && this.b == bseVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("ShowPlays(backendId=", this.a, ", plays=", this.b, ")");
    }
}
