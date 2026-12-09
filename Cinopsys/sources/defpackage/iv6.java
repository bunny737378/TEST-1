package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iv6 {
    public static final iv6 f;
    public final mb5 a;
    public final yb3 b;
    public final yb3 c;
    public final ytf d;
    public final x25 e;

    static {
        wc7 wc7Var = mb5.q;
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        f = new iv6(wc7Var, gx3Var, gx3Var, ytf.g, x25.b);
    }

    public iv6(mb5 mb5Var, yb3 yb3Var, yb3 yb3Var2, ytf ytfVar, x25 x25Var) {
        this.a = mb5Var;
        this.b = yb3Var;
        this.c = yb3Var2;
        this.d = ytfVar;
        this.e = x25Var;
    }

    public static iv6 a(iv6 iv6Var, x25 x25Var, int i) {
        mb5 mb5Var = iv6Var.a;
        iv6Var.getClass();
        yb3 yb3Var = iv6Var.b;
        yb3 yb3Var2 = iv6Var.c;
        if ((i & 16) != 0) {
            iv6Var.getClass();
        }
        if ((i & 32) != 0) {
            iv6Var.getClass();
        }
        if ((i & 64) != 0) {
            iv6Var.getClass();
        }
        iv6Var.getClass();
        iv6Var.getClass();
        iv6Var.getClass();
        ytf ytfVar = iv6Var.d;
        iv6Var.getClass();
        iv6Var.getClass();
        if ((i & 8192) != 0) {
            x25Var = iv6Var.e;
        }
        iv6Var.getClass();
        return new iv6(mb5Var, yb3Var, yb3Var2, ytfVar, x25Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv6)) {
            return false;
        }
        iv6 iv6Var = (iv6) obj;
        return e77.i(this.a, iv6Var.a) && e77.i(this.b, iv6Var.b) && e77.i(this.c, iv6Var.c) && e77.i(this.d, iv6Var.d) && e77.i(this.e, iv6Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 961)) * 31)) * 31;
        ru1 ru1Var = ru1.u;
        int iHashCode2 = (ru1Var.hashCode() + ((ru1Var.hashCode() + ((ru1Var.hashCode() + iHashCode) * 31)) * 31)) * 31;
        ee2 ee2Var = ee2.P;
        return this.e.a.hashCode() + ((bpb.q.hashCode() + ((vnd.t.hashCode() + ((this.d.hashCode() + ((ee2Var.hashCode() + ((ee2Var.hashCode() + ((ee2Var.hashCode() + iHashCode2) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        ee2 ee2Var = ee2.P;
        StringBuilder sb = new StringBuilder("Defaults(fileSystem=");
        sb.append(this.a);
        sb.append(", interceptorCoroutineContext=");
        sb.append(ip4.q);
        sb.append(", fetcherCoroutineContext=");
        sb.append(this.b);
        sb.append(", decoderCoroutineContext=");
        sb.append(this.c);
        sb.append(", memoryCachePolicy=");
        ru1 ru1Var = ru1.u;
        sb.append(ru1Var);
        sb.append(", diskCachePolicy=");
        sb.append(ru1Var);
        sb.append(", networkCachePolicy=");
        sb.append(ru1Var);
        sb.append(", placeholderFactory=");
        sb.append(ee2Var);
        sb.append(", errorFactory=");
        sb.append(ee2Var);
        sb.append(", fallbackFactory=");
        sb.append(ee2Var);
        sb.append(", sizeResolver=");
        sb.append(this.d);
        sb.append(", scale=");
        sb.append(vnd.t);
        sb.append(", precision=");
        sb.append(bpb.q);
        sb.append(", extras=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
