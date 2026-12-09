package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ix implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ ix(long j, boolean z, sr9 sr9Var, cna cnaVar) {
        this.t = j;
        this.u = z;
        this.v = sr9Var;
        this.w = cnaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                sr9 sr9Var = (sr9) obj4;
                final cna cnaVar = (cna) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                final byte b2 = 0;
                final byte b3 = 1;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    long j = this.t;
                    boolean z = this.u;
                    jy1 jy1Var = a13.a;
                    if (j == 9205357640488583168L) {
                        uu5Var.i0(4389176);
                        boolean zI = uu5Var.i(cnaVar);
                        Object objT = uu5Var.T();
                        if (zI || objT == jy1Var) {
                            objT = new et5() { // from class: jx
                                /* JADX WARN: Code duplicated, block: B:9:0x0026  */
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b4 = b3;
                                    boolean z2 = false;
                                    cna cnaVar2 = cnaVar;
                                    switch (b4) {
                                        case 0:
                                            if ((cnaVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                        default:
                                            if ((cnaVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z2);
                                }
                            };
                            uu5Var.t0(objT);
                        }
                        k2g.p(0, (et5) objT, uu5Var, sr9Var, z);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(3458246);
                        ae0 ae0Var = z ? pyk.b : pyk.a;
                        sr9 sr9VarN = ttf.n(sr9Var, ff4.b(j), ff4.a(j), 0.0f, 0.0f, 12);
                        xhd xhdVarA = uhd.a(ae0Var, xe8.D, uu5Var, 0);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarN);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        boolean zI2 = uu5Var.i(cnaVar);
                        Object objT2 = uu5Var.T();
                        if (zI2 || objT2 == jy1Var) {
                            objT2 = new et5() { // from class: jx
                                /* JADX WARN: Code duplicated, block: B:9:0x0026  */
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b4 = b2;
                                    boolean z2 = false;
                                    cna cnaVar2 = cnaVar;
                                    switch (b4) {
                                        case 0:
                                            if ((cnaVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                        default:
                                            if ((cnaVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z2 = true;
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z2);
                                }
                            };
                            uu5Var.t0(objT2);
                        }
                        k2g.p(6, (et5) objT2, uu5Var, pr9.q, z);
                        uu5Var.r(true);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                pyk.g((s8h) obj4, (mzf) obj3, this.t, this.u, (uu5) obj, nal.K(9));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ix(s8h s8hVar, mzf mzfVar, long j, boolean z, int i) {
        this.v = s8hVar;
        this.w = mzfVar;
        this.t = j;
        this.u = z;
    }
}
