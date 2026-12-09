package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class etj {
    public final zmh a;
    public final rcj b;
    public final h1k c;
    public final qgh d;
    public final yy0 e;
    public final ql9 f;
    public final h4d g;
    public final ate h;
    public final mv9 i;
    public final rud j;
    public final wu4 k;
    public final w1j l;
    public final ob8 m;
    public final nd3 n;
    public final ld8 o;
    public final ef8 p;

    public etj(zmh zmhVar, rcj rcjVar, h1k h1kVar, qgh qghVar, yy0 yy0Var, ql9 ql9Var, h4d h4dVar, ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, w1j w1jVar, ob8 ob8Var, nd3 nd3Var, ld8 ld8Var) {
        zmhVar.getClass();
        rcjVar.getClass();
        h1kVar.getClass();
        qghVar.getClass();
        yy0Var.getClass();
        ql9Var.getClass();
        h4dVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        w1jVar.getClass();
        ob8Var.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        this.a = zmhVar;
        this.b = rcjVar;
        this.c = h1kVar;
        this.d = qghVar;
        this.e = yy0Var;
        this.f = ql9Var;
        this.g = h4dVar;
        this.h = ateVar;
        this.i = mv9Var;
        this.j = rudVar;
        this.k = wu4Var;
        this.l = w1jVar;
        this.m = ob8Var;
        this.n = nd3Var;
        this.o = ld8Var;
        this.p = new ef8("WetrakrMetadataRefresh");
    }

    public static Double b(r2k r2kVar) {
        vxj vxjVarJ;
        Double dA;
        if (r2kVar == null || (vxjVarJ = r2kVar.j()) == null || (dA = vxjVarJ.a()) == null || dA.doubleValue() <= 0.0d) {
            return null;
        }
        return dA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Enum a(Object obj, ut5 ut5Var, la3 la3Var) {
        bsj bsjVar;
        String str = this.p.a;
        if (la3Var instanceof bsj) {
            bsjVar = (bsj) la3Var;
            int i = bsjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bsjVar.x = i - Integer.MIN_VALUE;
            } else {
                bsjVar = new bsj(this, la3Var);
            }
        } else {
            bsjVar = new bsj(this, la3Var);
        }
        Object objP = bsjVar.v;
        int i2 = bsjVar.x;
        try {
            if (i2 == 0) {
                d26.N(objP);
                bsjVar.x = 1;
                objP = ut5Var.p(obj, bsjVar);
                jc3 jc3Var = jc3.q;
                if (objP == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objP);
            }
            return (yrj) objP;
        } catch (IOException e) {
            leg.X0(str, null, "Metadata refresh failed: " + e.getMessage(), false);
            return yrj.u;
        } catch (CancellationException e2) {
            throw e2;
        } catch (o9e e3) {
            leg.X0(str, null, "Metadata refresh got an unreadable response: " + e3.getMessage(), false);
            return yrj.u;
        } catch (xvj e4) {
            leg.X0(str, null, "Metadata refresh failed: " + e4.getMessage(), false);
            return yrj.u;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var, String str, boolean z) {
        csj csjVar;
        if (la3Var instanceof csj) {
            csjVar = (csj) la3Var;
            int i = csjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjVar.x = i - Integer.MIN_VALUE;
            } else {
                csjVar = new csj(this, la3Var);
            }
        } else {
            csjVar = new csj(this, la3Var);
        }
        Object objT = csjVar.v;
        int i2 = csjVar.x;
        if (i2 == 0) {
            d26.N(objT);
            csjVar.x = 1;
            objT = t(csjVar, str, z);
            Object obj = jc3.q;
            if (objT == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        asj asjVar = (asj) objT;
        if (asjVar != null) {
            return asjVar.b();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r10 == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.dsj
            if (r0 == 0) goto L13
            r0 = r10
            dsj r0 = (defpackage.dsj) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            dsj r0 = new dsj
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 0
            w1j r9 = r9.l
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L41
            if (r1 == r6) goto L3d
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            defpackage.d26.N(r10)
            goto L86
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r4
        L37:
            int r1 = r0.v
            defpackage.d26.N(r10)
            goto L6c
        L3d:
            defpackage.d26.N(r10)
            goto L54
        L41:
            defpackage.d26.N(r10)
            r0.y = r6
            tgd r10 = r9.a
            db8 r1 = new db8
            r8 = 7
            r1.<init>(r4, r8)
            java.lang.Object r10 = defpackage.leg.M0(r0, r1, r10, r5, r6)
            if (r10 == r7) goto L85
        L54:
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            r0.v = r1
            r0.y = r3
            tgd r10 = r9.a
            db8 r3 = new db8
            r8 = 5
            r3.<init>(r4, r8)
            java.lang.Object r10 = defpackage.leg.M0(r0, r3, r10, r5, r6)
            if (r10 == r7) goto L85
        L6c:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r10 = r10 + r1
            r0.v = r10
            r0.y = r2
            tgd r9 = r9.a
            db8 r10 = new db8
            r1 = 6
            r10.<init>(r4, r1)
            java.lang.Object r10 = defpackage.leg.M0(r0, r10, r9, r5, r6)
            if (r10 != r7) goto L86
        L85:
            return r7
        L86:
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.d(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:28:0x0104  */
    /* JADX WARN: Code duplicated, block: B:30:0x012b  */
    /* JADX WARN: Code duplicated, block: B:33:0x013c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0158  */
    /* JADX WARN: Code duplicated, block: B:39:0x0169  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x022a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.List, vt5] */
    public final Object e(boolean z, vt5 vt5Var, la3 la3Var) {
        esj esjVar;
        long jC;
        vt5 vt5Var2;
        long j;
        long j2;
        boolean z2;
        int iIntValue;
        long j3;
        Object objM0;
        Object obj;
        long j4;
        long j5;
        vt5 vt5Var3;
        boolean z3;
        int i;
        vt5 vt5Var4;
        List list;
        long j6;
        z25 z25VarQ;
        List list2;
        Object objA;
        long j7;
        long j8;
        boolean z4;
        long j9;
        Object obj2;
        boolean z5;
        long j10;
        long j11;
        long j12;
        smg smgVar;
        smg smgVar2;
        wv0 wv0Var;
        fsj fsjVar;
        if (la3Var instanceof esj) {
            esjVar = (esj) la3Var;
            int i2 = esjVar.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                esjVar.F = i2 - Integer.MIN_VALUE;
            } else {
                esjVar = new esj(this, la3Var);
            }
        } else {
            esjVar = new esj(this, la3Var);
        }
        esj esjVar2 = esjVar;
        Object objO = esjVar2.D;
        int i3 = esjVar2.F;
        mv9 mv9Var = this.i;
        ?? r5 = 0;
        jc3 jc3Var = jc3.q;
        switch (i3) {
            case 0:
                d26.N(objO);
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                h4d h4dVar = this.g;
                jC = jA - h4dVar.c();
                long jB = jA - h4dVar.b();
                vt5Var2 = vt5Var;
                esjVar2.w = vt5Var2;
                esjVar2.v = z;
                esjVar2.z = jA;
                esjVar2.A = jC;
                esjVar2.B = jB;
                esjVar2.F = 1;
                Object objM1 = leg.M0(esjVar2, new tu9(jC, jB, null, (byte) 0), mv9Var.a, true, false);
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                j = jA;
                objO = objM1;
                j2 = jB;
                z2 = z;
                iIntValue = ((Number) objO).intValue();
                if (iIntValue == 0) {
                    obj = jc3Var;
                    vt5Var4 = vt5Var2;
                    z3 = z2;
                    i = iIntValue;
                    list = mp4.q;
                    if (z3) {
                        esjVar2.w = vt5Var4;
                        esjVar2.x = list;
                        esjVar2.v = z3;
                        esjVar2.z = j;
                        esjVar2.A = jC;
                        esjVar2.B = j2;
                        esjVar2.C = i;
                        esjVar2.F = 3;
                        objA = this.d.a(esjVar2);
                        if (objA != obj) {
                            list2 = list;
                            objO = objA;
                            j6 = j2;
                            z25VarQ = (z25) objO;
                        }
                    } else {
                        z25 z25Var = z25.c;
                        j6 = j2;
                        z25VarQ = dq4.q();
                        list2 = list;
                    }
                    Object obj3 = obj;
                    vt5 vt5Var5 = vt5Var4;
                    j7 = jC;
                    j8 = j6;
                    z4 = z3;
                    cng cngVar = cng.B;
                    List list3 = list2;
                    gt5 ryiVar = new ryi((byte) 24);
                    ut5 eb1Var = new eb1(this, (byte) 27);
                    gt5 ryiVar2 = new ryi((byte) 25);
                    ut5 gsjVar = new gsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.v = z4;
                    esjVar2.z = j;
                    esjVar2.A = j7;
                    esjVar2.B = j8;
                    esjVar2.C = i;
                    esjVar2.F = 4;
                    j9 = j;
                    obj2 = obj3;
                    objO = o(cngVar, i, list3, vt5Var5, ryiVar, eb1Var, ryiVar2, z25VarQ, gsjVar, esjVar2);
                    if (objO != obj2) {
                        return obj2;
                    }
                    z5 = z4;
                    j10 = j8;
                    j11 = j7;
                    j12 = j9;
                    smgVar = (smg) objO;
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 5;
                    if (this.l.a(esjVar2) == obj2) {
                        return obj2;
                    }
                    smgVar2 = smgVar;
                    r5 = 0;
                    esjVar2.w = r5;
                    esjVar2.x = r5;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 6;
                    if (d(esjVar2) == obj2) {
                        return obj2;
                    }
                    wv0Var = wv0.x;
                    fsjVar = new fsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 7;
                    if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                        return obj2;
                    }
                    return smgVar2;
                }
                esjVar2.w = vt5Var2;
                esjVar2.v = z2;
                esjVar2.z = j;
                esjVar2.A = jC;
                esjVar2.B = j2;
                esjVar2.C = iIntValue;
                esjVar2.F = 2;
                j3 = j2;
                objM0 = leg.M0(esjVar2, new cv9(jC, j3, mv9Var, null, (byte) 0), mv9Var.a, true, false);
                obj = jc3Var;
                if (objM0 != obj) {
                    j4 = jC;
                    j5 = j;
                    vt5Var3 = vt5Var2;
                    z3 = z2;
                    i = iIntValue;
                    objO = objM0;
                    list = (List) objO;
                    j = j5;
                    long j13 = j3;
                    vt5Var4 = vt5Var3;
                    jC = j4;
                    j2 = j13;
                    if (z3) {
                        esjVar2.w = vt5Var4;
                        esjVar2.x = list;
                        esjVar2.v = z3;
                        esjVar2.z = j;
                        esjVar2.A = jC;
                        esjVar2.B = j2;
                        esjVar2.C = i;
                        esjVar2.F = 3;
                        objA = this.d.a(esjVar2);
                        if (objA != obj) {
                            list2 = list;
                            objO = objA;
                            j6 = j2;
                            z25VarQ = (z25) objO;
                        }
                    } else {
                        z25 z25Var2 = z25.c;
                        j6 = j2;
                        z25VarQ = dq4.q();
                        list2 = list;
                    }
                    Object obj4 = obj;
                    vt5 vt5Var6 = vt5Var4;
                    j7 = jC;
                    j8 = j6;
                    z4 = z3;
                    cng cngVar2 = cng.B;
                    List list4 = list2;
                    gt5 ryiVar3 = new ryi((byte) 24);
                    ut5 eb1Var2 = new eb1(this, (byte) 27);
                    gt5 ryiVar4 = new ryi((byte) 25);
                    ut5 gsjVar2 = new gsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.v = z4;
                    esjVar2.z = j;
                    esjVar2.A = j7;
                    esjVar2.B = j8;
                    esjVar2.C = i;
                    esjVar2.F = 4;
                    j9 = j;
                    obj2 = obj4;
                    objO = o(cngVar2, i, list4, vt5Var6, ryiVar3, eb1Var2, ryiVar4, z25VarQ, gsjVar2, esjVar2);
                    if (objO != obj2) {
                        return obj2;
                    }
                    z5 = z4;
                    j10 = j8;
                    j11 = j7;
                    j12 = j9;
                    smgVar = (smg) objO;
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 5;
                    if (this.l.a(esjVar2) == obj2) {
                        return obj2;
                    }
                    smgVar2 = smgVar;
                    r5 = 0;
                    esjVar2.w = r5;
                    esjVar2.x = r5;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 6;
                    if (d(esjVar2) == obj2) {
                        return obj2;
                    }
                    wv0Var = wv0.x;
                    fsjVar = new fsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 7;
                    if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                        return obj2;
                    }
                    return smgVar2;
                }
                return obj;
            case 1:
                j2 = esjVar2.B;
                long j14 = esjVar2.A;
                long j15 = esjVar2.z;
                z2 = esjVar2.v;
                vt5Var2 = esjVar2.w;
                d26.N(objO);
                j = j15;
                jC = j14;
                iIntValue = ((Number) objO).intValue();
                if (iIntValue == 0) {
                    obj = jc3Var;
                    vt5Var4 = vt5Var2;
                    z3 = z2;
                    i = iIntValue;
                    list = mp4.q;
                    if (z3) {
                        esjVar2.w = vt5Var4;
                        esjVar2.x = list;
                        esjVar2.v = z3;
                        esjVar2.z = j;
                        esjVar2.A = jC;
                        esjVar2.B = j2;
                        esjVar2.C = i;
                        esjVar2.F = 3;
                        objA = this.d.a(esjVar2);
                        if (objA != obj) {
                            list2 = list;
                            objO = objA;
                            j6 = j2;
                            z25VarQ = (z25) objO;
                        }
                    } else {
                        z25 z25Var3 = z25.c;
                        j6 = j2;
                        z25VarQ = dq4.q();
                        list2 = list;
                    }
                    Object obj5 = obj;
                    vt5 vt5Var7 = vt5Var4;
                    j7 = jC;
                    j8 = j6;
                    z4 = z3;
                    cng cngVar3 = cng.B;
                    List list5 = list2;
                    gt5 ryiVar5 = new ryi((byte) 24);
                    ut5 eb1Var3 = new eb1(this, (byte) 27);
                    gt5 ryiVar6 = new ryi((byte) 25);
                    ut5 gsjVar3 = new gsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.v = z4;
                    esjVar2.z = j;
                    esjVar2.A = j7;
                    esjVar2.B = j8;
                    esjVar2.C = i;
                    esjVar2.F = 4;
                    j9 = j;
                    obj2 = obj5;
                    objO = o(cngVar3, i, list5, vt5Var7, ryiVar5, eb1Var3, ryiVar6, z25VarQ, gsjVar3, esjVar2);
                    if (objO != obj2) {
                        return obj2;
                    }
                    z5 = z4;
                    j10 = j8;
                    j11 = j7;
                    j12 = j9;
                    smgVar = (smg) objO;
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 5;
                    if (this.l.a(esjVar2) == obj2) {
                        return obj2;
                    }
                    smgVar2 = smgVar;
                    r5 = 0;
                    esjVar2.w = r5;
                    esjVar2.x = r5;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 6;
                    if (d(esjVar2) == obj2) {
                        return obj2;
                    }
                    wv0Var = wv0.x;
                    fsjVar = new fsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 7;
                    if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                        return obj2;
                    }
                    return smgVar2;
                }
                esjVar2.w = vt5Var2;
                esjVar2.v = z2;
                esjVar2.z = j;
                esjVar2.A = jC;
                esjVar2.B = j2;
                esjVar2.C = iIntValue;
                esjVar2.F = 2;
                j3 = j2;
                objM0 = leg.M0(esjVar2, new cv9(jC, j3, mv9Var, null, (byte) 0), mv9Var.a, true, false);
                obj = jc3Var;
                if (objM0 != obj) {
                    j4 = jC;
                    j5 = j;
                    vt5Var3 = vt5Var2;
                    z3 = z2;
                    i = iIntValue;
                    objO = objM0;
                    list = (List) objO;
                    j = j5;
                    long j16 = j3;
                    vt5Var4 = vt5Var3;
                    jC = j4;
                    j2 = j16;
                    if (z3) {
                        esjVar2.w = vt5Var4;
                        esjVar2.x = list;
                        esjVar2.v = z3;
                        esjVar2.z = j;
                        esjVar2.A = jC;
                        esjVar2.B = j2;
                        esjVar2.C = i;
                        esjVar2.F = 3;
                        objA = this.d.a(esjVar2);
                        if (objA != obj) {
                            list2 = list;
                            objO = objA;
                            j6 = j2;
                            z25VarQ = (z25) objO;
                        }
                    } else {
                        z25 z25Var4 = z25.c;
                        j6 = j2;
                        z25VarQ = dq4.q();
                        list2 = list;
                    }
                    Object obj6 = obj;
                    vt5 vt5Var8 = vt5Var4;
                    j7 = jC;
                    j8 = j6;
                    z4 = z3;
                    cng cngVar4 = cng.B;
                    List list6 = list2;
                    gt5 ryiVar7 = new ryi((byte) 24);
                    ut5 eb1Var4 = new eb1(this, (byte) 27);
                    gt5 ryiVar8 = new ryi((byte) 25);
                    ut5 gsjVar4 = new gsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.v = z4;
                    esjVar2.z = j;
                    esjVar2.A = j7;
                    esjVar2.B = j8;
                    esjVar2.C = i;
                    esjVar2.F = 4;
                    j9 = j;
                    obj2 = obj6;
                    objO = o(cngVar4, i, list6, vt5Var8, ryiVar7, eb1Var4, ryiVar8, z25VarQ, gsjVar4, esjVar2);
                    if (objO != obj2) {
                        return obj2;
                    }
                    z5 = z4;
                    j10 = j8;
                    j11 = j7;
                    j12 = j9;
                    smgVar = (smg) objO;
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 5;
                    if (this.l.a(esjVar2) == obj2) {
                        return obj2;
                    }
                    smgVar2 = smgVar;
                    r5 = 0;
                    esjVar2.w = r5;
                    esjVar2.x = r5;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 6;
                    if (d(esjVar2) == obj2) {
                        return obj2;
                    }
                    wv0Var = wv0.x;
                    fsjVar = new fsj(this, null, (byte) 0);
                    esjVar2.w = null;
                    esjVar2.x = null;
                    esjVar2.y = smgVar2;
                    esjVar2.v = z5;
                    esjVar2.z = j12;
                    esjVar2.A = j11;
                    esjVar2.B = j10;
                    esjVar2.C = i;
                    esjVar2.F = 7;
                    if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                        return obj2;
                    }
                    return smgVar2;
                }
                return obj;
            case 2:
                i = esjVar2.C;
                long j17 = esjVar2.B;
                j4 = esjVar2.A;
                j5 = esjVar2.z;
                z3 = esjVar2.v;
                vt5Var3 = esjVar2.w;
                d26.N(objO);
                j3 = j17;
                obj = jc3Var;
                list = (List) objO;
                j = j5;
                long j18 = j3;
                vt5Var4 = vt5Var3;
                jC = j4;
                j2 = j18;
                if (z3) {
                    esjVar2.w = vt5Var4;
                    esjVar2.x = list;
                    esjVar2.v = z3;
                    esjVar2.z = j;
                    esjVar2.A = jC;
                    esjVar2.B = j2;
                    esjVar2.C = i;
                    esjVar2.F = 3;
                    objA = this.d.a(esjVar2);
                    if (objA != obj) {
                        list2 = list;
                        objO = objA;
                        j6 = j2;
                        z25VarQ = (z25) objO;
                    }
                    return obj;
                }
                z25 z25Var5 = z25.c;
                j6 = j2;
                z25VarQ = dq4.q();
                list2 = list;
                Object obj7 = obj;
                vt5 vt5Var9 = vt5Var4;
                j7 = jC;
                j8 = j6;
                z4 = z3;
                cng cngVar5 = cng.B;
                List list7 = list2;
                gt5 ryiVar9 = new ryi((byte) 24);
                ut5 eb1Var5 = new eb1(this, (byte) 27);
                gt5 ryiVar10 = new ryi((byte) 25);
                ut5 gsjVar5 = new gsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.v = z4;
                esjVar2.z = j;
                esjVar2.A = j7;
                esjVar2.B = j8;
                esjVar2.C = i;
                esjVar2.F = 4;
                j9 = j;
                obj2 = obj7;
                objO = o(cngVar5, i, list7, vt5Var9, ryiVar9, eb1Var5, ryiVar10, z25VarQ, gsjVar5, esjVar2);
                if (objO != obj2) {
                    return obj2;
                }
                z5 = z4;
                j10 = j8;
                j11 = j7;
                j12 = j9;
                smgVar = (smg) objO;
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 5;
                if (this.l.a(esjVar2) == obj2) {
                    return obj2;
                }
                smgVar2 = smgVar;
                r5 = 0;
                esjVar2.w = r5;
                esjVar2.x = r5;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 6;
                if (d(esjVar2) == obj2) {
                    return obj2;
                }
                wv0Var = wv0.x;
                fsjVar = new fsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 7;
                if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                    return obj2;
                }
                return smgVar2;
            case 3:
                i = esjVar2.C;
                long j19 = esjVar2.B;
                long j20 = esjVar2.A;
                long j21 = esjVar2.z;
                z3 = esjVar2.v;
                List list8 = esjVar2.x;
                vt5Var4 = esjVar2.w;
                d26.N(objO);
                obj = jc3Var;
                j = j21;
                list2 = list8;
                jC = j20;
                j2 = j19;
                j6 = j2;
                z25VarQ = (z25) objO;
                Object obj8 = obj;
                vt5 vt5Var10 = vt5Var4;
                j7 = jC;
                j8 = j6;
                z4 = z3;
                cng cngVar6 = cng.B;
                List list9 = list2;
                gt5 ryiVar11 = new ryi((byte) 24);
                ut5 eb1Var6 = new eb1(this, (byte) 27);
                gt5 ryiVar12 = new ryi((byte) 25);
                ut5 gsjVar6 = new gsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.v = z4;
                esjVar2.z = j;
                esjVar2.A = j7;
                esjVar2.B = j8;
                esjVar2.C = i;
                esjVar2.F = 4;
                j9 = j;
                obj2 = obj8;
                objO = o(cngVar6, i, list9, vt5Var10, ryiVar11, eb1Var6, ryiVar12, z25VarQ, gsjVar6, esjVar2);
                if (objO != obj2) {
                    return obj2;
                }
                z5 = z4;
                j10 = j8;
                j11 = j7;
                j12 = j9;
                smgVar = (smg) objO;
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 5;
                if (this.l.a(esjVar2) == obj2) {
                    return obj2;
                }
                smgVar2 = smgVar;
                r5 = 0;
                esjVar2.w = r5;
                esjVar2.x = r5;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 6;
                if (d(esjVar2) == obj2) {
                    return obj2;
                }
                wv0Var = wv0.x;
                fsjVar = new fsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 7;
                if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                    return obj2;
                }
                return smgVar2;
            case 4:
                i = esjVar2.C;
                j10 = esjVar2.B;
                j11 = esjVar2.A;
                j12 = esjVar2.z;
                z5 = esjVar2.v;
                d26.N(objO);
                obj2 = jc3Var;
                smgVar = (smg) objO;
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 5;
                if (this.l.a(esjVar2) == obj2) {
                    return obj2;
                }
                smgVar2 = smgVar;
                r5 = 0;
                esjVar2.w = r5;
                esjVar2.x = r5;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 6;
                if (d(esjVar2) == obj2) {
                    return obj2;
                }
                wv0Var = wv0.x;
                fsjVar = new fsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 7;
                if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                    return obj2;
                }
                return smgVar2;
            case 5:
                i = esjVar2.C;
                j10 = esjVar2.B;
                j11 = esjVar2.A;
                j12 = esjVar2.z;
                z5 = esjVar2.v;
                smgVar2 = esjVar2.y;
                d26.N(objO);
                obj2 = jc3Var;
                esjVar2.w = r5;
                esjVar2.x = r5;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 6;
                if (d(esjVar2) == obj2) {
                    return obj2;
                }
                wv0Var = wv0.x;
                fsjVar = new fsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 7;
                if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                    return obj2;
                }
                return smgVar2;
            case 6:
                i = esjVar2.C;
                j10 = esjVar2.B;
                j11 = esjVar2.A;
                j12 = esjVar2.z;
                z5 = esjVar2.v;
                smgVar2 = esjVar2.y;
                d26.N(objO);
                obj2 = jc3Var;
                wv0Var = wv0.x;
                fsjVar = new fsj(this, null, (byte) 0);
                esjVar2.w = null;
                esjVar2.x = null;
                esjVar2.y = smgVar2;
                esjVar2.v = z5;
                esjVar2.z = j12;
                esjVar2.A = j11;
                esjVar2.B = j10;
                esjVar2.C = i;
                esjVar2.F = 7;
                if (this.e.a(wv0Var, fsjVar, esjVar2) == obj2) {
                    return obj2;
                }
                return smgVar2;
            case 7:
                smg smgVar3 = esjVar2.y;
                d26.N(objO);
                return smgVar3;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object f(nv9 nv9Var, String str, la3 la3Var) {
        hsj hsjVar;
        nv9 nv9Var2;
        nv9 nv9Var3;
        wv0 wv0Var;
        qgj qgjVar;
        String str2 = str;
        if (la3Var instanceof hsj) {
            hsjVar = (hsj) la3Var;
            int i = hsjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hsjVar.z = i - Integer.MIN_VALUE;
            } else {
                hsjVar = new hsj(this, la3Var);
            }
        } else {
            hsjVar = new hsj(this, la3Var);
        }
        hsj hsjVar2 = hsjVar;
        Object objE = hsjVar2.x;
        int i2 = hsjVar2.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objE);
            if (gk7.B(nv9Var) == null || !xcg.X0(nv9Var.k())) {
                if (str2 == null) {
                    String strB = nv9Var.b();
                    hsjVar2.v = nv9Var;
                    hsjVar2.w = str2;
                    hsjVar2.z = 1;
                    objE = this.i.e(strB, hsjVar2);
                    if (objE != jc3Var) {
                        nv9Var3 = nv9Var;
                    }
                } else {
                    nv9Var2 = nv9Var;
                    String str3 = str2;
                    Set set = rl9.c;
                    gu3 gu3Var = gu3.a;
                    long jB = rl9.b(gu3.A(), this.g.c(), nv9Var2.b());
                    wv0Var = wv0.x;
                    qgjVar = new qgj(this, nv9Var2, str3, jB, (ja3) null);
                    hsjVar2.v = null;
                    hsjVar2.w = null;
                    hsjVar2.z = 2;
                    if (this.e.b(wv0Var, qgjVar, hsjVar2) == jc3Var) {
                    }
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objE);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = hsjVar2.w;
        nv9Var3 = hsjVar2.v;
        d26.N(objE);
        n0a n0aVar = (n0a) objE;
        String str4 = n0aVar != null ? n0aVar.f : null;
        if (str4 != null && !xcg.X0(str4)) {
            nv9Var2 = nv9Var3;
            String str5 = str2;
            Set set2 = rl9.c;
            gu3 gu3Var2 = gu3.a;
            long jB2 = rl9.b(gu3.A(), this.g.c(), nv9Var2.b());
            wv0Var = wv0.x;
            qgjVar = new qgj(this, nv9Var2, str5, jB2, (ja3) null);
            hsjVar2.v = null;
            hsjVar2.w = null;
            hsjVar2.z = 2;
            if (this.e.b(wv0Var, qgjVar, hsjVar2) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object g(cte cteVar, String str, la3 la3Var) {
        isj isjVar;
        cte cteVar2;
        String str2;
        if (la3Var instanceof isj) {
            isjVar = (isj) la3Var;
            int i = isjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                isjVar.z = i - Integer.MIN_VALUE;
            } else {
                isjVar = new isj(this, la3Var);
            }
        } else {
            isjVar = new isj(this, la3Var);
        }
        isj isjVar2 = isjVar;
        Object objK = isjVar2.x;
        int i2 = isjVar2.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objK);
            if (h7e.W(cteVar) == null || !xcg.X0(cteVar.q())) {
                String strD = cteVar.d();
                cteVar2 = cteVar;
                isjVar2.v = cteVar2;
                isjVar2.w = str;
                isjVar2.z = 1;
                objK = this.h.k(strD, isjVar2);
                if (objK != jc3Var) {
                    str2 = str;
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objK);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str3 = isjVar2.w;
        cte cteVar3 = isjVar2.v;
        d26.N(objK);
        str2 = str3;
        cteVar2 = cteVar3;
        cze czeVar = (cze) objK;
        if (czeVar != null && (str2 != null || !xcg.X0(czeVar.y()))) {
            Set set = rl9.c;
            gu3 gu3Var = gu3.a;
            long jB = rl9.b(gu3.A(), this.g.c(), cteVar2.d());
            wv0 wv0Var = wv0.x;
            jsj jsjVar = new jsj(this, cteVar2, str2, jB, czeVar, null);
            isjVar2.v = null;
            isjVar2.w = null;
            isjVar2.z = 2;
            if (this.e.b(wv0Var, jsjVar, isjVar2) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if (r8.a(r0) != r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r9, defpackage.zrj r10, defpackage.la3 r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.ksj
            if (r0 == 0) goto L13
            r0 = r11
            ksj r0 = (defpackage.ksj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ksj r0 = new ksj
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r8 = r0.x
            int r11 = r0.z
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r11 == 0) goto L40
            if (r11 == r3) goto L3a
            if (r11 == r2) goto L36
            if (r11 == r1) goto L30
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L30:
            java.lang.Throwable r9 = r0.w
            defpackage.d26.N(r8)
            goto L9a
        L36:
            defpackage.d26.N(r8)
            goto L84
        L3a:
            zrj r10 = r0.v
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L87
            goto L76
        L40:
            defpackage.d26.N(r8)
            vt5 r8 = r10.e()
            if (r8 == 0) goto L64
            ol9 r11 = r10.k()
            int r11 = r11.b()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r11)
            ol9 r11 = r10.k()
            int r11 = r11.c
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r11)
            r8.g(r6, r7, r4)
        L64:
            z25 r8 = r10.b()     // Catch: java.lang.Throwable -> L87
            ut5 r8 = r8.c()     // Catch: java.lang.Throwable -> L87
            r0.v = r10     // Catch: java.lang.Throwable -> L87
            r0.z = r3     // Catch: java.lang.Throwable -> L87
            java.lang.Object r8 = r8.p(r9, r0)     // Catch: java.lang.Throwable -> L87
            if (r8 == r5) goto L99
        L76:
            ol9 r8 = r10.k()
            r0.v = r4
            r0.z = r2
            java.lang.Object r8 = r8.a(r0)
            if (r8 == r5) goto L99
        L84:
            woi r8 = defpackage.woi.a
            return r8
        L87:
            r8 = move-exception
            r9 = r8
            ol9 r8 = r10.k()
            r0.v = r4
            r0.w = r9
            r0.z = r1
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r5) goto L9a
        L99:
            return r5
        L9a:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.h(java.lang.String, zrj, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #0 {all -> 0x0125, blocks: (B:20:0x0048, B:23:0x0051, B:45:0x00dc, B:48:0x00f6, B:50:0x00fa, B:26:0x0059, B:33:0x0099, B:37:0x00a5, B:41:0x00bf, B:42:0x00c4, B:43:0x00c5, B:44:0x00d1, B:31:0x0089), top: B:61:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0110 A[PHI: r13
      0x0110: PHI (r13v4 zrj) = (r13v2 zrj), (r13v2 zrj), (r13v7 zrj) binds: [B:49:0x00f8, B:51:0x010e, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0120, code lost:
    
        if (r11.a(r0) != r8) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Object r12, defpackage.zrj r13, defpackage.la3 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.i(java.lang.Object, zrj, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0134, code lost:
    
        if (r2 == r13) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.n0a r19, defpackage.la3 r20) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.j(n0a, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0188, code lost:
    
        if (r0 == r15) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.cze r22, defpackage.la3 r23) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.k(cze, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007e -> B:21:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object l(defpackage.ue2 r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.qsj
            if (r0 == 0) goto L13
            r0 = r11
            qsj r0 = (defpackage.qsj) r0
            int r1 = r0.D
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.D = r1
            goto L18
        L13:
            qsj r0 = new qsj
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.B
            int r1 = r0.D
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 != r2) goto L33
            int r9 = r0.A
            int r10 = r0.z
            int r1 = r0.y
            int r3 = r0.x
            gt5 r5 = r0.w
            java.util.Iterator r6 = r0.v
            defpackage.d26.N(r11)
            goto L81
        L33:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r3
        L39:
            defpackage.d26.N(r11)
            ssj r11 = new ssj
            r11.<init>(r9, r10, r3, r4)
            ssj r1 = new ssj
            r1.<init>(r9, r10, r3, r2)
            r9 = 2
            gt5[] r9 = new defpackage.gt5[r9]
            r9[r4] = r11
            r9[r2] = r1
            java.util.List r9 = defpackage.bn1.O(r9)
            java.util.Iterator r9 = r9.iterator()
            r10 = r4
            r11 = r10
            r1 = r11
        L58:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L9a
            java.lang.Object r3 = r9.next()
            gt5 r3 = (defpackage.gt5) r3
            r6 = r9
            r5 = r3
            r9 = r4
            r3 = r10
            r10 = r1
            r1 = r11
        L6a:
            r0.v = r6
            r0.w = r5
            r0.x = r3
            r0.y = r1
            r0.z = r10
            r0.A = r9
            r0.D = r2
            java.lang.Object r11 = r5.j(r0)
            jc3 r7 = defpackage.jc3.q
            if (r11 != r7) goto L81
            return r7
        L81:
            smg r11 = (defpackage.smg) r11
            int r7 = r11.a
            int r3 = r3 + r7
            int r8 = r11.b
            int r1 = r1 + r8
            int r11 = r11.c
            int r7 = r7 + r8
            if (r7 <= 0) goto L93
            int r9 = r9 + r2
            r7 = 30
            if (r9 < r7) goto L6a
        L93:
            int r9 = r10 + r11
            r11 = r1
            r10 = r3
            r1 = r9
            r9 = r6
            goto L58
        L9a:
            smg r9 = new smg
            r9.<init>(r10, r11, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.l(ue2, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object m(n0a n0aVar, ja3 ja3Var) {
        tsj tsjVar;
        if (ja3Var instanceof tsj) {
            tsjVar = (tsj) ja3Var;
            int i = tsjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tsjVar.x = i - Integer.MIN_VALUE;
            } else {
                tsjVar = new tsj(this, ja3Var);
            }
        } else {
            tsjVar = new tsj(this, ja3Var);
        }
        tsj tsjVar2 = tsjVar;
        Object obj = tsjVar2.v;
        int i2 = tsjVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            Set set = rl9.c;
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            String str = n0aVar.q;
            h4d h4dVar = this.g;
            long jC = rl9.c(jA, h4dVar.c(), h4dVar.b(), str);
            wv0 wv0Var = wv0.x;
            px8 px8Var = new px8((byte) 3, jC, null, this, n0aVar);
            tsjVar2.x = 1;
            Object objA = this.e.a(wv0Var, px8Var, tsjVar2);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object n(cze czeVar, ja3 ja3Var) {
        usj usjVar;
        if (ja3Var instanceof usj) {
            usjVar = (usj) ja3Var;
            int i = usjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                usjVar.x = i - Integer.MIN_VALUE;
            } else {
                usjVar = new usj(this, ja3Var);
            }
        } else {
            usjVar = new usj(this, ja3Var);
        }
        usj usjVar2 = usjVar;
        Object obj = usjVar2.v;
        int i2 = usjVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            Set set = rl9.c;
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            String strX = czeVar.x();
            h4d h4dVar = this.g;
            long jD = rl9.d(jA, h4dVar.c(), h4dVar.b(), strX);
            wv0 wv0Var = wv0.x;
            px8 px8Var = new px8((byte) 4, jD, null, this, czeVar);
            usjVar2.x = 1;
            Object objA = this.e.a(wv0Var, px8Var, usjVar2);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x016b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d5, code lost:
    
        if (r9.b(r0, r19, r7) != r15) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0196, code lost:
    
        if (r9.b(r2, r4, r7) == r15) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r23v1, types: [ut5] */
    /* JADX WARN: Type inference failed for: r24v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r24v1, types: [ut5] */
    /* JADX WARN: Type inference failed for: r27v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.cng r19, int r20, java.util.List r21, defpackage.vt5 r22, defpackage.gt5 r23, defpackage.ut5 r24, defpackage.gt5 r25, defpackage.z25 r26, defpackage.ut5 r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.o(cng, int, java.util.List, vt5, gt5, ut5, gt5, z25, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00de  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:28:0x0116  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:35:0x014a  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x01c5 A[PHI: r2 r3 r5 r7 r9 r14
      0x01c5: PHI (r2v17 int) = (r2v15 int), (r2v19 int) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r3v16 long) = (r3v14 long), (r3v17 long) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r5v18 long) = (r5v16 long), (r5v19 long) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r7v17 long) = (r7v15 long), (r7v18 long) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r9v14 boolean) = (r9v12 boolean), (r9v15 boolean) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x01c5: PHI (r14v18 smg) = (r14v17 smg), (r14v19 smg) binds: [B:40:0x01c3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x013b, code lost:
    
        if (r1 != r13) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(boolean r27, defpackage.vt5 r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etj.p(boolean, vt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum q(long j, la3 la3Var, String str) {
        xsj xsjVar;
        if (la3Var instanceof xsj) {
            xsjVar = (xsj) la3Var;
            int i = xsjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xsjVar.x = i - Integer.MIN_VALUE;
            } else {
                xsjVar = new xsj(this, la3Var);
            }
        } else {
            xsjVar = new xsj(this, la3Var);
        }
        Object obj = xsjVar.v;
        int i2 = xsjVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.x;
            ysj ysjVar = new ysj(this, str, j, null, (byte) 0);
            xsjVar.x = 1;
            Object objA = this.e.a(wv0Var, ysjVar, xsjVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return yrj.t;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum r(long j, la3 la3Var, String str) {
        zsj zsjVar;
        if (la3Var instanceof zsj) {
            zsjVar = (zsj) la3Var;
            int i = zsjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zsjVar.x = i - Integer.MIN_VALUE;
            } else {
                zsjVar = new zsj(this, la3Var);
            }
        } else {
            zsjVar = new zsj(this, la3Var);
        }
        Object obj = zsjVar.v;
        int i2 = zsjVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.x;
            ysj ysjVar = new ysj(this, str, j, null, (byte) 1);
            zsjVar.x = 1;
            Object objA = this.e.a(wv0Var, ysjVar, zsjVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return yrj.t;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(String str, String str2, String str3, la3 la3Var) throws xvj {
        atj atjVar;
        String str4;
        long j;
        Long lD;
        if (la3Var instanceof atj) {
            atjVar = (atj) la3Var;
            int i = atjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjVar.A = i - Integer.MIN_VALUE;
            } else {
                atjVar = new atj(this, la3Var);
            }
        } else {
            atjVar = new atj(this, la3Var);
        }
        Object obj = atjVar.y;
        int i2 = atjVar.A;
        if (i2 == 0) {
            d26.N(obj);
            Long lJ0 = edg.J0(str3);
            if (lJ0 != null) {
                long jLongValue = lJ0.longValue();
                atjVar.v = str;
                atjVar.w = str2;
                atjVar.x = jLongValue;
                atjVar.A = 1;
                Object objF = this.b.f(jLongValue, atjVar, str);
                jc3 jc3Var = jc3.q;
                if (objF == jc3Var) {
                    return jc3Var;
                }
                obj = objF;
                str4 = str;
                j = jLongValue;
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = atjVar.x;
        str2 = atjVar.w;
        str4 = atjVar.v;
        d26.N(obj);
        pbd pbdVar = (pbd) obj;
        if (pbdVar.a != 404) {
            if (!pbdVar.a()) {
                StringBuilder sbS = tb2.s("HTTP ", pbdVar.a, " reading ", str4, "/");
                sbS.append(j);
                throw new xvj(sbS.toString());
            }
            r2k r2kVar = (r2k) pbdVar.d;
            if (r2kVar != null && e77.i(r2kVar.q(), str2) && (lD = r2kVar.d()) != null && lD.longValue() == j) {
                return r2kVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var, String str, boolean z) {
        btj btjVar;
        if (la3Var instanceof btj) {
            btjVar = (btj) la3Var;
            int i = btjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                btjVar.y = i - Integer.MIN_VALUE;
            } else {
                btjVar = new btj(this, la3Var);
            }
        } else {
            btjVar = new btj(this, la3Var);
        }
        Object objW = btjVar.w;
        int i2 = btjVar.y;
        try {
            if (i2 == 0) {
                d26.N(objW);
                bi8 bi8Var = new bi8(this, z, str, null);
                btjVar.v = str;
                btjVar.y = 1;
                objW = bv3.W(2000L, bi8Var, btjVar);
                jc3 jc3Var = jc3.q;
                if (objW == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = btjVar.v;
                d26.N(objW);
            }
            return (asj) objW;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.p.a, null, cg5.n("Title ", str, " not read: ", e2.getMessage()), false);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object u(String str, Integer num, String str2, Integer num2, Double d, String str3, String str4, long j, la3 la3Var) {
        ctj ctjVar;
        jc3 jc3Var;
        String str5;
        Integer num3;
        long j2;
        if (la3Var instanceof ctj) {
            ctjVar = (ctj) la3Var;
            int i = ctjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctjVar.A = i - Integer.MIN_VALUE;
            } else {
                ctjVar = new ctj(this, la3Var);
            }
        } else {
            ctjVar = new ctj(this, la3Var);
        }
        ctj ctjVar2 = ctjVar;
        Object obj = ctjVar2.y;
        int i2 = ctjVar2.A;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            ctjVar2.v = str;
            ctjVar2.w = num2;
            ctjVar2.x = j;
            ctjVar2.A = 1;
            jc3Var = jc3Var2;
            if (this.i.E(str, num, str2, num2, d, str3, str4, j, ctjVar2) != jc3Var) {
                str5 = str;
                num3 = num2;
                j2 = j;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            j2 = ctjVar2.x;
            num3 = ctjVar2.w;
            str5 = ctjVar2.v;
            d26.N(obj);
            jc3Var = jc3Var2;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        s06.k(((Number) obj).intValue());
        return woi.a;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            ctjVar2.v = null;
            ctjVar2.w = null;
            ctjVar2.x = j2;
            ctjVar2.A = 2;
            Object objD = this.l.D(iIntValue, ctjVar2, str5);
            if (objD != jc3Var) {
                obj = objD;
                s06.k(((Number) obj).intValue());
            }
            return jc3Var;
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Double, java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object v(String str, Integer num, String str2, Integer num2, String str3, String str4, Integer num3, long j, Double d, String str5, Integer num4, la3 la3Var) {
        dtj dtjVar;
        Integer num5;
        Integer num6;
        String str6;
        String str7;
        String str8;
        String str9;
        Object obj;
        ate ateVar;
        Integer num7;
        Integer num8;
        String str10;
        Double d2;
        String str11;
        long j2;
        long j3;
        String str12;
        String str13;
        ?? r5;
        if (la3Var instanceof dtj) {
            dtjVar = (dtj) la3Var;
            int i = dtjVar.K;
            if ((i & Integer.MIN_VALUE) != 0) {
                dtjVar.K = i - Integer.MIN_VALUE;
            } else {
                dtjVar = new dtj(this, la3Var);
            }
        } else {
            dtjVar = new dtj(this, la3Var);
        }
        Object obj2 = dtjVar.I;
        int i2 = dtjVar.K;
        woi woiVar = woi.a;
        ate ateVar2 = this.h;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            dtjVar.v = str;
            dtjVar.w = str3;
            dtjVar.x = str4;
            num5 = num3;
            dtjVar.y = num5;
            dtjVar.z = d;
            dtjVar.A = str5;
            dtjVar.B = num4;
            dtjVar.C = ateVar2;
            dtjVar.D = str;
            num6 = num;
            dtjVar.E = num6;
            str6 = str2;
            dtjVar.F = str6;
            dtjVar.G = num2;
            dtjVar.H = j;
            dtjVar.K = 1;
            Object objM0 = leg.M0(dtjVar, new n90(str, null, (byte) 18), this.k.a, true, false);
            if (objM0 != jc3Var) {
                str7 = str4;
                str8 = str;
                str9 = str8;
                obj = objM0;
                ateVar = ateVar2;
                num7 = num4;
                num8 = num2;
                str10 = str3;
                d2 = d;
                str11 = str5;
                j2 = j;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            long j4 = dtjVar.H;
            num8 = dtjVar.G;
            str6 = dtjVar.F;
            Integer num9 = dtjVar.E;
            String str14 = dtjVar.D;
            ate ateVar3 = dtjVar.C;
            Integer num10 = dtjVar.B;
            String str15 = dtjVar.A;
            Double d3 = dtjVar.z;
            Integer num11 = dtjVar.y;
            String str16 = dtjVar.x;
            String str17 = dtjVar.w;
            str9 = dtjVar.v;
            d26.N(obj2);
            str11 = str15;
            num5 = num11;
            d2 = d3;
            num6 = num9;
            obj = obj2;
            num7 = num10;
            str8 = str14;
            str10 = str17;
            ateVar = ateVar3;
            j2 = j4;
            str7 = str16;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = dtjVar.H;
            str12 = dtjVar.A;
            str13 = dtjVar.v;
            d26.N(obj2);
            woiVar = woiVar;
            r5 = 0;
        }
        dtjVar.v = r5;
        dtjVar.w = r5;
        dtjVar.x = r5;
        dtjVar.y = r5;
        dtjVar.z = r5;
        dtjVar.A = r5;
        dtjVar.B = r5;
        dtjVar.H = j3;
        dtjVar.K = 3;
        if (ateVar2.N(str13, str12, dtjVar) != jc3Var) {
            return jc3Var;
        }
        return woiVar;
        Integer num12 = (Integer) obj;
        if (num12 != null) {
            num7 = num12;
        }
        dtjVar.v = str9;
        String str18 = str9;
        dtjVar.w = null;
        dtjVar.x = null;
        dtjVar.y = null;
        dtjVar.z = null;
        dtjVar.A = str11;
        dtjVar.B = null;
        dtjVar.C = null;
        dtjVar.D = null;
        dtjVar.E = null;
        dtjVar.F = null;
        dtjVar.G = null;
        dtjVar.H = j2;
        dtjVar.K = 2;
        long j5 = j2;
        Object objM1 = leg.M0(dtjVar, new yse(num6, str6, num8, num7, str10, str7, num5, d2, j5, str8, null), ateVar.a, false, true);
        if (objM1 != jc3Var) {
            objM1 = woiVar;
        }
        if (objM1 != jc3Var) {
            j3 = j5;
            str12 = str11;
            str13 = str18;
            r5 = 0;
            dtjVar.v = r5;
            dtjVar.w = r5;
            dtjVar.x = r5;
            dtjVar.y = r5;
            dtjVar.z = r5;
            dtjVar.A = r5;
            dtjVar.B = r5;
            dtjVar.H = j3;
            dtjVar.K = 3;
            if (ateVar2.N(str13, str12, dtjVar) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }
}
