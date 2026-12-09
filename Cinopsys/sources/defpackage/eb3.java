package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eb3 implements wa9 {
    public final /* synthetic */ eq7 a;
    public final /* synthetic */ z2h b;
    public final /* synthetic */ c9k c;
    public final /* synthetic */ hc3 d;
    public final /* synthetic */ gt5 e;
    public final /* synthetic */ c4h f;
    public final /* synthetic */ ana g;
    public final /* synthetic */ w04 h;
    public final /* synthetic */ io1 i;
    public final /* synthetic */ int j;

    public eb3(eq7 eq7Var, z2h z2hVar, c9k c9kVar, hc3 hc3Var, gt5 gt5Var, c4h c4hVar, ana anaVar, w04 w04Var, io1 io1Var, int i) {
        this.a = eq7Var;
        this.b = z2hVar;
        this.c = c9kVar;
        this.d = hc3Var;
        this.e = gt5Var;
        this.f = c4hVar;
        this.g = anaVar;
        this.h = w04Var;
        this.i = io1Var;
        this.j = i;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        eq7 eq7Var = this.a;
        eq7Var.a.a(w67Var.getLayoutDirection());
        bm2 bm2Var = eq7Var.a.k;
        if (bm2Var != null) {
            return ick.A(bm2Var.i());
        }
        ds.r("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x013a  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:88:0x0227  */
    /* JADX WARN: Code duplicated, block: B:89:0x022c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0237  */
    /* JADX WARN: Code duplicated, block: B:94:0x0253  */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        u4h u4hVar;
        eq7 eq7Var;
        u4h u4hVar2;
        q1a q1aVar;
        u4h u4hVar3;
        eb3 eb3Var;
        eq7 eq7Var2;
        int iA;
        dh7 dh7Var;
        z2h z2hVar;
        b40 b40Var;
        char c;
        int iJ;
        int iH;
        int i;
        bm2 bm2Var;
        bm2 bm2Var2;
        eq7 eq7Var3 = this.a;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            v4h v4hVarE = eq7Var3.e();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            u4h u4hVar4 = v4hVarE != null ? v4hVarE.a : null;
            l0h l0hVar = eq7Var3.a;
            eh7 layoutDirection = ab9Var.getLayoutDirection();
            boolean z = l0hVar.f;
            boolean z2 = l0hVar.e;
            int i2 = l0hVar.c;
            if (u4hVar4 != null) {
                q1a q1aVar2 = u4hVar4.b;
                t4h t4hVar = u4hVar4.a;
                b40 b40Var2 = l0hVar.a;
                t5h t5hVar = l0hVar.b;
                List list2 = l0hVar.j;
                w04 w04Var = l0hVar.g;
                fn5 fn5Var = l0hVar.h;
                u4h u4hVar5 = u4hVar4;
                if (!q1aVar2.a.h()) {
                    b40 b40Var3 = t4hVar.a;
                    eq7Var = eq7Var3;
                    long j2 = t4hVar.k;
                    if (e77.i(b40Var3, b40Var2) && t4hVar.b.d(t5hVar) && e77.i(t4hVar.c, list2) && t4hVar.d == i2 && t4hVar.e == z2 && t4hVar.f == z && e77.i(t4hVar.g, w04Var) && t4hVar.h == layoutDirection && e77.i(t4hVar.i, fn5Var) && g63.j(j) == g63.j(j2)) {
                        if ((z2 || z == 2) && !(g63.h(j) == g63.h(j2) && g63.g(j) == g63.g(j2))) {
                            j = j;
                            c = 2;
                            v4hVarE = v4hVarE;
                            u4hVar = u4hVar5;
                            l0hVar.a(layoutDirection);
                            iJ = g63.j(j);
                            iH = ((!z2 || z == c) && g63.d(j)) ? g63.h(j) : Integer.MAX_VALUE;
                            if (z2 && z == c) {
                                i = 1;
                            } else {
                                i = i2;
                            }
                            if (iJ != iH) {
                                bm2Var2 = l0hVar.k;
                                if (bm2Var2 != null) {
                                    ds.r("layoutIntrinsics must be called first");
                                    return null;
                                }
                                iH = zsk.u(ick.A(bm2Var2.i()), iJ, iH);
                            }
                            bm2Var = l0hVar.k;
                            if (bm2Var != null) {
                                ds.r("layoutIntrinsics must be called first");
                                return null;
                            }
                            q1a q1aVar3 = new q1a(bm2Var, ual.A(0, iH, 0, g63.g(j)), i, l0hVar.f ? 1 : 0);
                            u4hVar2 = new u4h(new t4h(l0hVar.a, l0hVar.b, l0hVar.j, l0hVar.c, l0hVar.e, l0hVar.f ? 1 : 0, l0hVar.g, layoutDirection, l0hVar.h, l0hVar.i, j), q1aVar3, h63.d(j, (((long) ick.A(q1aVar3.d)) << 32) | (((long) ick.A(q1aVar3.e)) & 4294967295L)));
                        } else {
                            v4hVarE = v4hVarE;
                            u4hVar = u4hVar5;
                            u4hVar2 = new u4h(new t4h(t4hVar.a, l0hVar.b, t4hVar.c, t4hVar.d, t4hVar.e, t4hVar.f, t4hVar.g, t4hVar.h, t4hVar.i, t4hVar.j, j), q1aVar2, h63.d(j, (((long) ick.A(q1aVar2.d)) << 32) | (((long) ick.A(q1aVar2.e)) & 4294967295L)));
                        }
                    }
                    long j3 = u4hVar2.c;
                    Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
                    Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    q1aVar = u4hVar2.b;
                    q1aVar.a.h();
                    u4hVar3 = u4hVar;
                    if (e77.i(u4hVar3, u4hVar2)) {
                        eb3Var = this;
                        eq7Var2 = eq7Var;
                    } else {
                        if (v4hVarE != null) {
                            dh7Var = v4hVarE.c;
                        } else {
                            dh7Var = null;
                        }
                        v4h v4hVar = new v4h(u4hVar2, dh7Var);
                        eq7Var2 = eq7Var;
                        eq7Var2.i.setValue(v4hVar);
                        eq7Var2.p = false;
                        eb3Var = this;
                        z2hVar = eb3Var.b;
                        if (z2hVar.i() && z2hVar.h() && ((lp7) eb3Var.c).c() && h5h.d(((h5h) eq7Var2.A.getValue()).a) && h5h.d(((h5h) eq7Var2.B.getValue()).a) && eq7Var2.c()) {
                            if (u4hVar3 != null) {
                                b40Var = u4hVar3.a.a;
                            } else {
                                b40Var = null;
                            }
                            if (!e77.i(b40Var, u4hVar2.a.a)) {
                                i53.A(eb3Var.d, null, null, new n93((byte) 2, null, z2hVar, eb3Var.i), 3);
                            }
                        }
                        eb3Var.e.j(u4hVar2);
                        yy1.n0(eq7Var2, eb3Var.f, eb3Var.g);
                    }
                    if (eb3Var.j == 1) {
                        iA = ick.A(q1aVar.b(0));
                    } else {
                        iA = 0;
                    }
                    eq7Var2.g.setValue(new cf4(eb3Var.h.h0(iA)));
                    return ab9Var.a0(iIntValue, iIntValue2, jk8.S(new k3b(ym.a, Integer.valueOf(Math.round(u4hVar2.d))), new k3b(ym.b, Integer.valueOf(Math.round(u4hVar2.e)))), new v52((byte) 20));
                }
                eq7Var = eq7Var3;
                u4hVar = u4hVar5;
            } else {
                j = j;
                u4hVar = u4hVar4;
                v4hVarE = v4hVarE;
                eq7Var = eq7Var3;
            }
            c = 2;
            l0hVar.a(layoutDirection);
            iJ = g63.j(j);
            if (z2) {
            }
            if (z2) {
                i = i2;
            } else {
                i = i2;
            }
            if (iJ != iH) {
                bm2Var2 = l0hVar.k;
                if (bm2Var2 != null) {
                    ds.r("layoutIntrinsics must be called first");
                    return null;
                }
                iH = zsk.u(ick.A(bm2Var2.i()), iJ, iH);
            }
            bm2Var = l0hVar.k;
            if (bm2Var != null) {
                ds.r("layoutIntrinsics must be called first");
                return null;
            }
            q1a q1aVar4 = new q1a(bm2Var, ual.A(0, iH, 0, g63.g(j)), i, l0hVar.f ? 1 : 0);
            u4hVar2 = new u4h(new t4h(l0hVar.a, l0hVar.b, l0hVar.j, l0hVar.c, l0hVar.e, l0hVar.f ? 1 : 0, l0hVar.g, layoutDirection, l0hVar.h, l0hVar.i, j), q1aVar4, h63.d(j, (((long) ick.A(q1aVar4.d)) << 32) | (((long) ick.A(q1aVar4.e)) & 4294967295L)));
            long j4 = u4hVar2.c;
            Integer numValueOf3 = Integer.valueOf((int) (j4 >> 32));
            Integer numValueOf4 = Integer.valueOf((int) (j4 & 4294967295L));
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            q1aVar = u4hVar2.b;
            q1aVar.a.h();
            u4hVar3 = u4hVar;
            if (e77.i(u4hVar3, u4hVar2)) {
                if (v4hVarE != null) {
                    dh7Var = v4hVarE.c;
                } else {
                    dh7Var = null;
                }
                v4h v4hVar2 = new v4h(u4hVar2, dh7Var);
                eq7Var2 = eq7Var;
                eq7Var2.i.setValue(v4hVar2);
                eq7Var2.p = false;
                eb3Var = this;
                z2hVar = eb3Var.b;
                if (z2hVar.i()) {
                    if (u4hVar3 != null) {
                        b40Var = u4hVar3.a.a;
                    } else {
                        b40Var = null;
                    }
                    if (!e77.i(b40Var, u4hVar2.a.a)) {
                        i53.A(eb3Var.d, null, null, new n93((byte) 2, null, z2hVar, eb3Var.i), 3);
                    }
                }
                eb3Var.e.j(u4hVar2);
                yy1.n0(eq7Var2, eb3Var.f, eb3Var.g);
            } else {
                eb3Var = this;
                eq7Var2 = eq7Var;
            }
            if (eb3Var.j == 1) {
                iA = ick.A(q1aVar.b(0));
            } else {
                iA = 0;
            }
            eq7Var2.g.setValue(new cf4(eb3Var.h.h0(iA)));
            return ab9Var.a0(iIntValue3, iIntValue4, jk8.S(new k3b(ym.a, Integer.valueOf(Math.round(u4hVar2.d))), new k3b(ym.b, Integer.valueOf(Math.round(u4hVar2.e)))), new v52((byte) 20));
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }
}
