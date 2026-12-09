package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bo2 implements wa9, rhd {
    public final ge0 a;
    public final pg1 b;

    public bo2(ge0 ge0Var, pg1 pg1Var) {
        this.a = ge0Var;
        this.b = pg1Var;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        return dr4.n(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        return v7h.h0(this, g63.i(j), g63.j(j), g63.g(j), g63.h(j), ab9Var.N0(this.a.a()), ab9Var, list, new lib[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        return dr4.p(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        return dr4.m(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        return dr4.o(i, w67Var.N0(this.a.a()), list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo2)) {
            return false;
        }
        bo2 bo2Var = (bo2) obj;
        return this.a.equals(bo2Var.a) && this.b.equals(bo2Var.b);
    }

    @Override // defpackage.rhd
    public final void f(int i, int[] iArr, int[] iArr2, ab9 ab9Var) {
        this.a.l(ab9Var, i, iArr, iArr2);
    }

    @Override // defpackage.rhd
    public final long g(int i, int i2, int i3, boolean z) {
        return !z ? h63.a(0, i3, i, i2) : ual.z(0, i3, i, i2);
    }

    @Override // defpackage.rhd
    public final xa9 h(lib[] libVarArr, ab9 ab9Var, int i, int[] iArr, int i2, int i3, int[] iArr2, int i4, int i5, int i6) {
        return ab9Var.a0(i3, i2, np4.q, new un1(libVarArr, this, i3, i, ab9Var, iArr));
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.rhd
    public final int i(lib libVar) {
        return libVar.q;
    }

    @Override // defpackage.rhd
    public final int j(lib libVar) {
        return libVar.t;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ")";
    }
}
