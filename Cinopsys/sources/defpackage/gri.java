package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gri {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Integer f;
    public final o40 g;
    public final w40 h;
    public final boolean i;
    public final boolean j;

    public gri(String str, int i, int i2, int i3, int i4, Integer num, o40 o40Var, w40 w40Var, boolean z, int i5) {
        z = (i5 & 256) != 0 ? true : z;
        boolean z2 = (i5 & 512) != 0;
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = num;
        this.g = o40Var;
        this.h = w40Var;
        this.i = z;
        this.j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gri)) {
            return false;
        }
        gri griVar = (gri) obj;
        return this.a.equals(griVar.a) && this.b == griVar.b && this.c == griVar.c && this.d == griVar.d && this.e == griVar.e && this.f.equals(griVar.f) && this.g.equals(griVar.g) && this.h.equals(griVar.h) && this.i == griVar.i && this.j == griVar.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + tb2.d((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("UpdateAnnouncement(id=", this.b, this.a, ", introducedInVersionCode=", ", titleRes=");
        lra.B(sbN, this.c, ", bodyRes=", this.d, ", primaryCtaRes=");
        sbN.append(this.e);
        sbN.append(", secondaryCtaRes=");
        sbN.append(this.f);
        sbN.append(", primaryAction=");
        sbN.append(this.g);
        sbN.append(", content=");
        sbN.append(this.h);
        sbN.append(", available=");
        return lra.s(sbN, this.i, ", inHistory=", this.j, ")");
    }
}
