package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mz5 extends wr9 {
    public final lz5 q;
    public final rz5 t;

    public mz5(lz5 lz5Var, rz5 rz5Var) {
        this.q = lz5Var;
        this.t = rz5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        nz5 nz5Var = new nz5();
        nz5Var.G = this.q;
        return nz5Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        nz5 nz5Var = (nz5) rr9Var;
        nz5Var.getClass();
        lz5 lz5Var = nz5Var.G;
        lz5 lz5Var2 = this.q;
        if (lz5Var != lz5Var2) {
            boolean zI = e77.i(lz5Var, lz5Var2);
            lz5 lz5Var3 = nz5Var.G;
            if (!zI) {
                xw2 xw2Var = lz5Var3.d;
                h16 h16Var = lz5Var3.c;
                if (h16Var != null && h16Var.l != 1.0f) {
                    h16Var.l = 1.0f;
                    h16Var.z(4096);
                }
                nz5Var.G.b = null;
                nz5Var.G = lz5Var2;
                if (nz5Var.F) {
                    lz5Var2.b = nz5Var;
                    nz5Var.t1();
                    return;
                }
                return;
            }
            lz5Var3.getClass();
            lz5Var2.b = lz5Var3.b;
            h16 h16Var2 = lz5Var2.c;
            if (h16Var2 == null) {
                h16Var2 = lz5Var3.c;
            }
            lz5Var2.c = h16Var2;
            xw2 xw2Var2 = lz5Var2.d;
            if (xw2Var2 == null) {
                xw2Var2 = lz5Var3.d;
            }
            lz5Var2.d = xw2Var2;
            uad uadVar = lz5Var2.e;
            if (uadVar == null) {
                uadVar = lz5Var3.e;
            }
            lz5Var2.e = uadVar;
            qz5 qz5Var = lz5Var2.f;
            if (qz5Var == null) {
                qz5Var = lz5Var3.f;
            }
            lz5Var2.f = qz5Var;
            lz5Var2.i = lz5Var3.i;
            lz5Var2.g = lz5Var3.g;
            lz5Var2.h = lz5Var3.h;
            lz5Var3.b = null;
            lz5Var3.c = null;
            lz5Var3.d = null;
            lz5Var3.e = null;
            lz5Var3.f = null;
            lz5Var3.i = 1.0f;
            lz5Var3.g = null;
            lz5Var3.h = Float.NaN;
            nz5Var.G = lz5Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mz5)) {
            return false;
        }
        mz5 mz5Var = (mz5) obj;
        return this.q.equals(mz5Var.q) && this.t.equals(mz5Var.t);
    }

    public final int hashCode() {
        return ya6.A.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GlassMemberElement(binding=" + this.q + ", configuration=" + this.t + ", factory=" + ya6.A + ")";
    }
}
