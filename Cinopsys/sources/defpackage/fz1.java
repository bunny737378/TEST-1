package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fz1 {
    public final rt6 a;
    public final rt6 b;
    public final rt6 c;
    public final rt6 d;
    public final rt6 e;
    public final mx6 f;
    public final mx6 g;
    public final Map h;

    public fz1(rt6 rt6Var, rt6 rt6Var2, rt6 rt6Var3, rt6 rt6Var4, rt6 rt6Var5, mx6 mx6Var, mx6 mx6Var2, Map map, int i) {
        rt6Var = (i & 1) != 0 ? null : rt6Var;
        rt6Var2 = (i & 2) != 0 ? null : rt6Var2;
        rt6Var3 = (i & 4) != 0 ? null : rt6Var3;
        rt6Var5 = (i & 16) != 0 ? null : rt6Var5;
        int i2 = i & 32;
        dvf dvfVar = dvf.t;
        mx6Var = i2 != 0 ? dvfVar : mx6Var;
        mx6Var2 = (i & 64) != 0 ? dvfVar : mx6Var2;
        map = (i & 128) != 0 ? np4.q : map;
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = rt6Var;
        this.b = rt6Var2;
        this.c = rt6Var3;
        this.d = rt6Var4;
        this.e = rt6Var5;
        this.f = mx6Var;
        this.g = mx6Var2;
        this.h = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz1)) {
            return false;
        }
        fz1 fz1Var = (fz1) obj;
        return e77.i(this.a, fz1Var.a) && e77.i(this.b, fz1Var.b) && e77.i(this.c, fz1Var.c) && e77.i(this.d, fz1Var.d) && e77.i(this.e, fz1Var.e) && this.f.equals(fz1Var.f) && this.g.equals(fz1Var.g) && this.h.equals(fz1Var.h);
    }

    public final int hashCode() {
        rt6 rt6Var = this.a;
        int iHashCode = (rt6Var == null ? 0 : rt6Var.hashCode()) * 31;
        rt6 rt6Var2 = this.b;
        int iHashCode2 = (iHashCode + (rt6Var2 == null ? 0 : rt6Var2.hashCode())) * 31;
        rt6 rt6Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (rt6Var3 == null ? 0 : rt6Var3.hashCode())) * 31;
        rt6 rt6Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (rt6Var4 == null ? 0 : rt6Var4.hashCode())) * 31;
        rt6 rt6Var5 = this.e;
        return this.h.hashCode() + fk2.d(this.g, fk2.d(this.f, (iHashCode4 + (rt6Var5 != null ? rt6Var5.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        return "CardImages(poster=" + this.a + ", backdrop=" + this.b + ", logo=" + this.c + ", avatar=" + this.d + ", background=" + this.e + ", recent=" + this.f + ", top=" + this.g + ", monthPosters=" + this.h + ")";
    }
}
