package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cw4 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final Double e;

    public cw4(String str, int i, int i2, int i3, Double d) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw4)) {
            return false;
        }
        cw4 cw4Var = (cw4) obj;
        return e77.i(this.a, cw4Var.a) && this.b == cw4Var.b && this.c == cw4Var.c && this.d == cw4Var.d && e77.i(this.e, cw4Var.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
        Double d = this.e;
        return iB + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeRatingWithKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        lra.B(sbN, this.c, ", rating=", this.d, ", ratingPrecise=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
