package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class kdi extends vmg {
    public final fz6 b;
    public final kmg c;
    public final jph d;
    public final ne4 e;
    public final odi f;
    public final utg g;
    public final ct4 h;
    public final zsg i;
    public final qgh j;
    public final ef8 k;

    public kdi(fz6 fz6Var, kmg kmgVar, jph jphVar, ne4 ne4Var, odi odiVar, utg utgVar, ct4 ct4Var, zsg zsgVar, qgh qghVar) {
        fz6Var.getClass();
        kmgVar.getClass();
        jphVar.getClass();
        ne4Var.getClass();
        odiVar.getClass();
        utgVar.getClass();
        ct4Var.getClass();
        zsgVar.getClass();
        qghVar.getClass();
        this.b = fz6Var;
        this.c = kmgVar;
        this.d = jphVar;
        this.e = ne4Var;
        this.f = odiVar;
        this.g = utgVar;
        this.h = ct4Var;
        this.i = zsgVar;
        this.j = qghVar;
        this.k = new ef8("TraktSyncOrchestrator");
        ov0 ov0Var = wv0.Companion;
    }

    @Override // defpackage.y01
    public final Object a(ja3 ja3Var) {
        return w("me", (la3) ja3Var);
    }

    @Override // defpackage.vmg, defpackage.y01
    public final rg5 c() {
        fz6 fz6Var = this.b;
        return new c83(fz6Var.o, fz6Var.h.b, new qw0(3, null, (byte) 6), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.y01
    public final Object d(boolean z, la3 la3Var) {
        cdi cdiVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zBooleanValue;
        boolean z5;
        Object objT;
        boolean z6;
        boolean z7;
        gz6 gz6Var;
        wv0 wv0Var;
        boolean z8;
        gz6 gz6Var2;
        int i;
        boolean z9;
        if (la3Var instanceof cdi) {
            cdiVar = (cdi) la3Var;
            int i2 = cdiVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cdiVar.B = i2 - Integer.MIN_VALUE;
            } else {
                cdiVar = new cdi(this, la3Var);
            }
        } else {
            cdiVar = new cdi(this, la3Var);
        }
        Object objV = cdiVar.z;
        int i3 = cdiVar.B;
        zsg zsgVar = this.i;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objV);
            jog jogVarY0 = zsgVar.y0(wv0.u);
            z2 = z;
            cdiVar.v = z2;
            cdiVar.B = 1;
            objV = bf3.v(jogVarY0, cdiVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            z2 = cdiVar.v;
            d26.N(objV);
        } else {
            if (i3 == 2) {
                z3 = cdiVar.w;
                z4 = cdiVar.v;
                d26.N(objV);
                zBooleanValue = ((Boolean) objV).booleanValue();
                if (!z4 || zBooleanValue) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cdiVar.v = z4;
                cdiVar.w = z3;
                cdiVar.x = zBooleanValue;
                cdiVar.B = 3;
                fz6 fz6Var = this.b;
                objT = i53.T(fz6Var.m, new az6(fz6Var, z5, null), cdiVar);
                if (objT != jc3Var) {
                    objV = objT;
                    z6 = zBooleanValue;
                    z7 = z4;
                    gz6Var = (gz6) objV;
                    wv0Var = wv0.u;
                    if (gz6Var.c > 0) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    cdiVar.y = gz6Var;
                    cdiVar.v = z7;
                    cdiVar.w = z3;
                    cdiVar.x = z6;
                    cdiVar.B = 4;
                    if (sy1.g0(zsgVar, wv0Var, z6, z8, cdiVar) != jc3Var) {
                        gz6Var2 = gz6Var;
                    }
                }
                return jc3Var;
            }
            if (i3 == 3) {
                z6 = cdiVar.x;
                z3 = cdiVar.w;
                z7 = cdiVar.v;
                d26.N(objV);
                gz6Var = (gz6) objV;
                wv0Var = wv0.u;
                if (gz6Var.c > 0 && gz6Var.e.isEmpty() && gz6Var.c == 0 && gz6Var.g.isEmpty()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cdiVar.y = gz6Var;
                cdiVar.v = z7;
                cdiVar.w = z3;
                cdiVar.x = z6;
                cdiVar.B = 4;
                if (sy1.g0(zsgVar, wv0Var, z6, z8, cdiVar) != jc3Var) {
                    gz6Var2 = gz6Var;
                }
                return jc3Var;
            }
            if (i3 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gz6Var2 = cdiVar.y;
            d26.N(objV);
        }
        int i4 = gz6Var2.a;
        int i5 = gz6Var2.b;
        i = gz6Var2.c;
        if (i <= 0 || !gz6Var2.e.isEmpty()) {
            z9 = true;
        } else {
            z9 = false;
        }
        return new chc(i4, i5, i, z9, gz6Var2.e, gz6Var2.f, !gz6Var2.g.isEmpty());
        boolean zBooleanValue2 = ((Boolean) objV).booleanValue();
        wv0 wv0Var2 = wv0.u;
        cdiVar.v = z2;
        cdiVar.w = zBooleanValue2;
        cdiVar.B = 2;
        Object objE = sy1.E(zsgVar, wv0Var2, zBooleanValue2, cdiVar);
        if (objE != jc3Var) {
            boolean z10 = z2;
            z3 = zBooleanValue2;
            objV = objE;
            z4 = z10;
            zBooleanValue = ((Boolean) objV).booleanValue();
            if (z4) {
                z5 = true;
            } else {
                z5 = true;
            }
            cdiVar.v = z4;
            cdiVar.w = z3;
            cdiVar.x = zBooleanValue;
            cdiVar.B = 3;
            fz6 fz6Var2 = this.b;
            objT = i53.T(fz6Var2.m, new az6(fz6Var2, z5, null), cdiVar);
            if (objT != jc3Var) {
                objV = objT;
                z6 = zBooleanValue;
                z7 = z4;
                gz6Var = (gz6) objV;
                wv0Var = wv0.u;
                if (gz6Var.c > 0) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                cdiVar.y = gz6Var;
                cdiVar.v = z7;
                cdiVar.w = z3;
                cdiVar.x = z6;
                cdiVar.B = 4;
                if (sy1.g0(zsgVar, wv0Var, z6, z8, cdiVar) != jc3Var) {
                    gz6Var2 = gz6Var;
                    int i6 = gz6Var2.a;
                    int i7 = gz6Var2.b;
                    i = gz6Var2.c;
                    if (i <= 0) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    return new chc(i6, i7, i, z9, gz6Var2.e, gz6Var2.f, !gz6Var2.g.isEmpty());
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        if (r15 == r12) goto L47;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.g82 r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdi.g(g82, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6 == r4) goto L22;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.adi
            if (r0 == 0) goto L13
            r0 = r6
            adi r0 = (defpackage.adi) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            adi r0 = new adi
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L60
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L44
        L35:
            defpackage.d26.N(r6)
            jph r6 = r5.d
            rg5 r6 = r6.i
            r0.x = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r0)
            if (r6 == r4) goto L5f
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L68
            wv0 r6 = defpackage.wv0.u
            zsg r5 = r5.i
            r5.getClass()
            jog r5 = r5.H(r6)
            r0.x = r2
            java.lang.Object r6 = defpackage.bf3.v(r5, r0)
            if (r6 != r4) goto L60
        L5f:
            return r4
        L60:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdi.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y01
    public final Object i(cag cagVar, la3 la3Var) {
        hdi hdiVar;
        int i;
        if (la3Var instanceof hdi) {
            hdiVar = (hdi) la3Var;
            int i2 = hdiVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hdiVar.x = i2 - Integer.MIN_VALUE;
            } else {
                hdiVar = new hdi(this, la3Var);
            }
        } else {
            hdiVar = new hdi(this, la3Var);
        }
        hdi hdiVar2 = hdiVar;
        Object objE = hdiVar2.v;
        int i3 = hdiVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objE);
                ydi ydiVar = (ydi) this.e.getValue();
                hdiVar2.x = 1;
                bm2 bm2Var = ydiVar.a;
                objE = bm2Var.e(qo6.f, "checkin", d60.t, new w9i(bm2Var, (byte) 17), hdiVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a() || (i = pbdVar.a) == 204) {
                return woi.a;
            }
            return new acd(new RuntimeException("Trakt cancelCheckIn HTTP " + i));
        } catch (Exception e) {
            leg.g0(this.k.a, "Trakt cancelCheckIn threw", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x022f A[Catch: all -> 0x0278, TryCatch #4 {all -> 0x0278, blocks: (B:104:0x0229, B:106:0x022f, B:109:0x023c, B:111:0x0246, B:115:0x024d, B:19:0x006c, B:83:0x01c4, B:22:0x0085, B:77:0x0198, B:80:0x01a1, B:25:0x0094, B:69:0x0167, B:71:0x016d, B:74:0x0173, B:61:0x0117, B:64:0x0122, B:66:0x012d, B:60:0x0111, B:48:0x00ec, B:51:0x00f3, B:47:0x00e6, B:31:0x00ad, B:43:0x00e0, B:41:0x00d3), top: B:141:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0246 A[Catch: all -> 0x0278, TryCatch #4 {all -> 0x0278, blocks: (B:104:0x0229, B:106:0x022f, B:109:0x023c, B:111:0x0246, B:115:0x024d, B:19:0x006c, B:83:0x01c4, B:22:0x0085, B:77:0x0198, B:80:0x01a1, B:25:0x0094, B:69:0x0167, B:71:0x016d, B:74:0x0173, B:61:0x0117, B:64:0x0122, B:66:0x012d, B:60:0x0111, B:48:0x00ec, B:51:0x00f3, B:47:0x00e6, B:31:0x00ad, B:43:0x00e0, B:41:0x00d3), top: B:141:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x024c  */
    /* JADX WARN: Code duplicated, block: B:118:0x025c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0268  */
    /* JADX WARN: Code duplicated, block: B:124:0x0274  */
    /* JADX WARN: Code duplicated, block: B:129:0x027d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0295  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[Catch: all -> 0x0278, TryCatch #4 {all -> 0x0278, blocks: (B:104:0x0229, B:106:0x022f, B:109:0x023c, B:111:0x0246, B:115:0x024d, B:19:0x006c, B:83:0x01c4, B:22:0x0085, B:77:0x0198, B:80:0x01a1, B:25:0x0094, B:69:0x0167, B:71:0x016d, B:74:0x0173, B:61:0x0117, B:64:0x0122, B:66:0x012d, B:60:0x0111, B:48:0x00ec, B:51:0x00f3, B:47:0x00e6, B:31:0x00ad, B:43:0x00e0, B:41:0x00d3), top: B:141:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d A[Catch: all -> 0x0278, TryCatch #4 {all -> 0x0278, blocks: (B:104:0x0229, B:106:0x022f, B:109:0x023c, B:111:0x0246, B:115:0x024d, B:19:0x006c, B:83:0x01c4, B:22:0x0085, B:77:0x0198, B:80:0x01a1, B:25:0x0094, B:69:0x0167, B:71:0x016d, B:74:0x0173, B:61:0x0117, B:64:0x0122, B:66:0x012d, B:60:0x0111, B:48:0x00ec, B:51:0x00f3, B:47:0x00e6, B:31:0x00ad, B:43:0x00e0, B:41:0x00d3), top: B:141:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173 A[Catch: all -> 0x0278, TryCatch #4 {all -> 0x0278, blocks: (B:104:0x0229, B:106:0x022f, B:109:0x023c, B:111:0x0246, B:115:0x024d, B:19:0x006c, B:83:0x01c4, B:22:0x0085, B:77:0x0198, B:80:0x01a1, B:25:0x0094, B:69:0x0167, B:71:0x016d, B:74:0x0173, B:61:0x0117, B:64:0x0122, B:66:0x012d, B:60:0x0111, B:48:0x00ec, B:51:0x00f3, B:47:0x00e6, B:31:0x00ad, B:43:0x00e0, B:41:0x00d3), top: B:141:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x019e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00de, code lost:
    
        if (r0 != r11) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v27, types: [j1d] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v13, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [j1d] */
    /* JADX WARN: Type inference failed for: r13v8, types: [j1d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v15, types: [j1d] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [j1d] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [j1d] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.la3 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdi.j(la3):java.lang.Object");
    }

    @Override // defpackage.vmg
    public final void l(dtg dtgVar) {
        dtgVar.getClass();
        fz6 fz6Var = this.b;
        fz6Var.getClass();
        fz6Var.o.n(null, dtgVar);
    }

    @Override // defpackage.vmg
    public final boolean m() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vmg
    public final Object n(ja3 ja3Var) {
        edi ediVar;
        if (ja3Var instanceof edi) {
            ediVar = (edi) ja3Var;
            int i = ediVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ediVar.x = i - Integer.MIN_VALUE;
            } else {
                ediVar = new edi(this, (la3) ja3Var);
            }
        } else {
            ediVar = new edi(this, (la3) ja3Var);
        }
        Object objT = ediVar.v;
        int i2 = ediVar.x;
        if (i2 == 0) {
            d26.N(objT);
            wci wciVar = new wci(this, (byte) 1);
            ediVar.x = 1;
            f1i f1iVar = this.b.c;
            objT = i53.T(f1iVar.o, new s0i(f1iVar, wciVar, null), ediVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return new smg(((Number) objT).intValue(), 0, 6, 0);
    }

    @Override // defpackage.vmg
    public final Object p(umg umgVar) {
        Object objO = o(this.j, umgVar);
        return objO == jc3.q ? objO : woi.a;
    }

    @Override // defpackage.vmg
    public final Object r(ja3 ja3Var) {
        wci wciVar = new wci(this, (byte) 0);
        f1i f1iVar = this.b.c;
        return i53.T(f1iVar.o, new w0i(f1iVar, wciVar, null), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vmg
    public final Object s(ja3 ja3Var) {
        fdi fdiVar;
        if (ja3Var instanceof fdi) {
            fdiVar = (fdi) ja3Var;
            int i = fdiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdiVar.x = i - Integer.MIN_VALUE;
            } else {
                fdiVar = new fdi(this, (la3) ja3Var);
            }
        } else {
            fdiVar = new fdi(this, (la3) ja3Var);
        }
        Object obj = fdiVar.v;
        int i2 = fdiVar.x;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            fdiVar.x = 1;
            if (y(fdiVar) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        wci wciVar = new wci(this, (byte) 2);
        fdiVar.x = 2;
        f1i f1iVar = this.b.c;
        Object objT = i53.T(f1iVar.o, new e1i(f1iVar, wciVar, null), fdiVar);
        return objT == obj2 ? obj2 : objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object u(Set set, gng gngVar, la3 la3Var) {
        xci xciVar;
        ArrayList arrayList;
        boolean z;
        ezh ezhVar;
        if (la3Var instanceof xci) {
            xciVar = (xci) la3Var;
            int i = xciVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                xciVar.y = i - Integer.MIN_VALUE;
            } else {
                xciVar = new xci(this, la3Var);
            }
        } else {
            xciVar = new xci(this, la3Var);
        }
        Object obj = xciVar.w;
        int i2 = xciVar.y;
        int i3 = 0;
        Object[] objArr = 0;
        jc3 jc3Var = jc3.q;
        odi odiVar = this.f;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : set) {
                skg skgVar = (skg) obj2;
                gngVar.getClass();
                skgVar.getClass();
                switch (skgVar.ordinal()) {
                    case 0:
                        z = gngVar.a;
                        break;
                    case 1:
                        z = gngVar.b;
                        break;
                    case 2:
                        z = gngVar.c;
                        break;
                    case 3:
                        z = gngVar.d;
                        break;
                    case 4:
                        z = gngVar.e;
                        break;
                    case 5:
                        z = gngVar.f;
                        break;
                    case 6:
                        z = gngVar.g;
                        break;
                    case 7:
                        z = gngVar.h;
                        break;
                    case 8:
                        z = gngVar.i;
                        break;
                    case 9:
                        z = gngVar.j;
                        break;
                    case 10:
                        z = gngVar.k;
                        break;
                    case 11:
                        z = gngVar.l;
                        break;
                    case 12:
                        z = gngVar.m;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        z = gngVar.n;
                        break;
                    case 14:
                        z = gngVar.o;
                        break;
                    case 15:
                        z = gngVar.p;
                        break;
                    case 16:
                        z = gngVar.q;
                        break;
                    case 17:
                        z = gngVar.r;
                        break;
                    case 18:
                        z = gngVar.s;
                        break;
                    case 19:
                        z = gngVar.t;
                        break;
                    case 20:
                        z = gngVar.u;
                        break;
                    case 21:
                        z = gngVar.v;
                        break;
                    case 22:
                    case 27:
                    case 28:
                    case 29:
                        z = true;
                        break;
                    case 23:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        z = false;
                        break;
                    case 24:
                        z = gngVar.w;
                        break;
                    case 25:
                        z = gngVar.x;
                        break;
                    case 26:
                        z = gngVar.y;
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                if (!z) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                xciVar.v = arrayList2;
                xciVar.y = 1;
                Object objT = i53.T(odiVar.h, new ndi(odiVar, ja3Var, objArr == true ? 1 : 0), xciVar);
                if (objT != jc3Var) {
                    obj = objT;
                    arrayList = arrayList2;
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList = xciVar.v;
        d26.N(obj);
        m60 m60Var = obj instanceof m60 ? (m60) obj : null;
        if (m60Var != null && (ezhVar = (ezh) m60Var.a) != null) {
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                skg skgVar2 = (skg) obj3;
                String strV = v76.V(skgVar2, ezhVar);
                k3b k3bVar = strV != null ? new k3b(skgVar2, strV) : null;
                if (k3bVar != null) {
                    arrayList3.add(k3bVar);
                }
            }
            Map mapB0 = jk8.b0(arrayList3);
            if (!mapB0.isEmpty()) {
                xciVar.v = null;
                xciVar.y = 2;
                Object objT2 = i53.T(odiVar.h, new ji((byte) 14, ja3Var, (Object) odiVar, (Object) mapB0), xciVar);
                if (objT2 != jc3Var) {
                    objT2 = woiVar;
                }
                if (objT2 == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, la3 la3Var) {
        yci yciVar;
        if (la3Var instanceof yci) {
            yciVar = (yci) la3Var;
            int i = yciVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yciVar.x = i - Integer.MIN_VALUE;
            } else {
                yciVar = new yci(this, la3Var);
            }
        } else {
            yciVar = new yci(this, la3Var);
        }
        Object objW = yciVar.v;
        int i2 = yciVar.x;
        if (i2 == 0) {
            d26.N(objW);
            yciVar.x = 1;
            objW = w(str, yciVar);
            Object obj = jc3.q;
            if (objW == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objW);
        }
        f7j f7jVar = objW instanceof f7j ? (f7j) objW : null;
        if (f7jVar != null) {
            return f7jVar.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(String str, la3 la3Var) {
        zci zciVar;
        if (la3Var instanceof zci) {
            zciVar = (zci) la3Var;
            int i = zciVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zciVar.x = i - Integer.MIN_VALUE;
            } else {
                zciVar = new zci(this, la3Var);
            }
        } else {
            zciVar = new zci(this, la3Var);
        }
        Object objB = zciVar.v;
        int i2 = zciVar.x;
        try {
            if (i2 == 0) {
                d26.N(objB);
                ydi ydiVar = (ydi) this.e.getValue();
                zciVar.x = 1;
                objB = ydi.b(ydiVar, str, zciVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objB);
            }
            pbd pbdVar = (pbd) objB;
            int i3 = pbdVar.a;
            b7j b7jVar = i3 == 200 ? (b7j) pbdVar.d : null;
            if (b7jVar != null) {
                return new f7j(b7jVar);
            }
            if (i3 == 200 || i3 == 204) {
                return c7j.a;
            }
            return e7j.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        r4 = defpackage.ze0.f1(new defpackage.skg[]{r4, r2});
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable x(defpackage.la3 r8) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kdi.x(la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: Exception -> 0x0098, CancellationException -> 0x00ac, TryCatch #2 {CancellationException -> 0x00ac, Exception -> 0x0098, blocks: (B:13:0x002c, B:17:0x0036, B:27:0x0076, B:29:0x007e, B:31:0x0088, B:32:0x008a, B:18:0x003a, B:23:0x0049, B:25:0x0051, B:21:0x0041), top: B:41:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[Catch: Exception -> 0x0098, CancellationException -> 0x00ac, TryCatch #2 {CancellationException -> 0x00ac, Exception -> 0x0098, blocks: (B:13:0x002c, B:17:0x0036, B:27:0x0076, B:29:0x007e, B:31:0x0088, B:32:0x008a, B:18:0x003a, B:23:0x0049, B:25:0x0051, B:21:0x0041), top: B:41:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(la3 la3Var) {
        idi idiVar;
        pbd pbdVar;
        ct4 ct4Var;
        wv0 wv0Var;
        List list;
        ArrayList arrayListC0;
        if (la3Var instanceof idi) {
            idiVar = (idi) la3Var;
            int i = idiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                idiVar.x = i - Integer.MIN_VALUE;
            } else {
                idiVar = new idi(this, la3Var);
            }
        } else {
            idiVar = new idi(this, la3Var);
        }
        Object objH = idiVar.v;
        int i2 = idiVar.x;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objH);
                idiVar.x = 1;
                objH = h(idiVar);
                if (objH != obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                d26.N(objH);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(objH);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objH);
            }
            pbdVar = (pbd) objH;
            if (pbdVar.a()) {
                ct4Var = this.h;
                wv0Var = wv0.u;
                list = (List) pbdVar.d;
                if (list == null) {
                    list = mp4.q;
                }
                arrayListC0 = rn3.c0(list);
                idiVar.x = 3;
                if (ct4Var.a(wv0Var, arrayListC0, idiVar) == obj) {
                    return obj;
                }
            }
            return woiVar;
            if (((Boolean) objH).booleanValue()) {
                gu3 gu3Var = gu3.a;
                ea8 ea8VarO = gu3.O();
                eu3.Companion.getClass();
                String string = tl8.z(ea8VarO, 1, eu3.a).toString();
                ydi ydiVar = (ydi) this.e.getValue();
                idiVar.x = 2;
                objH = ydiVar.f(string, idiVar);
                if (objH != obj) {
                    pbdVar = (pbd) objH;
                    if (pbdVar.a()) {
                        ct4Var = this.h;
                        wv0Var = wv0.u;
                        list = (List) pbdVar.d;
                        if (list == null) {
                            list = mp4.q;
                        }
                        arrayListC0 = rn3.c0(list);
                        idiVar.x = 3;
                        if (ct4Var.a(wv0Var, arrayListC0, idiVar) == obj) {
                        }
                    }
                }
                return obj;
            }
            return woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.k.a, null, bjb.p("Calendar air-time sync failed: ", e2.getMessage()), false);
            return woiVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(la3 la3Var) {
        jdi jdiVar;
        if (la3Var instanceof jdi) {
            jdiVar = (jdi) la3Var;
            int i = jdiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jdiVar.x = i - Integer.MIN_VALUE;
            } else {
                jdiVar = new jdi(this, la3Var);
            }
        } else {
            jdiVar = new jdi(this, la3Var);
        }
        Object objM0 = jdiVar.v;
        int i2 = jdiVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            jdiVar.x = 1;
            objM0 = leg.M0(jdiVar, new tse(2, ja3Var, (byte) 11), this.g.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        return ((Number) objM0).intValue() > 0 ? ual.a0(skg.N) : tp4.q;
    }
}
