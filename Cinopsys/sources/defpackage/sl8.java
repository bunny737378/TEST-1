package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class sl8 {
    public static final zk4 a;

    static {
        e77.H(ip7.q, new za7((byte) 17));
        a = new zk4(new za7((byte) 18), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void a(cn2 cn2Var, final it9 it9Var, jje jjeVar, vki vkiVar, cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        vki vkiVar2;
        int i3;
        byte b;
        boolean z;
        cz2 cz2Var2;
        final vki vkiVar3;
        final jje jjeVar2;
        final cn2 cn2Var2;
        f0d f0dVarW;
        int i4;
        zk4 zk4Var;
        jje jjeVar3;
        long j;
        boolean zF;
        Object objT;
        uu5Var.k0(904511636);
        int i5 = i | (((i2 & 1) == 0 && uu5Var.g(cn2Var)) ? 4 : 2);
        if ((i & 48) == 0) {
            i5 |= uu5Var.g(it9Var) ? 32 : 16;
        }
        int i6 = i5 | 128;
        if ((i2 & 8) == 0) {
            vkiVar2 = vkiVar;
            int i7 = uu5Var.g(vkiVar2) ? 2048 : 1024;
            i3 = i6 | i7;
            b = 0;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                i4 = i & 1;
                zk4Var = a;
                if (i4 != 0 || uu5Var.D()) {
                    if ((i2 & 1) != 0) {
                        cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
                    }
                    jjeVar3 = ((pl8) uu5Var.k(zk4Var)).c;
                    if ((i2 & 8) != 0) {
                        vkiVar2 = ((pl8) uu5Var.k(zk4Var)).b;
                    }
                } else {
                    uu5Var.b0();
                    jjeVar3 = jjeVar;
                }
                uu5Var.s();
                pl8 pl8Var = new pl8(cn2Var, vkiVar2, jjeVar3, it9Var);
                fgd fgdVarA = sfd.a(false, 0.0f, 0L, null, 255);
                j = cn2Var.a;
                zF = uu5Var.f(j);
                objT = uu5Var.T();
                if (zF || objT == a13.a) {
                    objT = new j5h(j, wl2.c(0.4f, j));
                    uu5Var.t0(objT);
                }
                ggc[] ggcVarArr = {zk4Var.a(pl8Var), pz6.a.a(fgdVarA), k5h.a.a((j5h) objT)};
                cz2Var2 = cz2Var;
                ick.d(ggcVarArr, ul8.N(-1750539308, new ql8(vkiVar2, cz2Var2, b), uu5Var), uu5Var, 48);
                vkiVar3 = vkiVar2;
                jjeVar2 = jjeVar3;
            } else {
                cz2Var2 = cz2Var;
                uu5Var.b0();
                vkiVar3 = vkiVar2;
                jjeVar2 = jjeVar;
            }
            cn2Var2 = cn2Var;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final cz2 cz2Var3 = cz2Var2;
                f0dVarW.d = new ut5() { // from class: rl8
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        sl8.a(cn2Var2, it9Var, jjeVar2, vkiVar3, cz2Var3, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        vkiVar2 = vkiVar;
        i3 = i6 | i7;
        b = 0;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            uu5Var.d0();
            i4 = i & 1;
            zk4Var = a;
            if (i4 != 0) {
                if ((i2 & 1) != 0) {
                    cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
                }
                jjeVar3 = ((pl8) uu5Var.k(zk4Var)).c;
                if ((i2 & 8) != 0) {
                    vkiVar2 = ((pl8) uu5Var.k(zk4Var)).b;
                }
            } else {
                if ((i2 & 1) != 0) {
                    cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
                }
                jjeVar3 = ((pl8) uu5Var.k(zk4Var)).c;
                if ((i2 & 8) != 0) {
                    vkiVar2 = ((pl8) uu5Var.k(zk4Var)).b;
                }
            }
            uu5Var.s();
            pl8 pl8Var2 = new pl8(cn2Var, vkiVar2, jjeVar3, it9Var);
            fgd fgdVarA2 = sfd.a(false, 0.0f, 0L, null, 255);
            j = cn2Var.a;
            zF = uu5Var.f(j);
            objT = uu5Var.T();
            if (zF) {
                objT = new j5h(j, wl2.c(0.4f, j));
                uu5Var.t0(objT);
            } else {
                objT = new j5h(j, wl2.c(0.4f, j));
                uu5Var.t0(objT);
            }
            ggc[] ggcVarArr2 = {zk4Var.a(pl8Var2), pz6.a.a(fgdVarA2), k5h.a.a((j5h) objT)};
            cz2Var2 = cz2Var;
            ick.d(ggcVarArr2, ul8.N(-1750539308, new ql8(vkiVar2, cz2Var2, b), uu5Var), uu5Var, 48);
            vkiVar3 = vkiVar2;
            jjeVar2 = jjeVar3;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            vkiVar3 = vkiVar2;
            jjeVar2 = jjeVar;
        }
        cn2Var2 = cn2Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final cz2 cz2Var4 = cz2Var2;
            f0dVarW.d = new ut5() { // from class: rl8
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sl8.a(cn2Var2, it9Var, jjeVar2, vkiVar3, cz2Var4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }
}
