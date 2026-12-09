package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class hca {
    public static final l3a a;

    static {
        l3a l3aVar = qka.a;
        a = new l3a();
    }

    public static final void a(rr9 rr9Var, int i, int i2) {
        if (!(rr9Var instanceof sz3)) {
            b(rr9Var, rr9Var.u & i, i2);
            return;
        }
        sz3 sz3Var = (sz3) rr9Var;
        int i3 = sz3Var.G;
        b(rr9Var, i3 & i, i2);
        int i4 = i & (~i3);
        for (rr9 rr9Var2 = sz3Var.H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
            a(rr9Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(rr9 rr9Var, int i, int i2) {
        if (i2 != 0 || rr9Var.i1()) {
            if ((i & 2) != 0 && (rr9Var instanceof qh7)) {
                bf3.L((qh7) rr9Var);
                if (i2 == 2) {
                    rn3.P(rr9Var, 2).D1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                rn3.S(rr9Var).G();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                rn3.S(rr9Var).Y(false);
            }
            if ((i & 256) != 0 && (rr9Var instanceof r26)) {
                if (i2 == 1) {
                    ci7 ci7VarS = rn3.S(rr9Var);
                    ci7VarS.e0(ci7VarS.i0 + 1);
                } else if (i2 == 2) {
                    ci7 ci7VarS2 = rn3.S(rr9Var);
                    ci7VarS2.e0(ci7VarS2.i0 - 1);
                }
                if (i2 != 2) {
                    ci7 ci7VarS3 = rn3.S(rr9Var);
                    if (ci7VarS3.i0 != 0 && !ci7VarS3.q() && !ci7VarS3.r() && !ci7VarS3.h0) {
                        gt gtVar = (gt) fi7.a(ci7VarS3);
                        pq6 pq6Var = (pq6) gtVar.n0.f;
                        if (ci7VarS3.i0 > 0) {
                            ((h4a) pq6Var.t).b(ci7VarS3);
                            ci7VarS3.h0 = true;
                        }
                        gtVar.I(null);
                    }
                }
            }
            if ((i & 4) != 0 && (rr9Var instanceof nh4)) {
                leg.u0((nh4) rr9Var);
            }
            if ((i & 8) != 0 && (rr9Var instanceof b8e)) {
                rn3.S(rr9Var).K = true;
            }
            if ((i & 64) != 0 && (rr9Var instanceof h4b)) {
                gi7 gi7Var = rn3.S((h4b) rr9Var).Z;
                gi7Var.p.J = true;
                ug8 ug8Var = gi7Var.q;
                if (ug8Var != null) {
                    ug8Var.P = true;
                }
            }
            if ((i & 2048) != 0 && (rr9Var instanceof zj5)) {
                zj5 zj5Var = (zj5) rr9Var;
                sx1.j();
                zj5Var.Q(sx1.a);
                if (sx1.i()) {
                    cs4.S(zj5Var);
                }
            }
            if ((i & 4096) != 0 && (rr9Var instanceof gj5)) {
                gq4.Z((gj5) rr9Var);
            }
            if ((i & 2097152) != 0 && (rr9Var instanceof d07) && i2 == 2) {
                ((d07) rr9Var).B0();
            }
        }
    }

    public static final void c(rr9 rr9Var) {
        if (!rr9Var.F) {
            j17.c("autoInvalidateUpdatedNode called on unattached node");
        }
        a(rr9Var, -1, 0);
    }

    public static final int d(qr9 qr9Var) {
        int i = qr9Var instanceof mh7 ? 3 : 1;
        if (qr9Var instanceof mh4) {
            i |= 4;
        }
        if (qr9Var instanceof z7e) {
            i |= 8;
        }
        if (qr9Var instanceof mmb) {
            i |= 16;
        }
        if (qr9Var instanceof poa) {
            i |= 256;
        }
        if (qr9Var instanceof g4b) {
            i |= 64;
        }
        return qr9Var instanceof eo1 ? i | 524288 : i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0055  */
    /* JADX WARN: Code duplicated, block: B:43:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x006d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0073  */
    /* JADX WARN: Code duplicated, block: B:58:0x0079  */
    /* JADX WARN: Code duplicated, block: B:61:0x007f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0087  */
    /* JADX WARN: Code duplicated, block: B:67:0x008e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0095  */
    /* JADX WARN: Code duplicated, block: B:73:0x009c  */
    /* JADX WARN: Code duplicated, block: B:76:0x00a3  */
    public static final int e(rr9 rr9Var) {
        int i;
        int i2 = rr9Var.u;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = rr9Var.getClass();
        l3a l3aVar = a;
        int iD = l3aVar.d(cls);
        if (iD >= 0) {
            return l3aVar.c[iD];
        }
        int i3 = rr9Var instanceof qh7 ? 3 : 1;
        if (rr9Var instanceof nh4) {
            i3 |= 4;
        }
        if (rr9Var instanceof b8e) {
            i3 |= 8;
        }
        if (rr9Var instanceof nmb) {
            i3 |= 16;
        }
        if (rr9Var instanceof ur9) {
            i3 |= 32;
        }
        if (rr9Var instanceof h4b) {
            i3 |= 64;
        }
        if (!(rr9Var instanceof toa)) {
            if (rr9Var instanceof zg7) {
                i = 4194432;
            } else if (rr9Var instanceof cb9) {
                i3 |= 128;
            }
            if (rr9Var instanceof r26) {
                i3 |= 256;
            }
            if (rr9Var instanceof td0) {
                i3 |= 512;
            }
            if (rr9Var instanceof lk5) {
                i3 |= 1024;
            }
            if (rr9Var instanceof zj5) {
                i3 |= 2048;
            }
            if (rr9Var instanceof gj5) {
                i3 |= 4096;
            }
            if (rr9Var instanceof sd7) {
                i3 |= 8192;
            }
            if (rr9Var instanceof ys) {
                i3 |= 16384;
            }
            if (rr9Var instanceof s13) {
                i3 |= 32768;
            }
            if (rr9Var instanceof uhi) {
                i3 |= 262144;
            }
            if (rr9Var instanceof eo1) {
                i3 |= 524288;
            }
            if (rr9Var instanceof opi) {
                i3 |= 1048576;
            }
            if (rr9Var instanceof d07) {
                i3 |= 2097152;
            }
            if (rr9Var instanceof yl7) {
                i3 |= 8388608;
            }
            l3aVar.g(i3, cls);
            return i3;
        }
        i = 4194304;
        i3 |= i;
        if (rr9Var instanceof r26) {
            i3 |= 256;
        }
        if (rr9Var instanceof td0) {
            i3 |= 512;
        }
        if (rr9Var instanceof lk5) {
            i3 |= 1024;
        }
        if (rr9Var instanceof zj5) {
            i3 |= 2048;
        }
        if (rr9Var instanceof gj5) {
            i3 |= 4096;
        }
        if (rr9Var instanceof sd7) {
            i3 |= 8192;
        }
        if (rr9Var instanceof ys) {
            i3 |= 16384;
        }
        if (rr9Var instanceof s13) {
            i3 |= 32768;
        }
        if (rr9Var instanceof uhi) {
            i3 |= 262144;
        }
        if (rr9Var instanceof eo1) {
            i3 |= 524288;
        }
        if (rr9Var instanceof opi) {
            i3 |= 1048576;
        }
        if (rr9Var instanceof d07) {
            i3 |= 2097152;
        }
        if (rr9Var instanceof yl7) {
            i3 |= 8388608;
        }
        l3aVar.g(i3, cls);
        return i3;
    }

    public static final int f(rr9 rr9Var) {
        if (!(rr9Var instanceof sz3)) {
            return e(rr9Var);
        }
        sz3 sz3Var = (sz3) rr9Var;
        int iF = sz3Var.G;
        for (rr9 rr9Var2 = sz3Var.H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
            iF |= f(rr9Var2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
