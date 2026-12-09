package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vj6 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public vj6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
        this.j = z10;
        this.k = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj6)) {
            return false;
        }
        vj6 vj6Var = (vj6) obj;
        return this.a == vj6Var.a && this.b == vj6Var.b && this.c == vj6Var.c && this.d == vj6Var.d && this.e == vj6Var.e && this.f == vj6Var.f && this.g == vj6Var.g && this.h == vj6Var.h && this.i == vj6Var.i && this.j == vj6Var.j && this.k == vj6Var.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("DiscoverFiltersSnapshot(hideWatchedMovies=", this.a, ", hideWatchedShows=", this.b, ", hideWatchedAnime=");
        ee6.t(sbO, this.c, ", hideWatchingShows=", this.d, ", hideWatchingAnime=");
        ee6.t(sbO, this.e, ", hideWatchlistMovies=", this.f, ", hideWatchlistShows=");
        ee6.t(sbO, this.g, ", hideWatchlistAnime=", this.h, ", hideCollectedMovies=");
        ee6.t(sbO, this.i, ", hideCollectedShows=", this.j, ", hideCollectedAnime=");
        return lra.r(sbO, this.k, ")");
    }
}
