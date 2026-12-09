package defpackage;

import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class s76 {
    public dh7 b;
    public dh7 c;
    public float[] d;
    public WindowId k;
    public boolean p;
    public long q;
    public final pe8 a = new pe8((byte) 29);
    public final float[] e = vl8.a();
    public final c4b f = new c4b(0);
    public final f4b g = tl8.B(new ysf(9205357640488583168L));
    public final b4b h = new b4b(0.0f);
    public final f4b i = tl8.B(null);
    public final c4b j = new c4b(0);
    public final qzf l = new qzf();
    public final qzf m = new qzf();
    public final f4b n = tl8.B(null);
    public final f4b o = tl8.B(null);

    public final j56 a() {
        return (j56) this.n.getValue();
    }

    public final j56 b() {
        j56 j56VarA = a();
        if (j56VarA == null || j56VarA.s) {
            return null;
        }
        long j = j56VarA.u;
        if (((int) (j >> 32)) <= 0 || ((int) (j & 4294967295L)) <= 0) {
            return null;
        }
        return j56VarA;
    }

    public final long c() {
        return ((ysf) this.g.getValue()).a;
    }

    public final void d(f56 f56Var) {
        f56Var.getClass();
        j56 j56VarA = a();
        if (j56VarA != null) {
            f56Var.a(j56VarA);
        }
        this.n.setValue(null);
        this.o.setValue(null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HazeArea(");
        pe8 pe8Var = this.a;
        sb.append("localPosition=" + rma.k(((rma) ((f4b) pe8Var.q).getValue()).a) + ", ");
        sb.append("screenPosition=" + rma.k(((rma) ((f4b) pe8Var.t).getValue()).a) + ", ");
        sb.append("size=" + ysf.e(c()) + ", ");
        sb.append("zIndex=" + this.h.h());
        sb.append(")");
        return sb.toString();
    }
}
