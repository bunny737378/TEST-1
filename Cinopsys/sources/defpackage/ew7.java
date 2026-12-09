package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ew7 implements wa9 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ew7(hqc hqcVar, e4a e4aVar, e4a e4aVar2) {
        this.b = hqcVar;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        byte b = this.a;
        np4 np4Var = np4.q;
        switch (b) {
            case 0:
                return ab9Var.a0(g63.h(j), g63.g(j), np4Var, new fu6((Object) list, (Object) this, (byte) 11));
            default:
                hqc hqcVar = (hqc) this.b;
                float[] fArr = hqcVar.d;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    sa9 sa9Var = (sa9) list.get(i);
                    if (f81.j(sa9Var) == gqc.t) {
                        lib libVarI = sa9Var.I(j);
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            sa9 sa9Var2 = (sa9) list.get(i2);
                            if (f81.j(sa9Var2) == gqc.q) {
                                lib libVarI2 = sa9Var2.I(j);
                                int size3 = list.size();
                                for (int i3 = 0; i3 < size3; i3++) {
                                    sa9 sa9Var3 = (sa9) list.get(i3);
                                    if (f81.j(sa9Var3) == gqc.u) {
                                        lib libVarI3 = sa9Var3.I(g63.a(h63.j((-(libVarI.q + libVarI2.q)) / 2, 0, 2, j), 0, 0, 0, 0, 11));
                                        int i4 = ((libVarI.q + libVarI2.q) / 2) + libVarI3.q;
                                        int iMax = Math.max(libVarI3.t, Math.max(libVarI.t, libVarI2.t));
                                        hqcVar.i.i(i4);
                                        hqcVar.j();
                                        float fB = hqcVar.b();
                                        if (!e77.f(fB, ze0.O0(fArr))) {
                                            e77.f(fB, ze0.X0(fArr));
                                        }
                                        float fA = hqcVar.a();
                                        if (!e77.f(fA, ze0.O0(fArr))) {
                                            ze0.X0(fArr);
                                        }
                                        int i5 = libVarI.q / 2;
                                        libVarI3.f0(uuf.a);
                                        return ab9Var.a0(i4, iMax, np4Var, new f7a(libVarI3, i5, (iMax - libVarI3.t) / 2, libVarI, ul8.R(libVarI3.q * fB), (iMax - libVarI.t) / 2, libVarI2, ul8.R((libVarI3.q * fA) + ((libVarI.q - libVarI2.q) / 2)), (iMax - libVarI2.t) / 2));
                                    }
                                }
                                throw b3.f("Collection contains no element matching the predicate.");
                            }
                        }
                        throw b3.f("Collection contains no element matching the predicate.");
                    }
                }
                throw b3.f("Collection contains no element matching the predicate.");
        }
    }

    public ew7(et5 et5Var) {
        this.b = et5Var;
    }
}
