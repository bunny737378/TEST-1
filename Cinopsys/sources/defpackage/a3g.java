package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a3g {
    public static final a3g f = new a3g(false, false, false, false, true);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public a3g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3g)) {
            return false;
        }
        a3g a3gVar = (a3g) obj;
        return this.a == a3gVar.a && this.b == a3gVar.b && this.c == a3gVar.c && this.d == a3gVar.d && this.e == a3gVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SpoilersPreferences(hideEpisodeTitles=", this.a, ", hideEpisodeOverviews=", this.b, ", hideEpisodeStills=");
        ee6.t(sbO, this.c, ", hideRatings=", this.d, ", tapToReveal=");
        return lra.r(sbO, this.e, ")");
    }
}
