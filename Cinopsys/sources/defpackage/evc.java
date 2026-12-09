package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class evc {
    public final mx6 a;
    public final int b;
    public final int c;
    public final double d;
    public final double e;
    public final boolean f;

    public evc(mx6 mx6Var, int i, int i2, double d, double d2, boolean z) {
        this.a = mx6Var;
        this.b = i;
        this.c = i2;
        this.d = d;
        this.e = d2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof evc)) {
            return false;
        }
        evc evcVar = (evc) obj;
        return this.a.equals(evcVar.a) && this.b == evcVar.b && this.c == evcVar.c && Double.compare(this.d, evcVar.d) == 0 && Double.compare(this.e, evcVar.e) == 0 && this.f == evcVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((Double.hashCode(this.e) + ((Double.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingsChartData(points=");
        sb.append(this.a);
        sb.append(", minIndex=");
        sb.append(this.b);
        sb.append(", maxIndex=");
        sb.append(this.c);
        sb.append(", axisMin=");
        sb.append(this.d);
        sb.append(", axisMax=");
        sb.append(this.e);
        sb.append(", hasUserRatings=");
        return lra.r(sb, this.f, ")");
    }
}
