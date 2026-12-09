package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wn1 implements wa9 {
    public final um a;
    public final boolean b;

    public wn1(um umVar, boolean z) {
        this.a = umVar;
        this.b = z;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Serializable, lib[]] */
    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        int iJ;
        int i;
        lib libVarI;
        boolean zIsEmpty = list.isEmpty();
        np4 np4Var = np4.q;
        if (zIsEmpty) {
            return ab9Var.a0(g63.j(j), g63.i(j), np4Var, new n3((byte) 22));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            sa9 sa9Var = (sa9) list.get(0);
            Object objO = sa9Var.O();
            on1 on1Var = objO instanceof on1 ? (on1) objO : null;
            if (on1Var != null ? on1Var.H : false) {
                iJ = g63.j(j);
                i = g63.i(j);
                int iJ2 = g63.j(j);
                int i2 = g63.i(j);
                if (!((iJ2 >= 0) & (i2 >= 0))) {
                    l17.a("width(" + iJ2 + ") and height(" + i2 + ") must be >= 0");
                }
                libVarI = sa9Var.I(h63.h(iJ2, iJ2, i2, i2));
            } else {
                libVarI = sa9Var.I(j2);
                iJ = Math.max(g63.j(j), libVarI.q);
                i = Math.max(g63.i(j), libVarI.t);
            }
            int i3 = i;
            int i4 = iJ;
            return ab9Var.a0(i4, i3, np4Var, new un1(libVarI, sa9Var, ab9Var, i4, i3, this));
        }
        ?? r4 = new lib[list.size()];
        m1d m1dVar = new m1d();
        m1dVar.q = g63.j(j);
        m1d m1dVar2 = new m1d();
        m1dVar2.q = g63.i(j);
        int size = list.size();
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            sa9 sa9Var2 = (sa9) list.get(i5);
            Object objO2 = sa9Var2.O();
            on1 on1Var2 = objO2 instanceof on1 ? (on1) objO2 : null;
            if (on1Var2 != null ? on1Var2.H : false) {
                z = true;
            } else {
                lib libVarI2 = sa9Var2.I(j2);
                r4[i5] = libVarI2;
                m1dVar.q = Math.max(m1dVar.q, libVarI2.q);
                m1dVar2.q = Math.max(m1dVar2.q, libVarI2.t);
            }
        }
        if (z) {
            int i6 = m1dVar.q;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = m1dVar2.q;
            long jA = h63.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list.size();
            for (int i9 = 0; i9 < size2; i9++) {
                sa9 sa9Var3 = (sa9) list.get(i9);
                Object objO3 = sa9Var3.O();
                on1 on1Var3 = objO3 instanceof on1 ? (on1) objO3 : null;
                if (on1Var3 != null ? on1Var3.H : false) {
                    r4[i9] = sa9Var3.I(jA);
                }
            }
        }
        return ab9Var.a0(m1dVar.q, m1dVar2.q, np4Var, new vn1(r4, list, ab9Var, m1dVar, m1dVar2, this, (byte) 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn1)) {
            return false;
        }
        wn1 wn1Var = (wn1) obj;
        return e77.i(this.a, wn1Var.a) && this.b == wn1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ")";
    }
}
