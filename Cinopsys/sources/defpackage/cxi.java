package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cxi extends zwi {
    public final byte A;
    public final byte B;
    public final float C;
    public final float D;
    public final float E;
    public final float F;
    public final String q;
    public final List t;
    public final boolean u;
    public final xo1 v;
    public final float w;
    public final xo1 x;
    public final float y;
    public final float z;

    /* JADX WARN: Multi-variable type inference failed */
    public cxi(String str, List list, int i, xo1 xo1Var, float f, xo1 xo1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.q = str;
        this.t = list;
        this.u = i;
        this.v = xo1Var;
        this.w = f;
        this.x = xo1Var2;
        this.y = f2;
        this.z = f3;
        this.A = i2;
        this.B = i3;
        this.C = f4;
        this.D = f5;
        this.E = f6;
        this.F = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cxi.class != obj.getClass()) {
            return false;
        }
        cxi cxiVar = (cxi) obj;
        return this.q.equals(cxiVar.q) && e77.i(this.v, cxiVar.v) && this.w == cxiVar.w && e77.i(this.x, cxiVar.x) && this.y == cxiVar.y && this.z == cxiVar.z && this.A == cxiVar.A && this.B == cxiVar.B && this.C == cxiVar.C && this.D == cxiVar.D && this.E == cxiVar.E && this.F == cxiVar.F && this.u == cxiVar.u && e77.i(this.t, cxiVar.t);
    }

    public final int hashCode() {
        int iF = bjb.f(this.q.hashCode() * 31, 31, this.t);
        xo1 xo1Var = this.v;
        int iB = fk2.b(this.w, (iF + (xo1Var != null ? xo1Var.hashCode() : 0)) * 31, 31);
        xo1 xo1Var2 = this.x;
        return Integer.hashCode(this.u ? 1 : 0) + fk2.b(this.F, fk2.b(this.E, fk2.b(this.D, fk2.b(this.C, bjb.b(this.B, bjb.b(this.A, fk2.b(this.z, fk2.b(this.y, (iB + (xo1Var2 != null ? xo1Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
