package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w8g {
    public static final zk4 a = new zk4(new anf((byte) 26), (byte) 1);

    public static final void a(zd9 zd9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        cz2 cz2Var2;
        zd9 zd9Var2;
        Object obj;
        uu5Var.k0(607779595);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (uu5Var.e(zd9Var == null ? -1 : zd9Var.ordinal()) ? 4 : 2);
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            zd9 zd9Var3 = i4 != 0 ? zd9.q : zd9Var;
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            hc2 hc2Var = (hc2) uu5Var.k(p6h.g);
            boolean z = ((ey5) uu5Var.k(dy5.a)).a;
            boolean zG = uu5Var.g(cn2Var) | uu5Var.g(hc2Var) | uu5Var.h(z);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (zG || objT == obj2) {
                obj = obj2;
                objT = v8g.a(new u8g(cn2Var.a, cn2Var.n, cn2Var.r, cn2Var.q, hc2Var.l, hc2Var.m, z));
                uu5Var.t0(objT);
            } else {
                obj = obj2;
            }
            t8g t8gVarA = (t8g) objT;
            boolean zG2 = uu5Var.g(t8gVarA) | ((i3 & 14) == 4);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                int iOrdinal = zd9Var3.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        t8gVarA = t8g.a(t8gVarA, 0L, t8gVarA.h, null, 32255);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        }
                        t8gVarA = t8g.a(t8gVarA, 0L, t8gVarA.g, null, 32255);
                    }
                }
                uu5Var.t0(t8gVarA);
                objT2 = t8gVarA;
            }
            cz2Var2 = cz2Var;
            ick.c(a.a((t8g) objT2), cz2Var2, uu5Var, 56);
            zd9Var2 = zd9Var3;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            zd9Var2 = zd9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) zd9Var2, cz2Var2, i, i2, (byte) 21);
        }
    }

    public static final k9g b(uu5 uu5Var) {
        vki vkiVar = ((pl8) uu5Var.k(sl8.a)).b;
        boolean zG = uu5Var.g(vkiVar);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            t5h t5hVar = vkiVar.e;
            t5h t5hVar2 = vkiVar.g;
            t5h t5hVar3 = vkiVar.h;
            Object k9gVar = new k9g(c(t5hVar), c(t5hVar2), c(t5hVar2), d(t5h.a(vkiVar.d, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211)), c(t5hVar3), c(vkiVar.i), vkiVar.k, t5h.a(vkiVar.h, 0L, qt.D(18), po5.z, null, 0L, null, qt.D(24), null, null, 0, 16646137), d(c(t5hVar3)), d(t5h.a(vkiVar.h, 0L, 0L, po5.x, null, 0L, null, 0L, null, null, 0, 16777211)), d(c(t5hVar3)), d(c(vkiVar.j)), vkiVar.n, d(vkiVar.o), d(vkiVar.n), c(vkiVar.m), c(t5hVar3));
            uu5Var.t0(k9gVar);
            objT = k9gVar;
        }
        return (k9g) objT;
    }

    public static final t5h c(t5h t5hVar) {
        return t5h.a(t5hVar, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
    }

    public static final t5h d(t5h t5hVar) {
        return t5h.a(t5hVar, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
    }
}
