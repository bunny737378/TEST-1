package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q0k {
    public static final p0k Companion = new p0k();
    public final n0k a;
    public final n0k b;

    public /* synthetic */ q0k(int i, n0k n0kVar, n0k n0kVar2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = n0kVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n0kVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0k)) {
            return false;
        }
        q0k q0kVar = (q0k) obj;
        return e77.i(this.a, q0kVar.a) && e77.i(this.b, q0kVar.b);
    }

    public final int hashCode() {
        n0k n0kVar = this.a;
        int iHashCode = (n0kVar == null ? 0 : n0kVar.hashCode()) * 31;
        n0k n0kVar2 = this.b;
        return iHashCode + (n0kVar2 != null ? n0kVar2.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrSourceRatings(tmdb=" + this.a + ", imdb=" + this.b + ")";
    }
}
