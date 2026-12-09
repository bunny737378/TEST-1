package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hvg {
    public final boolean a;
    public final Integer b;
    public final boolean c;
    public final boolean d;
    public final y6j e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    public hvg(boolean z, Integer num, boolean z2, boolean z3, y6j y6jVar, String str, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.a = z;
        this.b = num;
        this.c = z2;
        this.d = z3;
        this.e = y6jVar;
        this.f = str;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = i;
        this.k = z7;
        this.l = z8;
        this.m = z9;
        this.n = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hvg)) {
            return false;
        }
        hvg hvgVar = (hvg) obj;
        return this.a == hvgVar.a && e77.i(this.b, hvgVar.b) && this.c == hvgVar.c && this.d == hvgVar.d && this.e.equals(hvgVar.e) && e77.i(this.f, hvgVar.f) && this.g == hvgVar.g && this.h == hvgVar.h && this.i == hvgVar.i && this.j == hvgVar.j && this.k == hvgVar.k && this.l == hvgVar.l && this.m == hvgVar.m && this.n == hvgVar.n;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (this.e.hashCode() + tb2.d(tb2.d((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c), 31, this.d)) * 31;
        String str = this.f;
        return Boolean.hashCode(this.n) + tb2.d(tb2.d(tb2.d(bjb.b(this.j, tb2.d(tb2.d(tb2.d((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.g), 31, this.h), 31, this.i), 31), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SynopsisState(isInWatchlist=");
        sb.append(this.a);
        sb.append(", userRating=");
        sb.append(this.b);
        sb.append(", hasWatchedContent=");
        ee6.t(sb, this.c, ", isFullyWatched=", this.d, ", watching=");
        sb.append(this.e);
        sb.append(", watchedAt=");
        sb.append(this.f);
        sb.append(", isMarkingShowWatched=");
        ee6.t(sb, this.g, ", isShowDropped=", this.h, ", hasNote=");
        sb.append(this.i);
        sb.append(", plays=");
        sb.append(this.j);
        sb.append(", isRewatching=");
        ee6.t(sb, this.k, ", isCollected=", this.l, ", isFavourite=");
        return lra.s(sb, this.m, ", isInAnyList=", this.n, ")");
    }
}
