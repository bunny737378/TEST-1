package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gd4 extends rr9 implements nh4 {
    public im7 G;

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        ArrayList arrayList = this.G.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fm7 fm7Var = (fm7) arrayList.get(i);
            j56 j56Var = fm7Var.o;
            if (j56Var != null) {
                long j = fm7Var.m;
                long j2 = j56Var.t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
                ((p26) oy1Var.t.t).E(f, f2);
                try {
                    qt.t(ei7Var, j56Var);
                    ((p26) oy1Var.t.t).E(-f, -f2);
                } catch (Throwable th) {
                    ((p26) oy1Var.t.t).E(-f, -f2);
                    throw th;
                }
            }
        }
        ei7Var.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gd4) && e77.i(this.G, ((gd4) obj).G);
    }

    public final int hashCode() {
        return this.G.hashCode();
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.G.j = this;
    }

    @Override // defpackage.rr9
    public final void m1() {
        im7 im7Var = this.G;
        im7Var.e();
        im7Var.b = null;
        im7Var.c = -1;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.G + ")";
    }
}
