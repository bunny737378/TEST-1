package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ho7 implements hkd, ckd {
    public final ikd q;
    public final ekd t;
    public final z3a u;

    public ho7(hkd hkdVar, Map map, ekd ekdVar) {
        pn6 pn6Var = new pn6(hkdVar, (byte) 7);
        zk4 zk4Var = jkd.a;
        this.q = new ikd(pn6Var, map);
        this.t = ekdVar;
        z3a z3aVar = eod.a;
        this.u = new z3a();
    }

    @Override // defpackage.hkd
    public final gkd a(et5 et5Var, String str) {
        return this.q.a(et5Var, str);
    }

    @Override // defpackage.ckd
    public final void b(Object obj, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-858296452);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(this) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            this.t.b(obj, cz2Var, uu5Var, i2 & 126);
            boolean zI = uu5Var.i(this) | uu5Var.i(obj);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new ju0((Object) this, obj, (byte) 20);
                uu5Var.t0(objT);
            }
            jn4.c(obj, (gt5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2((ckd) this, obj, cz2Var, i, (byte) 3);
        }
    }

    @Override // defpackage.hkd
    public final boolean c(Object obj) {
        return this.q.c(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // defpackage.hkd
    public final Map d() {
        z3a z3aVar = this.u;
        Object[] objArr = z3aVar.b;
        long[] jArr = z3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.t.a(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.q.d();
    }

    @Override // defpackage.hkd
    public final Object e(String str) {
        return this.q.e(str);
    }
}
