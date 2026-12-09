package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e06 implements wa9 {
    public final /* synthetic */ int a;

    public e06(int i) {
        this.a = i;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        list.getClass();
        long jA = g63.a(j, 0, 0, 0, 0, 10);
        final lib libVarI = ((sa9) list.get(0)).I(jA);
        sa9 sa9Var = (sa9) ql2.N0(1, list);
        final lib libVarI2 = sa9Var != null ? sa9Var.I(jA) : null;
        final int iH = g63.h(j);
        np4 np4Var = np4.q;
        if (libVarI2 != null && libVarI2.q + this.a + libVarI.q > iH) {
            return ab9Var.a0(iH, libVarI.t + libVarI2.t, np4Var, new hj1(libVarI, iH, libVarI2));
        }
        final int iMax = Math.max(libVarI.t, libVarI2 != null ? libVarI2.t : 0);
        final int i = this.a;
        return ab9Var.a0(iH, iMax, np4Var, new gt5() { // from class: d06
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kib kibVar = (kib) obj;
                kibVar.getClass();
                lib libVar = libVarI;
                int i2 = libVar.q;
                int i3 = iH;
                int i4 = libVar.t;
                int i5 = iMax;
                kibVar.g(libVar, i3 - i2, (i5 - i4) / 2, 0.0f);
                lib libVar2 = libVarI2;
                if (libVar2 != null) {
                    kibVar.g(libVar2, ((i3 - libVar.q) - i) - libVar2.q, (i5 - libVar2.t) / 2, 0.0f);
                }
                return woi.a;
            }
        });
    }
}
