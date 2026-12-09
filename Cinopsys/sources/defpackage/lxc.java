package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class lxc {
    public final wv0 a;
    public final x9i b;
    public final wvj c;
    public final qz8 d;
    public final mv9 e;
    public final ate f;
    public final rud g;
    public final wu4 h;
    public final qb9 i;
    public final utg j;
    public final sc6 k;
    public final cd9 l;
    public final bug m;
    public final ne4 n;
    public final jhh o;
    public final bsh p;
    public final mua q;
    public final ne4 r;
    public final zj7 s;
    public final ac3 t;
    public final w7 u;

    public lxc(wv0 wv0Var, x9i x9iVar, wvj wvjVar, qz8 qz8Var, mv9 mv9Var, ate ateVar, rud rudVar, wu4 wu4Var, qb9 qb9Var, utg utgVar, sc6 sc6Var, cd9 cd9Var, bug bugVar, ne4 ne4Var, jhh jhhVar, bsh bshVar, mua muaVar, ne4 ne4Var2, zj7 zj7Var, ac3 ac3Var, w7 w7Var) {
        wv0Var.getClass();
        x9iVar.getClass();
        wvjVar.getClass();
        qz8Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        qb9Var.getClass();
        utgVar.getClass();
        sc6Var.getClass();
        cd9Var.getClass();
        bugVar.getClass();
        ne4Var.getClass();
        jhhVar.getClass();
        bshVar.getClass();
        muaVar.getClass();
        ne4Var2.getClass();
        zj7Var.getClass();
        ac3Var.getClass();
        w7Var.getClass();
        this.a = wv0Var;
        this.b = x9iVar;
        this.c = wvjVar;
        this.d = qz8Var;
        this.e = mv9Var;
        this.f = ateVar;
        this.g = rudVar;
        this.h = wu4Var;
        this.i = qb9Var;
        this.j = utgVar;
        this.k = sc6Var;
        this.l = cd9Var;
        this.m = bugVar;
        this.n = ne4Var;
        this.o = jhhVar;
        this.p = bshVar;
        this.q = muaVar;
        this.r = ne4Var2;
        this.s = zj7Var;
        this.t = ac3Var;
        this.u = w7Var;
    }

    public static /* synthetic */ Object b(lxc lxcVar, String str, int i, int i2, int i3, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, la3 la3Var, int i4) {
        if ((i4 & 16) != 0) {
            str2 = null;
        }
        if ((i4 & 32) != 0) {
            num = null;
        }
        if ((i4 & 128) != 0) {
            num2 = null;
        }
        if ((i4 & 256) != 0) {
            str3 = null;
        }
        if ((i4 & 512) != 0) {
            num3 = null;
        }
        return lxcVar.a(str, i, i2, i3, str2, num, num2, str3, num3, d, (i4 & 2048) != 0, la3Var);
    }

    public static /* synthetic */ Object d(lxc lxcVar, String str, int i, String str2, Integer num, String str3, Integer num2, String str4, Double d, la3 la3Var, int i2) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        return lxcVar.c(str, i, str2, num, str3, num2, str4, d, (i2 & 256) != 0, la3Var);
    }

    public static /* synthetic */ Object f(lxc lxcVar, String str, int i, int i2, yyh yyhVar, Integer num, String str2, Integer num2, Double d, la3 la3Var, int i3) {
        if ((i3 & 8) != 0) {
            yyhVar = null;
        }
        if ((i3 & 32) != 0) {
            str2 = null;
        }
        if ((i3 & 64) != 0) {
            num2 = null;
        }
        return lxcVar.e(str, i, i2, yyhVar, num, str2, num2, d, (i3 & 256) != 0, la3Var);
    }

    public static /* synthetic */ Object h(lxc lxcVar, String str, int i, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, ojg ojgVar, int i2) {
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        if ((i2 & 64) != 0) {
            num3 = null;
        }
        return lxcVar.g(str, i, str2, num, num2, str3, num3, d, true, ojgVar);
    }

    public static /* synthetic */ Object l(lxc lxcVar, String str, int i, Set set, ojg ojgVar, int i2) {
        int i3 = (i2 & 4) != 0 ? 30 : 12;
        if ((i2 & 8) != 0) {
            set = null;
        }
        return lxcVar.k(str, i, i3, set, ojgVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object A(la3 la3Var, Integer num, Integer num2, String str, String str2, String str3) {
        ixc ixcVar;
        String str4;
        String str5;
        Integer num3;
        Integer num4;
        int iIntValue;
        int iIntValue2;
        Integer num5 = num;
        Integer num6 = num2;
        if (la3Var instanceof ixc) {
            ixcVar = (ixc) la3Var;
            int i = ixcVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                ixcVar.B = i - Integer.MIN_VALUE;
            } else {
                ixcVar = new ixc(this, la3Var);
            }
        } else {
            ixcVar = new ixc(this, la3Var);
        }
        Object objM = ixcVar.z;
        int i2 = ixcVar.B;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                str5 = ixcVar.v;
                d26.N(objM);
                num3 = (Integer) objM;
                if ((num3 != null ? num3.intValue() : 0) <= 0) {
                    ixcVar.v = null;
                    ixcVar.w = null;
                    ixcVar.x = null;
                    ixcVar.y = null;
                    ixcVar.B = 2;
                    if (z(ixcVar, str5, true) == obj) {
                        return obj;
                    }
                }
                return woiVar;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    Integer num7 = ixcVar.y;
                    Integer num8 = ixcVar.x;
                    str4 = ixcVar.w;
                    d26.N(objM);
                    num6 = num7;
                    num5 = num8;
                    num4 = (Integer) objM;
                    if ((num4 != null ? num4.intValue() : 0) <= 0) {
                        iIntValue = num5.intValue();
                        iIntValue2 = num6.intValue();
                        ixcVar.v = null;
                        ixcVar.w = null;
                        ixcVar.x = null;
                        ixcVar.y = null;
                        ixcVar.B = 4;
                        if (y(str4, iIntValue, iIntValue2, true, ixcVar) == obj) {
                            return obj;
                        }
                    }
                    return woiVar;
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(objM);
            return woiVar;
        }
        d26.N(objM);
        if (!e77.i(str, "movie")) {
            if (str3 != null && num5 != null && num6 != null) {
                int iIntValue3 = num5.intValue();
                int iIntValue4 = num6.intValue();
                ixcVar.v = null;
                ixcVar.w = str3;
                ixcVar.x = num5;
                ixcVar.y = num6;
                ixcVar.B = 3;
                objM = this.h.m(iIntValue3, iIntValue4, ixcVar, str3);
                if (objM != obj) {
                    str4 = str3;
                    num4 = (Integer) objM;
                    if ((num4 != null ? num4.intValue() : 0) <= 0) {
                        iIntValue = num5.intValue();
                        iIntValue2 = num6.intValue();
                        ixcVar.v = null;
                        ixcVar.w = null;
                        ixcVar.x = null;
                        ixcVar.y = null;
                        ixcVar.B = 4;
                        if (y(str4, iIntValue, iIntValue2, true, ixcVar) == obj) {
                        }
                    }
                }
            }
            return woiVar;
        }
        ixcVar.v = str2;
        ixcVar.w = null;
        ixcVar.x = null;
        ixcVar.y = null;
        ixcVar.B = 1;
        objM = this.e.i(str2, ixcVar);
        if (objM != obj) {
            str5 = str2;
            num3 = (Integer) objM;
            if ((num3 != null ? num3.intValue() : 0) <= 0) {
                ixcVar.v = null;
                ixcVar.w = null;
                ixcVar.x = null;
                ixcVar.y = null;
                ixcVar.B = 2;
                if (z(ixcVar, str5, true) == obj) {
                }
            }
            return woiVar;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060 A[PHI: r1 r2 r4 r5
      0x0060: PHI (r1v4 boolean) = (r1v3 boolean), (r1v10 boolean) binds: [B:37:0x00ca, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r2v4 boolean) = (r2v3 boolean), (r2v9 boolean) binds: [B:37:0x00ca, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r4v14 int) = (r4v13 int), (r4v20 int) binds: [B:37:0x00ca, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:37:0x00ca, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object B(String str, int i, boolean z, la3 la3Var) {
        jxc jxcVar;
        boolean z2;
        Object objH;
        String str2;
        int i2;
        boolean z3;
        boolean z4;
        vtg vtgVar;
        String str3;
        bug bugVar;
        String str4 = str;
        int i3 = i;
        if (la3Var instanceof jxc) {
            jxcVar = (jxc) la3Var;
            int i4 = jxcVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jxcVar.B = i4 - Integer.MIN_VALUE;
            } else {
                jxcVar = new jxc(this, la3Var);
            }
        } else {
            jxcVar = new jxc(this, la3Var);
        }
        jxc jxcVar2 = jxcVar;
        Object obj = jxcVar2.z;
        int i5 = jxcVar2.B;
        rud rudVar = this.g;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            jxcVar2.v = str4;
            jxcVar2.w = i3;
            z2 = z;
            jxcVar2.y = z2;
            jxcVar2.B = 1;
            objH = rudVar.h(i3, jxcVar2, str4);
            if (objH != obj2) {
            }
            return obj2;
        }
        if (i5 == 1) {
            boolean z5 = jxcVar2.y;
            i3 = jxcVar2.w;
            String str5 = jxcVar2.v;
            d26.N(obj);
            z2 = z5;
            str4 = str5;
            objH = obj;
        } else {
            if (i5 == 2) {
                z4 = jxcVar2.x;
                z3 = jxcVar2.y;
                i2 = jxcVar2.w;
                str2 = jxcVar2.v;
                d26.N(obj);
                vh9 vh9Var = wh9.Companion;
                jxcVar2.v = str2;
                jxcVar2.w = i2;
                jxcVar2.y = z3;
                jxcVar2.x = z4;
                jxcVar2.B = 3;
                if (this.j.l(rmg.x, str2, i2, jxcVar2) != obj2) {
                    String str6 = str2;
                    vtgVar = new vtg(rmg.y, wh9.v, str6, new Integer(i2), null, null, null, null, null, 0L, null, null, null, null, false, 262113);
                    str3 = str6;
                    jxcVar2.v = str3;
                    jxcVar2.w = i2;
                    jxcVar2.y = z3;
                    jxcVar2.x = z4;
                    jxcVar2.B = 4;
                    bugVar = this.m;
                    if (bugVar.b(bugVar.a, vtgVar, jxcVar2) != obj2) {
                    }
                }
                return obj2;
            }
            if (i5 == 3) {
                z4 = jxcVar2.x;
                z3 = jxcVar2.y;
                i2 = jxcVar2.w;
                str2 = jxcVar2.v;
                d26.N(obj);
                String str7 = str2;
                vtgVar = new vtg(rmg.y, wh9.v, str7, new Integer(i2), null, null, null, null, null, 0L, null, null, null, null, false, 262113);
                str3 = str7;
                jxcVar2.v = str3;
                jxcVar2.w = i2;
                jxcVar2.y = z3;
                jxcVar2.x = z4;
                jxcVar2.B = 4;
                bugVar = this.m;
                if (bugVar.b(bugVar.a, vtgVar, jxcVar2) != obj2) {
                }
                return obj2;
            }
            if (i5 != 4) {
                if (i5 == 5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = jxcVar2.x;
            z3 = jxcVar2.y;
            i2 = jxcVar2.w;
            str3 = jxcVar2.v;
            d26.N(obj);
        }
        bsh bshVar = this.p;
        bshVar.getClass();
        bshVar.a.l(urh.a);
        if (z3 && z4) {
            jxcVar2.v = null;
            jxcVar2.w = i2;
            jxcVar2.y = z3;
            jxcVar2.x = z4;
            jxcVar2.B = 5;
            if (s(str3, i2, null, false, null, jxcVar2) == obj2) {
                return obj2;
            }
        }
        return woiVar;
        xzd xzdVar = (xzd) objH;
        boolean z6 = (xzdVar != null ? xzdVar.l() : null) != null;
        jxcVar2.v = str4;
        jxcVar2.w = i3;
        jxcVar2.y = z2;
        jxcVar2.x = z6;
        jxcVar2.B = 2;
        if (rudVar.t(str4, i3, null, null, false, null, jxcVar2) != obj2) {
            str2 = str4;
            i2 = i3;
            z3 = z2;
            z4 = z6;
            vh9 vh9Var2 = wh9.Companion;
            jxcVar2.v = str2;
            jxcVar2.w = i2;
            jxcVar2.y = z3;
            jxcVar2.x = z4;
            jxcVar2.B = 3;
            if (this.j.l(rmg.x, str2, i2, jxcVar2) != obj2) {
                String str8 = str2;
                vtgVar = new vtg(rmg.y, wh9.v, str8, new Integer(i2), null, null, null, null, null, 0L, null, null, null, null, false, 262113);
                str3 = str8;
                jxcVar2.v = str3;
                jxcVar2.w = i2;
                jxcVar2.y = z3;
                jxcVar2.x = z4;
                jxcVar2.B = 4;
                bugVar = this.m;
                if (bugVar.b(bugVar.a, vtgVar, jxcVar2) != obj2) {
                    bsh bshVar2 = this.p;
                    bshVar2.getClass();
                    bshVar2.a.l(urh.a);
                    if (z3) {
                        jxcVar2.v = null;
                        jxcVar2.w = i2;
                        jxcVar2.y = z3;
                        jxcVar2.x = z4;
                        jxcVar2.B = 5;
                        if (s(str3, i2, null, false, null, jxcVar2) == obj2) {
                        }
                    }
                    return woiVar;
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object C(la3 la3Var, String str, boolean z) {
        kxc kxcVar;
        boolean z2;
        Object objK;
        String str2;
        cze czeVar;
        Object obj;
        String str3;
        wh9 wh9Var;
        ih2 ih2Var;
        wh9 wh9Var2;
        Integer numZ;
        ym9 ym9Var;
        if (la3Var instanceof kxc) {
            kxcVar = (kxc) la3Var;
            int i = kxcVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                kxcVar.A = i - Integer.MIN_VALUE;
            } else {
                kxcVar = new kxc(this, la3Var);
            }
        } else {
            kxcVar = new kxc(this, la3Var);
        }
        kxc kxcVar2 = kxcVar;
        Object obj2 = kxcVar2.y;
        int i2 = kxcVar2.A;
        woi woiVar = woi.a;
        Object obj3 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z3 = kxcVar2.x;
                String str4 = kxcVar2.v;
                d26.N(obj2);
                str2 = str4;
                objK = obj2;
                z2 = z3;
            } else if (i2 == 2) {
                boolean z4 = kxcVar2.x;
                czeVar = kxcVar2.w;
                str3 = kxcVar2.v;
                d26.N(obj2);
                z2 = z4;
                obj = obj3;
                wh9Var = wh9.u;
                kxcVar2.v = str3;
                kxcVar2.w = czeVar;
                kxcVar2.x = z2;
                kxcVar2.A = 3;
                if (v(kxcVar2, wh9Var, str3) == obj) {
                    return obj;
                }
                ih2Var = (ih2) this.n.getValue();
                wh9Var2 = wh9.u;
                kxcVar2.v = null;
                kxcVar2.w = czeVar;
                kxcVar2.x = z2;
                kxcVar2.A = 4;
                if (ih2Var.b(kxcVar2, wh9Var2, str3) == obj) {
                    return obj;
                }
            } else if (i2 == 3) {
                boolean z5 = kxcVar2.x;
                czeVar = kxcVar2.w;
                str3 = kxcVar2.v;
                d26.N(obj2);
                z2 = z5;
                obj = obj3;
                ih2Var = (ih2) this.n.getValue();
                wh9Var2 = wh9.u;
                kxcVar2.v = null;
                kxcVar2.w = czeVar;
                kxcVar2.x = z2;
                kxcVar2.A = 4;
                if (ih2Var.b(kxcVar2, wh9Var2, str3) == obj) {
                    return obj;
                }
            } else {
                if (i2 != 4) {
                    if (i2 == 5) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z6 = kxcVar2.x;
                czeVar = kxcVar2.w;
                d26.N(obj2);
                z2 = z6;
                obj = obj3;
            }
            bsh bshVar = this.p;
            bshVar.getClass();
            bshVar.a.l(yrh.a);
            D(l9.t, z2, null, null);
            if (czeVar != null) {
                numZ = czeVar.z();
            } else {
                numZ = null;
            }
            if (z2 && numZ != null && czeVar.C() != null) {
                ym9Var = new ym9(bn9.v, this.a, false, numZ.intValue(), czeVar.y(), czeVar.G(), czeVar.n(), czeVar.A(), false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, czeVar.H(), 6290944);
                kxcVar2.v = null;
                kxcVar2.w = null;
                kxcVar2.x = z2;
                kxcVar2.A = 5;
                if (this.q.a(ym9Var, kxcVar2) == obj) {
                    return obj;
                }
            }
            return woiVar;
        }
        d26.N(obj2);
        kxcVar2.v = str;
        z2 = z;
        kxcVar2.x = z2;
        kxcVar2.A = 1;
        objK = this.f.k(str, kxcVar2);
        if (objK == obj3) {
            return obj3;
        }
        str2 = str;
        czeVar = (cze) objK;
        kxcVar2.v = str2;
        kxcVar2.w = czeVar;
        kxcVar2.x = z2;
        kxcVar2.A = 2;
        obj = obj3;
        if (ate.T(this.f, str2, null, null, null, kxcVar2, 24) == obj) {
            return obj;
        }
        str3 = str2;
        wh9Var = wh9.u;
        kxcVar2.v = str3;
        kxcVar2.w = czeVar;
        kxcVar2.x = z2;
        kxcVar2.A = 3;
        if (v(kxcVar2, wh9Var, str3) == obj) {
            return obj;
        }
        ih2Var = (ih2) this.n.getValue();
        wh9Var2 = wh9.u;
        kxcVar2.v = null;
        kxcVar2.w = czeVar;
        kxcVar2.x = z2;
        kxcVar2.A = 4;
        if (ih2Var.b(kxcVar2, wh9Var2, str3) == obj) {
            return obj;
        }
        bsh bshVar2 = this.p;
        bshVar2.getClass();
        bshVar2.a.l(yrh.a);
        D(l9.t, z2, null, null);
        if (czeVar != null) {
            numZ = czeVar.z();
        } else {
            numZ = null;
        }
        if (z2) {
            ym9Var = new ym9(bn9.v, this.a, false, numZ.intValue(), czeVar.y(), czeVar.G(), czeVar.n(), czeVar.A(), false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, czeVar.H(), 6290944);
            kxcVar2.v = null;
            kxcVar2.w = null;
            kxcVar2.x = z2;
            kxcVar2.A = 5;
            if (this.q.a(ym9Var, kxcVar2) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    public final void D(l9 l9Var, boolean z, y8 y8Var, Object obj) {
        y8 y8Var2;
        Object obj2;
        k9 k9Var = z ? k9.q : k9.u;
        Set setA0 = ual.a0(u8.u);
        if (z) {
            y8Var2 = y8Var;
            obj2 = obj;
        } else {
            y8Var2 = null;
            obj2 = null;
        }
        this.u.g(k9Var, l9Var, setA0, y8Var2, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0139 A[PHI: r2 r3 r4 r5 r6 r7 r8 r10 r15
      0x0139: PHI (r2v8 boolean) = (r2v6 boolean), (r2v9 boolean) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r3v6 int) = (r3v4 int), (r3v7 int) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r4v4 int) = (r4v2 int), (r4v5 int) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r5v5 int) = (r5v3 int), (r5v6 int) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r6v5 java.lang.String) = (r6v3 java.lang.String), (r6v6 java.lang.String) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r7v5 java.lang.Double) = (r7v3 java.lang.Double), (r7v6 java.lang.Double) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r8v5 java.lang.Integer) = (r8v3 java.lang.Integer), (r8v6 java.lang.Integer) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r10v5 java.lang.String) = (r10v3 java.lang.String), (r10v7 java.lang.String) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r15v4 java.lang.String) = (r15v2 java.lang.String), (r15v5 java.lang.String) binds: [B:26:0x0137, B:20:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0174 A[PHI: r2 r3 r4 r5 r6 r7 r8 r10
      0x0174: PHI (r2v10 boolean) = (r2v8 boolean), (r2v11 boolean) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r3v8 int) = (r3v6 int), (r3v9 int) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r5v7 int) = (r5v5 int), (r5v8 int) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r6v7 java.lang.String) = (r6v5 java.lang.String), (r6v8 java.lang.String) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r7v7 java.lang.Double) = (r7v5 java.lang.Double), (r7v8 java.lang.Double) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r8v7 java.lang.Integer) = (r8v5 java.lang.Integer), (r8v8 java.lang.Integer) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r10v8 java.lang.String) = (r10v6 java.lang.String), (r10v9 java.lang.String) binds: [B:28:0x0172, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x019d A[PHI: r2 r3 r4 r5 r6 r7 r8 r10
      0x019d: PHI (r2v12 boolean) = (r2v10 boolean), (r2v13 boolean) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r3v10 int) = (r3v8 int), (r3v11 int) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r4v8 int) = (r4v6 int), (r4v9 int) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r5v9 int) = (r5v7 int), (r5v10 int) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r6v9 java.lang.String) = (r6v7 java.lang.String), (r6v10 java.lang.String) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r7v9 java.lang.Double) = (r7v7 java.lang.Double), (r7v10 java.lang.Double) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r8v10 java.lang.Integer) = (r8v7 java.lang.Integer), (r8v11 java.lang.Integer) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r10v10 java.lang.String) = (r10v8 java.lang.String), (r10v11 java.lang.String) binds: [B:30:0x019b, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0249  */
    /* JADX WARN: Code duplicated, block: B:49:0x024e  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01c6, code lost:
    
        if (r12.h(defpackage.rmg.y, r10, r5, r4, r9) == r14) goto L33;
     */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Double, java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r30, int r31, int r32, int r33, java.lang.String r34, java.lang.Integer r35, java.lang.Integer r36, java.lang.String r37, java.lang.Integer r38, java.lang.Double r39, boolean r40, defpackage.la3 r41) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.a(java.lang.String, int, int, int, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Double, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x022b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0268  */
    /* JADX WARN: Code duplicated, block: B:34:0x0275  */
    /* JADX WARN: Code duplicated, block: B:36:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:39:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0306 A[PHI: r1 r2 r4 r5 r6 r7 r8 r10 r12 r13 r14 r15 r16 r17 r40 r41
      0x0306: PHI (r1v25 java.lang.String) = (r1v20 java.lang.String), (r1v34 java.lang.String) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r2v21 java.lang.Object) = (r2v20 java.lang.Object), (r2v1 java.lang.Object) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r4v10 int) = (r4v8 int), (r4v12 int) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r5v7 n0a) = (r5v5 n0a), (r5v9 n0a) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r6v9 java.lang.String) = (r6v7 java.lang.String), (r6v12 java.lang.String) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r7v7 java.lang.String) = (r7v5 java.lang.String), (r7v9 java.lang.String) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r8v11 boolean) = (r8v8 boolean), (r8v13 boolean) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r10v12 java.lang.Integer) = (r10v8 java.lang.Integer), (r10v16 java.lang.Integer) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r12v11 java.lang.Object) = (r12v8 java.lang.Object), (r12v14 java.lang.Object) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r13v11 java.lang.Double) = (r13v8 java.lang.Double), (r13v14 java.lang.Double) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r14v9 java.lang.String) = (r14v6 java.lang.String), (r14v12 java.lang.String) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r15v12 java.lang.Integer) = (r15v9 java.lang.Integer), (r15v15 java.lang.Integer) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r16v9 woi) = (r16v7 woi), (r16v10 woi) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r17v5 mv9) = (r9v0 mv9), (r17v6 mv9) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r40v5 rmg) = (r40v3 rmg), (r40v6 rmg) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0306: PHI (r41v5 utg) = (r41v3 utg), (r41v6 utg) binds: [B:40:0x0304, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x030e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0353  */
    /* JADX WARN: Code duplicated, block: B:47:0x0357  */
    /* JADX WARN: Code duplicated, block: B:51:0x0390  */
    /* JADX WARN: Code duplicated, block: B:52:0x039f  */
    /* JADX WARN: Code duplicated, block: B:55:0x03cf A[PHI: r0 r1 r4 r5 r6 r7 r8 r9 r10 r12 r13 r14 r15 r16
      0x03cf: PHI (r0v2 utg) = (r0v1 utg), (r0v5 utg) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r1v45 java.lang.String) = (r1v40 java.lang.String), (r1v48 java.lang.String) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r4v21 int) = (r4v16 int), (r4v22 int) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r5v16 n0a) = (r5v12 n0a), (r5v17 n0a) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r6v19 java.lang.String) = (r6v15 java.lang.String), (r6v23 java.lang.String) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r7v16 java.lang.String) = (r7v13 java.lang.String), (r7v17 java.lang.String) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r8v21 boolean) = (r8v17 boolean), (r8v23 boolean) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r9v12 rmg) = (r9v9 rmg), (r9v14 rmg) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r10v23 java.lang.Object) = (r10v20 java.lang.Object), (r10v24 java.lang.Object) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r12v21 java.lang.Double) = (r12v18 java.lang.Double), (r12v22 java.lang.Double) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r13v21 java.lang.String) = (r13v18 java.lang.String), (r13v22 java.lang.String) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r14v19 java.lang.Integer) = (r14v16 java.lang.Integer), (r14v20 java.lang.Integer) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r15v22 java.lang.Integer) = (r15v19 java.lang.Integer), (r15v23 java.lang.Integer) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x03cf: PHI (r16v16 woi) = (r16v13 woi), (r16v17 woi) binds: [B:54:0x03cd, B:17:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0401  */
    /* JADX WARN: Code duplicated, block: B:61:0x040a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0417  */
    /* JADX WARN: Code duplicated, block: B:65:0x041d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0456  */
    /* JADX WARN: Code duplicated, block: B:71:0x0478  */
    /* JADX WARN: Code duplicated, block: B:72:0x047b  */
    /* JADX WARN: Code duplicated, block: B:74:0x047e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0486 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0492  */
    /* JADX WARN: Code duplicated, block: B:81:0x0497  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0388, code lost:
    
        if (r2.B(1, r3, r1) != r11) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r44, int r45, java.lang.String r46, java.lang.Integer r47, java.lang.String r48, java.lang.Integer r49, java.lang.String r50, java.lang.Double r51, boolean r52, defpackage.la3 r53) {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.c(java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Double, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00df  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:29:0x0119 A[PHI: r2 r3 r4 r5 r6 r7 r8
      0x0119: PHI (r2v8 boolean) = (r2v6 boolean), (r2v9 boolean) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r3v6 int) = (r3v4 int), (r3v7 int) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r4v4 int) = (r4v2 int), (r4v5 int) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r5v5 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r6v5 java.lang.Double) = (r6v3 java.lang.Double), (r6v6 java.lang.Double) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r7v5 yyh) = (r7v3 yyh), (r7v6 yyh) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:28:0x0117, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0132 A[PHI: r2 r3 r4 r5 r6 r7 r8
      0x0132: PHI (r2v10 boolean) = (r2v8 boolean), (r2v11 boolean) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r3v8 int) = (r3v6 int), (r3v9 int) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r5v7 java.lang.String) = (r5v5 java.lang.String), (r5v8 java.lang.String) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r6v7 java.lang.Double) = (r6v5 java.lang.Double), (r6v8 java.lang.Double) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r7v8 yyh) = (r7v5 yyh), (r7v9 yyh) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r8v6 java.lang.String) = (r8v4 java.lang.String), (r8v7 java.lang.String) binds: [B:30:0x0130, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x014b, code lost:
    
        if (r12.l(defpackage.rmg.y, r8, r4, r9) == r14) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Double, java.lang.String, yyh] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r29v0, types: [lxc] */
    /* JADX WARN: Type inference failed for: r33v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r30, int r31, int r32, defpackage.yyh r33, java.lang.Integer r34, java.lang.String r35, java.lang.Integer r36, java.lang.Double r37, boolean r38, defpackage.la3 r39) {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.e(java.lang.String, int, int, yyh, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Double, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0227  */
    /* JADX WARN: Code duplicated, block: B:30:0x0269  */
    /* JADX WARN: Code duplicated, block: B:33:0x0296  */
    /* JADX WARN: Code duplicated, block: B:36:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:40:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x0329  */
    /* JADX WARN: Code duplicated, block: B:50:0x0348  */
    /* JADX WARN: Code duplicated, block: B:51:0x034d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0350  */
    /* JADX WARN: Code duplicated, block: B:56:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0364  */
    /* JADX WARN: Code duplicated, block: B:60:0x0369  */
    /* JADX WARN: Code duplicated, block: B:63:0x0371  */
    /* JADX WARN: Code duplicated, block: B:66:0x037b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(String str, int i, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, boolean z, la3 la3Var) {
        qvc qvcVar;
        String strB;
        String str4;
        String str5;
        Integer num4;
        Integer num5;
        String str6;
        Integer num6;
        Double d2;
        Object obj;
        int i2;
        boolean z2;
        String str7;
        cze czeVar;
        String str8;
        Integer num7;
        String str9;
        Integer num8;
        Double d3;
        Integer num9;
        String str10;
        List listN;
        boolean z3;
        cze czeVar2;
        String str11;
        String str12;
        boolean z4;
        String str13;
        Integer num10;
        boolean z5;
        boolean z6;
        wh9 wh9Var;
        boolean z7;
        rmg rmgVar;
        int i3;
        utg utgVar;
        rmg rmgVar2;
        Integer num11;
        cze czeVar3;
        String str14;
        Integer num12;
        int i4;
        boolean z8;
        wh9 wh9Var2;
        Integer num13;
        int i5;
        cze czeVar4;
        String str15;
        Object obj2;
        String str16;
        Double d4;
        Integer num14;
        Integer num15;
        String str17;
        Integer num16;
        wh9 wh9Var3;
        double dDoubleValue;
        String strValueOf;
        String str18;
        lxc lxcVar;
        String str19;
        boolean z9;
        Integer num17;
        String str20;
        Integer num18;
        y8 y8Var;
        Integer numC;
        ym9 ym9Var;
        double dDoubleValue2;
        boolean z10;
        if (la3Var instanceof qvc) {
            qvcVar = (qvc) la3Var;
            int i6 = qvcVar.J;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                qvcVar.J = i6 - Integer.MIN_VALUE;
            } else {
                qvcVar = new qvc(this, la3Var);
            }
        } else {
            qvcVar = new qvc(this, la3Var);
        }
        Object objK = qvcVar.H;
        int i7 = qvcVar.J;
        rmg rmgVar3 = rmg.x;
        woi woiVar = woi.a;
        utg utgVar2 = this.j;
        ate ateVar = this.f;
        jc3 jc3Var = jc3.q;
        switch (i7) {
            case 0:
                d26.N(objK);
                Object objE = this.u.e();
                gu3 gu3Var = gu3.a;
                strB = gu3.B();
                qvcVar.v = str;
                qvcVar.w = str2;
                qvcVar.x = num;
                qvcVar.y = num2;
                qvcVar.z = str3;
                qvcVar.A = num3;
                qvcVar.B = d;
                qvcVar.C = objE;
                qvcVar.D = strB;
                qvcVar.F = i;
                qvcVar.G = z;
                qvcVar.J = 1;
                objK = ateVar.k(str, qvcVar);
                if (objK != jc3Var) {
                    str4 = str;
                    str5 = str2;
                    num4 = num;
                    num5 = num2;
                    str6 = str3;
                    num6 = num3;
                    d2 = d;
                    obj = objE;
                    i2 = i;
                    z2 = z;
                    str7 = strB;
                    czeVar = (cze) objK;
                    str8 = str4;
                    num7 = num6;
                    str9 = str5;
                    num8 = num4;
                    d3 = d2;
                    num9 = num5;
                    str10 = str6;
                    listN = bn1.N(new cze(str4, num5, str6, num6, null, str5, num4, null, false, false, new Integer(i2), d2, null, null, 0, null, null, str7, null, 0L, null, null, null, 0, null, null, null, false, -4292959, 3));
                    qvcVar.v = str8;
                    qvcVar.w = str9;
                    qvcVar.x = num8;
                    qvcVar.y = num9;
                    qvcVar.z = str10;
                    qvcVar.A = num7;
                    qvcVar.B = d3;
                    qvcVar.C = obj;
                    qvcVar.D = str7;
                    qvcVar.E = czeVar;
                    qvcVar.F = i2;
                    qvcVar.G = z2;
                    z3 = z2;
                    qvcVar.J = 2;
                    if (ateVar.u(listN, qvcVar) != jc3Var) {
                        czeVar2 = czeVar;
                        str11 = str8;
                        str12 = str7;
                        z4 = z3;
                        str13 = str10;
                        num10 = new Integer(i2);
                        qvcVar.v = str11;
                        qvcVar.w = str9;
                        qvcVar.x = num8;
                        qvcVar.y = num9;
                        qvcVar.z = str13;
                        qvcVar.A = num7;
                        qvcVar.B = d3;
                        qvcVar.C = obj;
                        qvcVar.D = str12;
                        qvcVar.E = czeVar2;
                        qvcVar.F = i2;
                        qvcVar.G = z4;
                        qvcVar.J = 3;
                        z5 = z4;
                        if (ate.T(this.f, str11, num10, str12, d3, qvcVar, 8) != jc3Var) {
                            z6 = z5;
                            wh9Var = wh9.u;
                            qvcVar.v = str11;
                            qvcVar.w = str9;
                            qvcVar.x = num8;
                            qvcVar.y = num9;
                            qvcVar.z = str13;
                            qvcVar.A = num7;
                            qvcVar.B = d3;
                            qvcVar.C = obj;
                            qvcVar.D = str12;
                            qvcVar.E = czeVar2;
                            qvcVar.F = i2;
                            qvcVar.G = z6;
                            z7 = z6;
                            qvcVar.J = 4;
                            rmgVar = rmgVar3;
                            i3 = i2;
                            utgVar = utgVar2;
                            if (utgVar.k(rmgVar, wh9Var, str11, qvcVar) != jc3Var) {
                                rmgVar2 = rmgVar;
                                num11 = num9;
                                czeVar3 = czeVar2;
                                str14 = str12;
                                num12 = num7;
                                i4 = i3;
                                z8 = z7;
                                wh9Var2 = wh9.u;
                                qvcVar.v = str11;
                                qvcVar.w = str9;
                                qvcVar.x = num8;
                                qvcVar.y = num11;
                                qvcVar.z = str13;
                                qvcVar.A = num12;
                                qvcVar.B = d3;
                                qvcVar.C = obj;
                                qvcVar.D = str14;
                                qvcVar.E = czeVar3;
                                qvcVar.F = i4;
                                qvcVar.G = z8;
                                num13 = num11;
                                qvcVar.J = 5;
                                if (utgVar.k(rmg.y, wh9Var2, str11, qvcVar) != jc3Var) {
                                    i5 = i4;
                                    czeVar4 = czeVar3;
                                    str15 = str14;
                                    obj2 = obj;
                                    str16 = str9;
                                    d4 = d3;
                                    num14 = num12;
                                    num15 = num8;
                                    str17 = str13;
                                    num16 = num13;
                                    wh9Var3 = wh9.u;
                                    if (d4 != null) {
                                        dDoubleValue = d4.doubleValue();
                                    } else {
                                        dDoubleValue = i5;
                                    }
                                    if (dDoubleValue % 1.0d == 0.0d) {
                                        strValueOf = String.valueOf((int) dDoubleValue);
                                    } else {
                                        strValueOf = String.valueOf(dDoubleValue);
                                    }
                                    qvcVar.v = str11;
                                    qvcVar.w = str16;
                                    qvcVar.x = num15;
                                    qvcVar.y = num16;
                                    qvcVar.z = str17;
                                    qvcVar.A = num14;
                                    qvcVar.B = d4;
                                    qvcVar.C = obj2;
                                    qvcVar.D = null;
                                    qvcVar.E = czeVar4;
                                    qvcVar.F = i5;
                                    qvcVar.G = z8;
                                    qvcVar.J = 6;
                                    str18 = strValueOf;
                                    lxcVar = this;
                                    if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                                        str19 = str11;
                                        z9 = z8;
                                        num17 = num14;
                                        str20 = str17;
                                        num18 = num15;
                                        lxcVar.o.e(num16, "show", str19);
                                        bsh bshVar = lxcVar.p;
                                        bshVar.getClass();
                                        bshVar.a.l(yrh.a);
                                        y8Var = new y8(str19, str16, false);
                                        if (czeVar4 != null) {
                                            numC = czeVar4.C();
                                        } else {
                                            numC = null;
                                        }
                                        if (numC != null) {
                                            y8Var = null;
                                        }
                                        lxcVar.D(l9.q, z9, y8Var, obj2);
                                        if (z9 && num16 != null) {
                                            bn9 bn9Var = bn9.v;
                                            int iIntValue = num16.intValue();
                                            if (d4 != null) {
                                                dDoubleValue2 = d4.doubleValue();
                                            } else {
                                                dDoubleValue2 = i5;
                                            }
                                            Double d5 = new Double(dDoubleValue2);
                                            if (czeVar4 == null && czeVar4.H()) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            ym9Var = new ym9(bn9Var, lxcVar.a, false, iIntValue, str16, num18, str20, num17, false, d5, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                                            qvcVar.v = null;
                                            qvcVar.w = null;
                                            qvcVar.x = null;
                                            qvcVar.y = null;
                                            qvcVar.z = null;
                                            qvcVar.A = null;
                                            qvcVar.B = null;
                                            qvcVar.C = null;
                                            qvcVar.D = null;
                                            qvcVar.E = null;
                                            qvcVar.F = i5;
                                            qvcVar.G = z9;
                                            qvcVar.J = 7;
                                            if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                                            }
                                        }
                                        return woiVar;
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                boolean z11 = qvcVar.G;
                i2 = qvcVar.F;
                strB = qvcVar.D;
                obj = qvcVar.C;
                Double d6 = qvcVar.B;
                Integer num19 = qvcVar.A;
                String str21 = qvcVar.z;
                Integer num20 = qvcVar.y;
                Integer num21 = qvcVar.x;
                String str22 = qvcVar.w;
                String str23 = qvcVar.v;
                d26.N(objK);
                num4 = num21;
                str5 = str22;
                str4 = str23;
                d2 = d6;
                num6 = num19;
                str6 = str21;
                num5 = num20;
                z2 = z11;
                str7 = strB;
                czeVar = (cze) objK;
                str8 = str4;
                num7 = num6;
                str9 = str5;
                num8 = num4;
                d3 = d2;
                num9 = num5;
                str10 = str6;
                listN = bn1.N(new cze(str4, num5, str6, num6, null, str5, num4, null, false, false, new Integer(i2), d2, null, null, 0, null, null, str7, null, 0L, null, null, null, 0, null, null, null, false, -4292959, 3));
                qvcVar.v = str8;
                qvcVar.w = str9;
                qvcVar.x = num8;
                qvcVar.y = num9;
                qvcVar.z = str10;
                qvcVar.A = num7;
                qvcVar.B = d3;
                qvcVar.C = obj;
                qvcVar.D = str7;
                qvcVar.E = czeVar;
                qvcVar.F = i2;
                qvcVar.G = z2;
                z3 = z2;
                qvcVar.J = 2;
                if (ateVar.u(listN, qvcVar) != jc3Var) {
                    czeVar2 = czeVar;
                    str11 = str8;
                    str12 = str7;
                    z4 = z3;
                    str13 = str10;
                    num10 = new Integer(i2);
                    qvcVar.v = str11;
                    qvcVar.w = str9;
                    qvcVar.x = num8;
                    qvcVar.y = num9;
                    qvcVar.z = str13;
                    qvcVar.A = num7;
                    qvcVar.B = d3;
                    qvcVar.C = obj;
                    qvcVar.D = str12;
                    qvcVar.E = czeVar2;
                    qvcVar.F = i2;
                    qvcVar.G = z4;
                    qvcVar.J = 3;
                    z5 = z4;
                    if (ate.T(this.f, str11, num10, str12, d3, qvcVar, 8) != jc3Var) {
                        z6 = z5;
                        wh9Var = wh9.u;
                        qvcVar.v = str11;
                        qvcVar.w = str9;
                        qvcVar.x = num8;
                        qvcVar.y = num9;
                        qvcVar.z = str13;
                        qvcVar.A = num7;
                        qvcVar.B = d3;
                        qvcVar.C = obj;
                        qvcVar.D = str12;
                        qvcVar.E = czeVar2;
                        qvcVar.F = i2;
                        qvcVar.G = z6;
                        z7 = z6;
                        qvcVar.J = 4;
                        rmgVar = rmgVar3;
                        i3 = i2;
                        utgVar = utgVar2;
                        if (utgVar.k(rmgVar, wh9Var, str11, qvcVar) != jc3Var) {
                            rmgVar2 = rmgVar;
                            num11 = num9;
                            czeVar3 = czeVar2;
                            str14 = str12;
                            num12 = num7;
                            i4 = i3;
                            z8 = z7;
                            wh9Var2 = wh9.u;
                            qvcVar.v = str11;
                            qvcVar.w = str9;
                            qvcVar.x = num8;
                            qvcVar.y = num11;
                            qvcVar.z = str13;
                            qvcVar.A = num12;
                            qvcVar.B = d3;
                            qvcVar.C = obj;
                            qvcVar.D = str14;
                            qvcVar.E = czeVar3;
                            qvcVar.F = i4;
                            qvcVar.G = z8;
                            num13 = num11;
                            qvcVar.J = 5;
                            if (utgVar.k(rmg.y, wh9Var2, str11, qvcVar) != jc3Var) {
                                i5 = i4;
                                czeVar4 = czeVar3;
                                str15 = str14;
                                obj2 = obj;
                                str16 = str9;
                                d4 = d3;
                                num14 = num12;
                                num15 = num8;
                                str17 = str13;
                                num16 = num13;
                                wh9Var3 = wh9.u;
                                if (d4 != null) {
                                    dDoubleValue = d4.doubleValue();
                                } else {
                                    dDoubleValue = i5;
                                }
                                if (dDoubleValue % 1.0d == 0.0d) {
                                    strValueOf = String.valueOf((int) dDoubleValue);
                                } else {
                                    strValueOf = String.valueOf(dDoubleValue);
                                }
                                qvcVar.v = str11;
                                qvcVar.w = str16;
                                qvcVar.x = num15;
                                qvcVar.y = num16;
                                qvcVar.z = str17;
                                qvcVar.A = num14;
                                qvcVar.B = d4;
                                qvcVar.C = obj2;
                                qvcVar.D = null;
                                qvcVar.E = czeVar4;
                                qvcVar.F = i5;
                                qvcVar.G = z8;
                                qvcVar.J = 6;
                                str18 = strValueOf;
                                lxcVar = this;
                                if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                                    str19 = str11;
                                    z9 = z8;
                                    num17 = num14;
                                    str20 = str17;
                                    num18 = num15;
                                    lxcVar.o.e(num16, "show", str19);
                                    bsh bshVar2 = lxcVar.p;
                                    bshVar2.getClass();
                                    bshVar2.a.l(yrh.a);
                                    y8Var = new y8(str19, str16, false);
                                    if (czeVar4 != null) {
                                        numC = czeVar4.C();
                                    } else {
                                        numC = null;
                                    }
                                    if (numC != null) {
                                        y8Var = null;
                                    }
                                    lxcVar.D(l9.q, z9, y8Var, obj2);
                                    if (z9) {
                                        bn9 bn9Var2 = bn9.v;
                                        int iIntValue2 = num16.intValue();
                                        if (d4 != null) {
                                            dDoubleValue2 = d4.doubleValue();
                                        } else {
                                            dDoubleValue2 = i5;
                                        }
                                        Double d7 = new Double(dDoubleValue2);
                                        if (czeVar4 == null) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        ym9Var = new ym9(bn9Var2, lxcVar.a, false, iIntValue2, str16, num18, str20, num17, false, d7, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                                        qvcVar.v = null;
                                        qvcVar.w = null;
                                        qvcVar.x = null;
                                        qvcVar.y = null;
                                        qvcVar.z = null;
                                        qvcVar.A = null;
                                        qvcVar.B = null;
                                        qvcVar.C = null;
                                        qvcVar.D = null;
                                        qvcVar.E = null;
                                        qvcVar.F = i5;
                                        qvcVar.G = z9;
                                        qvcVar.J = 7;
                                        if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                boolean z12 = qvcVar.G;
                i2 = qvcVar.F;
                czeVar2 = qvcVar.E;
                str12 = qvcVar.D;
                obj = qvcVar.C;
                Double d8 = qvcVar.B;
                Integer num22 = qvcVar.A;
                str13 = qvcVar.z;
                Integer num23 = qvcVar.y;
                Integer num24 = qvcVar.x;
                String str24 = qvcVar.w;
                str11 = qvcVar.v;
                d26.N(objK);
                z4 = z12;
                num7 = num22;
                num9 = num23;
                num8 = num24;
                d3 = d8;
                str9 = str24;
                num10 = new Integer(i2);
                qvcVar.v = str11;
                qvcVar.w = str9;
                qvcVar.x = num8;
                qvcVar.y = num9;
                qvcVar.z = str13;
                qvcVar.A = num7;
                qvcVar.B = d3;
                qvcVar.C = obj;
                qvcVar.D = str12;
                qvcVar.E = czeVar2;
                qvcVar.F = i2;
                qvcVar.G = z4;
                qvcVar.J = 3;
                z5 = z4;
                if (ate.T(this.f, str11, num10, str12, d3, qvcVar, 8) != jc3Var) {
                    z6 = z5;
                    wh9Var = wh9.u;
                    qvcVar.v = str11;
                    qvcVar.w = str9;
                    qvcVar.x = num8;
                    qvcVar.y = num9;
                    qvcVar.z = str13;
                    qvcVar.A = num7;
                    qvcVar.B = d3;
                    qvcVar.C = obj;
                    qvcVar.D = str12;
                    qvcVar.E = czeVar2;
                    qvcVar.F = i2;
                    qvcVar.G = z6;
                    z7 = z6;
                    qvcVar.J = 4;
                    rmgVar = rmgVar3;
                    i3 = i2;
                    utgVar = utgVar2;
                    if (utgVar.k(rmgVar, wh9Var, str11, qvcVar) != jc3Var) {
                        rmgVar2 = rmgVar;
                        num11 = num9;
                        czeVar3 = czeVar2;
                        str14 = str12;
                        num12 = num7;
                        i4 = i3;
                        z8 = z7;
                        wh9Var2 = wh9.u;
                        qvcVar.v = str11;
                        qvcVar.w = str9;
                        qvcVar.x = num8;
                        qvcVar.y = num11;
                        qvcVar.z = str13;
                        qvcVar.A = num12;
                        qvcVar.B = d3;
                        qvcVar.C = obj;
                        qvcVar.D = str14;
                        qvcVar.E = czeVar3;
                        qvcVar.F = i4;
                        qvcVar.G = z8;
                        num13 = num11;
                        qvcVar.J = 5;
                        if (utgVar.k(rmg.y, wh9Var2, str11, qvcVar) != jc3Var) {
                            i5 = i4;
                            czeVar4 = czeVar3;
                            str15 = str14;
                            obj2 = obj;
                            str16 = str9;
                            d4 = d3;
                            num14 = num12;
                            num15 = num8;
                            str17 = str13;
                            num16 = num13;
                            wh9Var3 = wh9.u;
                            if (d4 != null) {
                                dDoubleValue = d4.doubleValue();
                            } else {
                                dDoubleValue = i5;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            qvcVar.v = str11;
                            qvcVar.w = str16;
                            qvcVar.x = num15;
                            qvcVar.y = num16;
                            qvcVar.z = str17;
                            qvcVar.A = num14;
                            qvcVar.B = d4;
                            qvcVar.C = obj2;
                            qvcVar.D = null;
                            qvcVar.E = czeVar4;
                            qvcVar.F = i5;
                            qvcVar.G = z8;
                            qvcVar.J = 6;
                            str18 = strValueOf;
                            lxcVar = this;
                            if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                                str19 = str11;
                                z9 = z8;
                                num17 = num14;
                                str20 = str17;
                                num18 = num15;
                                lxcVar.o.e(num16, "show", str19);
                                bsh bshVar3 = lxcVar.p;
                                bshVar3.getClass();
                                bshVar3.a.l(yrh.a);
                                y8Var = new y8(str19, str16, false);
                                if (czeVar4 != null) {
                                    numC = czeVar4.C();
                                } else {
                                    numC = null;
                                }
                                if (numC != null) {
                                    y8Var = null;
                                }
                                lxcVar.D(l9.q, z9, y8Var, obj2);
                                if (z9) {
                                    bn9 bn9Var3 = bn9.v;
                                    int iIntValue3 = num16.intValue();
                                    if (d4 != null) {
                                        dDoubleValue2 = d4.doubleValue();
                                    } else {
                                        dDoubleValue2 = i5;
                                    }
                                    Double d9 = new Double(dDoubleValue2);
                                    if (czeVar4 == null) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    ym9Var = new ym9(bn9Var3, lxcVar.a, false, iIntValue3, str16, num18, str20, num17, false, d9, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                                    qvcVar.v = null;
                                    qvcVar.w = null;
                                    qvcVar.x = null;
                                    qvcVar.y = null;
                                    qvcVar.z = null;
                                    qvcVar.A = null;
                                    qvcVar.B = null;
                                    qvcVar.C = null;
                                    qvcVar.D = null;
                                    qvcVar.E = null;
                                    qvcVar.F = i5;
                                    qvcVar.G = z9;
                                    qvcVar.J = 7;
                                    if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                boolean z13 = qvcVar.G;
                i2 = qvcVar.F;
                czeVar2 = qvcVar.E;
                str12 = qvcVar.D;
                obj = qvcVar.C;
                Double d10 = qvcVar.B;
                Integer num25 = qvcVar.A;
                str13 = qvcVar.z;
                Integer num26 = qvcVar.y;
                Integer num27 = qvcVar.x;
                String str25 = qvcVar.w;
                str11 = qvcVar.v;
                d26.N(objK);
                rmgVar3 = rmgVar3;
                woiVar = woiVar;
                utgVar2 = utgVar2;
                num7 = num25;
                num9 = num26;
                num8 = num27;
                d3 = d10;
                z6 = z13;
                str9 = str25;
                wh9Var = wh9.u;
                qvcVar.v = str11;
                qvcVar.w = str9;
                qvcVar.x = num8;
                qvcVar.y = num9;
                qvcVar.z = str13;
                qvcVar.A = num7;
                qvcVar.B = d3;
                qvcVar.C = obj;
                qvcVar.D = str12;
                qvcVar.E = czeVar2;
                qvcVar.F = i2;
                qvcVar.G = z6;
                z7 = z6;
                qvcVar.J = 4;
                rmgVar = rmgVar3;
                i3 = i2;
                utgVar = utgVar2;
                if (utgVar.k(rmgVar, wh9Var, str11, qvcVar) != jc3Var) {
                    rmgVar2 = rmgVar;
                    num11 = num9;
                    czeVar3 = czeVar2;
                    str14 = str12;
                    num12 = num7;
                    i4 = i3;
                    z8 = z7;
                    wh9Var2 = wh9.u;
                    qvcVar.v = str11;
                    qvcVar.w = str9;
                    qvcVar.x = num8;
                    qvcVar.y = num11;
                    qvcVar.z = str13;
                    qvcVar.A = num12;
                    qvcVar.B = d3;
                    qvcVar.C = obj;
                    qvcVar.D = str14;
                    qvcVar.E = czeVar3;
                    qvcVar.F = i4;
                    qvcVar.G = z8;
                    num13 = num11;
                    qvcVar.J = 5;
                    if (utgVar.k(rmg.y, wh9Var2, str11, qvcVar) != jc3Var) {
                        i5 = i4;
                        czeVar4 = czeVar3;
                        str15 = str14;
                        obj2 = obj;
                        str16 = str9;
                        d4 = d3;
                        num14 = num12;
                        num15 = num8;
                        str17 = str13;
                        num16 = num13;
                        wh9Var3 = wh9.u;
                        if (d4 != null) {
                            dDoubleValue = d4.doubleValue();
                        } else {
                            dDoubleValue = i5;
                        }
                        if (dDoubleValue % 1.0d == 0.0d) {
                            strValueOf = String.valueOf((int) dDoubleValue);
                        } else {
                            strValueOf = String.valueOf(dDoubleValue);
                        }
                        qvcVar.v = str11;
                        qvcVar.w = str16;
                        qvcVar.x = num15;
                        qvcVar.y = num16;
                        qvcVar.z = str17;
                        qvcVar.A = num14;
                        qvcVar.B = d4;
                        qvcVar.C = obj2;
                        qvcVar.D = null;
                        qvcVar.E = czeVar4;
                        qvcVar.F = i5;
                        qvcVar.G = z8;
                        qvcVar.J = 6;
                        str18 = strValueOf;
                        lxcVar = this;
                        if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                            str19 = str11;
                            z9 = z8;
                            num17 = num14;
                            str20 = str17;
                            num18 = num15;
                            lxcVar.o.e(num16, "show", str19);
                            bsh bshVar4 = lxcVar.p;
                            bshVar4.getClass();
                            bshVar4.a.l(yrh.a);
                            y8Var = new y8(str19, str16, false);
                            if (czeVar4 != null) {
                                numC = czeVar4.C();
                            } else {
                                numC = null;
                            }
                            if (numC != null) {
                                y8Var = null;
                            }
                            lxcVar.D(l9.q, z9, y8Var, obj2);
                            if (z9) {
                                bn9 bn9Var4 = bn9.v;
                                int iIntValue4 = num16.intValue();
                                if (d4 != null) {
                                    dDoubleValue2 = d4.doubleValue();
                                } else {
                                    dDoubleValue2 = i5;
                                }
                                Double d11 = new Double(dDoubleValue2);
                                if (czeVar4 == null) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                ym9Var = new ym9(bn9Var4, lxcVar.a, false, iIntValue4, str16, num18, str20, num17, false, d11, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                                qvcVar.v = null;
                                qvcVar.w = null;
                                qvcVar.x = null;
                                qvcVar.y = null;
                                qvcVar.z = null;
                                qvcVar.A = null;
                                qvcVar.B = null;
                                qvcVar.C = null;
                                qvcVar.D = null;
                                qvcVar.E = null;
                                qvcVar.F = i5;
                                qvcVar.G = z9;
                                qvcVar.J = 7;
                                if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                                }
                            }
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 4:
                boolean z14 = qvcVar.G;
                int i8 = qvcVar.F;
                cze czeVar5 = qvcVar.E;
                String str26 = qvcVar.D;
                obj = qvcVar.C;
                Double d12 = qvcVar.B;
                Integer num28 = qvcVar.A;
                str13 = qvcVar.z;
                Integer num29 = qvcVar.y;
                Integer num30 = qvcVar.x;
                String str27 = qvcVar.w;
                str11 = qvcVar.v;
                d26.N(objK);
                z8 = z14;
                rmgVar2 = rmgVar3;
                woiVar = woiVar;
                num11 = num29;
                i4 = i8;
                utgVar = utgVar2;
                czeVar3 = czeVar5;
                str14 = str26;
                d3 = d12;
                num12 = num28;
                num8 = num30;
                str9 = str27;
                wh9Var2 = wh9.u;
                qvcVar.v = str11;
                qvcVar.w = str9;
                qvcVar.x = num8;
                qvcVar.y = num11;
                qvcVar.z = str13;
                qvcVar.A = num12;
                qvcVar.B = d3;
                qvcVar.C = obj;
                qvcVar.D = str14;
                qvcVar.E = czeVar3;
                qvcVar.F = i4;
                qvcVar.G = z8;
                num13 = num11;
                qvcVar.J = 5;
                if (utgVar.k(rmg.y, wh9Var2, str11, qvcVar) != jc3Var) {
                    i5 = i4;
                    czeVar4 = czeVar3;
                    str15 = str14;
                    obj2 = obj;
                    str16 = str9;
                    d4 = d3;
                    num14 = num12;
                    num15 = num8;
                    str17 = str13;
                    num16 = num13;
                    wh9Var3 = wh9.u;
                    if (d4 != null) {
                        dDoubleValue = d4.doubleValue();
                    } else {
                        dDoubleValue = i5;
                    }
                    if (dDoubleValue % 1.0d == 0.0d) {
                        strValueOf = String.valueOf((int) dDoubleValue);
                    } else {
                        strValueOf = String.valueOf(dDoubleValue);
                    }
                    qvcVar.v = str11;
                    qvcVar.w = str16;
                    qvcVar.x = num15;
                    qvcVar.y = num16;
                    qvcVar.z = str17;
                    qvcVar.A = num14;
                    qvcVar.B = d4;
                    qvcVar.C = obj2;
                    qvcVar.D = null;
                    qvcVar.E = czeVar4;
                    qvcVar.F = i5;
                    qvcVar.G = z8;
                    qvcVar.J = 6;
                    str18 = strValueOf;
                    lxcVar = this;
                    if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                        str19 = str11;
                        z9 = z8;
                        num17 = num14;
                        str20 = str17;
                        num18 = num15;
                        lxcVar.o.e(num16, "show", str19);
                        bsh bshVar5 = lxcVar.p;
                        bshVar5.getClass();
                        bshVar5.a.l(yrh.a);
                        y8Var = new y8(str19, str16, false);
                        if (czeVar4 != null) {
                            numC = czeVar4.C();
                        } else {
                            numC = null;
                        }
                        if (numC != null) {
                            y8Var = null;
                        }
                        lxcVar.D(l9.q, z9, y8Var, obj2);
                        if (z9) {
                            bn9 bn9Var5 = bn9.v;
                            int iIntValue5 = num16.intValue();
                            if (d4 != null) {
                                dDoubleValue2 = d4.doubleValue();
                            } else {
                                dDoubleValue2 = i5;
                            }
                            Double d13 = new Double(dDoubleValue2);
                            if (czeVar4 == null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            ym9Var = new ym9(bn9Var5, lxcVar.a, false, iIntValue5, str16, num18, str20, num17, false, d13, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                            qvcVar.v = null;
                            qvcVar.w = null;
                            qvcVar.x = null;
                            qvcVar.y = null;
                            qvcVar.z = null;
                            qvcVar.A = null;
                            qvcVar.B = null;
                            qvcVar.C = null;
                            qvcVar.D = null;
                            qvcVar.E = null;
                            qvcVar.F = i5;
                            qvcVar.G = z9;
                            qvcVar.J = 7;
                            if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 5:
                boolean z15 = qvcVar.G;
                i5 = qvcVar.F;
                cze czeVar6 = qvcVar.E;
                String str28 = qvcVar.D;
                Object obj3 = qvcVar.C;
                Double d14 = qvcVar.B;
                num14 = qvcVar.A;
                str17 = qvcVar.z;
                num16 = qvcVar.y;
                num15 = qvcVar.x;
                String str29 = qvcVar.w;
                str11 = qvcVar.v;
                d26.N(objK);
                z8 = z15;
                rmgVar2 = rmgVar3;
                woiVar = woiVar;
                czeVar4 = czeVar6;
                str15 = str28;
                obj2 = obj3;
                d4 = d14;
                str16 = str29;
                wh9Var3 = wh9.u;
                if (d4 != null) {
                    dDoubleValue = d4.doubleValue();
                } else {
                    dDoubleValue = i5;
                }
                if (dDoubleValue % 1.0d == 0.0d) {
                    strValueOf = String.valueOf((int) dDoubleValue);
                } else {
                    strValueOf = String.valueOf(dDoubleValue);
                }
                qvcVar.v = str11;
                qvcVar.w = str16;
                qvcVar.x = num15;
                qvcVar.y = num16;
                qvcVar.z = str17;
                qvcVar.A = num14;
                qvcVar.B = d4;
                qvcVar.C = obj2;
                qvcVar.D = null;
                qvcVar.E = czeVar4;
                qvcVar.F = i5;
                qvcVar.G = z8;
                qvcVar.J = 6;
                str18 = strValueOf;
                lxcVar = this;
                if (w(rmgVar2, wh9Var3, str11, str18, str15, qvcVar) != jc3Var) {
                    str19 = str11;
                    z9 = z8;
                    num17 = num14;
                    str20 = str17;
                    num18 = num15;
                    lxcVar.o.e(num16, "show", str19);
                    bsh bshVar6 = lxcVar.p;
                    bshVar6.getClass();
                    bshVar6.a.l(yrh.a);
                    y8Var = new y8(str19, str16, false);
                    if (czeVar4 != null) {
                        numC = czeVar4.C();
                    } else {
                        numC = null;
                    }
                    if (numC != null) {
                        y8Var = null;
                    }
                    lxcVar.D(l9.q, z9, y8Var, obj2);
                    if (z9) {
                        bn9 bn9Var6 = bn9.v;
                        int iIntValue6 = num16.intValue();
                        if (d4 != null) {
                            dDoubleValue2 = d4.doubleValue();
                        } else {
                            dDoubleValue2 = i5;
                        }
                        Double d15 = new Double(dDoubleValue2);
                        if (czeVar4 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        ym9Var = new ym9(bn9Var6, lxcVar.a, false, iIntValue6, str16, num18, str20, num17, false, d15, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                        qvcVar.v = null;
                        qvcVar.w = null;
                        qvcVar.x = null;
                        qvcVar.y = null;
                        qvcVar.z = null;
                        qvcVar.A = null;
                        qvcVar.B = null;
                        qvcVar.C = null;
                        qvcVar.D = null;
                        qvcVar.E = null;
                        qvcVar.F = i5;
                        qvcVar.G = z9;
                        qvcVar.J = 7;
                        if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 6:
                z9 = qvcVar.G;
                i5 = qvcVar.F;
                cze czeVar7 = qvcVar.E;
                obj2 = qvcVar.C;
                d4 = qvcVar.B;
                num14 = qvcVar.A;
                str17 = qvcVar.z;
                num16 = qvcVar.y;
                num15 = qvcVar.x;
                str16 = qvcVar.w;
                String str30 = qvcVar.v;
                d26.N(objK);
                lxcVar = this;
                str19 = str30;
                czeVar4 = czeVar7;
                woiVar = woiVar;
                num17 = num14;
                str20 = str17;
                num18 = num15;
                lxcVar.o.e(num16, "show", str19);
                bsh bshVar7 = lxcVar.p;
                bshVar7.getClass();
                bshVar7.a.l(yrh.a);
                y8Var = new y8(str19, str16, false);
                if (czeVar4 != null) {
                    numC = czeVar4.C();
                } else {
                    numC = null;
                }
                if (numC != null) {
                    y8Var = null;
                }
                lxcVar.D(l9.q, z9, y8Var, obj2);
                if (z9) {
                    bn9 bn9Var7 = bn9.v;
                    int iIntValue7 = num16.intValue();
                    if (d4 != null) {
                        dDoubleValue2 = d4.doubleValue();
                    } else {
                        dDoubleValue2 = i5;
                    }
                    Double d16 = new Double(dDoubleValue2);
                    if (czeVar4 == null) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    ym9Var = new ym9(bn9Var7, lxcVar.a, false, iIntValue7, str16, num18, str20, num17, false, d16, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z10, 6290688);
                    qvcVar.v = null;
                    qvcVar.w = null;
                    qvcVar.x = null;
                    qvcVar.y = null;
                    qvcVar.z = null;
                    qvcVar.A = null;
                    qvcVar.B = null;
                    qvcVar.C = null;
                    qvcVar.D = null;
                    qvcVar.E = null;
                    qvcVar.F = i5;
                    qvcVar.G = z9;
                    qvcVar.J = 7;
                    if (lxcVar.q.a(ym9Var, qvcVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 7:
                d26.N(objK);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        rvc rvcVar;
        if (la3Var instanceof rvc) {
            rvcVar = (rvc) la3Var;
            int i = rvcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rvcVar.x = i - Integer.MIN_VALUE;
            } else {
                rvcVar = new rvc(this, la3Var);
            }
        } else {
            rvcVar = new rvc(this, la3Var);
        }
        Object objV = rvcVar.v;
        int i2 = rvcVar.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            mv9 mv9Var = this.e;
            c83 c83VarD = jn4.D(mv9Var.a, new String[]{"movies"}, new wu9(mv9Var, ja3Var, b));
            rvcVar.x = 1;
            objV = bf3.v(c83VarD, rvcVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objV);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objV);
        Iterable iterable = (Iterable) objV;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((n0a) it.next()).b);
        }
        if (!arrayList.isEmpty()) {
            rvcVar.x = 2;
            if (this.l.g(arrayList, null, rvcVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bb A[LOOP:1: B:30:0x00b5->B:32:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f7 A[LOOP:0: B:37:0x00f1->B:39:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var) {
        svc svcVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Iterator it2;
        List listY1;
        if (la3Var instanceof svc) {
            svcVar = (svc) la3Var;
            int i = svcVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                svcVar.z = i - Integer.MIN_VALUE;
            } else {
                svcVar = new svc(this, la3Var);
            }
        } else {
            svcVar = new svc(this, la3Var);
        }
        Object objV = svcVar.x;
        int i2 = svcVar.z;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            c83 c83VarD = jn4.D(this.f.a, new String[]{"shows"}, new pse(ja3Var, (byte) 6));
            svcVar.z = 1;
            objV = bf3.v(c83VarD, svcVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objV);
        } else {
            if (i2 == 2) {
                arrayList = svcVar.v;
                d26.N(objV);
                Iterable iterable = (Iterable) objV;
                arrayList2 = new ArrayList(rl2.t0(iterable, 10));
                it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((xzd) it.next()).i());
                }
                svcVar.v = arrayList;
                svcVar.w = arrayList2;
                svcVar.z = 3;
                objV = leg.M0(svcVar, new xc(ja3Var, (byte) 19), this.h.a, true, false);
                if (objV != jc3Var) {
                    arrayList3 = arrayList;
                    arrayList4 = arrayList2;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    d26.N(objV);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList4 = svcVar.w;
            arrayList3 = svcVar.v;
            d26.N(objV);
        }
        Iterable iterable2 = (Iterable) objV;
        arrayList5 = new ArrayList(rl2.t0(iterable2, 10));
        it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((cw4) it2.next()).a);
        }
        listY1 = ql2.y1(ql2.C1(ql2.f1(ql2.f1(arrayList3, arrayList4), arrayList5)));
        if (!listY1.isEmpty()) {
            svcVar.v = null;
            svcVar.w = null;
            svcVar.z = 4;
            if (this.l.h(listY1, null, svcVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        Iterable iterable3 = (Iterable) objV;
        arrayList = new ArrayList(rl2.t0(iterable3, 10));
        Iterator it3 = iterable3.iterator();
        while (it3.hasNext()) {
            arrayList.add(((cze) it3.next()).g());
        }
        svcVar.v = arrayList;
        svcVar.z = 2;
        objV = leg.M0(svcVar, new fv9(ja3Var, (byte) 20), this.g.a, true, false);
        if (objV != jc3Var) {
            Iterable iterable4 = (Iterable) objV;
            arrayList2 = new ArrayList(rl2.t0(iterable4, 10));
            it = iterable4.iterator();
            while (it.hasNext()) {
                arrayList2.add(((xzd) it.next()).i());
            }
            svcVar.v = arrayList;
            svcVar.w = arrayList2;
            svcVar.z = 3;
            objV = leg.M0(svcVar, new xc(ja3Var, (byte) 19), this.h.a, true, false);
            if (objV != jc3Var) {
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
                Iterable iterable5 = (Iterable) objV;
                arrayList5 = new ArrayList(rl2.t0(iterable5, 10));
                it2 = iterable5.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((cw4) it2.next()).a);
                }
                listY1 = ql2.y1(ql2.C1(ql2.f1(ql2.f1(arrayList3, arrayList4), arrayList5)));
                if (!listY1.isEmpty()) {
                    svcVar.v = null;
                    svcVar.w = null;
                    svcVar.z = 4;
                    if (this.l.h(listY1, null, svcVar) == jc3Var) {
                    }
                }
                return woiVar;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0287  */
    /* JADX WARN: Code duplicated, block: B:103:0x0294  */
    /* JADX WARN: Code duplicated, block: B:106:0x029c  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x012a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0141  */
    /* JADX WARN: Code duplicated, block: B:47:0x0156  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x024d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:98:0x0274  */
    /* JADX WARN: Code duplicated, block: B:99:0x0276  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ee, code lost:
    
        if (r1 != r10) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x011f, code lost:
    
        if (r1 == r10) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r26, int r27, int r28, java.util.Set r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.k(java.lang.String, int, int, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141 A[LOOP:0: B:49:0x013b->B:51:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        if (r1 != r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0119, code lost:
    
        if (r1 == r10) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.String r18, int r19, int r20, java.util.Set r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.m(java.lang.String, int, int, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0142 A[LOOP:0: B:49:0x013c->B:51:0x0142, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        if (r1 != r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011a, code lost:
    
        if (r1 == r10) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.lang.String r18, int r19, int r20, java.util.Set r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.n(java.lang.String, int, int, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140 A[LOOP:0: B:49:0x013a->B:51:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0158  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        if (r1 != r11) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0118, code lost:
    
        if (r1 == r11) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.String r19, int r20, int r21, java.util.Set r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.o(java.lang.String, int, int, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141 A[LOOP:0: B:49:0x013b->B:51:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        if (r1 != r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0119, code lost:
    
        if (r1 == r10) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.lang.String r18, int r19, int r20, java.util.Set r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.p(java.lang.String, int, int, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(String str, n0a n0aVar, la3 la3Var) {
        cwc cwcVar;
        if (la3Var instanceof cwc) {
            cwcVar = (cwc) la3Var;
            int i = cwcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwcVar.x = i - Integer.MIN_VALUE;
            } else {
                cwcVar = new cwc(this, la3Var);
            }
        } else {
            cwcVar = new cwc(this, la3Var);
        }
        Object objI = cwcVar.v;
        int i2 = cwcVar.x;
        if (i2 == 0) {
            d26.N(objI);
            if (n0aVar != null && n0aVar.h != d3j.q) {
                return Boolean.FALSE;
            }
            wh9 wh9Var = wh9.t;
            cwcVar.x = 1;
            objI = sc6.i(this.k, de6.t, wh9Var, str, cwcVar);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        return ((Boolean) objI).booleanValue() ? Boolean.FALSE : Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107 A[PHI: r14
      0x0107: PHI (r14v7 java.lang.Integer) = (r14v6 java.lang.Integer), (r14v10 java.lang.Integer) binds: [B:36:0x0101, B:38:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x010a  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0115  */
    /* JADX WARN: Code duplicated, block: B:46:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object r(String str, int i, int i2, Integer num, boolean z, Double d, la3 la3Var) {
        dwc dwcVar;
        String str2;
        int i3;
        Integer num2;
        boolean z2;
        Double d2;
        int i4;
        int i5;
        int i6;
        Integer num3;
        String str3;
        pp9 pp9Var;
        int iC;
        Object objH;
        boolean z3;
        Integer num4;
        int i7;
        pp9 pp9Var2;
        int i8;
        int i9;
        lv4 lv4Var;
        rm9 rm9Var;
        Integer num5;
        String str4;
        String str5;
        ym9 ym9Var;
        if (la3Var instanceof dwc) {
            dwcVar = (dwc) la3Var;
            int i10 = dwcVar.F;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dwcVar.F = i10 - Integer.MIN_VALUE;
            } else {
                dwcVar = new dwc(this, la3Var);
            }
        } else {
            dwcVar = new dwc(this, la3Var);
        }
        Object objT = dwcVar.D;
        int i11 = dwcVar.F;
        mua muaVar = this.q;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i11 == 0) {
            d26.N(objT);
            dwcVar.v = str;
            dwcVar.w = num;
            dwcVar.x = d;
            dwcVar.z = i;
            dwcVar.A = i2;
            dwcVar.C = z;
            dwcVar.F = 1;
            Object objC = muaVar.c(this.a, dwcVar);
            if (objC != obj) {
                str2 = str;
                objT = objC;
                i3 = i2;
                num2 = num;
                z2 = z;
                d2 = d;
                i4 = i;
            }
            return obj;
        }
        if (i11 == 1) {
            z2 = dwcVar.C;
            i3 = dwcVar.A;
            i4 = dwcVar.z;
            d2 = dwcVar.x;
            num2 = dwcVar.w;
            str2 = dwcVar.v;
            d26.N(objT);
        } else {
            if (i11 == 2) {
                z2 = dwcVar.C;
                i5 = dwcVar.A;
                i6 = dwcVar.z;
                Double d3 = dwcVar.x;
                Integer num6 = dwcVar.w;
                str3 = dwcVar.v;
                d26.N(objT);
                d2 = d3;
                num3 = num6;
                pp9Var = (pp9) objT;
                if (pp9Var != null) {
                    iC = pp9Var.c();
                    dwcVar.v = null;
                    dwcVar.w = num3;
                    dwcVar.x = d2;
                    dwcVar.y = pp9Var;
                    dwcVar.z = i6;
                    dwcVar.A = i5;
                    dwcVar.C = z2;
                    dwcVar.B = iC;
                    dwcVar.F = 3;
                    objH = this.h.h(i6, i5, dwcVar, str3);
                    if (objH != obj) {
                        z3 = z2;
                        num4 = num3;
                        i7 = iC;
                        pp9Var2 = pp9Var;
                        objT = objH;
                    }
                    return obj;
                }
                return woiVar;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    d26.N(objT);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i12 = dwcVar.B;
            boolean z4 = dwcVar.C;
            i5 = dwcVar.A;
            i6 = dwcVar.z;
            pp9Var2 = dwcVar.y;
            d2 = dwcVar.x;
            num4 = dwcVar.w;
            d26.N(objT);
            i7 = i12;
            z3 = z4;
        }
        i8 = i5;
        i9 = i6;
        lv4Var = (lv4) objT;
        if (num4 != null) {
            num5 = num4;
        } else if (lv4Var != null) {
            num4 = lv4Var.f;
            num5 = num4;
        } else {
            num5 = null;
        }
        if (lv4Var != null) {
            String str6 = lv4Var.i;
            str4 = lv4Var.h;
            str5 = str6;
        } else {
            str4 = null;
            str5 = null;
        }
        rm9Var = new rm9(num5, i9, i8, (Long) null, str5, dr4.q(str4), 72);
        if (rm9Var.h()) {
            pp9 pp9Var3 = pp9Var2;
            ym9Var = new ym9(bn9.v, this.a, false, i7, pp9Var3.b(), pp9Var3.e(), pp9Var3.a(), pp9Var3.d(), z3, d2, new Integer(i9), new Integer(i8), rm9Var.f(), rm9Var.e(), rm9Var.b(), (Integer) null, (Long) null, false, (List) null, false, (String) null, pp9Var3.f(), 6258688);
            dwcVar.v = null;
            dwcVar.w = null;
            dwcVar.x = null;
            dwcVar.y = null;
            dwcVar.z = i9;
            dwcVar.A = i8;
            dwcVar.C = z3;
            dwcVar.B = i7;
            dwcVar.F = 4;
            if (muaVar.a(ym9Var, dwcVar) == obj) {
                return obj;
            }
        }
        return woiVar;
        if (((Boolean) objT).booleanValue()) {
            dwcVar.v = str2;
            dwcVar.w = num2;
            dwcVar.x = d2;
            dwcVar.z = i4;
            dwcVar.A = i3;
            dwcVar.C = z2;
            dwcVar.F = 2;
            objT = t(str2, dwcVar);
            if (objT != obj) {
                i5 = i3;
                i6 = i4;
                num3 = num2;
                str3 = str2;
                pp9Var = (pp9) objT;
                if (pp9Var != null) {
                    iC = pp9Var.c();
                    dwcVar.v = null;
                    dwcVar.w = num3;
                    dwcVar.x = d2;
                    dwcVar.y = pp9Var;
                    dwcVar.z = i6;
                    dwcVar.A = i5;
                    dwcVar.C = z2;
                    dwcVar.B = iC;
                    dwcVar.F = 3;
                    objH = this.h.h(i6, i5, dwcVar, str3);
                    if (objH != obj) {
                        z3 = z2;
                        num4 = num3;
                        i7 = iC;
                        pp9Var2 = pp9Var;
                        objT = objH;
                        i8 = i5;
                        i9 = i6;
                        lv4Var = (lv4) objT;
                        if (num4 != null) {
                            num5 = num4;
                        } else if (lv4Var != null) {
                            num4 = lv4Var.f;
                            num5 = num4;
                        } else {
                            num5 = null;
                        }
                        if (lv4Var != null) {
                            String str7 = lv4Var.i;
                            str4 = lv4Var.h;
                            str5 = str7;
                        } else {
                            str4 = null;
                            str5 = null;
                        }
                        rm9Var = new rm9(num5, i9, i8, (Long) null, str5, dr4.q(str4), 72);
                        if (rm9Var.h()) {
                            pp9 pp9Var4 = pp9Var2;
                            ym9Var = new ym9(bn9.v, this.a, false, i7, pp9Var4.b(), pp9Var4.e(), pp9Var4.a(), pp9Var4.d(), z3, d2, new Integer(i9), new Integer(i8), rm9Var.f(), rm9Var.e(), rm9Var.b(), (Integer) null, (Long) null, false, (List) null, false, (String) null, pp9Var4.f(), 6258688);
                            dwcVar.v = null;
                            dwcVar.w = null;
                            dwcVar.x = null;
                            dwcVar.y = null;
                            dwcVar.z = i9;
                            dwcVar.A = i8;
                            dwcVar.C = z3;
                            dwcVar.B = i7;
                            dwcVar.F = 4;
                            if (muaVar.a(ym9Var, dwcVar) == obj) {
                            }
                        }
                    }
                }
            }
            return obj;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Double, java.lang.Integer, java.lang.String, pp9] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final Object s(String str, int i, Integer num, boolean z, Double d, la3 la3Var) {
        ewc ewcVar;
        String str2;
        Integer num2;
        boolean z2;
        Double d2;
        int i2;
        pp9 pp9Var;
        int iC;
        int i3;
        lxc lxcVar;
        ?? r8;
        Object objR;
        pp9 pp9Var2;
        boolean z3;
        int i4;
        Double d3;
        int i5;
        if (la3Var instanceof ewc) {
            ewcVar = (ewc) la3Var;
            int i6 = ewcVar.E;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ewcVar.E = i6 - Integer.MIN_VALUE;
            } else {
                ewcVar = new ewc(this, la3Var);
            }
        } else {
            ewcVar = new ewc(this, la3Var);
        }
        Object objT = ewcVar.C;
        int i7 = ewcVar.E;
        mua muaVar = this.q;
        byte b = 1;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i7 == 0) {
            d26.N(objT);
            ewcVar.v = str;
            ewcVar.w = num;
            ewcVar.x = d;
            ewcVar.z = i;
            ewcVar.B = z;
            ewcVar.E = 1;
            Object objC = muaVar.c(this.a, ewcVar);
            if (objC != jc3Var) {
                str2 = str;
                objT = objC;
                num2 = num;
                z2 = z;
                d2 = d;
                i2 = i;
            }
        }
        if (i7 == 1) {
            z2 = ewcVar.B;
            i2 = ewcVar.z;
            d2 = ewcVar.x;
            num2 = ewcVar.w;
            str2 = ewcVar.v;
            d26.N(objT);
        } else {
            if (i7 == 2) {
                z2 = ewcVar.B;
                i2 = ewcVar.z;
                d2 = ewcVar.x;
                num2 = ewcVar.w;
                str2 = ewcVar.v;
                d26.N(objT);
                pp9Var = (pp9) objT;
                if (pp9Var != null) {
                    iC = pp9Var.c();
                    int i8 = i2;
                    String str3 = str2;
                    byte b2 = 1;
                    i3 = i2;
                    lxcVar = this;
                    r8 = 0;
                    gt5[] gt5VarArr = {new xz(num2, ja3Var, b), new fwc((byte) 0, i8, ja3Var, this, str3), new fwc(b2, i8, ja3Var, this, str3), new bfa(this, iC, i3, ja3Var, b2)};
                    ewcVar.v = null;
                    ewcVar.w = null;
                    ewcVar.x = d2;
                    ewcVar.y = pp9Var;
                    ewcVar.z = i3;
                    ewcVar.B = z2;
                    ewcVar.A = iC;
                    ewcVar.E = 3;
                    objR = yg7.R(iC, gt5VarArr, ewcVar);
                    if (objR != jc3Var) {
                        objT = objR;
                        pp9Var2 = pp9Var;
                        z3 = z2;
                        i4 = iC;
                        d3 = d2;
                        i5 = i3;
                    }
                }
            }
            if (i7 != 3) {
                if (i7 == 4) {
                    d26.N(objT);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i9 = ewcVar.A;
            boolean z4 = ewcVar.B;
            i5 = ewcVar.z;
            pp9 pp9Var3 = ewcVar.y;
            Double d4 = ewcVar.x;
            d26.N(objT);
            lxcVar = this;
            i4 = i9;
            z3 = z4;
            pp9Var2 = pp9Var3;
            r8 = 0;
            d3 = d4;
        }
        ym9 ym9Var = new ym9(bn9.v, lxcVar.a, false, i4, pp9Var2.b(), pp9Var2.e(), pp9Var2.a(), pp9Var2.d(), z3, d3, new Integer(i5), (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) objT, (Long) null, false, (List) null, false, (String) null, pp9Var2.f(), 6256640);
        ewcVar.v = r8;
        ewcVar.w = r8;
        ewcVar.x = r8;
        ewcVar.y = r8;
        ewcVar.z = i5;
        ewcVar.B = z3;
        ewcVar.A = i4;
        ewcVar.E = 4;
        return muaVar.a(ym9Var, ewcVar) == jc3Var ? jc3Var : woiVar;
        if (((Boolean) objT).booleanValue()) {
            ewcVar.v = str2;
            ewcVar.w = num2;
            ewcVar.x = d2;
            ewcVar.z = i2;
            ewcVar.B = z2;
            ewcVar.E = 2;
            objT = t(str2, ewcVar);
            if (objT != jc3Var) {
                pp9Var = (pp9) objT;
                if (pp9Var != null) {
                    iC = pp9Var.c();
                    int i10 = i2;
                    String str4 = str2;
                    byte b3 = 1;
                    i3 = i2;
                    lxcVar = this;
                    r8 = 0;
                    gt5[] gt5VarArr2 = {new xz(num2, ja3Var, b), new fwc((byte) 0, i10, ja3Var, this, str4), new fwc(b3, i10, ja3Var, this, str4), new bfa(this, iC, i3, ja3Var, b3)};
                    ewcVar.v = null;
                    ewcVar.w = null;
                    ewcVar.x = d2;
                    ewcVar.y = pp9Var;
                    ewcVar.z = i3;
                    ewcVar.B = z2;
                    ewcVar.A = iC;
                    ewcVar.E = 3;
                    objR = yg7.R(iC, gt5VarArr2, ewcVar);
                    if (objR != jc3Var) {
                        objT = objR;
                        pp9Var2 = pp9Var;
                        z3 = z2;
                        i4 = iC;
                        d3 = d2;
                        i5 = i3;
                        ym9 ym9Var2 = new ym9(bn9.v, lxcVar.a, false, i4, pp9Var2.b(), pp9Var2.e(), pp9Var2.a(), pp9Var2.d(), z3, d3, new Integer(i5), (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) objT, (Long) null, false, (List) null, false, (String) null, pp9Var2.f(), 6256640);
                        ewcVar.v = r8;
                        ewcVar.w = r8;
                        ewcVar.x = r8;
                        ewcVar.y = r8;
                        ewcVar.z = i5;
                        ewcVar.B = z3;
                        ewcVar.A = i4;
                        ewcVar.E = 4;
                        if (muaVar.a(ym9Var2, ewcVar) == jc3Var) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, la3 la3Var) {
        gwc gwcVar;
        if (la3Var instanceof gwc) {
            gwcVar = (gwc) la3Var;
            int i = gwcVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gwcVar.y = i - Integer.MIN_VALUE;
            } else {
                gwcVar = new gwc(this, la3Var);
            }
        } else {
            gwcVar = new gwc(this, la3Var);
        }
        Object objK = gwcVar.w;
        int i2 = gwcVar.y;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objK);
            gwcVar.v = str;
            gwcVar.y = 1;
            objK = this.f.k(str, gwcVar);
            if (objK != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objK);
                return objK;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = gwcVar.v;
        d26.N(objK);
        c8 c8Var = new c8((byte) 19, ja3Var, this, str);
        gwcVar.v = null;
        gwcVar.y = 2;
        Object objQ = k2a.Q((cze) objK, c8Var, gwcVar);
        return objQ == jc3Var ? jc3Var : objQ;
    }

    public final f42 u(int i, String str) {
        str.getClass();
        return di5.b(new ba0(this.a, (byte) 7), new iwc((byte) 0, i, null, this, str));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (w(defpackage.rmg.y, r3, r4, null, null, r7) == r8) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(defpackage.la3 r10, defpackage.wh9 r11, java.lang.String r12) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.exc
            if (r0 == 0) goto L14
            r0 = r10
            exc r0 = (defpackage.exc) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            exc r0 = new exc
            r0.<init>(r9, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.x
            int r0 = r7.z
            r1 = 0
            r2 = 2
            r3 = 1
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L3d
            if (r0 == r3) goto L33
            if (r0 != r2) goto L2d
            defpackage.d26.N(r10)
            goto L63
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r1
        L33:
            java.lang.String r12 = r7.w
            wh9 r11 = r7.v
            defpackage.d26.N(r10)
        L3a:
            r3 = r11
            r4 = r12
            goto L51
        L3d:
            defpackage.d26.N(r10)
            r7.v = r11
            r7.w = r12
            r7.z = r3
            utg r10 = r9.j
            rmg r0 = defpackage.rmg.x
            java.lang.Object r10 = r10.k(r0, r11, r12, r7)
            if (r10 != r8) goto L3a
            goto L62
        L51:
            r7.v = r1
            r7.w = r1
            r7.z = r2
            rmg r2 = defpackage.rmg.y
            r5 = 0
            r6 = 0
            r1 = r9
            java.lang.Object r9 = r1.w(r2, r3, r4, r5, r6, r7)
            if (r9 != r8) goto L63
        L62:
            return r8
        L63:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.v(la3, wh9, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object w(rmg rmgVar, wh9 wh9Var, String str, String str2, String str3, la3 la3Var) {
        fxc fxcVar;
        if (la3Var instanceof fxc) {
            fxcVar = (fxc) la3Var;
            int i = fxcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fxcVar.x = i - Integer.MIN_VALUE;
            } else {
                fxcVar = new fxc(this, la3Var);
            }
        } else {
            fxcVar = new fxc(this, la3Var);
        }
        Object obj = fxcVar.v;
        int i2 = fxcVar.x;
        if (i2 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmgVar, wh9Var, str, null, null, str2, str3, null, null, 0L, null, null, null, null, false, 261937);
            fxcVar.x = 1;
            bug bugVar = this.m;
            Object objB = bugVar.b(bugVar.a, vtgVar, fxcVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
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

    public final Object x(String str, Set set, int i, int i2, Set set2, la3 la3Var) {
        int iOrdinal = this.a.ordinal();
        jc3 jc3Var = jc3.q;
        if (iOrdinal == 2) {
            Object objW = this.d.w(str, set, i, i2, set2, la3Var);
            return objW == jc3Var ? objW : (z2b) objW;
        }
        if (iOrdinal != 3) {
            return null;
        }
        Object objV = this.c.v(str, set, i, i2, set2, la3Var);
        return objV == jc3Var ? objV : (z2b) objV;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014c, code lost:
    
        if (r8.b(r8.a, r16, r10) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(java.lang.String r36, int r37, int r38, boolean r39, defpackage.la3 r40) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lxc.y(java.lang.String, int, int, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object z(la3 la3Var, String str, boolean z) {
        hxc hxcVar;
        boolean z2;
        Object objE;
        String str2;
        n0a n0aVar;
        Object obj;
        String str3;
        wh9 wh9Var;
        ih2 ih2Var;
        wh9 wh9Var2;
        Integer num;
        ym9 ym9Var;
        if (la3Var instanceof hxc) {
            hxcVar = (hxc) la3Var;
            int i = hxcVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                hxcVar.A = i - Integer.MIN_VALUE;
            } else {
                hxcVar = new hxc(this, la3Var);
            }
        } else {
            hxcVar = new hxc(this, la3Var);
        }
        hxc hxcVar2 = hxcVar;
        Object obj2 = hxcVar2.y;
        int i2 = hxcVar2.A;
        woi woiVar = woi.a;
        Object obj3 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z3 = hxcVar2.x;
                String str4 = hxcVar2.v;
                d26.N(obj2);
                str2 = str4;
                objE = obj2;
                z2 = z3;
            } else if (i2 == 2) {
                boolean z4 = hxcVar2.x;
                n0aVar = hxcVar2.w;
                str3 = hxcVar2.v;
                d26.N(obj2);
                z2 = z4;
                obj = obj3;
                wh9Var = wh9.t;
                hxcVar2.v = str3;
                hxcVar2.w = n0aVar;
                hxcVar2.x = z2;
                hxcVar2.A = 3;
                if (v(hxcVar2, wh9Var, str3) == obj) {
                    return obj;
                }
                ih2Var = (ih2) this.n.getValue();
                wh9Var2 = wh9.t;
                hxcVar2.v = null;
                hxcVar2.w = n0aVar;
                hxcVar2.x = z2;
                hxcVar2.A = 4;
                if (ih2Var.b(hxcVar2, wh9Var2, str3) == obj) {
                    return obj;
                }
            } else if (i2 == 3) {
                boolean z5 = hxcVar2.x;
                n0aVar = hxcVar2.w;
                str3 = hxcVar2.v;
                d26.N(obj2);
                z2 = z5;
                obj = obj3;
                ih2Var = (ih2) this.n.getValue();
                wh9Var2 = wh9.t;
                hxcVar2.v = null;
                hxcVar2.w = n0aVar;
                hxcVar2.x = z2;
                hxcVar2.A = 4;
                if (ih2Var.b(hxcVar2, wh9Var2, str3) == obj) {
                    return obj;
                }
            } else {
                if (i2 != 4) {
                    if (i2 == 5) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z6 = hxcVar2.x;
                n0aVar = hxcVar2.w;
                d26.N(obj2);
                z2 = z6;
                obj = obj3;
            }
            bsh bshVar = this.p;
            bshVar.getClass();
            bshVar.a.l(prh.a);
            D(l9.t, z2, null, null);
            if (n0aVar != null) {
                num = n0aVar.c;
            } else {
                num = null;
            }
            if (z2 && num != null && n0aVar.i != null) {
                ym9Var = new ym9(bn9.v, this.a, true, num.intValue(), n0aVar.f, n0aVar.g, n0aVar.d, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                hxcVar2.v = null;
                hxcVar2.w = null;
                hxcVar2.x = z2;
                hxcVar2.A = 5;
                if (this.q.a(ym9Var, hxcVar2) == obj) {
                    return obj;
                }
            }
            return woiVar;
        }
        d26.N(obj2);
        hxcVar2.v = str;
        z2 = z;
        hxcVar2.x = z2;
        hxcVar2.A = 1;
        objE = this.e.e(str, hxcVar2);
        if (objE == obj3) {
            return obj3;
        }
        str2 = str;
        n0aVar = (n0a) objE;
        hxcVar2.v = str2;
        hxcVar2.w = n0aVar;
        hxcVar2.x = z2;
        hxcVar2.A = 2;
        obj = obj3;
        if (mv9.H(this.e, str2, null, null, null, hxcVar2, 24) == obj) {
            return obj;
        }
        str3 = str2;
        wh9Var = wh9.t;
        hxcVar2.v = str3;
        hxcVar2.w = n0aVar;
        hxcVar2.x = z2;
        hxcVar2.A = 3;
        if (v(hxcVar2, wh9Var, str3) == obj) {
            return obj;
        }
        ih2Var = (ih2) this.n.getValue();
        wh9Var2 = wh9.t;
        hxcVar2.v = null;
        hxcVar2.w = n0aVar;
        hxcVar2.x = z2;
        hxcVar2.A = 4;
        if (ih2Var.b(hxcVar2, wh9Var2, str3) == obj) {
            return obj;
        }
        bsh bshVar2 = this.p;
        bshVar2.getClass();
        bshVar2.a.l(prh.a);
        D(l9.t, z2, null, null);
        if (n0aVar != null) {
            num = n0aVar.c;
        } else {
            num = null;
        }
        if (z2) {
            ym9Var = new ym9(bn9.v, this.a, true, num.intValue(), n0aVar.f, n0aVar.g, n0aVar.d, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
            hxcVar2.v = null;
            hxcVar2.w = null;
            hxcVar2.x = z2;
            hxcVar2.A = 5;
            if (this.q.a(ym9Var, hxcVar2) == obj) {
                return obj;
            }
        }
        return woiVar;
    }
}
