package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xhd implements wa9, rhd {
    public final de0 a;
    public final qg1 b;

    public xhd(de0 de0Var, qg1 qg1Var) {
        this.a = de0Var;
        this.b = qg1Var;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        return dr4.h(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        return v7h.h0(this, g63.j(j), g63.i(j), g63.h(j), g63.g(j), ab9Var.N0(this.a.a()), ab9Var, list, new lib[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        return dr4.j(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        return dr4.g(i, w67Var.N0(this.a.a()), list);
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        return dr4.i(i, w67Var.N0(this.a.a()), list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xhd)) {
            return false;
        }
        xhd xhdVar = (xhd) obj;
        return e77.i(this.a, xhdVar.a) && e77.i(this.b, xhdVar.b);
    }

    @Override // defpackage.rhd
    public final void f(int i, int[] iArr, int[] iArr2, ab9 ab9Var) {
        this.a.e(ab9Var, i, iArr, ab9Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.rhd
    public final long g(int i, int i2, int i3, boolean z) {
        return !z ? h63.a(i, i2, 0, i3) : ual.A(i, i2, 0, i3);
    }

    @Override // defpackage.rhd
    public final xa9 h(final lib[] libVarArr, ab9 ab9Var, final int i, final int[] iArr, int i2, final int i3, int[] iArr2, int i4, int i5, int i6) {
        return ab9Var.a0(i2, i3, np4.q, new gt5() { // from class: whd
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kib kibVar = (kib) obj;
                lib[] libVarArr2 = libVarArr;
                int length = libVarArr2.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length) {
                    lib libVar = libVarArr2[i7];
                    int i9 = i8 + 1;
                    libVar.getClass();
                    Object objO = libVar.O();
                    shd shdVar = objO instanceof shd ? (shd) objO : null;
                    sy1 sy1Var = shdVar != null ? shdVar.c : null;
                    int i10 = i3;
                    kibVar.g(libVar, iArr[i8], sy1Var != null ? sy1Var.t(i10, libVar.t, eh7.q, libVar, i) : this.b.a(libVar.t, i10), 0.0f);
                    i7++;
                    i8 = i9;
                }
                return woi.a;
            }
        });
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.rhd
    public final int i(lib libVar) {
        return libVar.t;
    }

    @Override // defpackage.rhd
    public final int j(lib libVar) {
        return libVar.q;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ")";
    }
}
