package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nxi {
    public final long a;
    public final long b;
    public final x3g c;
    public final boolean d;

    public nxi(long j, long j2, x3g x3gVar, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = x3gVar;
        this.d = z;
    }

    public final long a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxi)) {
            return false;
        }
        nxi nxiVar = (nxi) obj;
        return ili.a(this.a, nxiVar.a) && ili.a(this.b, nxiVar.b) && e77.i(this.c, nxiVar.c) && this.d == nxiVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + bjb.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("VeilConfig(initialColor=", wl2.i(this.a), ", targetColor=", wl2.i(this.b), ", animationSpec=");
        sbT.append(this.c);
        sbT.append(", matchParentSize=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
