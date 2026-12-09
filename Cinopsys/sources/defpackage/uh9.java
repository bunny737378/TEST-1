package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uh9 {
    public final boolean a;
    public final Integer b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;
    public final int h;
    public final Double i;

    public /* synthetic */ uh9(boolean z, Integer num, boolean z2, boolean z3, String str, int i, Double d, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, 0, 0, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? null : d);
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh9)) {
            return false;
        }
        uh9 uh9Var = (uh9) obj;
        return this.a == uh9Var.a && e77.i(this.b, uh9Var.b) && this.c == uh9Var.c && this.d == uh9Var.d && this.e == uh9Var.e && this.f == uh9Var.f && e77.i(this.g, uh9Var.g) && this.h == uh9Var.h && e77.i(this.i, uh9Var.i);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        int iB = bjb.b(this.f, bjb.b(this.e, tb2.d(tb2.d((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c), 31, this.d), 31), 31);
        String str = this.g;
        int iB2 = bjb.b(this.h, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
        Double d = this.i;
        return iB2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaTrackingState(isInWatchlist=");
        sb.append(this.a);
        sb.append(", userRating=");
        sb.append(this.b);
        sb.append(", hasWatchedContent=");
        ee6.t(sb, this.c, ", isFullyWatched=", this.d, ", watchedEpisodesCount=");
        lra.B(sb, this.e, ", totalAiredEpisodes=", this.f, ", lastWatchedAt=");
        cg5.w(this.h, this.g, ", plays=", ", userRatingPrecise=", sb);
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    public uh9(boolean z, Integer num, boolean z2, boolean z3, int i, int i2, String str, int i3, Double d) {
        this.a = z;
        this.b = num;
        this.c = z2;
        this.d = z3;
        this.e = i;
        this.f = i2;
        this.g = str;
        this.h = i3;
        this.i = d;
    }
}
