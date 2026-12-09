package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class kgf {
    public static final long r;
    public static final Set s;
    public final m6f a;
    public final zmh b;
    public final yy0 c;
    public final ate d;
    public final mv9 e;
    public final rud f;
    public final wu4 g;
    public final qb9 h;
    public final w1j i;
    public final cd9 j;
    public final gnf k;
    public final zsg l;
    public final h4d m;
    public final ql9 n;
    public final inf o;
    public final lpf p;
    public final ef8 q;

    static {
        xw2 xw2Var = uk4.t;
        r = uk4.d(bki.d0(1, yk4.HOURS));
        s = ze0.f1(new String[]{"ended", "canceled", "cancelled", "released"});
    }

    public kgf(m6f m6fVar, zmh zmhVar, yy0 yy0Var, ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, qb9 qb9Var, w1j w1jVar, cd9 cd9Var, gnf gnfVar, zsg zsgVar, h4d h4dVar, ql9 ql9Var, inf infVar, lpf lpfVar) {
        m6fVar.getClass();
        zmhVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        qb9Var.getClass();
        w1jVar.getClass();
        cd9Var.getClass();
        gnfVar.getClass();
        zsgVar.getClass();
        h4dVar.getClass();
        ql9Var.getClass();
        infVar.getClass();
        lpfVar.getClass();
        this.a = m6fVar;
        this.b = zmhVar;
        this.c = yy0Var;
        this.d = ateVar;
        this.e = mv9Var;
        this.f = rudVar;
        this.g = wu4Var;
        this.h = qb9Var;
        this.i = w1jVar;
        this.j = cd9Var;
        this.k = gnfVar;
        this.l = zsgVar;
        this.m = h4dVar;
        this.n = ql9Var;
        this.o = infVar;
        this.p = lpfVar;
        this.q = new ef8("SimklMetadataRefresh");
    }

    public static long e(String str, lff lffVar) {
        Set set = rl9.c;
        gu3 gu3Var = gu3.a;
        return rl9.b(gu3.A(), lffVar.a(), str);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x012e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0132  */
    /* JADX WARN: Code duplicated, block: B:36:0x0159  */
    /* JADX WARN: Code duplicated, block: B:39:0x015e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0165  */
    /* JADX WARN: Code duplicated, block: B:43:0x0186  */
    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [cze, java.lang.Integer, kff] */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final Object a(cze czeVar, kff kffVar, Integer num, la3 la3Var) {
        mff mffVar;
        cze czeVar2;
        kff kffVar2;
        Integer num2;
        String strG;
        String strA;
        cze czeVar3;
        kff kffVar3;
        Integer num3;
        jc3 jc3Var;
        Integer num4;
        cze czeVar4;
        kff kffVar4;
        Integer num5;
        Object objM0;
        kff kffVar5;
        Object objM1;
        ?? r7;
        Object objM2;
        Integer num6;
        Object objM3;
        if (la3Var instanceof mff) {
            mffVar = (mff) la3Var;
            int i = mffVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                mffVar.A = i - Integer.MIN_VALUE;
            } else {
                mffVar = new mff(this, la3Var);
            }
        } else {
            mffVar = new mff(this, la3Var);
        }
        Object obj = mffVar.y;
        int i2 = mffVar.A;
        qb9 qb9Var = this.h;
        ate ateVar = this.d;
        woi woiVar = woi.a;
        jc3 jc3Var2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                String strG2 = czeVar.g();
                Double dI = kffVar.i();
                Integer numM = kffVar.m();
                String strJ = kffVar.j();
                Integer numH = kffVar.h();
                String strK = kffVar.k();
                String strC = kffVar.c();
                czeVar2 = czeVar;
                mffVar.v = czeVar2;
                kffVar2 = kffVar;
                mffVar.w = kffVar2;
                num2 = num;
                mffVar.x = num2;
                mffVar.A = 1;
                Object objM4 = leg.M0(mffVar, new mb8(dI, numM, strJ, numH, strK, strC, strG2, (ja3) null), ateVar.a, false, true);
                if (objM4 != jc3Var2) {
                    objM4 = woiVar;
                }
                if (objM4 != jc3Var2) {
                    strG = czeVar2.g();
                    strA = kffVar2.a();
                    mffVar.v = czeVar2;
                    mffVar.w = kffVar2;
                    mffVar.x = num2;
                    mffVar.A = 2;
                    if (ateVar.N(strG, strA, mffVar) != jc3Var2) {
                        Integer num7 = num2;
                        czeVar3 = czeVar2;
                        kffVar3 = kffVar2;
                        num3 = num7;
                        if (czeVar3.H()) {
                            String strG3 = czeVar3.g();
                            vh9 vh9Var = wh9.Companion;
                            String strG4 = kffVar3.g();
                            String strD = kffVar3.d();
                            String strE = kffVar3.e();
                            String strF = kffVar3.f();
                            Integer numH2 = kffVar3.h();
                            String strK2 = kffVar3.k();
                            mffVar.v = czeVar3;
                            mffVar.w = kffVar3;
                            mffVar.x = num3;
                            mffVar.A = 3;
                            czeVar4 = czeVar3;
                            kffVar4 = kffVar3;
                            num5 = num3;
                            jc3Var = jc3Var2;
                            objM0 = leg.M0(mffVar, new ob9(strG4, strD, strE, strF, numH2, strK2, strG3, qb9Var, null), qb9Var.a, false, true);
                            if (objM0 != jc3Var) {
                                objM0 = woiVar;
                            }
                            if (objM0 == jc3Var) {
                                return jc3Var;
                            }
                            kffVar5 = kffVar4;
                            czeVar3 = czeVar4;
                            num4 = num5;
                            String strG5 = czeVar3.g();
                            String strB = kffVar5.b();
                            mffVar.v = czeVar3;
                            mffVar.w = null;
                            mffVar.x = num4;
                            mffVar.A = 4;
                            objM1 = leg.M0(mffVar, new ku4(strB, strG5, null, (byte) 16), ateVar.a, false, true);
                            if (objM1 != jc3Var) {
                                objM1 = woiVar;
                            }
                            if (objM1 == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            Integer num8 = num3;
                            jc3Var = jc3Var2;
                            num4 = num8;
                        }
                        if (num4 != null) {
                            String strG6 = czeVar3.g();
                            int iIntValue = num4.intValue();
                            mffVar.v = czeVar3;
                            r7 = 0;
                            mffVar.w = null;
                            mffVar.x = num4;
                            mffVar.A = 5;
                            objM2 = leg.M0(mffVar, new nud(iIntValue, strG6, (ja3) (0 == true ? 1 : 0), (byte) 17), ateVar.a, false, true);
                            if (objM2 != jc3Var) {
                                objM2 = woiVar;
                            }
                            if (objM2 == jc3Var) {
                                return jc3Var;
                            }
                            num6 = num4;
                            String strG7 = czeVar3.g();
                            int iIntValue2 = num6.intValue();
                            wh9 wh9Var = wh9.u;
                            mffVar.v = r7;
                            mffVar.w = r7;
                            mffVar.x = r7;
                            mffVar.A = 6;
                            objM3 = leg.M0(mffVar, new k45(iIntValue2, strG7, (Object) qb9Var, wh9Var, (ja3) null, (byte) 1), qb9Var.a, false, true);
                            if (objM3 != jc3Var) {
                                objM3 = woiVar;
                            }
                            if (objM3 == jc3Var) {
                                return jc3Var;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var2;
            case 1:
                Integer num9 = mffVar.x;
                kff kffVar6 = mffVar.w;
                cze czeVar5 = mffVar.v;
                d26.N(obj);
                num2 = num9;
                kffVar2 = kffVar6;
                czeVar2 = czeVar5;
                strG = czeVar2.g();
                strA = kffVar2.a();
                mffVar.v = czeVar2;
                mffVar.w = kffVar2;
                mffVar.x = num2;
                mffVar.A = 2;
                if (ateVar.N(strG, strA, mffVar) != jc3Var2) {
                    Integer num10 = num2;
                    czeVar3 = czeVar2;
                    kffVar3 = kffVar2;
                    num3 = num10;
                    if (czeVar3.H()) {
                        String strG8 = czeVar3.g();
                        vh9 vh9Var2 = wh9.Companion;
                        String strG9 = kffVar3.g();
                        String strD2 = kffVar3.d();
                        String strE2 = kffVar3.e();
                        String strF2 = kffVar3.f();
                        Integer numH3 = kffVar3.h();
                        String strK3 = kffVar3.k();
                        mffVar.v = czeVar3;
                        mffVar.w = kffVar3;
                        mffVar.x = num3;
                        mffVar.A = 3;
                        czeVar4 = czeVar3;
                        kffVar4 = kffVar3;
                        num5 = num3;
                        jc3Var = jc3Var2;
                        objM0 = leg.M0(mffVar, new ob9(strG9, strD2, strE2, strF2, numH3, strK3, strG8, qb9Var, null), qb9Var.a, false, true);
                        if (objM0 != jc3Var) {
                            objM0 = woiVar;
                        }
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                        kffVar5 = kffVar4;
                        czeVar3 = czeVar4;
                        num4 = num5;
                        String strG10 = czeVar3.g();
                        String strB2 = kffVar5.b();
                        mffVar.v = czeVar3;
                        mffVar.w = null;
                        mffVar.x = num4;
                        mffVar.A = 4;
                        objM1 = leg.M0(mffVar, new ku4(strB2, strG10, null, (byte) 16), ateVar.a, false, true);
                        if (objM1 != jc3Var) {
                            objM1 = woiVar;
                        }
                        if (objM1 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        Integer num11 = num3;
                        jc3Var = jc3Var2;
                        num4 = num11;
                    }
                    if (num4 != null) {
                        String strG11 = czeVar3.g();
                        int iIntValue3 = num4.intValue();
                        mffVar.v = czeVar3;
                        r7 = 0;
                        mffVar.w = null;
                        mffVar.x = num4;
                        mffVar.A = 5;
                        objM2 = leg.M0(mffVar, new nud(iIntValue3, strG11, (ja3) (0 == true ? 1 : 0), (byte) 17), ateVar.a, false, true);
                        if (objM2 != jc3Var) {
                            objM2 = woiVar;
                        }
                        if (objM2 == jc3Var) {
                            return jc3Var;
                        }
                        num6 = num4;
                        String strG12 = czeVar3.g();
                        int iIntValue4 = num6.intValue();
                        wh9 wh9Var2 = wh9.u;
                        mffVar.v = r7;
                        mffVar.w = r7;
                        mffVar.x = r7;
                        mffVar.A = 6;
                        objM3 = leg.M0(mffVar, new k45(iIntValue4, strG12, (Object) qb9Var, wh9Var2, (ja3) null, (byte) 1), qb9Var.a, false, true);
                        if (objM3 != jc3Var) {
                            objM3 = woiVar;
                        }
                        if (objM3 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                return jc3Var2;
            case 2:
                num3 = mffVar.x;
                kff kffVar7 = mffVar.w;
                cze czeVar6 = mffVar.v;
                d26.N(obj);
                kffVar3 = kffVar7;
                czeVar3 = czeVar6;
                if (czeVar3.H()) {
                    String strG13 = czeVar3.g();
                    vh9 vh9Var3 = wh9.Companion;
                    String strG14 = kffVar3.g();
                    String strD3 = kffVar3.d();
                    String strE3 = kffVar3.e();
                    String strF3 = kffVar3.f();
                    Integer numH4 = kffVar3.h();
                    String strK4 = kffVar3.k();
                    mffVar.v = czeVar3;
                    mffVar.w = kffVar3;
                    mffVar.x = num3;
                    mffVar.A = 3;
                    czeVar4 = czeVar3;
                    kffVar4 = kffVar3;
                    num5 = num3;
                    jc3Var = jc3Var2;
                    objM0 = leg.M0(mffVar, new ob9(strG14, strD3, strE3, strF3, numH4, strK4, strG13, qb9Var, null), qb9Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    kffVar5 = kffVar4;
                    czeVar3 = czeVar4;
                    num4 = num5;
                    String strG15 = czeVar3.g();
                    String strB3 = kffVar5.b();
                    mffVar.v = czeVar3;
                    mffVar.w = null;
                    mffVar.x = num4;
                    mffVar.A = 4;
                    objM1 = leg.M0(mffVar, new ku4(strB3, strG15, null, (byte) 16), ateVar.a, false, true);
                    if (objM1 != jc3Var) {
                        objM1 = woiVar;
                    }
                    if (objM1 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    Integer num12 = num3;
                    jc3Var = jc3Var2;
                    num4 = num12;
                }
                if (num4 != null) {
                    String strG16 = czeVar3.g();
                    int iIntValue5 = num4.intValue();
                    mffVar.v = czeVar3;
                    r7 = 0;
                    mffVar.w = null;
                    mffVar.x = num4;
                    mffVar.A = 5;
                    objM2 = leg.M0(mffVar, new nud(iIntValue5, strG16, (ja3) (0 == true ? 1 : 0), (byte) 17), ateVar.a, false, true);
                    if (objM2 != jc3Var) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                    num6 = num4;
                    String strG17 = czeVar3.g();
                    int iIntValue6 = num6.intValue();
                    wh9 wh9Var3 = wh9.u;
                    mffVar.v = r7;
                    mffVar.w = r7;
                    mffVar.x = r7;
                    mffVar.A = 6;
                    objM3 = leg.M0(mffVar, new k45(iIntValue6, strG17, (Object) qb9Var, wh9Var3, (ja3) null, (byte) 1), qb9Var.a, false, true);
                    if (objM3 != jc3Var) {
                        objM3 = woiVar;
                    }
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 3:
                Integer num13 = mffVar.x;
                kff kffVar8 = mffVar.w;
                cze czeVar7 = mffVar.v;
                d26.N(obj);
                num4 = num13;
                jc3Var = jc3Var2;
                kffVar5 = kffVar8;
                czeVar3 = czeVar7;
                String strG18 = czeVar3.g();
                String strB4 = kffVar5.b();
                mffVar.v = czeVar3;
                mffVar.w = null;
                mffVar.x = num4;
                mffVar.A = 4;
                objM1 = leg.M0(mffVar, new ku4(strB4, strG18, null, (byte) 16), ateVar.a, false, true);
                if (objM1 != jc3Var) {
                    objM1 = woiVar;
                }
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                if (num4 != null) {
                    String strG19 = czeVar3.g();
                    int iIntValue7 = num4.intValue();
                    mffVar.v = czeVar3;
                    r7 = 0;
                    mffVar.w = null;
                    mffVar.x = num4;
                    mffVar.A = 5;
                    objM2 = leg.M0(mffVar, new nud(iIntValue7, strG19, (ja3) (0 == true ? 1 : 0), (byte) 17), ateVar.a, false, true);
                    if (objM2 != jc3Var) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                    num6 = num4;
                    String strG110 = czeVar3.g();
                    int iIntValue8 = num6.intValue();
                    wh9 wh9Var4 = wh9.u;
                    mffVar.v = r7;
                    mffVar.w = r7;
                    mffVar.x = r7;
                    mffVar.A = 6;
                    objM3 = leg.M0(mffVar, new k45(iIntValue8, strG110, (Object) qb9Var, wh9Var4, (ja3) null, (byte) 1), qb9Var.a, false, true);
                    if (objM3 != jc3Var) {
                        objM3 = woiVar;
                    }
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 4:
                Integer num14 = mffVar.x;
                czeVar3 = mffVar.v;
                d26.N(obj);
                num4 = num14;
                jc3Var = jc3Var2;
                if (num4 != null) {
                    String strG111 = czeVar3.g();
                    int iIntValue9 = num4.intValue();
                    mffVar.v = czeVar3;
                    r7 = 0;
                    mffVar.w = null;
                    mffVar.x = num4;
                    mffVar.A = 5;
                    objM2 = leg.M0(mffVar, new nud(iIntValue9, strG111, (ja3) (0 == true ? 1 : 0), (byte) 17), ateVar.a, false, true);
                    if (objM2 != jc3Var) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                    num6 = num4;
                    String strG112 = czeVar3.g();
                    int iIntValue10 = num6.intValue();
                    wh9 wh9Var5 = wh9.u;
                    mffVar.v = r7;
                    mffVar.w = r7;
                    mffVar.x = r7;
                    mffVar.A = 6;
                    objM3 = leg.M0(mffVar, new k45(iIntValue10, strG112, (Object) qb9Var, wh9Var5, (ja3) null, (byte) 1), qb9Var.a, false, true);
                    if (objM3 != jc3Var) {
                        objM3 = woiVar;
                    }
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 5:
                num6 = mffVar.x;
                cze czeVar8 = mffVar.v;
                d26.N(obj);
                czeVar3 = czeVar8;
                r7 = 0;
                jc3Var = jc3Var2;
                String strG113 = czeVar3.g();
                int iIntValue11 = num6.intValue();
                wh9 wh9Var6 = wh9.u;
                mffVar.v = r7;
                mffVar.w = r7;
                mffVar.x = r7;
                mffVar.A = 6;
                objM3 = leg.M0(mffVar, new k45(iIntValue11, strG113, (Object) qb9Var, wh9Var6, (ja3) null, (byte) 1), qb9Var.a, false, true);
                if (objM3 != jc3Var) {
                    objM3 = woiVar;
                }
                if (objM3 == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 6:
                d26.N(obj);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c9, code lost:
    
        if (r0 == r13) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Double, java.lang.Integer, java.lang.String, n0a] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.n0a r19, java.lang.Double r20, java.lang.Integer r21, java.lang.String r22, java.lang.String r23, java.lang.Integer r24, long r25, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgf.b(n0a, java.lang.Double, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:88:0x0388  */
    /* JADX WARN: Code duplicated, block: B:90:0x03d9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x03d9 -> B:91:0x03df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.cze r54, defpackage.kff r55, java.lang.Integer r56, java.util.List r57, long r58, boolean r60, defpackage.la3 r61) {
        /*
            Method dump skipped, instruction units count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgf.c(cze, kff, java.lang.Integer, java.util.List, long, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(int i, int i2, la3 la3Var) {
        rff rffVar;
        k3b k3bVar;
        rmh rmhVar;
        if (la3Var instanceof rff) {
            rffVar = (rff) la3Var;
            int i3 = rffVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rffVar.y = i3 - Integer.MIN_VALUE;
            } else {
                rffVar = new rff(this, la3Var);
            }
        } else {
            rffVar = new rff(this, la3Var);
        }
        Object objI = rffVar.w;
        int i4 = rffVar.y;
        mp4 mp4Var = mp4.q;
        try {
            if (i4 == 0) {
                d26.N(objI);
                zmh zmhVar = this.b;
                rffVar.v = i2;
                rffVar.y = 1;
                objI = zmhVar.i(i, i2, rffVar, null);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = rffVar.v;
                d26.N(objI);
            }
            if (!((pbd) objI).a()) {
                objI = null;
            }
            pbd pbdVar = (pbd) objI;
            List<umh> listA = (pbdVar == null || (rmhVar = (rmh) pbdVar.d) == null) ? null : rmhVar.a();
            if (listA == null) {
                listA = mp4Var;
            }
            ArrayList arrayList = new ArrayList();
            for (umh umhVar : listA) {
                Integer numG = umhVar.g();
                if (numG == null) {
                    k3bVar = null;
                } else {
                    if (numG.intValue() <= 0) {
                        numG = null;
                    }
                    if (numG != null) {
                        k3bVar = new k3b(new k3b(new Integer(i2), new Integer(umhVar.b())), new Integer(numG.intValue()));
                    } else {
                        k3bVar = null;
                    }
                }
                if (k3bVar != null) {
                    arrayList.add(k3bVar);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(nv9 nv9Var, la3 la3Var) {
        sff sffVar;
        if (la3Var instanceof sff) {
            sffVar = (sff) la3Var;
            int i = sffVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sffVar.y = i - Integer.MIN_VALUE;
            } else {
                sffVar = new sff(this, la3Var);
            }
        } else {
            sffVar = new sff(this, la3Var);
        }
        sff sffVar2 = sffVar;
        Object objE = sffVar2.w;
        int i2 = sffVar2.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objE);
            String strB = nv9Var.b();
            sffVar2.v = nv9Var;
            sffVar2.y = 1;
            objE = this.e.e(strB, sffVar2);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objE);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nv9Var = sffVar2.v;
        d26.N(objE);
        n0a n0aVar = (n0a) objE;
        if (n0aVar != null) {
            Double dF = nv9Var.f();
            Integer numI = nv9Var.i();
            ea8 ea8VarH = nv9Var.h();
            String string = ea8VarH != null ? ea8VarH.toString() : null;
            String strC = nv9Var.c();
            if (strC == null) {
                strC = nv9Var.k();
            }
            String str = !xcg.X0(strC) ? strC : null;
            Integer numB = gk7.B(nv9Var);
            long jE = e(n0aVar.b, r());
            sffVar2.v = null;
            sffVar2.y = 2;
            if (b(n0aVar, dF, numI, string, str, numB, jE, sffVar2) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object g(cte cteVar, List list, la3 la3Var) {
        tff tffVar;
        cte cteVar2;
        List list2;
        String strQ;
        cze czeVar;
        Integer num;
        if (la3Var instanceof tff) {
            tffVar = (tff) la3Var;
            int i = tffVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                tffVar.B = i - Integer.MIN_VALUE;
            } else {
                tffVar = new tff(this, la3Var);
            }
        } else {
            tffVar = new tff(this, la3Var);
        }
        tff tffVar2 = tffVar;
        Object objK = tffVar2.z;
        int i2 = tffVar2.B;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objK);
            String strD = cteVar.d();
            cteVar2 = cteVar;
            tffVar2.v = cteVar2;
            tffVar2.w = list;
            tffVar2.B = 1;
            objK = this.d.k(strD, tffVar2);
            if (objK != obj) {
                list2 = list;
            }
            return obj;
        }
        if (i2 == 1) {
            List list3 = tffVar2.w;
            cte cteVar3 = tffVar2.v;
            d26.N(objK);
            list2 = list3;
            cteVar2 = cteVar3;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num = tffVar2.y;
            czeVar = tffVar2.x;
            d26.N(objK);
        }
        if (((Boolean) objK).booleanValue() && num != null) {
            String strG = czeVar.g();
            cd9 cd9Var = this.j;
            cd9Var.getClass();
            strG.getClass();
            cd9Var.u.d(strG);
            cd9Var.w.d(strG);
        }
        return woiVar;
        cze czeVar2 = (cze) objK;
        if (czeVar2 != null) {
            Double dK = cteVar2.k();
            Integer numR = cteVar2.r();
            String strO = cteVar2.o();
            Integer numM = cteVar2.m();
            String strJ = cteVar2.j();
            String strG2 = cteVar2.g();
            List listH = cteVar2.h();
            List list4 = !listH.isEmpty() ? listH : null;
            String strR0 = list4 != null ? ql2.R0(list4, ",", null, null, null, 62) : null;
            String strI = cteVar2.i();
            if (cteVar2.t() || (strQ = cteVar2.e()) == null) {
                strQ = cteVar2.q();
            }
            String str = !xcg.X0(strQ) ? strQ : null;
            String strE = cteVar2.t() ? cteVar2.e() : null;
            String strC = cteVar2.c();
            Integer numW = h7e.W(cteVar2);
            ore oreVarB = cteVar2.b();
            kff kffVar = new kff(dK, numR, strO, numM, strJ, strG2, strR0, strI, str, strE, strC, numW, oreVarB != null ? oreVarB.a() : null);
            Integer numL = kffVar.l();
            if (numL != null) {
                int iIntValue = numL.intValue();
                Integer numZ = czeVar2.z();
                if (numZ != null && iIntValue == numZ.intValue()) {
                    numL = null;
                }
            } else {
                numL = null;
            }
            long jE = e(czeVar2.g(), r());
            tffVar2.v = null;
            tffVar2.w = null;
            tffVar2.x = czeVar2;
            tffVar2.y = numL;
            tffVar2.B = 2;
            Integer num2 = numL;
            Object objC = c(czeVar2, kffVar, num2, list2, jE, true, tffVar2);
            if (objC != obj) {
                czeVar = czeVar2;
                objK = objC;
                num = num2;
                if (((Boolean) objK).booleanValue()) {
                    String strG3 = czeVar.g();
                    cd9 cd9Var2 = this.j;
                    cd9Var2.getClass();
                    strG3.getClass();
                    cd9Var2.u.d(strG3);
                    cd9Var2.w.d(strG3);
                }
            }
            return obj;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(cze czeVar, kff kffVar, Integer num, la3 la3Var) {
        uff uffVar;
        kgf kgfVar;
        cze czeVar2;
        Integer num2;
        if (la3Var instanceof uff) {
            uffVar = (uff) la3Var;
            int i = uffVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                uffVar.z = i - Integer.MIN_VALUE;
            } else {
                uffVar = new uff(this, la3Var);
            }
        } else {
            uffVar = new uff(this, la3Var);
        }
        Object objB = uffVar.x;
        int i2 = uffVar.z;
        if (i2 == 0) {
            d26.N(objB);
            wv0 wv0Var = wv0.v;
            kgfVar = this;
            bt4 bt4Var = new bt4(kgfVar, czeVar, kffVar, num, null, (byte) 7);
            uffVar.v = czeVar;
            uffVar.w = num;
            uffVar.z = 1;
            objB = kgfVar.c.b(wv0Var, bt4Var, uffVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
            czeVar2 = czeVar;
            num2 = num;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num2 = uffVar.w;
            czeVar2 = uffVar.v;
            d26.N(objB);
            kgfVar = this;
        }
        if (((woi) objB) == null) {
            return Boolean.FALSE;
        }
        if (num2 != null) {
            String strG = czeVar2.g();
            cd9 cd9Var = kgfVar.j;
            cd9Var.getClass();
            strG.getClass();
            cd9Var.u.d(strG);
            cd9Var.w.d(strG);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0172  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [ut5] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r29v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [cng, gt5, java.util.List, ojg, vt5, z25] */
    /* JADX WARN: Type inference failed for: r30v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r8v7, types: [ut5] */
    public final Object i(cng cngVar, List list, vt5 vt5Var, gt5 gt5Var, gt5 gt5Var2, z25 z25Var, ut5 ut5Var, ut5 ut5Var2, la3 la3Var) {
        vff vffVar;
        gt5 gt5Var3;
        z25 z25Var2;
        AtomicInteger atomicInteger;
        vt5 vt5Var2;
        ?? r3;
        AtomicInteger atomicInteger2;
        cng cngVar2;
        List list2;
        Object obj;
        gt5 gt5Var4;
        ?? r13;
        ql9 ql9Var;
        cng cngVar3;
        ?? r2;
        jc3 jc3Var;
        List list3;
        AtomicInteger atomicInteger3;
        AtomicInteger atomicInteger4;
        wv0 wv0Var;
        List list4;
        List list5 = list;
        if (la3Var instanceof vff) {
            vffVar = (vff) la3Var;
            int i = vffVar.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                vffVar.I = i - Integer.MIN_VALUE;
            } else {
                vffVar = new vff(this, la3Var);
            }
        } else {
            vffVar = new vff(this, la3Var);
        }
        vff vffVar2 = vffVar;
        Object obj2 = vffVar2.G;
        int i2 = vffVar2.I;
        ql9 ql9Var2 = this.n;
        jc3 jc3Var2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = vffVar2.F;
                AtomicInteger atomicInteger5 = vffVar2.E;
                AtomicInteger atomicInteger6 = vffVar2.D;
                ut5 ut5Var3 = (ut5) vffVar2.C;
                ut5 ut5Var4 = (ut5) vffVar2.B;
                z25 z25Var3 = vffVar2.A;
                gt5 gt5Var5 = vffVar2.z;
                gt5Var4 = vffVar2.y;
                vt5 vt5Var3 = vffVar2.x;
                List list6 = vffVar2.w;
                cngVar2 = vffVar2.v;
                d26.N(obj2);
                atomicInteger2 = atomicInteger5;
                list5 = list6;
                gt5Var3 = gt5Var5;
                r13 = ut5Var4;
                obj = obj2;
                vt5Var2 = vt5Var3;
                atomicInteger = atomicInteger6;
                z25Var2 = z25Var3;
                r3 = ut5Var3;
            } else if (i2 == 2) {
                atomicInteger4 = vffVar2.E;
                atomicInteger3 = vffVar2.D;
                List list7 = vffVar2.w;
                cng cngVar4 = vffVar2.v;
                d26.N(obj2);
                cngVar3 = cngVar4;
                ql9Var = ql9Var2;
                jc3Var = jc3Var2;
                list3 = list7;
                r2 = 0;
                wv0Var = wv0.v;
                vffVar2.v = r2;
                vffVar2.w = list3;
                vffVar2.x = r2;
                vffVar2.y = r2;
                vffVar2.z = r2;
                vffVar2.A = r2;
                vffVar2.B = r2;
                vffVar2.C = r2;
                vffVar2.D = atomicInteger3;
                vffVar2.E = atomicInteger4;
                vffVar2.F = r2;
                vffVar2.I = 3;
                if (ql9Var.b(wv0Var, cngVar3, vffVar2) == jc3Var) {
                    return jc3Var;
                }
                list4 = list3;
            } else {
                if (i2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                atomicInteger4 = vffVar2.E;
                atomicInteger3 = vffVar2.D;
                list4 = vffVar2.w;
                d26.N(obj2);
            }
            return new jff(atomicInteger3.get(), (list4.size() - atomicInteger3.get()) - atomicInteger4.get(), atomicInteger4.get());
        }
        d26.N(obj2);
        AtomicInteger atomicInteger7 = new AtomicInteger(0);
        AtomicInteger atomicInteger8 = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList(rl2.t0(list5, 10));
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            arrayList.add(gt5Var2.j(it.next()));
        }
        List listD = z25Var.d(arrayList);
        wv0 wv0Var2 = wv0.v;
        int size = listD.size() + list5.size();
        vffVar2.v = cngVar;
        vffVar2.w = list5;
        vffVar2.x = vt5Var;
        vffVar2.y = gt5Var;
        vffVar2.z = gt5Var2;
        vffVar2.A = z25Var;
        vffVar2.B = (ojg) ut5Var;
        vffVar2.C = (ojg) ut5Var2;
        vffVar2.D = atomicInteger7;
        vffVar2.E = atomicInteger8;
        vffVar2.F = listD;
        vffVar2.I = 1;
        Object objA = ql9Var2.a(wv0Var2, cngVar, size, vffVar2);
        if (objA == jc3Var2) {
            return jc3Var2;
        }
        gt5Var3 = gt5Var2;
        z25Var2 = z25Var;
        atomicInteger = atomicInteger7;
        vt5Var2 = vt5Var;
        r3 = ut5Var2;
        atomicInteger2 = atomicInteger8;
        cngVar2 = cngVar;
        list2 = listD;
        obj = objA;
        gt5Var4 = gt5Var;
        r13 = ut5Var;
        int i3 = r8e.a;
        ql9Var = ql9Var2;
        yff yffVar = new yff(list5, z25Var2, list2, vt5Var2, (ol9) obj, new q8e(10), gt5Var4, r3, atomicInteger, atomicInteger2, gt5Var3, this, r13, null);
        cngVar3 = cngVar2;
        vffVar2.v = cngVar3;
        vffVar2.w = list5;
        r2 = 0;
        vffVar2.x = null;
        vffVar2.y = null;
        vffVar2.z = null;
        vffVar2.A = null;
        vffVar2.B = null;
        vffVar2.C = null;
        vffVar2.D = atomicInteger;
        vffVar2.E = atomicInteger2;
        vffVar2.F = null;
        vffVar2.I = 2;
        jc3Var = jc3Var2;
        if (bv3.q(vffVar2, yffVar) == jc3Var) {
            return jc3Var;
        }
        list3 = list5;
        atomicInteger3 = atomicInteger;
        atomicInteger4 = atomicInteger2;
        wv0Var = wv0.v;
        vffVar2.v = r2;
        vffVar2.w = list3;
        vffVar2.x = r2;
        vffVar2.y = r2;
        vffVar2.z = r2;
        vffVar2.A = r2;
        vffVar2.B = r2;
        vffVar2.C = r2;
        vffVar2.D = atomicInteger3;
        vffVar2.E = atomicInteger4;
        vffVar2.F = r2;
        vffVar2.I = 3;
        if (ql9Var.b(wv0Var, cngVar3, vffVar2) == jc3Var) {
            return jc3Var;
        }
        list4 = list3;
        return new jff(atomicInteger3.get(), (list4.size() - atomicInteger3.get()) - atomicInteger4.get(), atomicInteger4.get());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object j(dof dofVar, la3 la3Var) {
        zff zffVar;
        dof dofVar2;
        lff lffVar;
        long j;
        long j2;
        lff lffVar2;
        List list;
        long j3;
        jff jffVar;
        Object objA;
        jff jffVar2;
        if (la3Var instanceof zff) {
            zffVar = (zff) la3Var;
            int i = zffVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                zffVar.C = i - Integer.MIN_VALUE;
            } else {
                zffVar = new zff(this, la3Var);
            }
        } else {
            zffVar = new zff(this, la3Var);
        }
        zff zffVar2 = zffVar;
        Object objI = zffVar2.A;
        int i2 = zffVar2.C;
        byte b = 0;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objI);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            lff lffVarR = r();
            long jA2 = jA - lffVarR.a();
            long jB = jA - lffVarR.b();
            dofVar2 = dofVar;
            zffVar2.v = dofVar2;
            zffVar2.w = lffVarR;
            zffVar2.z = jA;
            zffVar2.C = 1;
            mv9 mv9Var = this.e;
            Object objM0 = leg.M0(zffVar2, new cv9(jB, jA2, mv9Var, null, (byte) 1), mv9Var.a, true, false);
            if (objM0 != obj) {
                objI = objM0;
                lffVar = lffVarR;
                j = jA;
            }
            return obj;
        }
        if (i2 == 1) {
            j = zffVar2.z;
            lffVar = zffVar2.w;
            dofVar2 = zffVar2.v;
            d26.N(objI);
        } else {
            if (i2 == 2) {
                long j4 = zffVar2.z;
                list = zffVar2.x;
                lffVar2 = zffVar2.w;
                dofVar2 = zffVar2.v;
                d26.N(objI);
                j2 = j4;
                z25 z25Var = (z25) objI;
                cng cngVar = cng.B;
                gt5 n6fVar = new n6f((byte) 6);
                gt5 n6fVar2 = new n6f((byte) 7);
                vt5 vt5Var = dofVar2;
                ut5 agfVar = new agf(this, lffVar2, ja3Var, b);
                zffVar2.v = null;
                zffVar2.w = null;
                zffVar2.x = null;
                zffVar2.z = j2;
                zffVar2.C = 3;
                objI = i(cngVar, list, vt5Var, n6fVar, n6fVar2, z25Var, new sy((byte) 11), agfVar, zffVar2);
                if (objI != obj) {
                    j3 = j2;
                    jffVar = (jff) objI;
                    zffVar2.v = null;
                    zffVar2.w = null;
                    zffVar2.x = null;
                    zffVar2.y = jffVar;
                    zffVar2.z = j3;
                    zffVar2.C = 4;
                    objA = this.i.a(zffVar2);
                    if (objA != obj) {
                        objI = objA;
                        jffVar2 = jffVar;
                    }
                }
                return obj;
            }
            if (i2 == 3) {
                j3 = zffVar2.z;
                d26.N(objI);
                jffVar = (jff) objI;
                zffVar2.v = null;
                zffVar2.w = null;
                zffVar2.x = null;
                zffVar2.y = jffVar;
                zffVar2.z = j3;
                zffVar2.C = 4;
                objA = this.i.a(zffVar2);
                if (objA != obj) {
                    objI = objA;
                    jffVar2 = jffVar;
                }
                return obj;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jffVar2 = zffVar2.y;
            d26.N(objI);
        }
        ((Number) objI).intValue();
        return jffVar2;
        List list2 = (List) objI;
        zffVar2.v = dofVar2;
        zffVar2.w = lffVar;
        zffVar2.x = list2;
        zffVar2.z = j;
        zffVar2.C = 2;
        Object objD = this.p.d(zffVar2);
        if (objD != obj) {
            j2 = j;
            lffVar2 = lffVar;
            list = list2;
            objI = objD;
            z25 z25Var2 = (z25) objI;
            cng cngVar2 = cng.B;
            gt5 n6fVar3 = new n6f((byte) 6);
            gt5 n6fVar4 = new n6f((byte) 7);
            vt5 vt5Var2 = dofVar2;
            ut5 agfVar2 = new agf(this, lffVar2, ja3Var, b);
            zffVar2.v = null;
            zffVar2.w = null;
            zffVar2.x = null;
            zffVar2.z = j2;
            zffVar2.C = 3;
            objI = i(cngVar2, list, vt5Var2, n6fVar3, n6fVar4, z25Var2, new sy((byte) 11), agfVar2, zffVar2);
            if (objI != obj) {
                j3 = j2;
                jffVar = (jff) objI;
                zffVar2.v = null;
                zffVar2.w = null;
                zffVar2.x = null;
                zffVar2.y = jffVar;
                zffVar2.z = j3;
                zffVar2.C = 4;
                objA = this.i.a(zffVar2);
                if (objA != obj) {
                    objI = objA;
                    jffVar2 = jffVar;
                    ((Number) objI).intValue();
                    return jffVar2;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
    
        if (p(r0, r15, r12) == r13) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        if (n(r0, r1, r15, r12) != r13) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cb, code lost:
    
        if (p(r0, r15, r12) != r13) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x017b, code lost:
    
        if (p(r2, r15, r12) == r13) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.n0a r15, defpackage.lff r16, defpackage.la3 r17) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgf.k(n0a, lff, la3):java.lang.Object");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object l(defpackage.cze r41, defpackage.lff r42, defpackage.la3 r43) {
        /*
            Method dump skipped, instruction units count: 2116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgf.l(cze, lff, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[PHI: r2
      0x00c3: PHI (r2v7 dof) = (r2v5 dof), (r2v8 dof) binds: [B:33:0x00c1, B:24:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce A[PHI: r2
      0x00ce: PHI (r2v9 dof) = (r2v5 dof), (r2v7 dof), (r2v10 dof) binds: [B:29:0x00aa, B:35:0x00cc, B:23:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00db A[PHI: r1 r2
      0x00db: PHI (r1v16 java.lang.Object) = (r1v15 java.lang.Object), (r1v1 java.lang.Object) binds: [B:37:0x00d9, B:22:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r2v11 dof) = (r2v9 dof), (r2v12 dof) binds: [B:37:0x00d9, B:22:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa A[PHI: r2
      0x00fa: PHI (r2v13 dof) = (r2v11 dof), (r2v14 dof) binds: [B:43:0x00f8, B:21:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0105 A[PHI: r2
      0x0105: PHI (r2v15 dof) = (r2v11 dof), (r2v13 dof), (r2v16 dof) binds: [B:39:0x00e1, B:45:0x0103, B:20:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0112 A[PHI: r1 r2
      0x0112: PHI (r1v28 java.lang.Object) = (r1v27 java.lang.Object), (r1v1 java.lang.Object) binds: [B:47:0x0110, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r2v17 dof) = (r2v15 dof), (r2v18 dof) binds: [B:47:0x0110, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130 A[PHI: r2
      0x0130: PHI (r2v19 dof) = (r2v17 dof), (r2v20 dof) binds: [B:53:0x012e, B:18:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x013a A[PHI: r2
      0x013a: PHI (r2v21 dof) = (r2v17 dof), (r2v19 dof), (r2v22 dof) binds: [B:49:0x0118, B:55:0x0138, B:17:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188 A[PHI: r1 r2 r5 r7 r8
      0x0188: PHI (r1v41 java.lang.Object) = (r1v40 java.lang.Object), (r1v1 java.lang.Object) binds: [B:60:0x0186, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r2v26 java.util.List) = (r2v24 java.util.List), (r2v27 java.util.List) binds: [B:60:0x0186, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r5v9 long) = (r5v7 long), (r5v12 long) binds: [B:60:0x0186, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r7v6 lff) = (r7v3 lff), (r7v8 lff) binds: [B:60:0x0186, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r8v4 dof) = (r8v2 dof), (r8v6 dof) binds: [B:60:0x0186, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object m(dof dofVar, la3 la3Var) {
        dgf dgfVar;
        dof dofVar2;
        Object objM0;
        Object objM1;
        Object objM2;
        long jA;
        lff lffVarR;
        Object objM3;
        lff lffVar;
        dof dofVar3;
        long j;
        List list;
        Object objI;
        if (la3Var instanceof dgf) {
            dgfVar = (dgf) la3Var;
            int i = dgfVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgfVar.B = i - Integer.MIN_VALUE;
            } else {
                dgfVar = new dgf(this, la3Var);
            }
        } else {
            dgfVar = new dgf(this, la3Var);
        }
        dgf dgfVar2 = dgfVar;
        Object objV = dgfVar2.z;
        int i2 = dgfVar2.B;
        Object obj = woi.a;
        ate ateVar = this.d;
        zsg zsgVar = this.l;
        byte b = 1;
        ja3 ja3Var = null;
        Object obj2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objV);
                ksg ksgVar = zsgVar.h;
                dofVar2 = dofVar;
                dgfVar2.v = dofVar2;
                dgfVar2.B = 1;
                objV = bf3.v(ksgVar, dgfVar2);
                if (objV != obj2) {
                    if (((Boolean) objV).booleanValue()) {
                        ksg ksgVar2 = zsgVar.i;
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 4;
                        objV = bf3.v(ksgVar2, dgfVar2);
                        if (objV != obj2) {
                            if (((Boolean) objV).booleanValue()) {
                                ksg ksgVar3 = zsgVar.j;
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 7;
                                objV = bf3.v(ksgVar3, dgfVar2);
                                if (objV != obj2) {
                                    if (((Boolean) objV).booleanValue()) {
                                        gu3 gu3Var = gu3.a;
                                        jA = gu3.A();
                                        lffVarR = r();
                                        long jA2 = jA - lffVarR.a();
                                        long jB = jA - lffVarR.b();
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.w = lffVarR;
                                        dgfVar2.y = jA;
                                        dgfVar2.B = 10;
                                        objM3 = leg.M0(dgfVar2, new tu9(jA2, jB, null, (byte) 3), ateVar.a, true, false);
                                        if (objM3 != obj2) {
                                            lffVar = lffVarR;
                                            dofVar3 = dofVar2;
                                            objV = objM3;
                                            j = jA;
                                            list = (List) objV;
                                            dgfVar2.v = dofVar3;
                                            dgfVar2.w = lffVar;
                                            dgfVar2.x = list;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 11;
                                            objV = this.p.e(dgfVar2);
                                            if (objV != obj2) {
                                                z25 z25Var = (z25) objV;
                                                cng cngVar = cng.A;
                                                gt5 n6fVar = new n6f((byte) 8);
                                                gt5 n6fVar2 = new n6f((byte) 9);
                                                ut5 sbeVar = new sbe(this, ja3Var, (byte) 14);
                                                vt5 vt5Var = dofVar3;
                                                ut5 agfVar = new agf(this, lffVar, ja3Var, b);
                                                dgfVar2.v = null;
                                                dgfVar2.w = null;
                                                dgfVar2.x = null;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 12;
                                                objI = i(cngVar, list, vt5Var, n6fVar, n6fVar2, z25Var, sbeVar, agfVar, dgfVar2);
                                                if (objI != obj2) {
                                                    return objI;
                                                }
                                            }
                                        }
                                    } else {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 8;
                                        objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                        if (objM2 == obj2) {
                                            obj = objM2;
                                        }
                                        if (obj != obj2) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 9;
                                            if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                gu3 gu3Var2 = gu3.a;
                                                jA = gu3.A();
                                                lffVarR = r();
                                                long jA3 = jA - lffVarR.a();
                                                long jB2 = jA - lffVarR.b();
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.w = lffVarR;
                                                dgfVar2.y = jA;
                                                dgfVar2.B = 10;
                                                objM3 = leg.M0(dgfVar2, new tu9(jA3, jB2, null, (byte) 3), ateVar.a, true, false);
                                                if (objM3 != obj2) {
                                                    lffVar = lffVarR;
                                                    dofVar3 = dofVar2;
                                                    objV = objM3;
                                                    j = jA;
                                                    list = (List) objV;
                                                    dgfVar2.v = dofVar3;
                                                    dgfVar2.w = lffVar;
                                                    dgfVar2.x = list;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 11;
                                                    objV = this.p.e(dgfVar2);
                                                    if (objV != obj2) {
                                                        z25 z25Var2 = (z25) objV;
                                                        cng cngVar2 = cng.A;
                                                        gt5 n6fVar3 = new n6f((byte) 8);
                                                        gt5 n6fVar4 = new n6f((byte) 9);
                                                        ut5 sbeVar2 = new sbe(this, ja3Var, (byte) 14);
                                                        vt5 vt5Var2 = dofVar3;
                                                        ut5 agfVar2 = new agf(this, lffVar, ja3Var, b);
                                                        dgfVar2.v = null;
                                                        dgfVar2.w = null;
                                                        dgfVar2.x = null;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 12;
                                                        objI = i(cngVar2, list, vt5Var2, n6fVar3, n6fVar4, z25Var2, sbeVar2, agfVar2, dgfVar2);
                                                        if (objI != obj2) {
                                                            return objI;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 5;
                                objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                                if (objM1 != obj2) {
                                    objM1 = obj;
                                }
                                if (objM1 != obj2) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 6;
                                    if (zsgVar.p0(true, dgfVar2) != obj2) {
                                        ksg ksgVar4 = zsgVar.j;
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 7;
                                        objV = bf3.v(ksgVar4, dgfVar2);
                                        if (objV != obj2) {
                                            if (((Boolean) objV).booleanValue()) {
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 8;
                                                objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                                if (objM2 == obj2) {
                                                    obj = objM2;
                                                }
                                                if (obj != obj2) {
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.B = 9;
                                                    if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                        gu3 gu3Var3 = gu3.a;
                                                        jA = gu3.A();
                                                        lffVarR = r();
                                                        long jA4 = jA - lffVarR.a();
                                                        long jB3 = jA - lffVarR.b();
                                                        dgfVar2.v = dofVar2;
                                                        dgfVar2.w = lffVarR;
                                                        dgfVar2.y = jA;
                                                        dgfVar2.B = 10;
                                                        objM3 = leg.M0(dgfVar2, new tu9(jA4, jB3, null, (byte) 3), ateVar.a, true, false);
                                                        if (objM3 != obj2) {
                                                            lffVar = lffVarR;
                                                            dofVar3 = dofVar2;
                                                            objV = objM3;
                                                            j = jA;
                                                            list = (List) objV;
                                                            dgfVar2.v = dofVar3;
                                                            dgfVar2.w = lffVar;
                                                            dgfVar2.x = list;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 11;
                                                            objV = this.p.e(dgfVar2);
                                                            if (objV != obj2) {
                                                                z25 z25Var3 = (z25) objV;
                                                                cng cngVar3 = cng.A;
                                                                gt5 n6fVar5 = new n6f((byte) 8);
                                                                gt5 n6fVar6 = new n6f((byte) 9);
                                                                ut5 sbeVar3 = new sbe(this, ja3Var, (byte) 14);
                                                                vt5 vt5Var3 = dofVar3;
                                                                ut5 agfVar3 = new agf(this, lffVar, ja3Var, b);
                                                                dgfVar2.v = null;
                                                                dgfVar2.w = null;
                                                                dgfVar2.x = null;
                                                                dgfVar2.y = j;
                                                                dgfVar2.B = 12;
                                                                objI = i(cngVar3, list, vt5Var3, n6fVar5, n6fVar6, z25Var3, sbeVar3, agfVar3, dgfVar2);
                                                                if (objI != obj2) {
                                                                    return objI;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                gu3 gu3Var4 = gu3.a;
                                                jA = gu3.A();
                                                lffVarR = r();
                                                long jA5 = jA - lffVarR.a();
                                                long jB4 = jA - lffVarR.b();
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.w = lffVarR;
                                                dgfVar2.y = jA;
                                                dgfVar2.B = 10;
                                                objM3 = leg.M0(dgfVar2, new tu9(jA5, jB4, null, (byte) 3), ateVar.a, true, false);
                                                if (objM3 != obj2) {
                                                    lffVar = lffVarR;
                                                    dofVar3 = dofVar2;
                                                    objV = objM3;
                                                    j = jA;
                                                    list = (List) objV;
                                                    dgfVar2.v = dofVar3;
                                                    dgfVar2.w = lffVar;
                                                    dgfVar2.x = list;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 11;
                                                    objV = this.p.e(dgfVar2);
                                                    if (objV != obj2) {
                                                        z25 z25Var4 = (z25) objV;
                                                        cng cngVar4 = cng.A;
                                                        gt5 n6fVar7 = new n6f((byte) 8);
                                                        gt5 n6fVar8 = new n6f((byte) 9);
                                                        ut5 sbeVar4 = new sbe(this, ja3Var, (byte) 14);
                                                        vt5 vt5Var4 = dofVar3;
                                                        ut5 agfVar4 = new agf(this, lffVar, ja3Var, b);
                                                        dgfVar2.v = null;
                                                        dgfVar2.w = null;
                                                        dgfVar2.x = null;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 12;
                                                        objI = i(cngVar4, list, vt5Var4, n6fVar7, n6fVar8, z25Var4, sbeVar4, agfVar4, dgfVar2);
                                                        if (objI != obj2) {
                                                            return objI;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 2;
                        objM0 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 28), ateVar.a, false, true);
                        if (objM0 != obj2) {
                            objM0 = obj;
                        }
                        if (objM0 != obj2) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 3;
                            if (zsgVar.o0(true, dgfVar2) != obj2) {
                                ksg ksgVar5 = zsgVar.i;
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 4;
                                objV = bf3.v(ksgVar5, dgfVar2);
                                if (objV != obj2) {
                                    if (((Boolean) objV).booleanValue()) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 5;
                                        objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                                        if (objM1 != obj2) {
                                            objM1 = obj;
                                        }
                                        if (objM1 != obj2) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 6;
                                            if (zsgVar.p0(true, dgfVar2) != obj2) {
                                                ksg ksgVar6 = zsgVar.j;
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 7;
                                                objV = bf3.v(ksgVar6, dgfVar2);
                                                if (objV != obj2) {
                                                    if (((Boolean) objV).booleanValue()) {
                                                        dgfVar2.v = dofVar2;
                                                        dgfVar2.B = 8;
                                                        objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                                        if (objM2 == obj2) {
                                                            obj = objM2;
                                                        }
                                                        if (obj != obj2) {
                                                            dgfVar2.v = dofVar2;
                                                            dgfVar2.B = 9;
                                                            if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                                gu3 gu3Var5 = gu3.a;
                                                                jA = gu3.A();
                                                                lffVarR = r();
                                                                long jA6 = jA - lffVarR.a();
                                                                long jB5 = jA - lffVarR.b();
                                                                dgfVar2.v = dofVar2;
                                                                dgfVar2.w = lffVarR;
                                                                dgfVar2.y = jA;
                                                                dgfVar2.B = 10;
                                                                objM3 = leg.M0(dgfVar2, new tu9(jA6, jB5, null, (byte) 3), ateVar.a, true, false);
                                                                if (objM3 != obj2) {
                                                                    lffVar = lffVarR;
                                                                    dofVar3 = dofVar2;
                                                                    objV = objM3;
                                                                    j = jA;
                                                                    list = (List) objV;
                                                                    dgfVar2.v = dofVar3;
                                                                    dgfVar2.w = lffVar;
                                                                    dgfVar2.x = list;
                                                                    dgfVar2.y = j;
                                                                    dgfVar2.B = 11;
                                                                    objV = this.p.e(dgfVar2);
                                                                    if (objV != obj2) {
                                                                        z25 z25Var5 = (z25) objV;
                                                                        cng cngVar5 = cng.A;
                                                                        gt5 n6fVar9 = new n6f((byte) 8);
                                                                        gt5 n6fVar10 = new n6f((byte) 9);
                                                                        ut5 sbeVar5 = new sbe(this, ja3Var, (byte) 14);
                                                                        vt5 vt5Var5 = dofVar3;
                                                                        ut5 agfVar5 = new agf(this, lffVar, ja3Var, b);
                                                                        dgfVar2.v = null;
                                                                        dgfVar2.w = null;
                                                                        dgfVar2.x = null;
                                                                        dgfVar2.y = j;
                                                                        dgfVar2.B = 12;
                                                                        objI = i(cngVar5, list, vt5Var5, n6fVar9, n6fVar10, z25Var5, sbeVar5, agfVar5, dgfVar2);
                                                                        if (objI != obj2) {
                                                                            return objI;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        gu3 gu3Var6 = gu3.a;
                                                        jA = gu3.A();
                                                        lffVarR = r();
                                                        long jA7 = jA - lffVarR.a();
                                                        long jB6 = jA - lffVarR.b();
                                                        dgfVar2.v = dofVar2;
                                                        dgfVar2.w = lffVarR;
                                                        dgfVar2.y = jA;
                                                        dgfVar2.B = 10;
                                                        objM3 = leg.M0(dgfVar2, new tu9(jA7, jB6, null, (byte) 3), ateVar.a, true, false);
                                                        if (objM3 != obj2) {
                                                            lffVar = lffVarR;
                                                            dofVar3 = dofVar2;
                                                            objV = objM3;
                                                            j = jA;
                                                            list = (List) objV;
                                                            dgfVar2.v = dofVar3;
                                                            dgfVar2.w = lffVar;
                                                            dgfVar2.x = list;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 11;
                                                            objV = this.p.e(dgfVar2);
                                                            if (objV != obj2) {
                                                                z25 z25Var6 = (z25) objV;
                                                                cng cngVar6 = cng.A;
                                                                gt5 n6fVar11 = new n6f((byte) 8);
                                                                gt5 n6fVar12 = new n6f((byte) 9);
                                                                ut5 sbeVar6 = new sbe(this, ja3Var, (byte) 14);
                                                                vt5 vt5Var6 = dofVar3;
                                                                ut5 agfVar6 = new agf(this, lffVar, ja3Var, b);
                                                                dgfVar2.v = null;
                                                                dgfVar2.w = null;
                                                                dgfVar2.x = null;
                                                                dgfVar2.y = j;
                                                                dgfVar2.B = 12;
                                                                objI = i(cngVar6, list, vt5Var6, n6fVar11, n6fVar12, z25Var6, sbeVar6, agfVar6, dgfVar2);
                                                                if (objI != obj2) {
                                                                    return objI;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ksg ksgVar7 = zsgVar.j;
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 7;
                                        objV = bf3.v(ksgVar7, dgfVar2);
                                        if (objV != obj2) {
                                            if (((Boolean) objV).booleanValue()) {
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 8;
                                                objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                                if (objM2 == obj2) {
                                                    obj = objM2;
                                                }
                                                if (obj != obj2) {
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.B = 9;
                                                    if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                        gu3 gu3Var7 = gu3.a;
                                                        jA = gu3.A();
                                                        lffVarR = r();
                                                        long jA8 = jA - lffVarR.a();
                                                        long jB7 = jA - lffVarR.b();
                                                        dgfVar2.v = dofVar2;
                                                        dgfVar2.w = lffVarR;
                                                        dgfVar2.y = jA;
                                                        dgfVar2.B = 10;
                                                        objM3 = leg.M0(dgfVar2, new tu9(jA8, jB7, null, (byte) 3), ateVar.a, true, false);
                                                        if (objM3 != obj2) {
                                                            lffVar = lffVarR;
                                                            dofVar3 = dofVar2;
                                                            objV = objM3;
                                                            j = jA;
                                                            list = (List) objV;
                                                            dgfVar2.v = dofVar3;
                                                            dgfVar2.w = lffVar;
                                                            dgfVar2.x = list;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 11;
                                                            objV = this.p.e(dgfVar2);
                                                            if (objV != obj2) {
                                                                z25 z25Var7 = (z25) objV;
                                                                cng cngVar7 = cng.A;
                                                                gt5 n6fVar13 = new n6f((byte) 8);
                                                                gt5 n6fVar14 = new n6f((byte) 9);
                                                                ut5 sbeVar7 = new sbe(this, ja3Var, (byte) 14);
                                                                vt5 vt5Var7 = dofVar3;
                                                                ut5 agfVar7 = new agf(this, lffVar, ja3Var, b);
                                                                dgfVar2.v = null;
                                                                dgfVar2.w = null;
                                                                dgfVar2.x = null;
                                                                dgfVar2.y = j;
                                                                dgfVar2.B = 12;
                                                                objI = i(cngVar7, list, vt5Var7, n6fVar13, n6fVar14, z25Var7, sbeVar7, agfVar7, dgfVar2);
                                                                if (objI != obj2) {
                                                                    return objI;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                gu3 gu3Var8 = gu3.a;
                                                jA = gu3.A();
                                                lffVarR = r();
                                                long jA9 = jA - lffVarR.a();
                                                long jB8 = jA - lffVarR.b();
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.w = lffVarR;
                                                dgfVar2.y = jA;
                                                dgfVar2.B = 10;
                                                objM3 = leg.M0(dgfVar2, new tu9(jA9, jB8, null, (byte) 3), ateVar.a, true, false);
                                                if (objM3 != obj2) {
                                                    lffVar = lffVarR;
                                                    dofVar3 = dofVar2;
                                                    objV = objM3;
                                                    j = jA;
                                                    list = (List) objV;
                                                    dgfVar2.v = dofVar3;
                                                    dgfVar2.w = lffVar;
                                                    dgfVar2.x = list;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 11;
                                                    objV = this.p.e(dgfVar2);
                                                    if (objV != obj2) {
                                                        z25 z25Var8 = (z25) objV;
                                                        cng cngVar8 = cng.A;
                                                        gt5 n6fVar15 = new n6f((byte) 8);
                                                        gt5 n6fVar16 = new n6f((byte) 9);
                                                        ut5 sbeVar8 = new sbe(this, ja3Var, (byte) 14);
                                                        vt5 vt5Var8 = dofVar3;
                                                        ut5 agfVar8 = new agf(this, lffVar, ja3Var, b);
                                                        dgfVar2.v = null;
                                                        dgfVar2.w = null;
                                                        dgfVar2.x = null;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 12;
                                                        objI = i(cngVar8, list, vt5Var8, n6fVar15, n6fVar16, z25Var8, sbeVar8, agfVar8, dgfVar2);
                                                        if (objI != obj2) {
                                                            return objI;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                if (((Boolean) objV).booleanValue()) {
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 2;
                    objM0 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 28), ateVar.a, false, true);
                    if (objM0 != obj2) {
                        objM0 = obj;
                    }
                    if (objM0 != obj2) {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 3;
                        if (zsgVar.o0(true, dgfVar2) != obj2) {
                            ksg ksgVar8 = zsgVar.i;
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 4;
                            objV = bf3.v(ksgVar8, dgfVar2);
                            if (objV != obj2) {
                                if (((Boolean) objV).booleanValue()) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 5;
                                    objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                                    if (objM1 != obj2) {
                                        objM1 = obj;
                                    }
                                    if (objM1 != obj2) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 6;
                                        if (zsgVar.p0(true, dgfVar2) != obj2) {
                                            ksg ksgVar9 = zsgVar.j;
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 7;
                                            objV = bf3.v(ksgVar9, dgfVar2);
                                            if (objV != obj2) {
                                                if (((Boolean) objV).booleanValue()) {
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.B = 8;
                                                    objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                                    if (objM2 == obj2) {
                                                        obj = objM2;
                                                    }
                                                    if (obj != obj2) {
                                                        dgfVar2.v = dofVar2;
                                                        dgfVar2.B = 9;
                                                        if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                            gu3 gu3Var9 = gu3.a;
                                                            jA = gu3.A();
                                                            lffVarR = r();
                                                            long jA10 = jA - lffVarR.a();
                                                            long jB9 = jA - lffVarR.b();
                                                            dgfVar2.v = dofVar2;
                                                            dgfVar2.w = lffVarR;
                                                            dgfVar2.y = jA;
                                                            dgfVar2.B = 10;
                                                            objM3 = leg.M0(dgfVar2, new tu9(jA10, jB9, null, (byte) 3), ateVar.a, true, false);
                                                            if (objM3 != obj2) {
                                                                lffVar = lffVarR;
                                                                dofVar3 = dofVar2;
                                                                objV = objM3;
                                                                j = jA;
                                                                list = (List) objV;
                                                                dgfVar2.v = dofVar3;
                                                                dgfVar2.w = lffVar;
                                                                dgfVar2.x = list;
                                                                dgfVar2.y = j;
                                                                dgfVar2.B = 11;
                                                                objV = this.p.e(dgfVar2);
                                                                if (objV != obj2) {
                                                                    z25 z25Var9 = (z25) objV;
                                                                    cng cngVar9 = cng.A;
                                                                    gt5 n6fVar17 = new n6f((byte) 8);
                                                                    gt5 n6fVar18 = new n6f((byte) 9);
                                                                    ut5 sbeVar9 = new sbe(this, ja3Var, (byte) 14);
                                                                    vt5 vt5Var9 = dofVar3;
                                                                    ut5 agfVar9 = new agf(this, lffVar, ja3Var, b);
                                                                    dgfVar2.v = null;
                                                                    dgfVar2.w = null;
                                                                    dgfVar2.x = null;
                                                                    dgfVar2.y = j;
                                                                    dgfVar2.B = 12;
                                                                    objI = i(cngVar9, list, vt5Var9, n6fVar17, n6fVar18, z25Var9, sbeVar9, agfVar9, dgfVar2);
                                                                    if (objI != obj2) {
                                                                        return objI;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    gu3 gu3Var10 = gu3.a;
                                                    jA = gu3.A();
                                                    lffVarR = r();
                                                    long jA11 = jA - lffVarR.a();
                                                    long jB10 = jA - lffVarR.b();
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.w = lffVarR;
                                                    dgfVar2.y = jA;
                                                    dgfVar2.B = 10;
                                                    objM3 = leg.M0(dgfVar2, new tu9(jA11, jB10, null, (byte) 3), ateVar.a, true, false);
                                                    if (objM3 != obj2) {
                                                        lffVar = lffVarR;
                                                        dofVar3 = dofVar2;
                                                        objV = objM3;
                                                        j = jA;
                                                        list = (List) objV;
                                                        dgfVar2.v = dofVar3;
                                                        dgfVar2.w = lffVar;
                                                        dgfVar2.x = list;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 11;
                                                        objV = this.p.e(dgfVar2);
                                                        if (objV != obj2) {
                                                            z25 z25Var10 = (z25) objV;
                                                            cng cngVar10 = cng.A;
                                                            gt5 n6fVar19 = new n6f((byte) 8);
                                                            gt5 n6fVar110 = new n6f((byte) 9);
                                                            ut5 sbeVar10 = new sbe(this, ja3Var, (byte) 14);
                                                            vt5 vt5Var10 = dofVar3;
                                                            ut5 agfVar10 = new agf(this, lffVar, ja3Var, b);
                                                            dgfVar2.v = null;
                                                            dgfVar2.w = null;
                                                            dgfVar2.x = null;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 12;
                                                            objI = i(cngVar10, list, vt5Var10, n6fVar19, n6fVar110, z25Var10, sbeVar10, agfVar10, dgfVar2);
                                                            if (objI != obj2) {
                                                                return objI;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ksg ksgVar10 = zsgVar.j;
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 7;
                                    objV = bf3.v(ksgVar10, dgfVar2);
                                    if (objV != obj2) {
                                        if (((Boolean) objV).booleanValue()) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 8;
                                            objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                            if (objM2 == obj2) {
                                                obj = objM2;
                                            }
                                            if (obj != obj2) {
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 9;
                                                if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                    gu3 gu3Var11 = gu3.a;
                                                    jA = gu3.A();
                                                    lffVarR = r();
                                                    long jA12 = jA - lffVarR.a();
                                                    long jB11 = jA - lffVarR.b();
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.w = lffVarR;
                                                    dgfVar2.y = jA;
                                                    dgfVar2.B = 10;
                                                    objM3 = leg.M0(dgfVar2, new tu9(jA12, jB11, null, (byte) 3), ateVar.a, true, false);
                                                    if (objM3 != obj2) {
                                                        lffVar = lffVarR;
                                                        dofVar3 = dofVar2;
                                                        objV = objM3;
                                                        j = jA;
                                                        list = (List) objV;
                                                        dgfVar2.v = dofVar3;
                                                        dgfVar2.w = lffVar;
                                                        dgfVar2.x = list;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 11;
                                                        objV = this.p.e(dgfVar2);
                                                        if (objV != obj2) {
                                                            z25 z25Var11 = (z25) objV;
                                                            cng cngVar11 = cng.A;
                                                            gt5 n6fVar111 = new n6f((byte) 8);
                                                            gt5 n6fVar112 = new n6f((byte) 9);
                                                            ut5 sbeVar11 = new sbe(this, ja3Var, (byte) 14);
                                                            vt5 vt5Var11 = dofVar3;
                                                            ut5 agfVar11 = new agf(this, lffVar, ja3Var, b);
                                                            dgfVar2.v = null;
                                                            dgfVar2.w = null;
                                                            dgfVar2.x = null;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 12;
                                                            objI = i(cngVar11, list, vt5Var11, n6fVar111, n6fVar112, z25Var11, sbeVar11, agfVar11, dgfVar2);
                                                            if (objI != obj2) {
                                                                return objI;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            gu3 gu3Var12 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA13 = jA - lffVarR.a();
                                            long jB12 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA13, jB12, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var12 = (z25) objV;
                                                    cng cngVar12 = cng.A;
                                                    gt5 n6fVar113 = new n6f((byte) 8);
                                                    gt5 n6fVar114 = new n6f((byte) 9);
                                                    ut5 sbeVar12 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var12 = dofVar3;
                                                    ut5 agfVar12 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar12, list, vt5Var12, n6fVar113, n6fVar114, z25Var12, sbeVar12, agfVar12, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ksg ksgVar11 = zsgVar.i;
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 4;
                    objV = bf3.v(ksgVar11, dgfVar2);
                    if (objV != obj2) {
                        if (((Boolean) objV).booleanValue()) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 5;
                            objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                            if (objM1 != obj2) {
                                objM1 = obj;
                            }
                            if (objM1 != obj2) {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 6;
                                if (zsgVar.p0(true, dgfVar2) != obj2) {
                                    ksg ksgVar12 = zsgVar.j;
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 7;
                                    objV = bf3.v(ksgVar12, dgfVar2);
                                    if (objV != obj2) {
                                        if (((Boolean) objV).booleanValue()) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 8;
                                            objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                            if (objM2 == obj2) {
                                                obj = objM2;
                                            }
                                            if (obj != obj2) {
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 9;
                                                if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                    gu3 gu3Var13 = gu3.a;
                                                    jA = gu3.A();
                                                    lffVarR = r();
                                                    long jA14 = jA - lffVarR.a();
                                                    long jB13 = jA - lffVarR.b();
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.w = lffVarR;
                                                    dgfVar2.y = jA;
                                                    dgfVar2.B = 10;
                                                    objM3 = leg.M0(dgfVar2, new tu9(jA14, jB13, null, (byte) 3), ateVar.a, true, false);
                                                    if (objM3 != obj2) {
                                                        lffVar = lffVarR;
                                                        dofVar3 = dofVar2;
                                                        objV = objM3;
                                                        j = jA;
                                                        list = (List) objV;
                                                        dgfVar2.v = dofVar3;
                                                        dgfVar2.w = lffVar;
                                                        dgfVar2.x = list;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 11;
                                                        objV = this.p.e(dgfVar2);
                                                        if (objV != obj2) {
                                                            z25 z25Var13 = (z25) objV;
                                                            cng cngVar13 = cng.A;
                                                            gt5 n6fVar115 = new n6f((byte) 8);
                                                            gt5 n6fVar116 = new n6f((byte) 9);
                                                            ut5 sbeVar13 = new sbe(this, ja3Var, (byte) 14);
                                                            vt5 vt5Var13 = dofVar3;
                                                            ut5 agfVar13 = new agf(this, lffVar, ja3Var, b);
                                                            dgfVar2.v = null;
                                                            dgfVar2.w = null;
                                                            dgfVar2.x = null;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 12;
                                                            objI = i(cngVar13, list, vt5Var13, n6fVar115, n6fVar116, z25Var13, sbeVar13, agfVar13, dgfVar2);
                                                            if (objI != obj2) {
                                                                return objI;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            gu3 gu3Var14 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA15 = jA - lffVarR.a();
                                            long jB14 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA15, jB14, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var14 = (z25) objV;
                                                    cng cngVar14 = cng.A;
                                                    gt5 n6fVar117 = new n6f((byte) 8);
                                                    gt5 n6fVar118 = new n6f((byte) 9);
                                                    ut5 sbeVar14 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var14 = dofVar3;
                                                    ut5 agfVar14 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar14, list, vt5Var14, n6fVar117, n6fVar118, z25Var14, sbeVar14, agfVar14, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            ksg ksgVar13 = zsgVar.j;
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 7;
                            objV = bf3.v(ksgVar13, dgfVar2);
                            if (objV != obj2) {
                                if (((Boolean) objV).booleanValue()) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 8;
                                    objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                    if (objM2 == obj2) {
                                        obj = objM2;
                                    }
                                    if (obj != obj2) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 9;
                                        if (zsgVar.q0(true, dgfVar2) != obj2) {
                                            gu3 gu3Var15 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA16 = jA - lffVarR.a();
                                            long jB15 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA16, jB15, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var15 = (z25) objV;
                                                    cng cngVar15 = cng.A;
                                                    gt5 n6fVar119 = new n6f((byte) 8);
                                                    gt5 n6fVar1110 = new n6f((byte) 9);
                                                    ut5 sbeVar15 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var15 = dofVar3;
                                                    ut5 agfVar15 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar15, list, vt5Var15, n6fVar119, n6fVar1110, z25Var15, sbeVar15, agfVar15, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    gu3 gu3Var16 = gu3.a;
                                    jA = gu3.A();
                                    lffVarR = r();
                                    long jA17 = jA - lffVarR.a();
                                    long jB16 = jA - lffVarR.b();
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.w = lffVarR;
                                    dgfVar2.y = jA;
                                    dgfVar2.B = 10;
                                    objM3 = leg.M0(dgfVar2, new tu9(jA17, jB16, null, (byte) 3), ateVar.a, true, false);
                                    if (objM3 != obj2) {
                                        lffVar = lffVarR;
                                        dofVar3 = dofVar2;
                                        objV = objM3;
                                        j = jA;
                                        list = (List) objV;
                                        dgfVar2.v = dofVar3;
                                        dgfVar2.w = lffVar;
                                        dgfVar2.x = list;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 11;
                                        objV = this.p.e(dgfVar2);
                                        if (objV != obj2) {
                                            z25 z25Var16 = (z25) objV;
                                            cng cngVar16 = cng.A;
                                            gt5 n6fVar1111 = new n6f((byte) 8);
                                            gt5 n6fVar1112 = new n6f((byte) 9);
                                            ut5 sbeVar16 = new sbe(this, ja3Var, (byte) 14);
                                            vt5 vt5Var16 = dofVar3;
                                            ut5 agfVar16 = new agf(this, lffVar, ja3Var, b);
                                            dgfVar2.v = null;
                                            dgfVar2.w = null;
                                            dgfVar2.x = null;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 12;
                                            objI = i(cngVar16, list, vt5Var16, n6fVar1111, n6fVar1112, z25Var16, sbeVar16, agfVar16, dgfVar2);
                                            if (objI != obj2) {
                                                return objI;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 2:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                dgfVar2.v = dofVar2;
                dgfVar2.B = 3;
                if (zsgVar.o0(true, dgfVar2) != obj2) {
                    ksg ksgVar14 = zsgVar.i;
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 4;
                    objV = bf3.v(ksgVar14, dgfVar2);
                    if (objV != obj2) {
                        if (((Boolean) objV).booleanValue()) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 5;
                            objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                            if (objM1 != obj2) {
                                objM1 = obj;
                            }
                            if (objM1 != obj2) {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 6;
                                if (zsgVar.p0(true, dgfVar2) != obj2) {
                                    ksg ksgVar15 = zsgVar.j;
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 7;
                                    objV = bf3.v(ksgVar15, dgfVar2);
                                    if (objV != obj2) {
                                        if (((Boolean) objV).booleanValue()) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 8;
                                            objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                            if (objM2 == obj2) {
                                                obj = objM2;
                                            }
                                            if (obj != obj2) {
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.B = 9;
                                                if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                    gu3 gu3Var17 = gu3.a;
                                                    jA = gu3.A();
                                                    lffVarR = r();
                                                    long jA18 = jA - lffVarR.a();
                                                    long jB17 = jA - lffVarR.b();
                                                    dgfVar2.v = dofVar2;
                                                    dgfVar2.w = lffVarR;
                                                    dgfVar2.y = jA;
                                                    dgfVar2.B = 10;
                                                    objM3 = leg.M0(dgfVar2, new tu9(jA18, jB17, null, (byte) 3), ateVar.a, true, false);
                                                    if (objM3 != obj2) {
                                                        lffVar = lffVarR;
                                                        dofVar3 = dofVar2;
                                                        objV = objM3;
                                                        j = jA;
                                                        list = (List) objV;
                                                        dgfVar2.v = dofVar3;
                                                        dgfVar2.w = lffVar;
                                                        dgfVar2.x = list;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 11;
                                                        objV = this.p.e(dgfVar2);
                                                        if (objV != obj2) {
                                                            z25 z25Var17 = (z25) objV;
                                                            cng cngVar17 = cng.A;
                                                            gt5 n6fVar1113 = new n6f((byte) 8);
                                                            gt5 n6fVar1114 = new n6f((byte) 9);
                                                            ut5 sbeVar17 = new sbe(this, ja3Var, (byte) 14);
                                                            vt5 vt5Var17 = dofVar3;
                                                            ut5 agfVar17 = new agf(this, lffVar, ja3Var, b);
                                                            dgfVar2.v = null;
                                                            dgfVar2.w = null;
                                                            dgfVar2.x = null;
                                                            dgfVar2.y = j;
                                                            dgfVar2.B = 12;
                                                            objI = i(cngVar17, list, vt5Var17, n6fVar1113, n6fVar1114, z25Var17, sbeVar17, agfVar17, dgfVar2);
                                                            if (objI != obj2) {
                                                                return objI;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            gu3 gu3Var18 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA19 = jA - lffVarR.a();
                                            long jB18 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA19, jB18, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var18 = (z25) objV;
                                                    cng cngVar18 = cng.A;
                                                    gt5 n6fVar1115 = new n6f((byte) 8);
                                                    gt5 n6fVar1116 = new n6f((byte) 9);
                                                    ut5 sbeVar18 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var18 = dofVar3;
                                                    ut5 agfVar18 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar18, list, vt5Var18, n6fVar1115, n6fVar1116, z25Var18, sbeVar18, agfVar18, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            ksg ksgVar16 = zsgVar.j;
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 7;
                            objV = bf3.v(ksgVar16, dgfVar2);
                            if (objV != obj2) {
                                if (((Boolean) objV).booleanValue()) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 8;
                                    objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                    if (objM2 == obj2) {
                                        obj = objM2;
                                    }
                                    if (obj != obj2) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 9;
                                        if (zsgVar.q0(true, dgfVar2) != obj2) {
                                            gu3 gu3Var19 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA110 = jA - lffVarR.a();
                                            long jB19 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA110, jB19, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var19 = (z25) objV;
                                                    cng cngVar19 = cng.A;
                                                    gt5 n6fVar1117 = new n6f((byte) 8);
                                                    gt5 n6fVar1118 = new n6f((byte) 9);
                                                    ut5 sbeVar19 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var19 = dofVar3;
                                                    ut5 agfVar19 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar19, list, vt5Var19, n6fVar1117, n6fVar1118, z25Var19, sbeVar19, agfVar19, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    gu3 gu3Var110 = gu3.a;
                                    jA = gu3.A();
                                    lffVarR = r();
                                    long jA111 = jA - lffVarR.a();
                                    long jB110 = jA - lffVarR.b();
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.w = lffVarR;
                                    dgfVar2.y = jA;
                                    dgfVar2.B = 10;
                                    objM3 = leg.M0(dgfVar2, new tu9(jA111, jB110, null, (byte) 3), ateVar.a, true, false);
                                    if (objM3 != obj2) {
                                        lffVar = lffVarR;
                                        dofVar3 = dofVar2;
                                        objV = objM3;
                                        j = jA;
                                        list = (List) objV;
                                        dgfVar2.v = dofVar3;
                                        dgfVar2.w = lffVar;
                                        dgfVar2.x = list;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 11;
                                        objV = this.p.e(dgfVar2);
                                        if (objV != obj2) {
                                            z25 z25Var110 = (z25) objV;
                                            cng cngVar110 = cng.A;
                                            gt5 n6fVar1119 = new n6f((byte) 8);
                                            gt5 n6fVar11110 = new n6f((byte) 9);
                                            ut5 sbeVar110 = new sbe(this, ja3Var, (byte) 14);
                                            vt5 vt5Var110 = dofVar3;
                                            ut5 agfVar110 = new agf(this, lffVar, ja3Var, b);
                                            dgfVar2.v = null;
                                            dgfVar2.w = null;
                                            dgfVar2.x = null;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 12;
                                            objI = i(cngVar110, list, vt5Var110, n6fVar1119, n6fVar11110, z25Var110, sbeVar110, agfVar110, dgfVar2);
                                            if (objI != obj2) {
                                                return objI;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 3:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                ksg ksgVar17 = zsgVar.i;
                dgfVar2.v = dofVar2;
                dgfVar2.B = 4;
                objV = bf3.v(ksgVar17, dgfVar2);
                if (objV != obj2) {
                    if (((Boolean) objV).booleanValue()) {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 5;
                        objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                        if (objM1 != obj2) {
                            objM1 = obj;
                        }
                        if (objM1 != obj2) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 6;
                            if (zsgVar.p0(true, dgfVar2) != obj2) {
                                ksg ksgVar18 = zsgVar.j;
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 7;
                                objV = bf3.v(ksgVar18, dgfVar2);
                                if (objV != obj2) {
                                    if (((Boolean) objV).booleanValue()) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 8;
                                        objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                        if (objM2 == obj2) {
                                            obj = objM2;
                                        }
                                        if (obj != obj2) {
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.B = 9;
                                            if (zsgVar.q0(true, dgfVar2) != obj2) {
                                                gu3 gu3Var111 = gu3.a;
                                                jA = gu3.A();
                                                lffVarR = r();
                                                long jA112 = jA - lffVarR.a();
                                                long jB111 = jA - lffVarR.b();
                                                dgfVar2.v = dofVar2;
                                                dgfVar2.w = lffVarR;
                                                dgfVar2.y = jA;
                                                dgfVar2.B = 10;
                                                objM3 = leg.M0(dgfVar2, new tu9(jA112, jB111, null, (byte) 3), ateVar.a, true, false);
                                                if (objM3 != obj2) {
                                                    lffVar = lffVarR;
                                                    dofVar3 = dofVar2;
                                                    objV = objM3;
                                                    j = jA;
                                                    list = (List) objV;
                                                    dgfVar2.v = dofVar3;
                                                    dgfVar2.w = lffVar;
                                                    dgfVar2.x = list;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 11;
                                                    objV = this.p.e(dgfVar2);
                                                    if (objV != obj2) {
                                                        z25 z25Var111 = (z25) objV;
                                                        cng cngVar111 = cng.A;
                                                        gt5 n6fVar11111 = new n6f((byte) 8);
                                                        gt5 n6fVar11112 = new n6f((byte) 9);
                                                        ut5 sbeVar111 = new sbe(this, ja3Var, (byte) 14);
                                                        vt5 vt5Var111 = dofVar3;
                                                        ut5 agfVar111 = new agf(this, lffVar, ja3Var, b);
                                                        dgfVar2.v = null;
                                                        dgfVar2.w = null;
                                                        dgfVar2.x = null;
                                                        dgfVar2.y = j;
                                                        dgfVar2.B = 12;
                                                        objI = i(cngVar111, list, vt5Var111, n6fVar11111, n6fVar11112, z25Var111, sbeVar111, agfVar111, dgfVar2);
                                                        if (objI != obj2) {
                                                            return objI;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        gu3 gu3Var112 = gu3.a;
                                        jA = gu3.A();
                                        lffVarR = r();
                                        long jA113 = jA - lffVarR.a();
                                        long jB112 = jA - lffVarR.b();
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.w = lffVarR;
                                        dgfVar2.y = jA;
                                        dgfVar2.B = 10;
                                        objM3 = leg.M0(dgfVar2, new tu9(jA113, jB112, null, (byte) 3), ateVar.a, true, false);
                                        if (objM3 != obj2) {
                                            lffVar = lffVarR;
                                            dofVar3 = dofVar2;
                                            objV = objM3;
                                            j = jA;
                                            list = (List) objV;
                                            dgfVar2.v = dofVar3;
                                            dgfVar2.w = lffVar;
                                            dgfVar2.x = list;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 11;
                                            objV = this.p.e(dgfVar2);
                                            if (objV != obj2) {
                                                z25 z25Var112 = (z25) objV;
                                                cng cngVar112 = cng.A;
                                                gt5 n6fVar11113 = new n6f((byte) 8);
                                                gt5 n6fVar11114 = new n6f((byte) 9);
                                                ut5 sbeVar112 = new sbe(this, ja3Var, (byte) 14);
                                                vt5 vt5Var112 = dofVar3;
                                                ut5 agfVar112 = new agf(this, lffVar, ja3Var, b);
                                                dgfVar2.v = null;
                                                dgfVar2.w = null;
                                                dgfVar2.x = null;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 12;
                                                objI = i(cngVar112, list, vt5Var112, n6fVar11113, n6fVar11114, z25Var112, sbeVar112, agfVar112, dgfVar2);
                                                if (objI != obj2) {
                                                    return objI;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ksg ksgVar19 = zsgVar.j;
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 7;
                        objV = bf3.v(ksgVar19, dgfVar2);
                        if (objV != obj2) {
                            if (((Boolean) objV).booleanValue()) {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 8;
                                objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                if (objM2 == obj2) {
                                    obj = objM2;
                                }
                                if (obj != obj2) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 9;
                                    if (zsgVar.q0(true, dgfVar2) != obj2) {
                                        gu3 gu3Var113 = gu3.a;
                                        jA = gu3.A();
                                        lffVarR = r();
                                        long jA114 = jA - lffVarR.a();
                                        long jB113 = jA - lffVarR.b();
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.w = lffVarR;
                                        dgfVar2.y = jA;
                                        dgfVar2.B = 10;
                                        objM3 = leg.M0(dgfVar2, new tu9(jA114, jB113, null, (byte) 3), ateVar.a, true, false);
                                        if (objM3 != obj2) {
                                            lffVar = lffVarR;
                                            dofVar3 = dofVar2;
                                            objV = objM3;
                                            j = jA;
                                            list = (List) objV;
                                            dgfVar2.v = dofVar3;
                                            dgfVar2.w = lffVar;
                                            dgfVar2.x = list;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 11;
                                            objV = this.p.e(dgfVar2);
                                            if (objV != obj2) {
                                                z25 z25Var113 = (z25) objV;
                                                cng cngVar113 = cng.A;
                                                gt5 n6fVar11115 = new n6f((byte) 8);
                                                gt5 n6fVar11116 = new n6f((byte) 9);
                                                ut5 sbeVar113 = new sbe(this, ja3Var, (byte) 14);
                                                vt5 vt5Var113 = dofVar3;
                                                ut5 agfVar113 = new agf(this, lffVar, ja3Var, b);
                                                dgfVar2.v = null;
                                                dgfVar2.w = null;
                                                dgfVar2.x = null;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 12;
                                                objI = i(cngVar113, list, vt5Var113, n6fVar11115, n6fVar11116, z25Var113, sbeVar113, agfVar113, dgfVar2);
                                                if (objI != obj2) {
                                                    return objI;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                gu3 gu3Var114 = gu3.a;
                                jA = gu3.A();
                                lffVarR = r();
                                long jA115 = jA - lffVarR.a();
                                long jB114 = jA - lffVarR.b();
                                dgfVar2.v = dofVar2;
                                dgfVar2.w = lffVarR;
                                dgfVar2.y = jA;
                                dgfVar2.B = 10;
                                objM3 = leg.M0(dgfVar2, new tu9(jA115, jB114, null, (byte) 3), ateVar.a, true, false);
                                if (objM3 != obj2) {
                                    lffVar = lffVarR;
                                    dofVar3 = dofVar2;
                                    objV = objM3;
                                    j = jA;
                                    list = (List) objV;
                                    dgfVar2.v = dofVar3;
                                    dgfVar2.w = lffVar;
                                    dgfVar2.x = list;
                                    dgfVar2.y = j;
                                    dgfVar2.B = 11;
                                    objV = this.p.e(dgfVar2);
                                    if (objV != obj2) {
                                        z25 z25Var114 = (z25) objV;
                                        cng cngVar114 = cng.A;
                                        gt5 n6fVar11117 = new n6f((byte) 8);
                                        gt5 n6fVar11118 = new n6f((byte) 9);
                                        ut5 sbeVar114 = new sbe(this, ja3Var, (byte) 14);
                                        vt5 vt5Var114 = dofVar3;
                                        ut5 agfVar114 = new agf(this, lffVar, ja3Var, b);
                                        dgfVar2.v = null;
                                        dgfVar2.w = null;
                                        dgfVar2.x = null;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 12;
                                        objI = i(cngVar114, list, vt5Var114, n6fVar11117, n6fVar11118, z25Var114, sbeVar114, agfVar114, dgfVar2);
                                        if (objI != obj2) {
                                            return objI;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 4:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                if (((Boolean) objV).booleanValue()) {
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 5;
                    objM1 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 29), ateVar.a, false, true);
                    if (objM1 != obj2) {
                        objM1 = obj;
                    }
                    if (objM1 != obj2) {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 6;
                        if (zsgVar.p0(true, dgfVar2) != obj2) {
                            ksg ksgVar110 = zsgVar.j;
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 7;
                            objV = bf3.v(ksgVar110, dgfVar2);
                            if (objV != obj2) {
                                if (((Boolean) objV).booleanValue()) {
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.B = 8;
                                    objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                                    if (objM2 == obj2) {
                                        obj = objM2;
                                    }
                                    if (obj != obj2) {
                                        dgfVar2.v = dofVar2;
                                        dgfVar2.B = 9;
                                        if (zsgVar.q0(true, dgfVar2) != obj2) {
                                            gu3 gu3Var115 = gu3.a;
                                            jA = gu3.A();
                                            lffVarR = r();
                                            long jA116 = jA - lffVarR.a();
                                            long jB115 = jA - lffVarR.b();
                                            dgfVar2.v = dofVar2;
                                            dgfVar2.w = lffVarR;
                                            dgfVar2.y = jA;
                                            dgfVar2.B = 10;
                                            objM3 = leg.M0(dgfVar2, new tu9(jA116, jB115, null, (byte) 3), ateVar.a, true, false);
                                            if (objM3 != obj2) {
                                                lffVar = lffVarR;
                                                dofVar3 = dofVar2;
                                                objV = objM3;
                                                j = jA;
                                                list = (List) objV;
                                                dgfVar2.v = dofVar3;
                                                dgfVar2.w = lffVar;
                                                dgfVar2.x = list;
                                                dgfVar2.y = j;
                                                dgfVar2.B = 11;
                                                objV = this.p.e(dgfVar2);
                                                if (objV != obj2) {
                                                    z25 z25Var115 = (z25) objV;
                                                    cng cngVar115 = cng.A;
                                                    gt5 n6fVar11119 = new n6f((byte) 8);
                                                    gt5 n6fVar111110 = new n6f((byte) 9);
                                                    ut5 sbeVar115 = new sbe(this, ja3Var, (byte) 14);
                                                    vt5 vt5Var115 = dofVar3;
                                                    ut5 agfVar115 = new agf(this, lffVar, ja3Var, b);
                                                    dgfVar2.v = null;
                                                    dgfVar2.w = null;
                                                    dgfVar2.x = null;
                                                    dgfVar2.y = j;
                                                    dgfVar2.B = 12;
                                                    objI = i(cngVar115, list, vt5Var115, n6fVar11119, n6fVar111110, z25Var115, sbeVar115, agfVar115, dgfVar2);
                                                    if (objI != obj2) {
                                                        return objI;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    gu3 gu3Var116 = gu3.a;
                                    jA = gu3.A();
                                    lffVarR = r();
                                    long jA117 = jA - lffVarR.a();
                                    long jB116 = jA - lffVarR.b();
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.w = lffVarR;
                                    dgfVar2.y = jA;
                                    dgfVar2.B = 10;
                                    objM3 = leg.M0(dgfVar2, new tu9(jA117, jB116, null, (byte) 3), ateVar.a, true, false);
                                    if (objM3 != obj2) {
                                        lffVar = lffVarR;
                                        dofVar3 = dofVar2;
                                        objV = objM3;
                                        j = jA;
                                        list = (List) objV;
                                        dgfVar2.v = dofVar3;
                                        dgfVar2.w = lffVar;
                                        dgfVar2.x = list;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 11;
                                        objV = this.p.e(dgfVar2);
                                        if (objV != obj2) {
                                            z25 z25Var116 = (z25) objV;
                                            cng cngVar116 = cng.A;
                                            gt5 n6fVar111111 = new n6f((byte) 8);
                                            gt5 n6fVar111112 = new n6f((byte) 9);
                                            ut5 sbeVar116 = new sbe(this, ja3Var, (byte) 14);
                                            vt5 vt5Var116 = dofVar3;
                                            ut5 agfVar116 = new agf(this, lffVar, ja3Var, b);
                                            dgfVar2.v = null;
                                            dgfVar2.w = null;
                                            dgfVar2.x = null;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 12;
                                            objI = i(cngVar116, list, vt5Var116, n6fVar111111, n6fVar111112, z25Var116, sbeVar116, agfVar116, dgfVar2);
                                            if (objI != obj2) {
                                                return objI;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ksg ksgVar111 = zsgVar.j;
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 7;
                    objV = bf3.v(ksgVar111, dgfVar2);
                    if (objV != obj2) {
                        if (((Boolean) objV).booleanValue()) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 8;
                            objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                            if (objM2 == obj2) {
                                obj = objM2;
                            }
                            if (obj != obj2) {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 9;
                                if (zsgVar.q0(true, dgfVar2) != obj2) {
                                    gu3 gu3Var117 = gu3.a;
                                    jA = gu3.A();
                                    lffVarR = r();
                                    long jA118 = jA - lffVarR.a();
                                    long jB117 = jA - lffVarR.b();
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.w = lffVarR;
                                    dgfVar2.y = jA;
                                    dgfVar2.B = 10;
                                    objM3 = leg.M0(dgfVar2, new tu9(jA118, jB117, null, (byte) 3), ateVar.a, true, false);
                                    if (objM3 != obj2) {
                                        lffVar = lffVarR;
                                        dofVar3 = dofVar2;
                                        objV = objM3;
                                        j = jA;
                                        list = (List) objV;
                                        dgfVar2.v = dofVar3;
                                        dgfVar2.w = lffVar;
                                        dgfVar2.x = list;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 11;
                                        objV = this.p.e(dgfVar2);
                                        if (objV != obj2) {
                                            z25 z25Var117 = (z25) objV;
                                            cng cngVar117 = cng.A;
                                            gt5 n6fVar111113 = new n6f((byte) 8);
                                            gt5 n6fVar111114 = new n6f((byte) 9);
                                            ut5 sbeVar117 = new sbe(this, ja3Var, (byte) 14);
                                            vt5 vt5Var117 = dofVar3;
                                            ut5 agfVar117 = new agf(this, lffVar, ja3Var, b);
                                            dgfVar2.v = null;
                                            dgfVar2.w = null;
                                            dgfVar2.x = null;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 12;
                                            objI = i(cngVar117, list, vt5Var117, n6fVar111113, n6fVar111114, z25Var117, sbeVar117, agfVar117, dgfVar2);
                                            if (objI != obj2) {
                                                return objI;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            gu3 gu3Var118 = gu3.a;
                            jA = gu3.A();
                            lffVarR = r();
                            long jA119 = jA - lffVarR.a();
                            long jB118 = jA - lffVarR.b();
                            dgfVar2.v = dofVar2;
                            dgfVar2.w = lffVarR;
                            dgfVar2.y = jA;
                            dgfVar2.B = 10;
                            objM3 = leg.M0(dgfVar2, new tu9(jA119, jB118, null, (byte) 3), ateVar.a, true, false);
                            if (objM3 != obj2) {
                                lffVar = lffVarR;
                                dofVar3 = dofVar2;
                                objV = objM3;
                                j = jA;
                                list = (List) objV;
                                dgfVar2.v = dofVar3;
                                dgfVar2.w = lffVar;
                                dgfVar2.x = list;
                                dgfVar2.y = j;
                                dgfVar2.B = 11;
                                objV = this.p.e(dgfVar2);
                                if (objV != obj2) {
                                    z25 z25Var118 = (z25) objV;
                                    cng cngVar118 = cng.A;
                                    gt5 n6fVar111115 = new n6f((byte) 8);
                                    gt5 n6fVar111116 = new n6f((byte) 9);
                                    ut5 sbeVar118 = new sbe(this, ja3Var, (byte) 14);
                                    vt5 vt5Var118 = dofVar3;
                                    ut5 agfVar118 = new agf(this, lffVar, ja3Var, b);
                                    dgfVar2.v = null;
                                    dgfVar2.w = null;
                                    dgfVar2.x = null;
                                    dgfVar2.y = j;
                                    dgfVar2.B = 12;
                                    objI = i(cngVar118, list, vt5Var118, n6fVar111115, n6fVar111116, z25Var118, sbeVar118, agfVar118, dgfVar2);
                                    if (objI != obj2) {
                                        return objI;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 5:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                dgfVar2.v = dofVar2;
                dgfVar2.B = 6;
                if (zsgVar.p0(true, dgfVar2) != obj2) {
                    ksg ksgVar112 = zsgVar.j;
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 7;
                    objV = bf3.v(ksgVar112, dgfVar2);
                    if (objV != obj2) {
                        if (((Boolean) objV).booleanValue()) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 8;
                            objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                            if (objM2 == obj2) {
                                obj = objM2;
                            }
                            if (obj != obj2) {
                                dgfVar2.v = dofVar2;
                                dgfVar2.B = 9;
                                if (zsgVar.q0(true, dgfVar2) != obj2) {
                                    gu3 gu3Var119 = gu3.a;
                                    jA = gu3.A();
                                    lffVarR = r();
                                    long jA1110 = jA - lffVarR.a();
                                    long jB119 = jA - lffVarR.b();
                                    dgfVar2.v = dofVar2;
                                    dgfVar2.w = lffVarR;
                                    dgfVar2.y = jA;
                                    dgfVar2.B = 10;
                                    objM3 = leg.M0(dgfVar2, new tu9(jA1110, jB119, null, (byte) 3), ateVar.a, true, false);
                                    if (objM3 != obj2) {
                                        lffVar = lffVarR;
                                        dofVar3 = dofVar2;
                                        objV = objM3;
                                        j = jA;
                                        list = (List) objV;
                                        dgfVar2.v = dofVar3;
                                        dgfVar2.w = lffVar;
                                        dgfVar2.x = list;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 11;
                                        objV = this.p.e(dgfVar2);
                                        if (objV != obj2) {
                                            z25 z25Var119 = (z25) objV;
                                            cng cngVar119 = cng.A;
                                            gt5 n6fVar111117 = new n6f((byte) 8);
                                            gt5 n6fVar111118 = new n6f((byte) 9);
                                            ut5 sbeVar119 = new sbe(this, ja3Var, (byte) 14);
                                            vt5 vt5Var119 = dofVar3;
                                            ut5 agfVar119 = new agf(this, lffVar, ja3Var, b);
                                            dgfVar2.v = null;
                                            dgfVar2.w = null;
                                            dgfVar2.x = null;
                                            dgfVar2.y = j;
                                            dgfVar2.B = 12;
                                            objI = i(cngVar119, list, vt5Var119, n6fVar111117, n6fVar111118, z25Var119, sbeVar119, agfVar119, dgfVar2);
                                            if (objI != obj2) {
                                                return objI;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            gu3 gu3Var1110 = gu3.a;
                            jA = gu3.A();
                            lffVarR = r();
                            long jA1111 = jA - lffVarR.a();
                            long jB1110 = jA - lffVarR.b();
                            dgfVar2.v = dofVar2;
                            dgfVar2.w = lffVarR;
                            dgfVar2.y = jA;
                            dgfVar2.B = 10;
                            objM3 = leg.M0(dgfVar2, new tu9(jA1111, jB1110, null, (byte) 3), ateVar.a, true, false);
                            if (objM3 != obj2) {
                                lffVar = lffVarR;
                                dofVar3 = dofVar2;
                                objV = objM3;
                                j = jA;
                                list = (List) objV;
                                dgfVar2.v = dofVar3;
                                dgfVar2.w = lffVar;
                                dgfVar2.x = list;
                                dgfVar2.y = j;
                                dgfVar2.B = 11;
                                objV = this.p.e(dgfVar2);
                                if (objV != obj2) {
                                    z25 z25Var1110 = (z25) objV;
                                    cng cngVar1110 = cng.A;
                                    gt5 n6fVar111119 = new n6f((byte) 8);
                                    gt5 n6fVar1111110 = new n6f((byte) 9);
                                    ut5 sbeVar1110 = new sbe(this, ja3Var, (byte) 14);
                                    vt5 vt5Var1110 = dofVar3;
                                    ut5 agfVar1110 = new agf(this, lffVar, ja3Var, b);
                                    dgfVar2.v = null;
                                    dgfVar2.w = null;
                                    dgfVar2.x = null;
                                    dgfVar2.y = j;
                                    dgfVar2.B = 12;
                                    objI = i(cngVar1110, list, vt5Var1110, n6fVar111119, n6fVar1111110, z25Var1110, sbeVar1110, agfVar1110, dgfVar2);
                                    if (objI != obj2) {
                                        return objI;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 6:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                ksg ksgVar113 = zsgVar.j;
                dgfVar2.v = dofVar2;
                dgfVar2.B = 7;
                objV = bf3.v(ksgVar113, dgfVar2);
                if (objV != obj2) {
                    if (((Boolean) objV).booleanValue()) {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 8;
                        objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                        if (objM2 == obj2) {
                            obj = objM2;
                        }
                        if (obj != obj2) {
                            dgfVar2.v = dofVar2;
                            dgfVar2.B = 9;
                            if (zsgVar.q0(true, dgfVar2) != obj2) {
                                gu3 gu3Var1111 = gu3.a;
                                jA = gu3.A();
                                lffVarR = r();
                                long jA1112 = jA - lffVarR.a();
                                long jB1111 = jA - lffVarR.b();
                                dgfVar2.v = dofVar2;
                                dgfVar2.w = lffVarR;
                                dgfVar2.y = jA;
                                dgfVar2.B = 10;
                                objM3 = leg.M0(dgfVar2, new tu9(jA1112, jB1111, null, (byte) 3), ateVar.a, true, false);
                                if (objM3 != obj2) {
                                    lffVar = lffVarR;
                                    dofVar3 = dofVar2;
                                    objV = objM3;
                                    j = jA;
                                    list = (List) objV;
                                    dgfVar2.v = dofVar3;
                                    dgfVar2.w = lffVar;
                                    dgfVar2.x = list;
                                    dgfVar2.y = j;
                                    dgfVar2.B = 11;
                                    objV = this.p.e(dgfVar2);
                                    if (objV != obj2) {
                                        z25 z25Var1111 = (z25) objV;
                                        cng cngVar1111 = cng.A;
                                        gt5 n6fVar1111111 = new n6f((byte) 8);
                                        gt5 n6fVar1111112 = new n6f((byte) 9);
                                        ut5 sbeVar1111 = new sbe(this, ja3Var, (byte) 14);
                                        vt5 vt5Var1111 = dofVar3;
                                        ut5 agfVar1111 = new agf(this, lffVar, ja3Var, b);
                                        dgfVar2.v = null;
                                        dgfVar2.w = null;
                                        dgfVar2.x = null;
                                        dgfVar2.y = j;
                                        dgfVar2.B = 12;
                                        objI = i(cngVar1111, list, vt5Var1111, n6fVar1111111, n6fVar1111112, z25Var1111, sbeVar1111, agfVar1111, dgfVar2);
                                        if (objI != obj2) {
                                            return objI;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        gu3 gu3Var1112 = gu3.a;
                        jA = gu3.A();
                        lffVarR = r();
                        long jA1113 = jA - lffVarR.a();
                        long jB1112 = jA - lffVarR.b();
                        dgfVar2.v = dofVar2;
                        dgfVar2.w = lffVarR;
                        dgfVar2.y = jA;
                        dgfVar2.B = 10;
                        objM3 = leg.M0(dgfVar2, new tu9(jA1113, jB1112, null, (byte) 3), ateVar.a, true, false);
                        if (objM3 != obj2) {
                            lffVar = lffVarR;
                            dofVar3 = dofVar2;
                            objV = objM3;
                            j = jA;
                            list = (List) objV;
                            dgfVar2.v = dofVar3;
                            dgfVar2.w = lffVar;
                            dgfVar2.x = list;
                            dgfVar2.y = j;
                            dgfVar2.B = 11;
                            objV = this.p.e(dgfVar2);
                            if (objV != obj2) {
                                z25 z25Var1112 = (z25) objV;
                                cng cngVar1112 = cng.A;
                                gt5 n6fVar1111113 = new n6f((byte) 8);
                                gt5 n6fVar1111114 = new n6f((byte) 9);
                                ut5 sbeVar1112 = new sbe(this, ja3Var, (byte) 14);
                                vt5 vt5Var1112 = dofVar3;
                                ut5 agfVar1112 = new agf(this, lffVar, ja3Var, b);
                                dgfVar2.v = null;
                                dgfVar2.w = null;
                                dgfVar2.x = null;
                                dgfVar2.y = j;
                                dgfVar2.B = 12;
                                objI = i(cngVar1112, list, vt5Var1112, n6fVar1111113, n6fVar1111114, z25Var1112, sbeVar1112, agfVar1112, dgfVar2);
                                if (objI != obj2) {
                                    return objI;
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 7:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                if (((Boolean) objV).booleanValue()) {
                    dgfVar2.v = dofVar2;
                    dgfVar2.B = 8;
                    objM2 = leg.M0(dgfVar2, new fv9(ja3Var, (byte) 27), ateVar.a, false, true);
                    if (objM2 == obj2) {
                        obj = objM2;
                    }
                    if (obj != obj2) {
                        dgfVar2.v = dofVar2;
                        dgfVar2.B = 9;
                        if (zsgVar.q0(true, dgfVar2) != obj2) {
                            gu3 gu3Var1113 = gu3.a;
                            jA = gu3.A();
                            lffVarR = r();
                            long jA1114 = jA - lffVarR.a();
                            long jB1113 = jA - lffVarR.b();
                            dgfVar2.v = dofVar2;
                            dgfVar2.w = lffVarR;
                            dgfVar2.y = jA;
                            dgfVar2.B = 10;
                            objM3 = leg.M0(dgfVar2, new tu9(jA1114, jB1113, null, (byte) 3), ateVar.a, true, false);
                            if (objM3 != obj2) {
                                lffVar = lffVarR;
                                dofVar3 = dofVar2;
                                objV = objM3;
                                j = jA;
                                list = (List) objV;
                                dgfVar2.v = dofVar3;
                                dgfVar2.w = lffVar;
                                dgfVar2.x = list;
                                dgfVar2.y = j;
                                dgfVar2.B = 11;
                                objV = this.p.e(dgfVar2);
                                if (objV != obj2) {
                                    z25 z25Var1113 = (z25) objV;
                                    cng cngVar1113 = cng.A;
                                    gt5 n6fVar1111115 = new n6f((byte) 8);
                                    gt5 n6fVar1111116 = new n6f((byte) 9);
                                    ut5 sbeVar1113 = new sbe(this, ja3Var, (byte) 14);
                                    vt5 vt5Var1113 = dofVar3;
                                    ut5 agfVar1113 = new agf(this, lffVar, ja3Var, b);
                                    dgfVar2.v = null;
                                    dgfVar2.w = null;
                                    dgfVar2.x = null;
                                    dgfVar2.y = j;
                                    dgfVar2.B = 12;
                                    objI = i(cngVar1113, list, vt5Var1113, n6fVar1111115, n6fVar1111116, z25Var1113, sbeVar1113, agfVar1113, dgfVar2);
                                    if (objI != obj2) {
                                        return objI;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    gu3 gu3Var1114 = gu3.a;
                    jA = gu3.A();
                    lffVarR = r();
                    long jA1115 = jA - lffVarR.a();
                    long jB1114 = jA - lffVarR.b();
                    dgfVar2.v = dofVar2;
                    dgfVar2.w = lffVarR;
                    dgfVar2.y = jA;
                    dgfVar2.B = 10;
                    objM3 = leg.M0(dgfVar2, new tu9(jA1115, jB1114, null, (byte) 3), ateVar.a, true, false);
                    if (objM3 != obj2) {
                        lffVar = lffVarR;
                        dofVar3 = dofVar2;
                        objV = objM3;
                        j = jA;
                        list = (List) objV;
                        dgfVar2.v = dofVar3;
                        dgfVar2.w = lffVar;
                        dgfVar2.x = list;
                        dgfVar2.y = j;
                        dgfVar2.B = 11;
                        objV = this.p.e(dgfVar2);
                        if (objV != obj2) {
                            z25 z25Var1114 = (z25) objV;
                            cng cngVar1114 = cng.A;
                            gt5 n6fVar1111117 = new n6f((byte) 8);
                            gt5 n6fVar1111118 = new n6f((byte) 9);
                            ut5 sbeVar1114 = new sbe(this, ja3Var, (byte) 14);
                            vt5 vt5Var1114 = dofVar3;
                            ut5 agfVar1114 = new agf(this, lffVar, ja3Var, b);
                            dgfVar2.v = null;
                            dgfVar2.w = null;
                            dgfVar2.x = null;
                            dgfVar2.y = j;
                            dgfVar2.B = 12;
                            objI = i(cngVar1114, list, vt5Var1114, n6fVar1111117, n6fVar1111118, z25Var1114, sbeVar1114, agfVar1114, dgfVar2);
                            if (objI != obj2) {
                                return objI;
                            }
                        }
                    }
                }
                return obj2;
            case 8:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                dgfVar2.v = dofVar2;
                dgfVar2.B = 9;
                if (zsgVar.q0(true, dgfVar2) != obj2) {
                    gu3 gu3Var1115 = gu3.a;
                    jA = gu3.A();
                    lffVarR = r();
                    long jA1116 = jA - lffVarR.a();
                    long jB1115 = jA - lffVarR.b();
                    dgfVar2.v = dofVar2;
                    dgfVar2.w = lffVarR;
                    dgfVar2.y = jA;
                    dgfVar2.B = 10;
                    objM3 = leg.M0(dgfVar2, new tu9(jA1116, jB1115, null, (byte) 3), ateVar.a, true, false);
                    if (objM3 != obj2) {
                        lffVar = lffVarR;
                        dofVar3 = dofVar2;
                        objV = objM3;
                        j = jA;
                        list = (List) objV;
                        dgfVar2.v = dofVar3;
                        dgfVar2.w = lffVar;
                        dgfVar2.x = list;
                        dgfVar2.y = j;
                        dgfVar2.B = 11;
                        objV = this.p.e(dgfVar2);
                        if (objV != obj2) {
                            z25 z25Var1115 = (z25) objV;
                            cng cngVar1115 = cng.A;
                            gt5 n6fVar1111119 = new n6f((byte) 8);
                            gt5 n6fVar11111110 = new n6f((byte) 9);
                            ut5 sbeVar1115 = new sbe(this, ja3Var, (byte) 14);
                            vt5 vt5Var1115 = dofVar3;
                            ut5 agfVar1115 = new agf(this, lffVar, ja3Var, b);
                            dgfVar2.v = null;
                            dgfVar2.w = null;
                            dgfVar2.x = null;
                            dgfVar2.y = j;
                            dgfVar2.B = 12;
                            objI = i(cngVar1115, list, vt5Var1115, n6fVar1111119, n6fVar11111110, z25Var1115, sbeVar1115, agfVar1115, dgfVar2);
                            if (objI != obj2) {
                                return objI;
                            }
                        }
                    }
                }
                return obj2;
            case 9:
                dofVar2 = dgfVar2.v;
                d26.N(objV);
                gu3 gu3Var1116 = gu3.a;
                jA = gu3.A();
                lffVarR = r();
                long jA1117 = jA - lffVarR.a();
                long jB1116 = jA - lffVarR.b();
                dgfVar2.v = dofVar2;
                dgfVar2.w = lffVarR;
                dgfVar2.y = jA;
                dgfVar2.B = 10;
                objM3 = leg.M0(dgfVar2, new tu9(jA1117, jB1116, null, (byte) 3), ateVar.a, true, false);
                if (objM3 != obj2) {
                    lffVar = lffVarR;
                    dofVar3 = dofVar2;
                    objV = objM3;
                    j = jA;
                    list = (List) objV;
                    dgfVar2.v = dofVar3;
                    dgfVar2.w = lffVar;
                    dgfVar2.x = list;
                    dgfVar2.y = j;
                    dgfVar2.B = 11;
                    objV = this.p.e(dgfVar2);
                    if (objV != obj2) {
                        z25 z25Var1116 = (z25) objV;
                        cng cngVar1116 = cng.A;
                        gt5 n6fVar11111111 = new n6f((byte) 8);
                        gt5 n6fVar11111112 = new n6f((byte) 9);
                        ut5 sbeVar1116 = new sbe(this, ja3Var, (byte) 14);
                        vt5 vt5Var1116 = dofVar3;
                        ut5 agfVar1116 = new agf(this, lffVar, ja3Var, b);
                        dgfVar2.v = null;
                        dgfVar2.w = null;
                        dgfVar2.x = null;
                        dgfVar2.y = j;
                        dgfVar2.B = 12;
                        objI = i(cngVar1116, list, vt5Var1116, n6fVar11111111, n6fVar11111112, z25Var1116, sbeVar1116, agfVar1116, dgfVar2);
                        if (objI != obj2) {
                            return objI;
                        }
                    }
                }
                return obj2;
            case 10:
                j = dgfVar2.y;
                lff lffVar2 = dgfVar2.w;
                dof dofVar4 = dgfVar2.v;
                d26.N(objV);
                dofVar3 = dofVar4;
                lffVar = lffVar2;
                list = (List) objV;
                dgfVar2.v = dofVar3;
                dgfVar2.w = lffVar;
                dgfVar2.x = list;
                dgfVar2.y = j;
                dgfVar2.B = 11;
                objV = this.p.e(dgfVar2);
                if (objV != obj2) {
                    z25 z25Var1117 = (z25) objV;
                    cng cngVar1117 = cng.A;
                    gt5 n6fVar11111113 = new n6f((byte) 8);
                    gt5 n6fVar11111114 = new n6f((byte) 9);
                    ut5 sbeVar1117 = new sbe(this, ja3Var, (byte) 14);
                    vt5 vt5Var1117 = dofVar3;
                    ut5 agfVar1117 = new agf(this, lffVar, ja3Var, b);
                    dgfVar2.v = null;
                    dgfVar2.w = null;
                    dgfVar2.x = null;
                    dgfVar2.y = j;
                    dgfVar2.B = 12;
                    objI = i(cngVar1117, list, vt5Var1117, n6fVar11111113, n6fVar11111114, z25Var1117, sbeVar1117, agfVar1117, dgfVar2);
                    if (objI != obj2) {
                        return objI;
                    }
                }
                return obj2;
            case 11:
                j = dgfVar2.y;
                list = dgfVar2.x;
                lffVar = dgfVar2.w;
                dofVar3 = dgfVar2.v;
                d26.N(objV);
                z25 z25Var1118 = (z25) objV;
                cng cngVar1118 = cng.A;
                gt5 n6fVar11111115 = new n6f((byte) 8);
                gt5 n6fVar11111116 = new n6f((byte) 9);
                ut5 sbeVar1118 = new sbe(this, ja3Var, (byte) 14);
                vt5 vt5Var1118 = dofVar3;
                ut5 agfVar1118 = new agf(this, lffVar, ja3Var, b);
                dgfVar2.v = null;
                dgfVar2.w = null;
                dgfVar2.x = null;
                dgfVar2.y = j;
                dgfVar2.B = 12;
                objI = i(cngVar1118, list, vt5Var1118, n6fVar11111115, n6fVar11111116, z25Var1118, sbeVar1118, agfVar1118, dgfVar2);
                if (objI != obj2) {
                    return obj2;
                }
                return objI;
            case 12:
                d26.N(objV);
                return objV;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, String str2, lff lffVar, la3 la3Var) {
        egf egfVar;
        if (la3Var instanceof egf) {
            egfVar = (egf) la3Var;
            int i = egfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                egfVar.x = i - Integer.MIN_VALUE;
            } else {
                egfVar = new egf(this, la3Var);
            }
        } else {
            egfVar = new egf(this, la3Var);
        }
        Object obj = egfVar.v;
        int i2 = egfVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.v;
            fgf fgfVar = new fgf(this, str, str2, lffVar, null, (byte) 0);
            egfVar.x = 1;
            Object objA = this.c.a(wv0Var, fgfVar, egfVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, String str2, lff lffVar, la3 la3Var) {
        ggf ggfVar;
        if (la3Var instanceof ggf) {
            ggfVar = (ggf) la3Var;
            int i = ggfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ggfVar.x = i - Integer.MIN_VALUE;
            } else {
                ggfVar = new ggf(this, la3Var);
            }
        } else {
            ggfVar = new ggf(this, la3Var);
        }
        Object obj = ggfVar.v;
        int i2 = ggfVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.v;
            fgf fgfVar = new fgf(this, str, str2, lffVar, null, (byte) 1);
            ggfVar.x = 1;
            Object objA = this.c.a(wv0Var, fgfVar, ggfVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, lff lffVar, la3 la3Var) {
        hgf hgfVar;
        if (la3Var instanceof hgf) {
            hgfVar = (hgf) la3Var;
            int i = hgfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hgfVar.x = i - Integer.MIN_VALUE;
            } else {
                hgfVar = new hgf(this, la3Var);
            }
        } else {
            hgfVar = new hgf(this, la3Var);
        }
        Object obj = hgfVar.v;
        int i2 = hgfVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.v;
            igf igfVar = new igf(this, str, lffVar, null, (byte) 0);
            hgfVar.x = 1;
            Object objA = this.c.a(wv0Var, igfVar, hgfVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(String str, lff lffVar, la3 la3Var) {
        jgf jgfVar;
        if (la3Var instanceof jgf) {
            jgfVar = (jgf) la3Var;
            int i = jgfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jgfVar.x = i - Integer.MIN_VALUE;
            } else {
                jgfVar = new jgf(this, la3Var);
            }
        } else {
            jgfVar = new jgf(this, la3Var);
        }
        Object obj = jgfVar.v;
        int i2 = jgfVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.v;
            igf igfVar = new igf(this, str, lffVar, null, (byte) 1);
            jgfVar.x = 1;
            Object objA = this.c.a(wv0Var, igfVar, jgfVar);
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

    public final lff r() {
        h4d h4dVar = this.m;
        return new lff(h4dVar.c(), h4dVar.b());
    }
}
