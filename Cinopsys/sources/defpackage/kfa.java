package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kfa {
    public static final List r = bn1.O(rmg.L, rmg.M, rmg.N);
    public final wv0 a;
    public final aea b;
    public final jbb c;
    public final utg d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final ate h;
    public final bug i;
    public final x9i j;
    public final gw0 k;
    public final cd9 l;
    public final zj7 m;
    public final mua n;
    public final ne4 o;
    public final i23 p;
    public final ef8 q;

    public kfa(wv0 wv0Var, aea aeaVar, jbb jbbVar, utg utgVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, ate ateVar, bug bugVar, x9i x9iVar, gw0 gw0Var, cd9 cd9Var, zj7 zj7Var, mua muaVar, ne4 ne4Var) {
        wv0Var.getClass();
        aeaVar.getClass();
        jbbVar.getClass();
        utgVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        bugVar.getClass();
        x9iVar.getClass();
        gw0Var.getClass();
        cd9Var.getClass();
        zj7Var.getClass();
        muaVar.getClass();
        ne4Var.getClass();
        this.a = wv0Var;
        this.b = aeaVar;
        this.c = jbbVar;
        this.d = utgVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = ateVar;
        this.i = bugVar;
        this.j = x9iVar;
        this.k = gw0Var;
        this.l = cd9Var;
        this.m = zj7Var;
        this.n = muaVar;
        this.o = ne4Var;
        this.p = new i23();
        this.q = new ef8("NoteRepository");
    }

    public static /* synthetic */ Object f(kfa kfaVar, String str, boolean z, Integer num, String str2, Integer num2, String str3, la3 la3Var, int i) {
        boolean z2 = (i & 4) != 0;
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        String str4 = (i & 64) != 0 ? null : str3;
        return kfaVar.e(str, z, z2, num, str2, num2, str4, la3Var);
    }

    public static /* synthetic */ Object m(kfa kfaVar, String str, boolean z, Integer num, String str2, Integer num2, String str3, la3 la3Var, int i) {
        boolean z2 = (i & 4) != 0;
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        String str4 = (i & 64) != 0 ? null : str3;
        return kfaVar.l(str, z, z2, num, str2, num2, str4, la3Var);
    }

    public static String s(wh9 wh9Var, String str, Integer num, Integer num2) {
        int iIntValue = num != null ? num.intValue() : -1;
        int iIntValue2 = num2 != null ? num2.intValue() : -1;
        StringBuilder sb = new StringBuilder();
        sb.append(wh9Var);
        sb.append(":");
        sb.append(str);
        sb.append(":");
        sb.append(iIntValue);
        return bjb.s(sb, ":", iIntValue2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x017c, code lost:
    
        if (r0.a(r19, r3) != r14) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7, types: [long] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v0, types: [kfa] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [long] */
    /* JADX WARN: Type inference failed for: r4v5, types: [long] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0, types: [aea] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [cea] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [cea] */
    /* JADX WARN: Type inference failed for: r9v2, types: [cea] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.Integer r37, java.lang.String r38, defpackage.la3 r39) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.A(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0178  */
    /* JADX WARN: Code duplicated, block: B:58:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object B(String str, int i, String str2, boolean z, la3 la3Var) {
        hfa hfaVar;
        wv0 wv0Var;
        String strX1;
        String str3;
        boolean z2;
        long jE;
        String strB;
        String strC;
        String strJ;
        String str4;
        int i2;
        String str5;
        cea ceaVar;
        boolean z3;
        boolean z4;
        Object obj;
        long jLongValue;
        rmg rmgVar;
        rmg rmgVar2;
        int i3;
        String str6;
        boolean z5;
        boolean z6;
        long j;
        String str7;
        wh9 wh9Var;
        String strB2;
        vtg vtgVar;
        String str8;
        String str9;
        int i4 = i;
        if (la3Var instanceof hfa) {
            hfaVar = (hfa) la3Var;
            int i5 = hfaVar.G;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hfaVar.G = i5 - Integer.MIN_VALUE;
            } else {
                hfaVar = new hfa(this, la3Var);
            }
        } else {
            hfaVar = new hfa(this, la3Var);
        }
        hfa hfaVar2 = hfaVar;
        Object obj2 = hfaVar2.E;
        int i6 = hfaVar2.G;
        woi woiVar = woi.a;
        Object obj3 = jc3.q;
        if (i6 == 0) {
            d26.N(obj2);
            wv0Var = this.a;
            strX1 = xcg.x1(v7h.g0(wv0Var), str2);
            hfaVar2.v = str;
            hfaVar2.w = wv0Var;
            hfaVar2.x = strX1;
            hfaVar2.A = i4;
            hfaVar2.C = z;
            hfaVar2.G = 1;
            Object objP = p(i4, hfaVar2, str);
            if (objP != obj3) {
                str3 = str;
                z2 = z;
                obj2 = objP;
            }
            return obj3;
        }
        if (i6 == 1) {
            z2 = hfaVar2.C;
            i4 = hfaVar2.A;
            strX1 = hfaVar2.x;
            wv0Var = hfaVar2.w;
            String str10 = hfaVar2.v;
            d26.N(obj2);
            str3 = str10;
        } else {
            if (i6 == 2) {
                z4 = hfaVar2.B;
                z3 = hfaVar2.C;
                i2 = hfaVar2.A;
                cea ceaVar2 = hfaVar2.y;
                String str11 = hfaVar2.x;
                wv0 wv0Var2 = hfaVar2.w;
                String str12 = hfaVar2.v;
                d26.N(obj2);
                ceaVar = ceaVar2;
                str5 = str11;
                wv0Var = wv0Var2;
                str4 = str12;
                obj = obj3;
                jLongValue = ((Number) obj2).longValue();
                if (z4 || ceaVar.b() == null) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.M;
                }
                hfaVar2.v = str4;
                hfaVar2.w = wv0Var;
                hfaVar2.x = str5;
                hfaVar2.y = ceaVar;
                hfaVar2.z = rmgVar;
                hfaVar2.A = i2;
                hfaVar2.C = z3;
                hfaVar2.B = z4;
                hfaVar2.D = jLongValue;
                hfaVar2.G = 3;
                if (i(i2, hfaVar2, str4) != obj) {
                    return obj;
                }
                rmgVar2 = rmgVar;
                i3 = i2;
                str6 = str4;
                z5 = z4;
                z6 = z3;
                j = jLongValue;
                str7 = str5;
                wh9Var = wh9.v;
                if (this.k.b(wv0Var, ty1.Y, wh9Var)) {
                    if (ceaVar != null) {
                        strB2 = ceaVar.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar2, wh9Var, str6, new Integer(i3), null, String.valueOf(j), null, null, null, 0L, null, str7, strB2, null, false, 212897);
                    str8 = str6;
                    str9 = str7;
                    hfaVar2.v = str8;
                    hfaVar2.w = null;
                    hfaVar2.x = str9;
                    hfaVar2.y = null;
                    hfaVar2.z = null;
                    hfaVar2.A = i3;
                    hfaVar2.C = z6;
                    hfaVar2.B = z5;
                    hfaVar2.D = j;
                    hfaVar2.G = 4;
                    if (this.i.b(wv0Var, vtgVar, hfaVar2) == obj) {
                        return obj;
                    }
                }
                return woiVar;
            }
            if (i6 == 3) {
                j = hfaVar2.D;
                z5 = hfaVar2.B;
                boolean z7 = hfaVar2.C;
                int i7 = hfaVar2.A;
                rmg rmgVar3 = hfaVar2.z;
                ceaVar = hfaVar2.y;
                str5 = hfaVar2.x;
                wv0Var = hfaVar2.w;
                String str13 = hfaVar2.v;
                d26.N(obj2);
                str6 = str13;
                z6 = z7;
                i3 = i7;
                rmgVar2 = rmgVar3;
                obj = obj3;
                str7 = str5;
                wh9Var = wh9.v;
                if (this.k.b(wv0Var, ty1.Y, wh9Var)) {
                    if (ceaVar != null) {
                        strB2 = ceaVar.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar2, wh9Var, str6, new Integer(i3), null, String.valueOf(j), null, null, null, 0L, null, str7, strB2, null, false, 212897);
                    str8 = str6;
                    str9 = str7;
                    hfaVar2.v = str8;
                    hfaVar2.w = null;
                    hfaVar2.x = str9;
                    hfaVar2.y = null;
                    hfaVar2.z = null;
                    hfaVar2.A = i3;
                    hfaVar2.C = z6;
                    hfaVar2.B = z5;
                    hfaVar2.D = j;
                    hfaVar2.G = 4;
                    if (this.i.b(wv0Var, vtgVar, hfaVar2) == obj) {
                        return obj;
                    }
                }
                return woiVar;
            }
            if (i6 != 4) {
                if (i6 == 5) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = hfaVar2.D;
            z5 = hfaVar2.B;
            z6 = hfaVar2.C;
            i3 = hfaVar2.A;
            String str14 = hfaVar2.x;
            String str15 = hfaVar2.v;
            d26.N(obj2);
            str9 = str14;
            str8 = str15;
            obj = obj3;
        }
        if (z6) {
            hfaVar2.v = null;
            hfaVar2.w = null;
            hfaVar2.x = null;
            hfaVar2.y = null;
            hfaVar2.z = null;
            hfaVar2.A = i3;
            hfaVar2.C = z6;
            hfaVar2.B = z5;
            hfaVar2.D = j;
            hfaVar2.G = 5;
            if (r(str8, i3, null, str9, true, hfaVar2) == obj) {
                return obj;
            }
        }
        return woiVar;
        int i8 = i4;
        String str16 = strX1;
        cea ceaVar3 = (cea) obj2;
        boolean z8 = ceaVar3 != null;
        if (ceaVar3 != null) {
            jE = ceaVar3.e();
            strB = ceaVar3.b();
        } else {
            jE = 0;
            strB = null;
        }
        long j2 = jE;
        wh9 wh9Var2 = wh9.v;
        if (ceaVar3 != null) {
            strC = ceaVar3.c();
            strJ = ceaVar3.j();
        } else {
            strC = null;
            strJ = null;
        }
        gu3 gu3Var = gu3.a;
        cea ceaVar4 = new cea(j2, strB, wh9Var2, str3, i8, 0, str16, strC, strJ, gu3.A(), 32);
        str4 = str3;
        i2 = i8;
        hfaVar2.v = str4;
        hfaVar2.w = wv0Var;
        hfaVar2.x = str16;
        hfaVar2.y = ceaVar3;
        hfaVar2.A = i2;
        hfaVar2.C = z2;
        hfaVar2.B = z8;
        hfaVar2.G = 2;
        Object objN = this.b.n(ceaVar4, hfaVar2);
        if (objN != obj3) {
            str5 = str16;
            ceaVar = ceaVar3;
            obj2 = objN;
            z3 = z2;
            z4 = z8;
            obj = obj3;
            jLongValue = ((Number) obj2).longValue();
            if (z4) {
                rmgVar = rmg.L;
            } else {
                rmgVar = rmg.L;
            }
            hfaVar2.v = str4;
            hfaVar2.w = wv0Var;
            hfaVar2.x = str5;
            hfaVar2.y = ceaVar;
            hfaVar2.z = rmgVar;
            hfaVar2.A = i2;
            hfaVar2.C = z3;
            hfaVar2.B = z4;
            hfaVar2.D = jLongValue;
            hfaVar2.G = 3;
            if (i(i2, hfaVar2, str4) != obj) {
                return obj;
            }
            rmgVar2 = rmgVar;
            i3 = i2;
            str6 = str4;
            z5 = z4;
            z6 = z3;
            j = jLongValue;
            str7 = str5;
            wh9Var = wh9.v;
            if (this.k.b(wv0Var, ty1.Y, wh9Var)) {
                if (ceaVar != null) {
                    strB2 = ceaVar.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar2, wh9Var, str6, new Integer(i3), null, String.valueOf(j), null, null, null, 0L, null, str7, strB2, null, false, 212897);
                str8 = str6;
                str9 = str7;
                hfaVar2.v = str8;
                hfaVar2.w = null;
                hfaVar2.x = str9;
                hfaVar2.y = null;
                hfaVar2.z = null;
                hfaVar2.A = i3;
                hfaVar2.C = z6;
                hfaVar2.B = z5;
                hfaVar2.D = j;
                hfaVar2.G = 4;
                if (this.i.b(wv0Var, vtgVar, hfaVar2) == obj) {
                    return obj;
                }
                if (z6) {
                    hfaVar2.v = null;
                    hfaVar2.w = null;
                    hfaVar2.x = null;
                    hfaVar2.y = null;
                    hfaVar2.z = null;
                    hfaVar2.A = i3;
                    hfaVar2.C = z6;
                    hfaVar2.B = z5;
                    hfaVar2.D = j;
                    hfaVar2.G = 5;
                    if (r(str8, i3, null, str9, true, hfaVar2) == obj) {
                        return obj;
                    }
                }
            }
            return woiVar;
        }
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0329  */
    /* JADX WARN: Code duplicated, block: B:31:0x032c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0332  */
    /* JADX WARN: Code duplicated, block: B:35:0x033b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0343  */
    /* JADX WARN: Code duplicated, block: B:39:0x034c  */
    /* JADX WARN: Code duplicated, block: B:42:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0446  */
    /* JADX WARN: Code duplicated, block: B:50:0x0470  */
    /* JADX WARN: Code duplicated, block: B:52:0x0476  */
    /* JADX WARN: Code duplicated, block: B:54:0x049a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0516  */
    /* JADX WARN: Code duplicated, block: B:59:0x052d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0541  */
    /* JADX WARN: Code duplicated, block: B:65:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x061d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0620  */
    /* JADX WARN: Code duplicated, block: B:78:0x0632  */
    /* JADX WARN: Code duplicated, block: B:79:0x0639  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x06af  */
    /* JADX WARN: Code duplicated, block: B:86:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x0703  */
    /* JADX WARN: Code duplicated, block: B:91:0x0713  */
    /* JADX WARN: Code duplicated, block: B:93:0x0725 A[ADDED_TO_REGION] */
    public final Object C(String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, String str5, Integer num4, Double d, String str6, boolean z, Integer num5, String str7, String str8, boolean z2, la3 la3Var) {
        ifa ifaVar;
        String str9;
        Integer num6;
        Integer num7;
        String str10;
        Integer num8;
        boolean z3;
        String str11;
        String str12;
        int i;
        Object obj;
        String str13;
        wv0 wv0Var;
        String str14;
        Integer num9;
        String str15;
        Integer num10;
        String str16;
        Double d2;
        cea ceaVar;
        boolean z4;
        long jE;
        String strB;
        String strC;
        String strJ;
        String str17;
        boolean z5;
        String str18;
        String str19;
        boolean z6;
        int i2;
        Integer num11;
        Object objN;
        cea ceaVar2;
        Object obj2;
        Integer num12;
        boolean z7;
        jc3 jc3Var;
        wv0 wv0Var2;
        String str20;
        boolean z8;
        boolean z9;
        String str21;
        String str22;
        int i3;
        String str23;
        String str24;
        long jLongValue;
        long j;
        String str25;
        String str26;
        Integer num13;
        wv0 wv0Var3;
        boolean z10;
        boolean z11;
        boolean z12;
        String str27;
        Integer num14;
        Integer num15;
        cea ceaVar3;
        String str28;
        int i4;
        Integer num16;
        boolean z13;
        boolean z14;
        wv0 wv0Var4;
        ate ateVar;
        Object objK;
        String str29;
        jc3 jc3Var2;
        String str30;
        Integer num17;
        Double d3;
        String str31;
        String str32;
        Integer num18;
        Integer num19;
        String str33;
        Integer num20;
        String str34;
        int i5;
        Integer num21;
        boolean z15;
        Object obj3;
        String str35;
        String str36;
        String str37;
        long j2;
        String str38;
        long j3;
        String str39;
        Integer num22;
        String str40;
        boolean z16;
        ate ateVar2;
        Object objU;
        jc3 jc3Var3;
        int i6;
        boolean z17;
        String str41;
        wh9 wh9Var;
        String str42;
        boolean z18;
        String str43;
        Integer num23;
        String str44;
        String str45;
        Integer num24;
        boolean z19;
        jc3 jc3Var4;
        String str46;
        wv0 wv0Var5;
        String str47;
        cea ceaVar4;
        boolean z20;
        Integer num25;
        boolean z21;
        String str48;
        long j4;
        rmg rmgVar;
        long j5;
        rmg rmgVar2;
        String str49;
        wv0 wv0Var6;
        boolean z22;
        Object objH;
        jc3 jc3Var5;
        String str50;
        String str51;
        rmg rmgVar3;
        String str52;
        wv0 wv0Var7;
        boolean z23;
        long j6;
        boolean z24;
        String strB2;
        vtg vtgVar;
        String str53;
        String str54;
        String str55;
        jc3 jc3Var6;
        String str56;
        Integer num26;
        String str57;
        wv0 wv0Var8;
        boolean z25;
        String str58;
        Integer num27;
        Integer num28;
        boolean z26;
        String str59;
        String str60;
        boolean z27;
        Integer num29;
        String str61;
        wv0 wv0Var9;
        Integer num30;
        Integer numZ;
        Object objK2;
        Integer num31;
        String str62;
        String str63;
        ym9 ym9Var;
        cze czeVar;
        kfa kfaVar = this;
        if (la3Var instanceof ifa) {
            ifaVar = (ifa) la3Var;
            int i7 = ifaVar.T;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                ifaVar.T = i7 - Integer.MIN_VALUE;
            } else {
                ifaVar = new ifa(kfaVar, la3Var);
            }
        } else {
            ifaVar = new ifa(kfaVar, la3Var);
        }
        Object obj4 = ifaVar.R;
        int i8 = ifaVar.T;
        woi woiVar = woi.a;
        aea aeaVar = kfaVar.b;
        ate ateVar3 = kfaVar.h;
        jc3 jc3Var7 = jc3.q;
        switch (i8) {
            case 0:
                d26.N(obj4);
                wv0 wv0Var10 = kfaVar.a;
                int iG0 = v7h.g0(wv0Var10);
                String strX1 = xcg.x1(iG0, str2);
                wh9 wh9Var2 = wh9.u;
                ifaVar.v = str;
                str9 = str3;
                ifaVar.w = str9;
                num6 = num;
                ifaVar.x = num6;
                num7 = num2;
                ifaVar.y = num7;
                str10 = str4;
                ifaVar.z = str10;
                num8 = num3;
                ifaVar.A = num8;
                ifaVar.B = str5;
                ifaVar.C = num4;
                ifaVar.D = d;
                ifaVar.E = str6;
                ifaVar.F = num5;
                ifaVar.G = str7;
                ifaVar.H = str8;
                ifaVar.I = wv0Var10;
                ifaVar.J = strX1;
                ifaVar.M = z;
                ifaVar.N = z2;
                ifaVar.O = iG0;
                ifaVar.T = 1;
                Object objH2 = aeaVar.h(ifaVar, wh9Var2, str);
                if (objH2 == jc3Var7) {
                    return jc3Var7;
                }
                z3 = z;
                str11 = str7;
                str12 = str;
                i = iG0;
                obj = objH2;
                str13 = strX1;
                wv0Var = wv0Var10;
                str14 = str5;
                num9 = num4;
                str15 = str6;
                num10 = num5;
                str16 = str8;
                d2 = d;
                ceaVar = (cea) obj;
                if (ceaVar != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ceaVar != null) {
                    jE = ceaVar.e();
                    strB = ceaVar.b();
                } else {
                    jE = 0;
                    strB = null;
                }
                wh9 wh9Var3 = wh9.u;
                if (ceaVar != null) {
                    strC = ceaVar.c();
                    strJ = ceaVar.j();
                } else {
                    strC = null;
                    strJ = null;
                }
                gu3 gu3Var = gu3.a;
                String str64 = strB;
                str17 = str13;
                long j7 = jE;
                cea ceaVar5 = new cea(j7, str64, wh9Var3, str12, 0, 0, str17, strC, strJ, gu3.A(), 48);
                z5 = z3;
                str18 = str12;
                ifaVar.v = str18;
                ifaVar.w = str9;
                ifaVar.x = num6;
                ifaVar.y = num7;
                ifaVar.z = str10;
                ifaVar.A = num8;
                ifaVar.B = str14;
                ifaVar.C = num9;
                ifaVar.D = d2;
                ifaVar.E = str15;
                ifaVar.F = num10;
                ifaVar.G = str11;
                ifaVar.H = str16;
                ifaVar.I = wv0Var;
                ifaVar.J = str17;
                str19 = str11;
                ifaVar.K = ceaVar;
                ifaVar.M = z5;
                z6 = z2;
                ifaVar.N = z6;
                i2 = i;
                ifaVar.O = i2;
                ifaVar.P = z4;
                ifaVar.T = 2;
                num11 = num10;
                objN = aeaVar.n(ceaVar5, ifaVar);
                if (objN == jc3Var7) {
                    return jc3Var7;
                }
                ceaVar2 = ceaVar;
                obj2 = objN;
                num12 = num11;
                z7 = z6;
                jc3Var = jc3Var7;
                wv0Var2 = wv0Var;
                str20 = str16;
                z8 = z5;
                z9 = z4;
                str21 = str17;
                str22 = str19;
                i3 = i2;
                str23 = str20;
                str24 = str21;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var2 == wv0.v) {
                    ifaVar.v = str18;
                    ifaVar.w = str9;
                    ifaVar.x = num6;
                    ifaVar.y = num7;
                    ifaVar.z = str10;
                    ifaVar.A = num8;
                    ifaVar.B = str14;
                    ifaVar.C = num9;
                    ifaVar.D = d2;
                    ifaVar.E = str15;
                    ifaVar.F = num12;
                    ifaVar.G = str22;
                    ifaVar.H = str23;
                    ifaVar.I = wv0Var2;
                    ifaVar.J = str24;
                    num16 = num12;
                    ifaVar.K = ceaVar2;
                    z13 = z8;
                    ifaVar.M = z13;
                    ifaVar.N = z7;
                    ifaVar.O = i3;
                    z14 = z9;
                    ifaVar.P = z14;
                    wv0Var4 = wv0Var2;
                    ifaVar.Q = jLongValue;
                    ifaVar.T = 3;
                    ateVar = ateVar3;
                    objK = ateVar.k(str18, ifaVar);
                    str29 = str22;
                    jc3Var2 = jc3Var;
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    str30 = str14;
                    num17 = num9;
                    d3 = d2;
                    str31 = str9;
                    str32 = str15;
                    num18 = num6;
                    num19 = num7;
                    str33 = str10;
                    num20 = num8;
                    wv0Var3 = wv0Var4;
                    str34 = str29;
                    i5 = i3;
                    z10 = z7;
                    ceaVar3 = ceaVar2;
                    num21 = num16;
                    z15 = z13;
                    z12 = z14;
                    obj3 = objK;
                    str35 = str24;
                    str36 = str23;
                    str37 = str18;
                    j2 = jLongValue;
                    if (obj3 == null) {
                        if (xcg.X0(str31)) {
                            leg.X0(this.q.a, null, lra.p("saveShowNote: skipping Simkl stub seed for ", str37, " — blank title"), false);
                            str38 = str37;
                        } else {
                            str39 = str37;
                            jc3 jc3Var8 = jc3Var2;
                            j3 = j2;
                            num22 = num19;
                            str40 = str33;
                            num13 = num20;
                            z16 = z15;
                            List listN = bn1.N(new cze(str39, num19, str33, num20, str30, str31, num18, str32, false, z15, null, null, num21, null, 0, null, null, null, null, 0L, null, num17, d3, 0, str34, null, null, false, -738345855, 3));
                            ifaVar.v = str39;
                            ifaVar.w = str31;
                            ifaVar.x = num18;
                            ifaVar.y = num22;
                            ifaVar.z = str40;
                            ifaVar.A = num13;
                            ifaVar.B = null;
                            ifaVar.C = null;
                            ifaVar.D = null;
                            ifaVar.E = null;
                            ifaVar.F = null;
                            ifaVar.G = null;
                            ifaVar.H = str36;
                            ifaVar.I = wv0Var3;
                            ifaVar.J = str35;
                            ifaVar.K = ceaVar3;
                            ifaVar.M = z16;
                            ifaVar.N = z10;
                            ifaVar.O = i5;
                            ifaVar.P = z12;
                            ifaVar.Q = j3;
                            ifaVar.T = 4;
                            ateVar2 = ateVar;
                            objU = ateVar2.u(listN, ifaVar);
                            jc3Var3 = jc3Var8;
                            if (objU != jc3Var3) {
                                i6 = i5;
                                z17 = z16;
                                str41 = str39;
                                ateVar3 = ateVar2;
                                i4 = i6;
                                jc3Var = jc3Var3;
                                str26 = str40;
                                str27 = str35;
                                str25 = str36;
                                str9 = str31;
                                num14 = num18;
                                str28 = str41;
                                num15 = num22;
                                z11 = z17;
                                j = j3;
                            }
                        }
                        return jc3Var3;
                    }
                    str38 = str37;
                    j3 = j2;
                    jc3 jc3Var9 = jc3Var2;
                    num13 = num20;
                    ateVar3 = ateVar;
                    z11 = z15;
                    jc3Var = jc3Var9;
                    str26 = str33;
                    str27 = str35;
                    str25 = str36;
                    str9 = str31;
                    num14 = num18;
                    num15 = num19;
                    str28 = str38;
                    i4 = i5;
                    j = j3;
                } else {
                    j = jLongValue;
                    str25 = str23;
                    str26 = str10;
                    num13 = num8;
                    wv0Var3 = wv0Var2;
                    z10 = z7;
                    z11 = z8;
                    z12 = z9;
                    str27 = str24;
                    num14 = num6;
                    num15 = num7;
                    ceaVar3 = ceaVar2;
                    str28 = str18;
                    i4 = i3;
                }
                wh9Var = wh9.u;
                ifaVar.v = str28;
                ifaVar.w = str9;
                ifaVar.x = num14;
                ifaVar.y = num15;
                ifaVar.z = str26;
                ifaVar.A = num13;
                str42 = str26;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var3;
                ifaVar.J = str27;
                ifaVar.K = ceaVar3;
                ifaVar.M = z11;
                ifaVar.N = z10;
                ifaVar.O = i4;
                ifaVar.P = z12;
                ifaVar.Q = j;
                ifaVar.T = 5;
                z18 = z11;
                str43 = str9;
                num23 = num15;
                str44 = str28;
                str45 = str44;
                num24 = num23;
                jc3Var3 = jc3Var;
                if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                    z19 = z12;
                    jc3Var4 = jc3Var3;
                    str46 = str27;
                    wv0Var5 = wv0Var3;
                    str47 = str42;
                    ceaVar4 = ceaVar3;
                    z20 = z18;
                    long j8 = j;
                    num25 = num13;
                    z21 = z10;
                    str48 = str43;
                    j4 = j8;
                    if (z19 || ceaVar4.b() == null) {
                        rmgVar = rmg.L;
                    } else {
                        rmgVar = rmg.M;
                    }
                    j5 = j4;
                    rmgVar2 = rmgVar;
                    wh9 wh9Var4 = wh9.u;
                    ifaVar.v = str45;
                    ifaVar.w = str48;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str49 = str48;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var5;
                    ifaVar.J = str46;
                    ifaVar.K = ceaVar4;
                    ifaVar.L = rmgVar2;
                    ifaVar.M = z20;
                    ifaVar.N = z21;
                    ifaVar.O = i4;
                    ifaVar.P = z19;
                    wv0Var6 = wv0Var5;
                    z22 = z19;
                    ifaVar.Q = j5;
                    ifaVar.T = 6;
                    kfaVar = this;
                    objH = kfaVar.h(ifaVar, wh9Var4, str45);
                    jc3Var5 = jc3Var4;
                    if (objH == jc3Var5) {
                        return jc3Var5;
                    }
                    str50 = str45;
                    str51 = str46;
                    rmgVar3 = rmgVar2;
                    str52 = str49;
                    wv0Var7 = wv0Var6;
                    z23 = z21;
                    j6 = j5;
                    z24 = z22;
                    wh9 wh9Var5 = wh9.u;
                    if (ceaVar4 != null) {
                        strB2 = ceaVar4.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar3, wh9Var5, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                    jc3 jc3Var10 = jc3Var5;
                    str53 = str50;
                    str54 = str51;
                    ifaVar.v = str53;
                    ifaVar.w = str52;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str55 = str52;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var7;
                    ifaVar.J = str54;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z20;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z24;
                    ifaVar.Q = j6;
                    ifaVar.T = 7;
                    jc3Var6 = jc3Var10;
                    if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                        return jc3Var6;
                    }
                    str56 = str47;
                    num26 = num24;
                    str57 = str55;
                    wv0Var8 = wv0Var7;
                    z25 = z20;
                    str58 = str54;
                    num27 = num14;
                    num28 = num25;
                    z26 = z24;
                    if (num26 == null) {
                        ifaVar.v = null;
                        ifaVar.w = str57;
                        ifaVar.x = num27;
                        ifaVar.y = null;
                        ifaVar.z = str56;
                        ifaVar.A = num28;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = wv0Var8;
                        ifaVar.J = str58;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z25;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 8;
                        objK2 = ateVar3.k(str53, ifaVar);
                        if (objK2 == jc3Var6) {
                            return jc3Var6;
                        }
                        num31 = num28;
                        str62 = str56;
                        str63 = str57;
                        czeVar = (cze) objK2;
                        if (czeVar != null) {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = czeVar.z();
                        } else {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = null;
                        }
                    } else {
                        str59 = str56;
                        str60 = str57;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num28;
                        numZ = num26;
                    }
                    if (z23 && numZ != null && !xcg.X0(str60)) {
                        ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                        ifaVar.v = null;
                        ifaVar.w = null;
                        ifaVar.x = null;
                        ifaVar.y = null;
                        ifaVar.z = null;
                        ifaVar.A = null;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = null;
                        ifaVar.J = null;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z27;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 9;
                        if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                            return jc3Var6;
                        }
                    }
                    return woiVar;
                }
                return jc3Var3;
            case 1:
                int i9 = ifaVar.O;
                boolean z28 = ifaVar.N;
                boolean z29 = ifaVar.M;
                String str65 = ifaVar.J;
                wv0 wv0Var11 = ifaVar.I;
                String str66 = ifaVar.H;
                String str67 = ifaVar.G;
                Integer num32 = ifaVar.F;
                String str68 = ifaVar.E;
                Double d4 = ifaVar.D;
                Integer num33 = ifaVar.C;
                String str69 = ifaVar.B;
                Integer num34 = ifaVar.A;
                String str70 = ifaVar.z;
                Integer num35 = ifaVar.y;
                Integer num36 = ifaVar.x;
                String str71 = ifaVar.w;
                String str72 = ifaVar.v;
                d26.N(obj4);
                i = i9;
                obj = obj4;
                z2 = z28;
                z3 = z29;
                str13 = str65;
                wv0Var = wv0Var11;
                str16 = str66;
                str11 = str67;
                d2 = d4;
                num9 = num33;
                str14 = str69;
                str10 = str70;
                num7 = num35;
                num6 = num36;
                str12 = str72;
                str15 = str68;
                num10 = num32;
                num8 = num34;
                str9 = str71;
                ceaVar = (cea) obj;
                if (ceaVar != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ceaVar != null) {
                    jE = ceaVar.e();
                    strB = ceaVar.b();
                } else {
                    jE = 0;
                    strB = null;
                }
                wh9 wh9Var6 = wh9.u;
                if (ceaVar != null) {
                    strC = ceaVar.c();
                    strJ = ceaVar.j();
                } else {
                    strC = null;
                    strJ = null;
                }
                gu3 gu3Var2 = gu3.a;
                String str610 = strB;
                str17 = str13;
                long j9 = jE;
                cea ceaVar6 = new cea(j9, str610, wh9Var6, str12, 0, 0, str17, strC, strJ, gu3.A(), 48);
                z5 = z3;
                str18 = str12;
                ifaVar.v = str18;
                ifaVar.w = str9;
                ifaVar.x = num6;
                ifaVar.y = num7;
                ifaVar.z = str10;
                ifaVar.A = num8;
                ifaVar.B = str14;
                ifaVar.C = num9;
                ifaVar.D = d2;
                ifaVar.E = str15;
                ifaVar.F = num10;
                ifaVar.G = str11;
                ifaVar.H = str16;
                ifaVar.I = wv0Var;
                ifaVar.J = str17;
                str19 = str11;
                ifaVar.K = ceaVar;
                ifaVar.M = z5;
                z6 = z2;
                ifaVar.N = z6;
                i2 = i;
                ifaVar.O = i2;
                ifaVar.P = z4;
                ifaVar.T = 2;
                num11 = num10;
                objN = aeaVar.n(ceaVar6, ifaVar);
                if (objN == jc3Var7) {
                    return jc3Var7;
                }
                ceaVar2 = ceaVar;
                obj2 = objN;
                num12 = num11;
                z7 = z6;
                jc3Var = jc3Var7;
                wv0Var2 = wv0Var;
                str20 = str16;
                z8 = z5;
                z9 = z4;
                str21 = str17;
                str22 = str19;
                i3 = i2;
                str23 = str20;
                str24 = str21;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var2 == wv0.v) {
                    ifaVar.v = str18;
                    ifaVar.w = str9;
                    ifaVar.x = num6;
                    ifaVar.y = num7;
                    ifaVar.z = str10;
                    ifaVar.A = num8;
                    ifaVar.B = str14;
                    ifaVar.C = num9;
                    ifaVar.D = d2;
                    ifaVar.E = str15;
                    ifaVar.F = num12;
                    ifaVar.G = str22;
                    ifaVar.H = str23;
                    ifaVar.I = wv0Var2;
                    ifaVar.J = str24;
                    num16 = num12;
                    ifaVar.K = ceaVar2;
                    z13 = z8;
                    ifaVar.M = z13;
                    ifaVar.N = z7;
                    ifaVar.O = i3;
                    z14 = z9;
                    ifaVar.P = z14;
                    wv0Var4 = wv0Var2;
                    ifaVar.Q = jLongValue;
                    ifaVar.T = 3;
                    ateVar = ateVar3;
                    objK = ateVar.k(str18, ifaVar);
                    str29 = str22;
                    jc3Var2 = jc3Var;
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    str30 = str14;
                    num17 = num9;
                    d3 = d2;
                    str31 = str9;
                    str32 = str15;
                    num18 = num6;
                    num19 = num7;
                    str33 = str10;
                    num20 = num8;
                    wv0Var3 = wv0Var4;
                    str34 = str29;
                    i5 = i3;
                    z10 = z7;
                    ceaVar3 = ceaVar2;
                    num21 = num16;
                    z15 = z13;
                    z12 = z14;
                    obj3 = objK;
                    str35 = str24;
                    str36 = str23;
                    str37 = str18;
                    j2 = jLongValue;
                    if (obj3 == null) {
                        if (xcg.X0(str31)) {
                            leg.X0(this.q.a, null, lra.p("saveShowNote: skipping Simkl stub seed for ", str37, " — blank title"), false);
                            str38 = str37;
                        } else {
                            str39 = str37;
                            jc3 jc3Var11 = jc3Var2;
                            j3 = j2;
                            num22 = num19;
                            str40 = str33;
                            num13 = num20;
                            z16 = z15;
                            List listN2 = bn1.N(new cze(str39, num19, str33, num20, str30, str31, num18, str32, false, z15, null, null, num21, null, 0, null, null, null, null, 0L, null, num17, d3, 0, str34, null, null, false, -738345855, 3));
                            ifaVar.v = str39;
                            ifaVar.w = str31;
                            ifaVar.x = num18;
                            ifaVar.y = num22;
                            ifaVar.z = str40;
                            ifaVar.A = num13;
                            ifaVar.B = null;
                            ifaVar.C = null;
                            ifaVar.D = null;
                            ifaVar.E = null;
                            ifaVar.F = null;
                            ifaVar.G = null;
                            ifaVar.H = str36;
                            ifaVar.I = wv0Var3;
                            ifaVar.J = str35;
                            ifaVar.K = ceaVar3;
                            ifaVar.M = z16;
                            ifaVar.N = z10;
                            ifaVar.O = i5;
                            ifaVar.P = z12;
                            ifaVar.Q = j3;
                            ifaVar.T = 4;
                            ateVar2 = ateVar;
                            objU = ateVar2.u(listN2, ifaVar);
                            jc3Var3 = jc3Var11;
                            if (objU != jc3Var3) {
                                i6 = i5;
                                z17 = z16;
                                str41 = str39;
                                ateVar3 = ateVar2;
                                i4 = i6;
                                jc3Var = jc3Var3;
                                str26 = str40;
                                str27 = str35;
                                str25 = str36;
                                str9 = str31;
                                num14 = num18;
                                str28 = str41;
                                num15 = num22;
                                z11 = z17;
                                j = j3;
                            }
                        }
                        return jc3Var3;
                    }
                    str38 = str37;
                    j3 = j2;
                    jc3 jc3Var12 = jc3Var2;
                    num13 = num20;
                    ateVar3 = ateVar;
                    z11 = z15;
                    jc3Var = jc3Var12;
                    str26 = str33;
                    str27 = str35;
                    str25 = str36;
                    str9 = str31;
                    num14 = num18;
                    num15 = num19;
                    str28 = str38;
                    i4 = i5;
                    j = j3;
                } else {
                    j = jLongValue;
                    str25 = str23;
                    str26 = str10;
                    num13 = num8;
                    wv0Var3 = wv0Var2;
                    z10 = z7;
                    z11 = z8;
                    z12 = z9;
                    str27 = str24;
                    num14 = num6;
                    num15 = num7;
                    ceaVar3 = ceaVar2;
                    str28 = str18;
                    i4 = i3;
                }
                wh9Var = wh9.u;
                ifaVar.v = str28;
                ifaVar.w = str9;
                ifaVar.x = num14;
                ifaVar.y = num15;
                ifaVar.z = str26;
                ifaVar.A = num13;
                str42 = str26;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var3;
                ifaVar.J = str27;
                ifaVar.K = ceaVar3;
                ifaVar.M = z11;
                ifaVar.N = z10;
                ifaVar.O = i4;
                ifaVar.P = z12;
                ifaVar.Q = j;
                ifaVar.T = 5;
                z18 = z11;
                str43 = str9;
                num23 = num15;
                str44 = str28;
                str45 = str44;
                num24 = num23;
                jc3Var3 = jc3Var;
                if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                    z19 = z12;
                    jc3Var4 = jc3Var3;
                    str46 = str27;
                    wv0Var5 = wv0Var3;
                    str47 = str42;
                    ceaVar4 = ceaVar3;
                    z20 = z18;
                    long j10 = j;
                    num25 = num13;
                    z21 = z10;
                    str48 = str43;
                    j4 = j10;
                    if (z19) {
                        rmgVar = rmg.L;
                    } else {
                        rmgVar = rmg.L;
                    }
                    j5 = j4;
                    rmgVar2 = rmgVar;
                    wh9 wh9Var7 = wh9.u;
                    ifaVar.v = str45;
                    ifaVar.w = str48;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str49 = str48;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var5;
                    ifaVar.J = str46;
                    ifaVar.K = ceaVar4;
                    ifaVar.L = rmgVar2;
                    ifaVar.M = z20;
                    ifaVar.N = z21;
                    ifaVar.O = i4;
                    ifaVar.P = z19;
                    wv0Var6 = wv0Var5;
                    z22 = z19;
                    ifaVar.Q = j5;
                    ifaVar.T = 6;
                    kfaVar = this;
                    objH = kfaVar.h(ifaVar, wh9Var7, str45);
                    jc3Var5 = jc3Var4;
                    if (objH == jc3Var5) {
                        return jc3Var5;
                    }
                    str50 = str45;
                    str51 = str46;
                    rmgVar3 = rmgVar2;
                    str52 = str49;
                    wv0Var7 = wv0Var6;
                    z23 = z21;
                    j6 = j5;
                    z24 = z22;
                    wh9 wh9Var8 = wh9.u;
                    if (ceaVar4 != null) {
                        strB2 = ceaVar4.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar3, wh9Var8, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                    jc3 jc3Var13 = jc3Var5;
                    str53 = str50;
                    str54 = str51;
                    ifaVar.v = str53;
                    ifaVar.w = str52;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str55 = str52;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var7;
                    ifaVar.J = str54;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z20;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z24;
                    ifaVar.Q = j6;
                    ifaVar.T = 7;
                    jc3Var6 = jc3Var13;
                    if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                        return jc3Var6;
                    }
                    str56 = str47;
                    num26 = num24;
                    str57 = str55;
                    wv0Var8 = wv0Var7;
                    z25 = z20;
                    str58 = str54;
                    num27 = num14;
                    num28 = num25;
                    z26 = z24;
                    if (num26 == null) {
                        ifaVar.v = null;
                        ifaVar.w = str57;
                        ifaVar.x = num27;
                        ifaVar.y = null;
                        ifaVar.z = str56;
                        ifaVar.A = num28;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = wv0Var8;
                        ifaVar.J = str58;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z25;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 8;
                        objK2 = ateVar3.k(str53, ifaVar);
                        if (objK2 == jc3Var6) {
                            return jc3Var6;
                        }
                        num31 = num28;
                        str62 = str56;
                        str63 = str57;
                        czeVar = (cze) objK2;
                        if (czeVar != null) {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = czeVar.z();
                        } else {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = null;
                        }
                    } else {
                        str59 = str56;
                        str60 = str57;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num28;
                        numZ = num26;
                    }
                    if (z23) {
                        ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                        ifaVar.v = null;
                        ifaVar.w = null;
                        ifaVar.x = null;
                        ifaVar.y = null;
                        ifaVar.z = null;
                        ifaVar.A = null;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = null;
                        ifaVar.J = null;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z27;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 9;
                        if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                            return jc3Var6;
                        }
                    }
                    return woiVar;
                }
                return jc3Var3;
            case 2:
                boolean z30 = ifaVar.P;
                int i10 = ifaVar.O;
                boolean z31 = ifaVar.N;
                boolean z32 = ifaVar.M;
                cea ceaVar7 = ifaVar.K;
                String str73 = ifaVar.J;
                wv0 wv0Var12 = ifaVar.I;
                String str74 = ifaVar.H;
                String str75 = ifaVar.G;
                Integer num37 = ifaVar.F;
                String str76 = ifaVar.E;
                Double d5 = ifaVar.D;
                Integer num38 = ifaVar.C;
                String str77 = ifaVar.B;
                Integer num39 = ifaVar.A;
                String str78 = ifaVar.z;
                Integer num40 = ifaVar.y;
                Integer num41 = ifaVar.x;
                String str79 = ifaVar.w;
                String str80 = ifaVar.v;
                d26.N(obj4);
                z9 = z30;
                obj2 = obj4;
                i3 = i10;
                z7 = z31;
                woiVar = woiVar;
                z8 = z32;
                ceaVar2 = ceaVar7;
                ateVar3 = ateVar3;
                str21 = str73;
                jc3Var = jc3Var7;
                str20 = str74;
                str22 = str75;
                num12 = num37;
                str15 = str76;
                d2 = d5;
                num9 = num38;
                str14 = str77;
                num8 = num39;
                str10 = str78;
                num7 = num40;
                str9 = str79;
                str18 = str80;
                wv0Var2 = wv0Var12;
                num6 = num41;
                str23 = str20;
                str24 = str21;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var2 == wv0.v) {
                    ifaVar.v = str18;
                    ifaVar.w = str9;
                    ifaVar.x = num6;
                    ifaVar.y = num7;
                    ifaVar.z = str10;
                    ifaVar.A = num8;
                    ifaVar.B = str14;
                    ifaVar.C = num9;
                    ifaVar.D = d2;
                    ifaVar.E = str15;
                    ifaVar.F = num12;
                    ifaVar.G = str22;
                    ifaVar.H = str23;
                    ifaVar.I = wv0Var2;
                    ifaVar.J = str24;
                    num16 = num12;
                    ifaVar.K = ceaVar2;
                    z13 = z8;
                    ifaVar.M = z13;
                    ifaVar.N = z7;
                    ifaVar.O = i3;
                    z14 = z9;
                    ifaVar.P = z14;
                    wv0Var4 = wv0Var2;
                    ifaVar.Q = jLongValue;
                    ifaVar.T = 3;
                    ateVar = ateVar3;
                    objK = ateVar.k(str18, ifaVar);
                    str29 = str22;
                    jc3Var2 = jc3Var;
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    str30 = str14;
                    num17 = num9;
                    d3 = d2;
                    str31 = str9;
                    str32 = str15;
                    num18 = num6;
                    num19 = num7;
                    str33 = str10;
                    num20 = num8;
                    wv0Var3 = wv0Var4;
                    str34 = str29;
                    i5 = i3;
                    z10 = z7;
                    ceaVar3 = ceaVar2;
                    num21 = num16;
                    z15 = z13;
                    z12 = z14;
                    obj3 = objK;
                    str35 = str24;
                    str36 = str23;
                    str37 = str18;
                    j2 = jLongValue;
                    if (obj3 == null) {
                        if (xcg.X0(str31)) {
                            leg.X0(this.q.a, null, lra.p("saveShowNote: skipping Simkl stub seed for ", str37, " — blank title"), false);
                            str38 = str37;
                        } else {
                            str39 = str37;
                            jc3 jc3Var14 = jc3Var2;
                            j3 = j2;
                            num22 = num19;
                            str40 = str33;
                            num13 = num20;
                            z16 = z15;
                            List listN3 = bn1.N(new cze(str39, num19, str33, num20, str30, str31, num18, str32, false, z15, null, null, num21, null, 0, null, null, null, null, 0L, null, num17, d3, 0, str34, null, null, false, -738345855, 3));
                            ifaVar.v = str39;
                            ifaVar.w = str31;
                            ifaVar.x = num18;
                            ifaVar.y = num22;
                            ifaVar.z = str40;
                            ifaVar.A = num13;
                            ifaVar.B = null;
                            ifaVar.C = null;
                            ifaVar.D = null;
                            ifaVar.E = null;
                            ifaVar.F = null;
                            ifaVar.G = null;
                            ifaVar.H = str36;
                            ifaVar.I = wv0Var3;
                            ifaVar.J = str35;
                            ifaVar.K = ceaVar3;
                            ifaVar.M = z16;
                            ifaVar.N = z10;
                            ifaVar.O = i5;
                            ifaVar.P = z12;
                            ifaVar.Q = j3;
                            ifaVar.T = 4;
                            ateVar2 = ateVar;
                            objU = ateVar2.u(listN3, ifaVar);
                            jc3Var3 = jc3Var14;
                            if (objU != jc3Var3) {
                                i6 = i5;
                                z17 = z16;
                                str41 = str39;
                                ateVar3 = ateVar2;
                                i4 = i6;
                                jc3Var = jc3Var3;
                                str26 = str40;
                                str27 = str35;
                                str25 = str36;
                                str9 = str31;
                                num14 = num18;
                                str28 = str41;
                                num15 = num22;
                                z11 = z17;
                                j = j3;
                            }
                        }
                        return jc3Var3;
                    }
                    str38 = str37;
                    j3 = j2;
                    jc3 jc3Var15 = jc3Var2;
                    num13 = num20;
                    ateVar3 = ateVar;
                    z11 = z15;
                    jc3Var = jc3Var15;
                    str26 = str33;
                    str27 = str35;
                    str25 = str36;
                    str9 = str31;
                    num14 = num18;
                    num15 = num19;
                    str28 = str38;
                    i4 = i5;
                    j = j3;
                } else {
                    j = jLongValue;
                    str25 = str23;
                    str26 = str10;
                    num13 = num8;
                    wv0Var3 = wv0Var2;
                    z10 = z7;
                    z11 = z8;
                    z12 = z9;
                    str27 = str24;
                    num14 = num6;
                    num15 = num7;
                    ceaVar3 = ceaVar2;
                    str28 = str18;
                    i4 = i3;
                }
                wh9Var = wh9.u;
                ifaVar.v = str28;
                ifaVar.w = str9;
                ifaVar.x = num14;
                ifaVar.y = num15;
                ifaVar.z = str26;
                ifaVar.A = num13;
                str42 = str26;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var3;
                ifaVar.J = str27;
                ifaVar.K = ceaVar3;
                ifaVar.M = z11;
                ifaVar.N = z10;
                ifaVar.O = i4;
                ifaVar.P = z12;
                ifaVar.Q = j;
                ifaVar.T = 5;
                z18 = z11;
                str43 = str9;
                num23 = num15;
                str44 = str28;
                str45 = str44;
                num24 = num23;
                jc3Var3 = jc3Var;
                if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                    z19 = z12;
                    jc3Var4 = jc3Var3;
                    str46 = str27;
                    wv0Var5 = wv0Var3;
                    str47 = str42;
                    ceaVar4 = ceaVar3;
                    z20 = z18;
                    long j11 = j;
                    num25 = num13;
                    z21 = z10;
                    str48 = str43;
                    j4 = j11;
                    if (z19) {
                        rmgVar = rmg.L;
                    } else {
                        rmgVar = rmg.L;
                    }
                    j5 = j4;
                    rmgVar2 = rmgVar;
                    wh9 wh9Var9 = wh9.u;
                    ifaVar.v = str45;
                    ifaVar.w = str48;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str49 = str48;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var5;
                    ifaVar.J = str46;
                    ifaVar.K = ceaVar4;
                    ifaVar.L = rmgVar2;
                    ifaVar.M = z20;
                    ifaVar.N = z21;
                    ifaVar.O = i4;
                    ifaVar.P = z19;
                    wv0Var6 = wv0Var5;
                    z22 = z19;
                    ifaVar.Q = j5;
                    ifaVar.T = 6;
                    kfaVar = this;
                    objH = kfaVar.h(ifaVar, wh9Var9, str45);
                    jc3Var5 = jc3Var4;
                    if (objH == jc3Var5) {
                        return jc3Var5;
                    }
                    str50 = str45;
                    str51 = str46;
                    rmgVar3 = rmgVar2;
                    str52 = str49;
                    wv0Var7 = wv0Var6;
                    z23 = z21;
                    j6 = j5;
                    z24 = z22;
                    wh9 wh9Var10 = wh9.u;
                    if (ceaVar4 != null) {
                        strB2 = ceaVar4.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar3, wh9Var10, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                    jc3 jc3Var16 = jc3Var5;
                    str53 = str50;
                    str54 = str51;
                    ifaVar.v = str53;
                    ifaVar.w = str52;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str55 = str52;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var7;
                    ifaVar.J = str54;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z20;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z24;
                    ifaVar.Q = j6;
                    ifaVar.T = 7;
                    jc3Var6 = jc3Var16;
                    if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                        return jc3Var6;
                    }
                    str56 = str47;
                    num26 = num24;
                    str57 = str55;
                    wv0Var8 = wv0Var7;
                    z25 = z20;
                    str58 = str54;
                    num27 = num14;
                    num28 = num25;
                    z26 = z24;
                    if (num26 == null) {
                        ifaVar.v = null;
                        ifaVar.w = str57;
                        ifaVar.x = num27;
                        ifaVar.y = null;
                        ifaVar.z = str56;
                        ifaVar.A = num28;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = wv0Var8;
                        ifaVar.J = str58;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z25;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 8;
                        objK2 = ateVar3.k(str53, ifaVar);
                        if (objK2 == jc3Var6) {
                            return jc3Var6;
                        }
                        num31 = num28;
                        str62 = str56;
                        str63 = str57;
                        czeVar = (cze) objK2;
                        if (czeVar != null) {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = czeVar.z();
                        } else {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = null;
                        }
                    } else {
                        str59 = str56;
                        str60 = str57;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num28;
                        numZ = num26;
                    }
                    if (z23) {
                        ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                        ifaVar.v = null;
                        ifaVar.w = null;
                        ifaVar.x = null;
                        ifaVar.y = null;
                        ifaVar.z = null;
                        ifaVar.A = null;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = null;
                        ifaVar.J = null;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z27;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 9;
                        if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                            return jc3Var6;
                        }
                    }
                    return woiVar;
                }
                return jc3Var3;
            case 3:
                j2 = ifaVar.Q;
                boolean z33 = ifaVar.P;
                int i11 = ifaVar.O;
                z10 = ifaVar.N;
                boolean z34 = ifaVar.M;
                cea ceaVar8 = ifaVar.K;
                String str81 = ifaVar.J;
                wv0 wv0Var13 = ifaVar.I;
                String str82 = ifaVar.H;
                String str83 = ifaVar.G;
                Integer num42 = ifaVar.F;
                String str84 = ifaVar.E;
                Double d6 = ifaVar.D;
                Integer num43 = ifaVar.C;
                String str85 = ifaVar.B;
                Integer num44 = ifaVar.A;
                String str86 = ifaVar.z;
                Integer num45 = ifaVar.y;
                Integer num46 = ifaVar.x;
                String str87 = ifaVar.w;
                str37 = ifaVar.v;
                d26.N(obj4);
                str34 = str83;
                num21 = num42;
                str32 = str84;
                d3 = d6;
                num17 = num43;
                str30 = str85;
                num20 = num44;
                str33 = str86;
                num19 = num45;
                num18 = num46;
                str31 = str87;
                woiVar = woiVar;
                ateVar = ateVar3;
                z15 = z34;
                ceaVar3 = ceaVar8;
                str35 = str81;
                wv0Var3 = wv0Var13;
                i5 = i11;
                str36 = str82;
                z12 = z33;
                obj3 = obj4;
                jc3Var2 = jc3Var7;
                if (obj3 == null) {
                    if (xcg.X0(str31)) {
                        leg.X0(this.q.a, null, lra.p("saveShowNote: skipping Simkl stub seed for ", str37, " — blank title"), false);
                        str38 = str37;
                    } else {
                        str39 = str37;
                        jc3 jc3Var17 = jc3Var2;
                        j3 = j2;
                        num22 = num19;
                        str40 = str33;
                        num13 = num20;
                        z16 = z15;
                        List listN4 = bn1.N(new cze(str39, num19, str33, num20, str30, str31, num18, str32, false, z15, null, null, num21, null, 0, null, null, null, null, 0L, null, num17, d3, 0, str34, null, null, false, -738345855, 3));
                        ifaVar.v = str39;
                        ifaVar.w = str31;
                        ifaVar.x = num18;
                        ifaVar.y = num22;
                        ifaVar.z = str40;
                        ifaVar.A = num13;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = str36;
                        ifaVar.I = wv0Var3;
                        ifaVar.J = str35;
                        ifaVar.K = ceaVar3;
                        ifaVar.M = z16;
                        ifaVar.N = z10;
                        ifaVar.O = i5;
                        ifaVar.P = z12;
                        ifaVar.Q = j3;
                        ifaVar.T = 4;
                        ateVar2 = ateVar;
                        objU = ateVar2.u(listN4, ifaVar);
                        jc3Var3 = jc3Var17;
                        if (objU != jc3Var3) {
                            i6 = i5;
                            z17 = z16;
                            str41 = str39;
                            ateVar3 = ateVar2;
                            i4 = i6;
                            jc3Var = jc3Var3;
                            str26 = str40;
                            str27 = str35;
                            str25 = str36;
                            str9 = str31;
                            num14 = num18;
                            str28 = str41;
                            num15 = num22;
                            z11 = z17;
                            j = j3;
                            wh9Var = wh9.u;
                            ifaVar.v = str28;
                            ifaVar.w = str9;
                            ifaVar.x = num14;
                            ifaVar.y = num15;
                            ifaVar.z = str26;
                            ifaVar.A = num13;
                            str42 = str26;
                            ifaVar.B = null;
                            ifaVar.C = null;
                            ifaVar.D = null;
                            ifaVar.E = null;
                            ifaVar.F = null;
                            ifaVar.G = null;
                            ifaVar.H = null;
                            ifaVar.I = wv0Var3;
                            ifaVar.J = str27;
                            ifaVar.K = ceaVar3;
                            ifaVar.M = z11;
                            ifaVar.N = z10;
                            ifaVar.O = i4;
                            ifaVar.P = z12;
                            ifaVar.Q = j;
                            ifaVar.T = 5;
                            z18 = z11;
                            str43 = str9;
                            num23 = num15;
                            str44 = str28;
                            str45 = str44;
                            num24 = num23;
                            jc3Var3 = jc3Var;
                            if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                                z19 = z12;
                                jc3Var4 = jc3Var3;
                                str46 = str27;
                                wv0Var5 = wv0Var3;
                                str47 = str42;
                                ceaVar4 = ceaVar3;
                                z20 = z18;
                                long j12 = j;
                                num25 = num13;
                                z21 = z10;
                                str48 = str43;
                                j4 = j12;
                                if (z19) {
                                    rmgVar = rmg.L;
                                } else {
                                    rmgVar = rmg.L;
                                }
                                j5 = j4;
                                rmgVar2 = rmgVar;
                                wh9 wh9Var11 = wh9.u;
                                ifaVar.v = str45;
                                ifaVar.w = str48;
                                ifaVar.x = num14;
                                ifaVar.y = num24;
                                ifaVar.z = str47;
                                ifaVar.A = num25;
                                str49 = str48;
                                ifaVar.B = null;
                                ifaVar.C = null;
                                ifaVar.D = null;
                                ifaVar.E = null;
                                ifaVar.F = null;
                                ifaVar.G = null;
                                ifaVar.H = null;
                                ifaVar.I = wv0Var5;
                                ifaVar.J = str46;
                                ifaVar.K = ceaVar4;
                                ifaVar.L = rmgVar2;
                                ifaVar.M = z20;
                                ifaVar.N = z21;
                                ifaVar.O = i4;
                                ifaVar.P = z19;
                                wv0Var6 = wv0Var5;
                                z22 = z19;
                                ifaVar.Q = j5;
                                ifaVar.T = 6;
                                kfaVar = this;
                                objH = kfaVar.h(ifaVar, wh9Var11, str45);
                                jc3Var5 = jc3Var4;
                                if (objH == jc3Var5) {
                                    return jc3Var5;
                                }
                                str50 = str45;
                                str51 = str46;
                                rmgVar3 = rmgVar2;
                                str52 = str49;
                                wv0Var7 = wv0Var6;
                                z23 = z21;
                                j6 = j5;
                                z24 = z22;
                                wh9 wh9Var12 = wh9.u;
                                if (ceaVar4 != null) {
                                    strB2 = ceaVar4.b();
                                } else {
                                    strB2 = null;
                                }
                                vtgVar = new vtg(rmgVar3, wh9Var12, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                                jc3 jc3Var18 = jc3Var5;
                                str53 = str50;
                                str54 = str51;
                                ifaVar.v = str53;
                                ifaVar.w = str52;
                                ifaVar.x = num14;
                                ifaVar.y = num24;
                                ifaVar.z = str47;
                                ifaVar.A = num25;
                                str55 = str52;
                                ifaVar.B = null;
                                ifaVar.C = null;
                                ifaVar.D = null;
                                ifaVar.E = null;
                                ifaVar.F = null;
                                ifaVar.G = null;
                                ifaVar.H = null;
                                ifaVar.I = wv0Var7;
                                ifaVar.J = str54;
                                ifaVar.K = null;
                                ifaVar.L = null;
                                ifaVar.M = z20;
                                ifaVar.N = z23;
                                ifaVar.O = i4;
                                ifaVar.P = z24;
                                ifaVar.Q = j6;
                                ifaVar.T = 7;
                                jc3Var6 = jc3Var18;
                                if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                                    return jc3Var6;
                                }
                                str56 = str47;
                                num26 = num24;
                                str57 = str55;
                                wv0Var8 = wv0Var7;
                                z25 = z20;
                                str58 = str54;
                                num27 = num14;
                                num28 = num25;
                                z26 = z24;
                                if (num26 == null) {
                                    ifaVar.v = null;
                                    ifaVar.w = str57;
                                    ifaVar.x = num27;
                                    ifaVar.y = null;
                                    ifaVar.z = str56;
                                    ifaVar.A = num28;
                                    ifaVar.B = null;
                                    ifaVar.C = null;
                                    ifaVar.D = null;
                                    ifaVar.E = null;
                                    ifaVar.F = null;
                                    ifaVar.G = null;
                                    ifaVar.H = null;
                                    ifaVar.I = wv0Var8;
                                    ifaVar.J = str58;
                                    ifaVar.K = null;
                                    ifaVar.L = null;
                                    ifaVar.M = z25;
                                    ifaVar.N = z23;
                                    ifaVar.O = i4;
                                    ifaVar.P = z26;
                                    ifaVar.Q = j6;
                                    ifaVar.T = 8;
                                    objK2 = ateVar3.k(str53, ifaVar);
                                    if (objK2 == jc3Var6) {
                                        return jc3Var6;
                                    }
                                    num31 = num28;
                                    str62 = str56;
                                    str63 = str57;
                                    czeVar = (cze) objK2;
                                    if (czeVar != null) {
                                        str60 = str63;
                                        z27 = z25;
                                        num29 = num27;
                                        str61 = str58;
                                        wv0Var9 = wv0Var8;
                                        num30 = num31;
                                        str59 = str62;
                                        numZ = czeVar.z();
                                    } else {
                                        str60 = str63;
                                        z27 = z25;
                                        num29 = num27;
                                        str61 = str58;
                                        wv0Var9 = wv0Var8;
                                        num30 = num31;
                                        str59 = str62;
                                        numZ = null;
                                    }
                                } else {
                                    str59 = str56;
                                    str60 = str57;
                                    z27 = z25;
                                    num29 = num27;
                                    str61 = str58;
                                    wv0Var9 = wv0Var8;
                                    num30 = num28;
                                    numZ = num26;
                                }
                                if (z23) {
                                    ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                                    ifaVar.v = null;
                                    ifaVar.w = null;
                                    ifaVar.x = null;
                                    ifaVar.y = null;
                                    ifaVar.z = null;
                                    ifaVar.A = null;
                                    ifaVar.B = null;
                                    ifaVar.C = null;
                                    ifaVar.D = null;
                                    ifaVar.E = null;
                                    ifaVar.F = null;
                                    ifaVar.G = null;
                                    ifaVar.H = null;
                                    ifaVar.I = null;
                                    ifaVar.J = null;
                                    ifaVar.K = null;
                                    ifaVar.L = null;
                                    ifaVar.M = z27;
                                    ifaVar.N = z23;
                                    ifaVar.O = i4;
                                    ifaVar.P = z26;
                                    ifaVar.Q = j6;
                                    ifaVar.T = 9;
                                    if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                                        return jc3Var6;
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                    return jc3Var3;
                }
                str38 = str37;
                j3 = j2;
                jc3 jc3Var19 = jc3Var2;
                num13 = num20;
                ateVar3 = ateVar;
                z11 = z15;
                jc3Var = jc3Var19;
                str26 = str33;
                str27 = str35;
                str25 = str36;
                str9 = str31;
                num14 = num18;
                num15 = num19;
                str28 = str38;
                i4 = i5;
                j = j3;
                wh9Var = wh9.u;
                ifaVar.v = str28;
                ifaVar.w = str9;
                ifaVar.x = num14;
                ifaVar.y = num15;
                ifaVar.z = str26;
                ifaVar.A = num13;
                str42 = str26;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var3;
                ifaVar.J = str27;
                ifaVar.K = ceaVar3;
                ifaVar.M = z11;
                ifaVar.N = z10;
                ifaVar.O = i4;
                ifaVar.P = z12;
                ifaVar.Q = j;
                ifaVar.T = 5;
                z18 = z11;
                str43 = str9;
                num23 = num15;
                str44 = str28;
                str45 = str44;
                num24 = num23;
                jc3Var3 = jc3Var;
                if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                    z19 = z12;
                    jc3Var4 = jc3Var3;
                    str46 = str27;
                    wv0Var5 = wv0Var3;
                    str47 = str42;
                    ceaVar4 = ceaVar3;
                    z20 = z18;
                    long j13 = j;
                    num25 = num13;
                    z21 = z10;
                    str48 = str43;
                    j4 = j13;
                    if (z19) {
                        rmgVar = rmg.L;
                    } else {
                        rmgVar = rmg.L;
                    }
                    j5 = j4;
                    rmgVar2 = rmgVar;
                    wh9 wh9Var13 = wh9.u;
                    ifaVar.v = str45;
                    ifaVar.w = str48;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str49 = str48;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var5;
                    ifaVar.J = str46;
                    ifaVar.K = ceaVar4;
                    ifaVar.L = rmgVar2;
                    ifaVar.M = z20;
                    ifaVar.N = z21;
                    ifaVar.O = i4;
                    ifaVar.P = z19;
                    wv0Var6 = wv0Var5;
                    z22 = z19;
                    ifaVar.Q = j5;
                    ifaVar.T = 6;
                    kfaVar = this;
                    objH = kfaVar.h(ifaVar, wh9Var13, str45);
                    jc3Var5 = jc3Var4;
                    if (objH == jc3Var5) {
                        return jc3Var5;
                    }
                    str50 = str45;
                    str51 = str46;
                    rmgVar3 = rmgVar2;
                    str52 = str49;
                    wv0Var7 = wv0Var6;
                    z23 = z21;
                    j6 = j5;
                    z24 = z22;
                    wh9 wh9Var14 = wh9.u;
                    if (ceaVar4 != null) {
                        strB2 = ceaVar4.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar3, wh9Var14, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                    jc3 jc3Var110 = jc3Var5;
                    str53 = str50;
                    str54 = str51;
                    ifaVar.v = str53;
                    ifaVar.w = str52;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str55 = str52;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var7;
                    ifaVar.J = str54;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z20;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z24;
                    ifaVar.Q = j6;
                    ifaVar.T = 7;
                    jc3Var6 = jc3Var110;
                    if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                        return jc3Var6;
                    }
                    str56 = str47;
                    num26 = num24;
                    str57 = str55;
                    wv0Var8 = wv0Var7;
                    z25 = z20;
                    str58 = str54;
                    num27 = num14;
                    num28 = num25;
                    z26 = z24;
                    if (num26 == null) {
                        ifaVar.v = null;
                        ifaVar.w = str57;
                        ifaVar.x = num27;
                        ifaVar.y = null;
                        ifaVar.z = str56;
                        ifaVar.A = num28;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = wv0Var8;
                        ifaVar.J = str58;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z25;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 8;
                        objK2 = ateVar3.k(str53, ifaVar);
                        if (objK2 == jc3Var6) {
                            return jc3Var6;
                        }
                        num31 = num28;
                        str62 = str56;
                        str63 = str57;
                        czeVar = (cze) objK2;
                        if (czeVar != null) {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = czeVar.z();
                        } else {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = null;
                        }
                    } else {
                        str59 = str56;
                        str60 = str57;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num28;
                        numZ = num26;
                    }
                    if (z23) {
                        ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                        ifaVar.v = null;
                        ifaVar.w = null;
                        ifaVar.x = null;
                        ifaVar.y = null;
                        ifaVar.z = null;
                        ifaVar.A = null;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = null;
                        ifaVar.J = null;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z27;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 9;
                        if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                            return jc3Var6;
                        }
                    }
                    return woiVar;
                }
                return jc3Var3;
            case 4:
                long j14 = ifaVar.Q;
                boolean z35 = ifaVar.P;
                i6 = ifaVar.O;
                boolean z36 = ifaVar.N;
                boolean z37 = ifaVar.M;
                ceaVar3 = ifaVar.K;
                str35 = ifaVar.J;
                wv0Var3 = ifaVar.I;
                str36 = ifaVar.H;
                Integer num47 = ifaVar.A;
                String str88 = ifaVar.z;
                Integer num48 = ifaVar.y;
                Integer num49 = ifaVar.x;
                String str89 = ifaVar.w;
                str41 = ifaVar.v;
                d26.N(obj4);
                num13 = num47;
                num18 = num49;
                str31 = str89;
                j3 = j14;
                woiVar = woiVar;
                ateVar2 = ateVar3;
                z17 = z37;
                z12 = z35;
                str40 = str88;
                num22 = num48;
                z10 = z36;
                jc3Var3 = jc3Var7;
                ateVar3 = ateVar2;
                i4 = i6;
                jc3Var = jc3Var3;
                str26 = str40;
                str27 = str35;
                str25 = str36;
                str9 = str31;
                num14 = num18;
                str28 = str41;
                num15 = num22;
                z11 = z17;
                j = j3;
                wh9Var = wh9.u;
                ifaVar.v = str28;
                ifaVar.w = str9;
                ifaVar.x = num14;
                ifaVar.y = num15;
                ifaVar.z = str26;
                ifaVar.A = num13;
                str42 = str26;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var3;
                ifaVar.J = str27;
                ifaVar.K = ceaVar3;
                ifaVar.M = z11;
                ifaVar.N = z10;
                ifaVar.O = i4;
                ifaVar.P = z12;
                ifaVar.Q = j;
                ifaVar.T = 5;
                z18 = z11;
                str43 = str9;
                num23 = num15;
                str44 = str28;
                str45 = str44;
                num24 = num23;
                jc3Var3 = jc3Var;
                if (this.l.q(str44, wh9Var, str25, num23, str43, ifaVar) != jc3Var3) {
                    z19 = z12;
                    jc3Var4 = jc3Var3;
                    str46 = str27;
                    wv0Var5 = wv0Var3;
                    str47 = str42;
                    ceaVar4 = ceaVar3;
                    z20 = z18;
                    long j15 = j;
                    num25 = num13;
                    z21 = z10;
                    str48 = str43;
                    j4 = j15;
                    if (z19) {
                        rmgVar = rmg.L;
                    } else {
                        rmgVar = rmg.L;
                    }
                    j5 = j4;
                    rmgVar2 = rmgVar;
                    wh9 wh9Var15 = wh9.u;
                    ifaVar.v = str45;
                    ifaVar.w = str48;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str49 = str48;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var5;
                    ifaVar.J = str46;
                    ifaVar.K = ceaVar4;
                    ifaVar.L = rmgVar2;
                    ifaVar.M = z20;
                    ifaVar.N = z21;
                    ifaVar.O = i4;
                    ifaVar.P = z19;
                    wv0Var6 = wv0Var5;
                    z22 = z19;
                    ifaVar.Q = j5;
                    ifaVar.T = 6;
                    kfaVar = this;
                    objH = kfaVar.h(ifaVar, wh9Var15, str45);
                    jc3Var5 = jc3Var4;
                    if (objH == jc3Var5) {
                        return jc3Var5;
                    }
                    str50 = str45;
                    str51 = str46;
                    rmgVar3 = rmgVar2;
                    str52 = str49;
                    wv0Var7 = wv0Var6;
                    z23 = z21;
                    j6 = j5;
                    z24 = z22;
                    wh9 wh9Var16 = wh9.u;
                    if (ceaVar4 != null) {
                        strB2 = ceaVar4.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar3, wh9Var16, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                    jc3 jc3Var111 = jc3Var5;
                    str53 = str50;
                    str54 = str51;
                    ifaVar.v = str53;
                    ifaVar.w = str52;
                    ifaVar.x = num14;
                    ifaVar.y = num24;
                    ifaVar.z = str47;
                    ifaVar.A = num25;
                    str55 = str52;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var7;
                    ifaVar.J = str54;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z20;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z24;
                    ifaVar.Q = j6;
                    ifaVar.T = 7;
                    jc3Var6 = jc3Var111;
                    if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                        return jc3Var6;
                    }
                    str56 = str47;
                    num26 = num24;
                    str57 = str55;
                    wv0Var8 = wv0Var7;
                    z25 = z20;
                    str58 = str54;
                    num27 = num14;
                    num28 = num25;
                    z26 = z24;
                    if (num26 == null) {
                        ifaVar.v = null;
                        ifaVar.w = str57;
                        ifaVar.x = num27;
                        ifaVar.y = null;
                        ifaVar.z = str56;
                        ifaVar.A = num28;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = wv0Var8;
                        ifaVar.J = str58;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z25;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 8;
                        objK2 = ateVar3.k(str53, ifaVar);
                        if (objK2 == jc3Var6) {
                            return jc3Var6;
                        }
                        num31 = num28;
                        str62 = str56;
                        str63 = str57;
                        czeVar = (cze) objK2;
                        if (czeVar != null) {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = czeVar.z();
                        } else {
                            str60 = str63;
                            z27 = z25;
                            num29 = num27;
                            str61 = str58;
                            wv0Var9 = wv0Var8;
                            num30 = num31;
                            str59 = str62;
                            numZ = null;
                        }
                    } else {
                        str59 = str56;
                        str60 = str57;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num28;
                        numZ = num26;
                    }
                    if (z23) {
                        ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                        ifaVar.v = null;
                        ifaVar.w = null;
                        ifaVar.x = null;
                        ifaVar.y = null;
                        ifaVar.z = null;
                        ifaVar.A = null;
                        ifaVar.B = null;
                        ifaVar.C = null;
                        ifaVar.D = null;
                        ifaVar.E = null;
                        ifaVar.F = null;
                        ifaVar.G = null;
                        ifaVar.H = null;
                        ifaVar.I = null;
                        ifaVar.J = null;
                        ifaVar.K = null;
                        ifaVar.L = null;
                        ifaVar.M = z27;
                        ifaVar.N = z23;
                        ifaVar.O = i4;
                        ifaVar.P = z26;
                        ifaVar.Q = j6;
                        ifaVar.T = 9;
                        if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                            return jc3Var6;
                        }
                    }
                    return woiVar;
                }
                return jc3Var3;
            case 5:
                long j16 = ifaVar.Q;
                boolean z38 = ifaVar.P;
                int i12 = ifaVar.O;
                boolean z39 = ifaVar.N;
                boolean z40 = ifaVar.M;
                cea ceaVar9 = ifaVar.K;
                String str90 = ifaVar.J;
                wv0 wv0Var14 = ifaVar.I;
                Integer num50 = ifaVar.A;
                String str91 = ifaVar.z;
                Integer num51 = ifaVar.y;
                Integer num52 = ifaVar.x;
                String str92 = ifaVar.w;
                String str93 = ifaVar.v;
                d26.N(obj4);
                str48 = str92;
                woiVar = woiVar;
                z21 = z39;
                ateVar3 = ateVar3;
                jc3Var4 = jc3Var7;
                str46 = str90;
                wv0Var5 = wv0Var14;
                num24 = num51;
                i4 = i12;
                ceaVar4 = ceaVar9;
                str45 = str93;
                z20 = z40;
                z19 = z38;
                j4 = j16;
                num25 = num50;
                str47 = str91;
                num14 = num52;
                if (z19) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                j5 = j4;
                rmgVar2 = rmgVar;
                wh9 wh9Var17 = wh9.u;
                ifaVar.v = str45;
                ifaVar.w = str48;
                ifaVar.x = num14;
                ifaVar.y = num24;
                ifaVar.z = str47;
                ifaVar.A = num25;
                str49 = str48;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var5;
                ifaVar.J = str46;
                ifaVar.K = ceaVar4;
                ifaVar.L = rmgVar2;
                ifaVar.M = z20;
                ifaVar.N = z21;
                ifaVar.O = i4;
                ifaVar.P = z19;
                wv0Var6 = wv0Var5;
                z22 = z19;
                ifaVar.Q = j5;
                ifaVar.T = 6;
                kfaVar = this;
                objH = kfaVar.h(ifaVar, wh9Var17, str45);
                jc3Var5 = jc3Var4;
                if (objH == jc3Var5) {
                    return jc3Var5;
                }
                str50 = str45;
                str51 = str46;
                rmgVar3 = rmgVar2;
                str52 = str49;
                wv0Var7 = wv0Var6;
                z23 = z21;
                j6 = j5;
                z24 = z22;
                wh9 wh9Var18 = wh9.u;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var18, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                jc3 jc3Var112 = jc3Var5;
                str53 = str50;
                str54 = str51;
                ifaVar.v = str53;
                ifaVar.w = str52;
                ifaVar.x = num14;
                ifaVar.y = num24;
                ifaVar.z = str47;
                ifaVar.A = num25;
                str55 = str52;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var7;
                ifaVar.J = str54;
                ifaVar.K = null;
                ifaVar.L = null;
                ifaVar.M = z20;
                ifaVar.N = z23;
                ifaVar.O = i4;
                ifaVar.P = z24;
                ifaVar.Q = j6;
                ifaVar.T = 7;
                jc3Var6 = jc3Var112;
                if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                    return jc3Var6;
                }
                str56 = str47;
                num26 = num24;
                str57 = str55;
                wv0Var8 = wv0Var7;
                z25 = z20;
                str58 = str54;
                num27 = num14;
                num28 = num25;
                z26 = z24;
                if (num26 == null) {
                    ifaVar.v = null;
                    ifaVar.w = str57;
                    ifaVar.x = num27;
                    ifaVar.y = null;
                    ifaVar.z = str56;
                    ifaVar.A = num28;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var8;
                    ifaVar.J = str58;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z25;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 8;
                    objK2 = ateVar3.k(str53, ifaVar);
                    if (objK2 == jc3Var6) {
                        return jc3Var6;
                    }
                    num31 = num28;
                    str62 = str56;
                    str63 = str57;
                    czeVar = (cze) objK2;
                    if (czeVar != null) {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = czeVar.z();
                    } else {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = null;
                    }
                } else {
                    str59 = str56;
                    str60 = str57;
                    z27 = z25;
                    num29 = num27;
                    str61 = str58;
                    wv0Var9 = wv0Var8;
                    num30 = num28;
                    numZ = num26;
                }
                if (z23) {
                    ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                    ifaVar.v = null;
                    ifaVar.w = null;
                    ifaVar.x = null;
                    ifaVar.y = null;
                    ifaVar.z = null;
                    ifaVar.A = null;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = null;
                    ifaVar.J = null;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z27;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 9;
                    if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                        return jc3Var6;
                    }
                }
                return woiVar;
            case 6:
                long j17 = ifaVar.Q;
                boolean z41 = ifaVar.P;
                int i13 = ifaVar.O;
                z23 = ifaVar.N;
                boolean z42 = ifaVar.M;
                rmg rmgVar4 = ifaVar.L;
                cea ceaVar10 = ifaVar.K;
                String str94 = ifaVar.J;
                wv0 wv0Var15 = ifaVar.I;
                z22 = z41;
                Integer num53 = ifaVar.A;
                String str95 = ifaVar.z;
                Integer num54 = ifaVar.y;
                Integer num55 = ifaVar.x;
                String str96 = ifaVar.w;
                String str97 = ifaVar.v;
                d26.N(obj4);
                str50 = str97;
                woiVar = woiVar;
                ateVar3 = ateVar3;
                rmgVar3 = rmgVar4;
                str51 = str94;
                wv0Var7 = wv0Var15;
                num14 = num55;
                str52 = str96;
                z20 = z42;
                jc3Var5 = jc3Var7;
                ceaVar4 = ceaVar10;
                num24 = num54;
                i4 = i13;
                j6 = j17;
                num25 = num53;
                str47 = str95;
                z24 = z22;
                wh9 wh9Var19 = wh9.u;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var19, str50, null, null, String.valueOf(j6), null, null, null, 0L, null, str51, strB2, null, false, 212913);
                jc3 jc3Var113 = jc3Var5;
                str53 = str50;
                str54 = str51;
                ifaVar.v = str53;
                ifaVar.w = str52;
                ifaVar.x = num14;
                ifaVar.y = num24;
                ifaVar.z = str47;
                ifaVar.A = num25;
                str55 = str52;
                ifaVar.B = null;
                ifaVar.C = null;
                ifaVar.D = null;
                ifaVar.E = null;
                ifaVar.F = null;
                ifaVar.G = null;
                ifaVar.H = null;
                ifaVar.I = wv0Var7;
                ifaVar.J = str54;
                ifaVar.K = null;
                ifaVar.L = null;
                ifaVar.M = z20;
                ifaVar.N = z23;
                ifaVar.O = i4;
                ifaVar.P = z24;
                ifaVar.Q = j6;
                ifaVar.T = 7;
                jc3Var6 = jc3Var113;
                if (kfaVar.i.b(wv0Var7, vtgVar, ifaVar) != jc3Var6) {
                    return jc3Var6;
                }
                str56 = str47;
                num26 = num24;
                str57 = str55;
                wv0Var8 = wv0Var7;
                z25 = z20;
                str58 = str54;
                num27 = num14;
                num28 = num25;
                z26 = z24;
                if (num26 == null) {
                    ifaVar.v = null;
                    ifaVar.w = str57;
                    ifaVar.x = num27;
                    ifaVar.y = null;
                    ifaVar.z = str56;
                    ifaVar.A = num28;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var8;
                    ifaVar.J = str58;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z25;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 8;
                    objK2 = ateVar3.k(str53, ifaVar);
                    if (objK2 == jc3Var6) {
                        return jc3Var6;
                    }
                    num31 = num28;
                    str62 = str56;
                    str63 = str57;
                    czeVar = (cze) objK2;
                    if (czeVar != null) {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = czeVar.z();
                    } else {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = null;
                    }
                } else {
                    str59 = str56;
                    str60 = str57;
                    z27 = z25;
                    num29 = num27;
                    str61 = str58;
                    wv0Var9 = wv0Var8;
                    num30 = num28;
                    numZ = num26;
                }
                if (z23) {
                    ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                    ifaVar.v = null;
                    ifaVar.w = null;
                    ifaVar.x = null;
                    ifaVar.y = null;
                    ifaVar.z = null;
                    ifaVar.A = null;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = null;
                    ifaVar.J = null;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z27;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 9;
                    if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                        return jc3Var6;
                    }
                }
                return woiVar;
            case 7:
                long j18 = ifaVar.Q;
                boolean z43 = ifaVar.P;
                int i14 = ifaVar.O;
                z23 = ifaVar.N;
                boolean z44 = ifaVar.M;
                str58 = ifaVar.J;
                wv0Var8 = ifaVar.I;
                Integer num56 = ifaVar.A;
                String str98 = ifaVar.z;
                Integer num57 = ifaVar.y;
                Integer num58 = ifaVar.x;
                String str99 = ifaVar.w;
                String str100 = ifaVar.v;
                d26.N(obj4);
                str53 = str100;
                str56 = str98;
                num28 = num56;
                woiVar = woiVar;
                ateVar3 = ateVar3;
                z25 = z44;
                jc3Var6 = jc3Var7;
                num27 = num58;
                i4 = i14;
                j6 = j18;
                z26 = z43;
                num26 = num57;
                str57 = str99;
                if (num26 == null) {
                    ifaVar.v = null;
                    ifaVar.w = str57;
                    ifaVar.x = num27;
                    ifaVar.y = null;
                    ifaVar.z = str56;
                    ifaVar.A = num28;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = wv0Var8;
                    ifaVar.J = str58;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z25;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 8;
                    objK2 = ateVar3.k(str53, ifaVar);
                    if (objK2 == jc3Var6) {
                        return jc3Var6;
                    }
                    num31 = num28;
                    str62 = str56;
                    str63 = str57;
                    czeVar = (cze) objK2;
                    if (czeVar != null) {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = czeVar.z();
                    } else {
                        str60 = str63;
                        z27 = z25;
                        num29 = num27;
                        str61 = str58;
                        wv0Var9 = wv0Var8;
                        num30 = num31;
                        str59 = str62;
                        numZ = null;
                    }
                } else {
                    str59 = str56;
                    str60 = str57;
                    z27 = z25;
                    num29 = num27;
                    str61 = str58;
                    wv0Var9 = wv0Var8;
                    num30 = num28;
                    numZ = num26;
                }
                if (z23) {
                    ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                    ifaVar.v = null;
                    ifaVar.w = null;
                    ifaVar.x = null;
                    ifaVar.y = null;
                    ifaVar.z = null;
                    ifaVar.A = null;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = null;
                    ifaVar.J = null;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z27;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 9;
                    if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                        return jc3Var6;
                    }
                }
                return woiVar;
            case 8:
                long j19 = ifaVar.Q;
                boolean z45 = ifaVar.P;
                int i15 = ifaVar.O;
                z23 = ifaVar.N;
                z25 = ifaVar.M;
                str58 = ifaVar.J;
                wv0Var8 = ifaVar.I;
                num31 = ifaVar.A;
                str62 = ifaVar.z;
                num27 = ifaVar.x;
                str63 = ifaVar.w;
                d26.N(obj4);
                objK2 = obj4;
                woiVar = woiVar;
                jc3Var6 = jc3Var7;
                i4 = i15;
                j6 = j19;
                z26 = z45;
                czeVar = (cze) objK2;
                if (czeVar != null) {
                    str60 = str63;
                    z27 = z25;
                    num29 = num27;
                    str61 = str58;
                    wv0Var9 = wv0Var8;
                    num30 = num31;
                    str59 = str62;
                    numZ = czeVar.z();
                } else {
                    str60 = str63;
                    z27 = z25;
                    num29 = num27;
                    str61 = str58;
                    wv0Var9 = wv0Var8;
                    num30 = num31;
                    str59 = str62;
                    numZ = null;
                }
                if (z23) {
                    ym9Var = new ym9(bn9.A, wv0Var9, false, numZ.intValue(), str60, num29, str59, num30, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str61, z27, 5242624);
                    ifaVar.v = null;
                    ifaVar.w = null;
                    ifaVar.x = null;
                    ifaVar.y = null;
                    ifaVar.z = null;
                    ifaVar.A = null;
                    ifaVar.B = null;
                    ifaVar.C = null;
                    ifaVar.D = null;
                    ifaVar.E = null;
                    ifaVar.F = null;
                    ifaVar.G = null;
                    ifaVar.H = null;
                    ifaVar.I = null;
                    ifaVar.J = null;
                    ifaVar.K = null;
                    ifaVar.L = null;
                    ifaVar.M = z27;
                    ifaVar.N = z23;
                    ifaVar.O = i4;
                    ifaVar.P = z26;
                    ifaVar.Q = j6;
                    ifaVar.T = 9;
                    if (this.n.a(ym9Var, ifaVar) == jc3Var6) {
                        return jc3Var6;
                    }
                }
                return woiVar;
            case 9:
                d26.N(obj4);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x024a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0280 A[Catch: all -> 0x02ad, TryCatch #0 {all -> 0x02ad, blocks: (B:14:0x0034, B:125:0x0256, B:127:0x0280, B:129:0x0289), top: B:139:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0287  */
    /* JADX WARN: Code duplicated, block: B:142:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[LOOP:0: B:121:0x0244->B:144:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x02a8 -> B:132:0x02ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:134:0x02ae -> B:135:0x02b3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object E(java.util.ArrayList r32, defpackage.la3 r33) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.E(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #0 {all -> 0x00f7, blocks: (B:40:0x00d4, B:42:0x00d8, B:18:0x0043), top: B:60:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5 A[PHI: r1 r8 r9
      0x00f5: PHI (r1v22 java.lang.String) = (r1v16 java.lang.String), (r1v24 java.lang.String) binds: [B:41:0x00d6, B:46:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r8v18 java.util.Iterator) = (r8v12 java.util.Iterator), (r8v20 java.util.Iterator) binds: [B:41:0x00d6, B:46:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r9v9 w73) = (r9v6 w73), (r9v10 w73) binds: [B:41:0x00d6, B:46:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d6 -> B:47:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ef -> B:46:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.ArrayList r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.a(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc A[PHI: r11
      0x00fc: PHI (r11v11 java.util.ArrayList) = (r11v8 java.util.ArrayList), (r11v12 java.util.ArrayList), (r11v12 java.util.ArrayList) binds: [B:48:0x00d3, B:60:0x00f5, B:61:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
    
        if (r0 != r10) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0106, code lost:
    
        if (a(r11, r3) == r10) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.util.ArrayList r17, java.util.ArrayList r18, java.util.ArrayList r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.b(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(wh9 wh9Var, String str, Integer num, Integer num2, String str2, la3 la3Var) {
        mea meaVar;
        int iIntValue;
        String str3;
        String str4;
        if (la3Var instanceof mea) {
            meaVar = (mea) la3Var;
            int i = meaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                meaVar.y = i - Integer.MIN_VALUE;
            } else {
                meaVar = new mea(this, la3Var);
            }
        } else {
            meaVar = new mea(this, la3Var);
        }
        Object obj = meaVar.w;
        int i2 = meaVar.y;
        if (i2 != 0) {
            if (i2 == 1) {
                String str5 = meaVar.v;
                d26.N(obj);
                str3 = str5;
                return new nfa(str3, (iea) null, (iea) null, new qfa(new vyh(((Number) obj).intValue())), (fea) null, (iea) null, 54);
            }
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str6 = meaVar.v;
            d26.N(obj);
            str4 = str6;
            return new nfa(str4, (iea) null, (iea) null, (qfa) null, new fea(new vyh(((Number) obj).intValue())), (iea) null, 46);
        }
        d26.N(obj);
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal == 0) {
            return new nfa(str2, new iea(new vyh(ul8.c0(str))), (iea) null, (qfa) null, (fea) null, (iea) null, 60);
        }
        if (iOrdinal == 1) {
            return new nfa(str2, (iea) null, new iea(new vyh(ul8.c0(str))), (qfa) null, (fea) null, (iea) null, 58);
        }
        Object obj2 = jc3.q;
        if (iOrdinal == 2) {
            iIntValue = num != null ? num.intValue() : 0;
            meaVar.v = str2;
            meaVar.y = 1;
            Object objQ = q(iIntValue, meaVar, str);
            if (objQ != obj2) {
                str3 = str2;
                obj = objQ;
                return new nfa(str3, (iea) null, (iea) null, new qfa(new vyh(((Number) obj).intValue())), (fea) null, (iea) null, 54);
            }
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal == 6) {
                    return new nfa(str2, (iea) null, (iea) null, (qfa) null, (fea) null, new iea(new vyh(ul8.c0(str))), 30);
                }
                w46.s("Unsupported media type for notes: ", wh9Var);
                return null;
            }
            int iIntValue2 = num != null ? num.intValue() : 0;
            iIntValue = num2 != null ? num2.intValue() : 0;
            meaVar.v = str2;
            meaVar.y = 2;
            Object objO = o(iIntValue2, iIntValue, meaVar, str);
            if (objO != obj2) {
                str4 = str2;
                obj = objO;
                return new nfa(str4, (iea) null, (iea) null, (qfa) null, new fea(new vyh(((Number) obj).intValue())), (iea) null, 46);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006f A[PHI: r1 r2 r3 r5 r13 r14
      0x006f: PHI (r1v7 boolean) = (r1v5 boolean), (r1v8 boolean) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r2v9 boolean) = (r2v7 boolean), (r2v10 boolean) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r3v6 int) = (r3v4 int), (r3v7 int) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r5v13 int) = (r5v11 int), (r5v14 int) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r13v9 cea) = (r13v6 cea), (r13v11 cea) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r14v10 java.lang.String) = (r14v8 java.lang.String), (r14v13 java.lang.String) binds: [B:40:0x0101, B:17:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x014f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0152  */
    /* JADX WARN: Code duplicated, block: B:49:0x016d A[PHI: r1 r2 r3 r5 r8 r13
      0x016d: PHI (r1v9 boolean) = (r1v4 boolean), (r1v7 boolean), (r1v10 boolean) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r2v11 boolean) = (r2v6 boolean), (r2v9 boolean), (r2v12 boolean) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r3v8 int) = (r3v3 int), (r3v6 int), (r3v13 int) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r5v15 int) = (r5v10 int), (r5v13 int), (r5v17 int) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r8v5 cea) = (r8v2 cea), (r8v4 cea), (r8v7 cea) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r13v12 java.lang.String) = (r13v5 java.lang.String), (r13v10 java.lang.String), (r13v14 java.lang.String) binds: [B:48:0x016b, B:44:0x014f, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0196  */
    /* JADX WARN: Code duplicated, block: B:53:0x0199  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object d(String str, int i, int i2, boolean z, boolean z2, la3 la3Var) {
        nea neaVar;
        boolean z3;
        Object obj;
        String str2;
        boolean z4;
        cea ceaVar;
        cea ceaVar2;
        int i3;
        boolean z5;
        String str3;
        cea ceaVar3;
        String str4;
        vtg vtgVar;
        String str5;
        int i4;
        int i5;
        Object objM0;
        cea ceaVar4;
        String str6;
        int i6;
        int i7;
        Integer num;
        int i8 = i;
        int i9 = i2;
        if (la3Var instanceof nea) {
            neaVar = (nea) la3Var;
            int i10 = neaVar.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                neaVar.D = i10 - Integer.MIN_VALUE;
            } else {
                neaVar = new nea(this, la3Var);
            }
        } else {
            neaVar = new nea(this, la3Var);
        }
        nea neaVar2 = neaVar;
        Object obj2 = neaVar2.B;
        int i11 = neaVar2.D;
        wv0 wv0Var = this.a;
        Object obj3 = woi.a;
        Object obj4 = jc3.q;
        switch (i11) {
            case 0:
                d26.N(obj2);
                neaVar2.v = str;
                neaVar2.x = i8;
                neaVar2.y = i9;
                z3 = z;
                neaVar2.z = z3;
                neaVar2.A = z2;
                neaVar2.D = 1;
                Object objN = n(i8, i9, neaVar2, str);
                if (objN != obj4) {
                    obj = objN;
                    str2 = str;
                    z4 = z2;
                    ceaVar = (cea) obj;
                    if (z3 || ceaVar == null) {
                        ceaVar2 = ceaVar;
                        i3 = i8;
                        z5 = z3;
                        neaVar2.v = str2;
                        neaVar2.w = ceaVar2;
                        neaVar2.x = i3;
                        neaVar2.y = i9;
                        neaVar2.z = z5;
                        neaVar2.A = z4;
                        neaVar2.D = 5;
                        if (g(i3, i9, neaVar2, str2) != obj4) {
                            str5 = str2;
                            vh9 vh9Var = wh9.Companion;
                            neaVar2.v = str5;
                            neaVar2.w = ceaVar2;
                            neaVar2.x = i3;
                            neaVar2.y = i9;
                            neaVar2.z = z5;
                            neaVar2.A = z4;
                            neaVar2.D = 6;
                            aea aeaVar = this.b;
                            i4 = i9;
                            i5 = i3;
                            objM0 = leg.M0(neaVar2, new wda(aeaVar, str5, i5, i4, null, (byte) 0), aeaVar.a, false, true);
                            if (objM0 != obj4) {
                                objM0 = obj3;
                            }
                            if (objM0 != obj4) {
                                ceaVar4 = ceaVar2;
                                str6 = str5;
                                i6 = i5;
                                i7 = i4;
                                if (z4 && ceaVar4 != null) {
                                    num = new Integer(i7);
                                    neaVar2.v = null;
                                    neaVar2.w = null;
                                    neaVar2.x = i6;
                                    neaVar2.y = i7;
                                    neaVar2.z = z5;
                                    neaVar2.A = z4;
                                    neaVar2.D = 7;
                                    if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                                    }
                                }
                                return obj3;
                            }
                        }
                    } else {
                        neaVar2.v = str2;
                        neaVar2.w = ceaVar;
                        neaVar2.x = i8;
                        neaVar2.y = i9;
                        neaVar2.z = z3;
                        neaVar2.A = z4;
                        neaVar2.D = 2;
                        Object objValueOf = Boolean.valueOf(ceaVar.b() != null || wv0Var == wv0.x);
                        if (objValueOf != obj4) {
                            i3 = i8;
                            z5 = z3;
                            obj2 = objValueOf;
                            str3 = str2;
                            ceaVar3 = ceaVar;
                            if (((Boolean) obj2).booleanValue()) {
                                neaVar2.v = str3;
                                neaVar2.w = ceaVar3;
                                neaVar2.x = i3;
                                neaVar2.y = i9;
                                neaVar2.z = z5;
                                neaVar2.A = z4;
                                neaVar2.D = 3;
                                if (g(i3, i9, neaVar2, str3) != obj4) {
                                    str4 = str3;
                                    vtgVar = new vtg(rmg.N, wh9.w, str4, new Integer(i3), new Integer(i9), null, null, null, null, 0L, null, null, ceaVar3.b(), null, false, 229313);
                                    neaVar2.v = str4;
                                    neaVar2.w = ceaVar3;
                                    neaVar2.x = i3;
                                    neaVar2.y = i9;
                                    neaVar2.z = z5;
                                    neaVar2.A = z4;
                                    neaVar2.D = 4;
                                    if (this.i.b(wv0Var, vtgVar, neaVar2) != obj4) {
                                        ceaVar2 = ceaVar3;
                                        str2 = str4;
                                        str5 = str2;
                                        vh9 vh9Var2 = wh9.Companion;
                                        neaVar2.v = str5;
                                        neaVar2.w = ceaVar2;
                                        neaVar2.x = i3;
                                        neaVar2.y = i9;
                                        neaVar2.z = z5;
                                        neaVar2.A = z4;
                                        neaVar2.D = 6;
                                        aea aeaVar2 = this.b;
                                        i4 = i9;
                                        i5 = i3;
                                        objM0 = leg.M0(neaVar2, new wda(aeaVar2, str5, i5, i4, null, (byte) 0), aeaVar2.a, false, true);
                                        if (objM0 != obj4) {
                                            objM0 = obj3;
                                        }
                                        if (objM0 != obj4) {
                                            ceaVar4 = ceaVar2;
                                            str6 = str5;
                                            i6 = i5;
                                            i7 = i4;
                                            if (z4) {
                                                num = new Integer(i7);
                                                neaVar2.v = null;
                                                neaVar2.w = null;
                                                neaVar2.x = i6;
                                                neaVar2.y = i7;
                                                neaVar2.z = z5;
                                                neaVar2.A = z4;
                                                neaVar2.D = 7;
                                                if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                                                }
                                            }
                                            return obj3;
                                        }
                                    }
                                }
                            } else {
                                ceaVar2 = ceaVar3;
                                str2 = str3;
                                neaVar2.v = str2;
                                neaVar2.w = ceaVar2;
                                neaVar2.x = i3;
                                neaVar2.y = i9;
                                neaVar2.z = z5;
                                neaVar2.A = z4;
                                neaVar2.D = 5;
                                if (g(i3, i9, neaVar2, str2) != obj4) {
                                    str5 = str2;
                                    vh9 vh9Var3 = wh9.Companion;
                                    neaVar2.v = str5;
                                    neaVar2.w = ceaVar2;
                                    neaVar2.x = i3;
                                    neaVar2.y = i9;
                                    neaVar2.z = z5;
                                    neaVar2.A = z4;
                                    neaVar2.D = 6;
                                    aea aeaVar3 = this.b;
                                    i4 = i9;
                                    i5 = i3;
                                    objM0 = leg.M0(neaVar2, new wda(aeaVar3, str5, i5, i4, null, (byte) 0), aeaVar3.a, false, true);
                                    if (objM0 != obj4) {
                                        objM0 = obj3;
                                    }
                                    if (objM0 != obj4) {
                                        ceaVar4 = ceaVar2;
                                        str6 = str5;
                                        i6 = i5;
                                        i7 = i4;
                                        if (z4) {
                                            num = new Integer(i7);
                                            neaVar2.v = null;
                                            neaVar2.w = null;
                                            neaVar2.x = i6;
                                            neaVar2.y = i7;
                                            neaVar2.z = z5;
                                            neaVar2.A = z4;
                                            neaVar2.D = 7;
                                            if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                                            }
                                        }
                                        return obj3;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj4;
            case 1:
                z4 = neaVar2.A;
                boolean z6 = neaVar2.z;
                i9 = neaVar2.y;
                int i12 = neaVar2.x;
                str2 = neaVar2.v;
                d26.N(obj2);
                obj = obj2;
                z3 = z6;
                i8 = i12;
                ceaVar = (cea) obj;
                if (z3) {
                }
                ceaVar2 = ceaVar;
                i3 = i8;
                z5 = z3;
                neaVar2.v = str2;
                neaVar2.w = ceaVar2;
                neaVar2.x = i3;
                neaVar2.y = i9;
                neaVar2.z = z5;
                neaVar2.A = z4;
                neaVar2.D = 5;
                if (g(i3, i9, neaVar2, str2) != obj4) {
                    str5 = str2;
                    vh9 vh9Var4 = wh9.Companion;
                    neaVar2.v = str5;
                    neaVar2.w = ceaVar2;
                    neaVar2.x = i3;
                    neaVar2.y = i9;
                    neaVar2.z = z5;
                    neaVar2.A = z4;
                    neaVar2.D = 6;
                    aea aeaVar4 = this.b;
                    i4 = i9;
                    i5 = i3;
                    objM0 = leg.M0(neaVar2, new wda(aeaVar4, str5, i5, i4, null, (byte) 0), aeaVar4.a, false, true);
                    if (objM0 != obj4) {
                        objM0 = obj3;
                    }
                    if (objM0 != obj4) {
                        ceaVar4 = ceaVar2;
                        str6 = str5;
                        i6 = i5;
                        i7 = i4;
                        if (z4) {
                            num = new Integer(i7);
                            neaVar2.v = null;
                            neaVar2.w = null;
                            neaVar2.x = i6;
                            neaVar2.y = i7;
                            neaVar2.z = z5;
                            neaVar2.A = z4;
                            neaVar2.D = 7;
                            if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                            }
                        }
                        return obj3;
                    }
                }
                return obj4;
            case 2:
                z4 = neaVar2.A;
                z5 = neaVar2.z;
                i9 = neaVar2.y;
                i3 = neaVar2.x;
                ceaVar3 = neaVar2.w;
                str3 = neaVar2.v;
                d26.N(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    neaVar2.v = str3;
                    neaVar2.w = ceaVar3;
                    neaVar2.x = i3;
                    neaVar2.y = i9;
                    neaVar2.z = z5;
                    neaVar2.A = z4;
                    neaVar2.D = 3;
                    if (g(i3, i9, neaVar2, str3) != obj4) {
                        str4 = str3;
                        vtgVar = new vtg(rmg.N, wh9.w, str4, new Integer(i3), new Integer(i9), null, null, null, null, 0L, null, null, ceaVar3.b(), null, false, 229313);
                        neaVar2.v = str4;
                        neaVar2.w = ceaVar3;
                        neaVar2.x = i3;
                        neaVar2.y = i9;
                        neaVar2.z = z5;
                        neaVar2.A = z4;
                        neaVar2.D = 4;
                        if (this.i.b(wv0Var, vtgVar, neaVar2) != obj4) {
                            ceaVar2 = ceaVar3;
                            str2 = str4;
                            str5 = str2;
                            vh9 vh9Var5 = wh9.Companion;
                            neaVar2.v = str5;
                            neaVar2.w = ceaVar2;
                            neaVar2.x = i3;
                            neaVar2.y = i9;
                            neaVar2.z = z5;
                            neaVar2.A = z4;
                            neaVar2.D = 6;
                            aea aeaVar5 = this.b;
                            i4 = i9;
                            i5 = i3;
                            objM0 = leg.M0(neaVar2, new wda(aeaVar5, str5, i5, i4, null, (byte) 0), aeaVar5.a, false, true);
                            if (objM0 != obj4) {
                                objM0 = obj3;
                            }
                            if (objM0 != obj4) {
                                ceaVar4 = ceaVar2;
                                str6 = str5;
                                i6 = i5;
                                i7 = i4;
                                if (z4) {
                                    num = new Integer(i7);
                                    neaVar2.v = null;
                                    neaVar2.w = null;
                                    neaVar2.x = i6;
                                    neaVar2.y = i7;
                                    neaVar2.z = z5;
                                    neaVar2.A = z4;
                                    neaVar2.D = 7;
                                    if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                                    }
                                }
                                return obj3;
                            }
                        }
                    }
                } else {
                    ceaVar2 = ceaVar3;
                    str2 = str3;
                    neaVar2.v = str2;
                    neaVar2.w = ceaVar2;
                    neaVar2.x = i3;
                    neaVar2.y = i9;
                    neaVar2.z = z5;
                    neaVar2.A = z4;
                    neaVar2.D = 5;
                    if (g(i3, i9, neaVar2, str2) != obj4) {
                        str5 = str2;
                        vh9 vh9Var6 = wh9.Companion;
                        neaVar2.v = str5;
                        neaVar2.w = ceaVar2;
                        neaVar2.x = i3;
                        neaVar2.y = i9;
                        neaVar2.z = z5;
                        neaVar2.A = z4;
                        neaVar2.D = 6;
                        aea aeaVar6 = this.b;
                        i4 = i9;
                        i5 = i3;
                        objM0 = leg.M0(neaVar2, new wda(aeaVar6, str5, i5, i4, null, (byte) 0), aeaVar6.a, false, true);
                        if (objM0 != obj4) {
                            objM0 = obj3;
                        }
                        if (objM0 != obj4) {
                            ceaVar4 = ceaVar2;
                            str6 = str5;
                            i6 = i5;
                            i7 = i4;
                            if (z4) {
                                num = new Integer(i7);
                                neaVar2.v = null;
                                neaVar2.w = null;
                                neaVar2.x = i6;
                                neaVar2.y = i7;
                                neaVar2.z = z5;
                                neaVar2.A = z4;
                                neaVar2.D = 7;
                                if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                                }
                            }
                            return obj3;
                        }
                    }
                }
                return obj4;
            case 3:
                z4 = neaVar2.A;
                z5 = neaVar2.z;
                i9 = neaVar2.y;
                i3 = neaVar2.x;
                ceaVar3 = neaVar2.w;
                str3 = neaVar2.v;
                d26.N(obj2);
                str4 = str3;
                vtgVar = new vtg(rmg.N, wh9.w, str4, new Integer(i3), new Integer(i9), null, null, null, null, 0L, null, null, ceaVar3.b(), null, false, 229313);
                neaVar2.v = str4;
                neaVar2.w = ceaVar3;
                neaVar2.x = i3;
                neaVar2.y = i9;
                neaVar2.z = z5;
                neaVar2.A = z4;
                neaVar2.D = 4;
                if (this.i.b(wv0Var, vtgVar, neaVar2) != obj4) {
                    ceaVar2 = ceaVar3;
                    str2 = str4;
                    str5 = str2;
                    vh9 vh9Var7 = wh9.Companion;
                    neaVar2.v = str5;
                    neaVar2.w = ceaVar2;
                    neaVar2.x = i3;
                    neaVar2.y = i9;
                    neaVar2.z = z5;
                    neaVar2.A = z4;
                    neaVar2.D = 6;
                    aea aeaVar7 = this.b;
                    i4 = i9;
                    i5 = i3;
                    objM0 = leg.M0(neaVar2, new wda(aeaVar7, str5, i5, i4, null, (byte) 0), aeaVar7.a, false, true);
                    if (objM0 != obj4) {
                        objM0 = obj3;
                    }
                    if (objM0 != obj4) {
                        ceaVar4 = ceaVar2;
                        str6 = str5;
                        i6 = i5;
                        i7 = i4;
                        if (z4) {
                            num = new Integer(i7);
                            neaVar2.v = null;
                            neaVar2.w = null;
                            neaVar2.x = i6;
                            neaVar2.y = i7;
                            neaVar2.z = z5;
                            neaVar2.A = z4;
                            neaVar2.D = 7;
                            if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                            }
                        }
                        return obj3;
                    }
                }
                return obj4;
            case 4:
            case 5:
                z4 = neaVar2.A;
                z5 = neaVar2.z;
                i9 = neaVar2.y;
                i3 = neaVar2.x;
                ceaVar2 = neaVar2.w;
                str2 = neaVar2.v;
                d26.N(obj2);
                str5 = str2;
                vh9 vh9Var8 = wh9.Companion;
                neaVar2.v = str5;
                neaVar2.w = ceaVar2;
                neaVar2.x = i3;
                neaVar2.y = i9;
                neaVar2.z = z5;
                neaVar2.A = z4;
                neaVar2.D = 6;
                aea aeaVar8 = this.b;
                i4 = i9;
                i5 = i3;
                objM0 = leg.M0(neaVar2, new wda(aeaVar8, str5, i5, i4, null, (byte) 0), aeaVar8.a, false, true);
                if (objM0 != obj4) {
                    objM0 = obj3;
                }
                if (objM0 != obj4) {
                    ceaVar4 = ceaVar2;
                    str6 = str5;
                    i6 = i5;
                    i7 = i4;
                    if (z4) {
                        num = new Integer(i7);
                        neaVar2.v = null;
                        neaVar2.w = null;
                        neaVar2.x = i6;
                        neaVar2.y = i7;
                        neaVar2.z = z5;
                        neaVar2.A = z4;
                        neaVar2.D = 7;
                        if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                        }
                    }
                    return obj3;
                }
                return obj4;
            case 6:
                z4 = neaVar2.A;
                z5 = neaVar2.z;
                i7 = neaVar2.y;
                i6 = neaVar2.x;
                ceaVar4 = neaVar2.w;
                str6 = neaVar2.v;
                d26.N(obj2);
                if (z4) {
                    num = new Integer(i7);
                    neaVar2.v = null;
                    neaVar2.w = null;
                    neaVar2.x = i6;
                    neaVar2.y = i7;
                    neaVar2.z = z5;
                    neaVar2.A = z4;
                    neaVar2.D = 7;
                    if (r(str6, i6, num, null, false, neaVar2) == obj4) {
                        return obj4;
                    }
                }
                return obj3;
            case 7:
                d26.N(obj2);
                return obj3;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0153  */
    /* JADX WARN: Code duplicated, block: B:29:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0182  */
    /* JADX WARN: Code duplicated, block: B:45:0x0187  */
    /* JADX WARN: Code duplicated, block: B:47:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x01be  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x020a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0212  */
    /* JADX WARN: Code duplicated, block: B:58:0x0235  */
    /* JADX WARN: Code duplicated, block: B:62:0x0269  */
    /* JADX WARN: Code duplicated, block: B:64:0x026f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0276  */
    /* JADX WARN: Code duplicated, block: B:71:0x027d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0281 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0297  */
    /* JADX WARN: Code duplicated, block: B:83:0x029e  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a9  */
    public final Object e(String str, boolean z, boolean z2, Integer num, String str2, Integer num2, String str3, la3 la3Var) {
        oea oeaVar;
        Integer num3;
        String str4;
        Integer num4;
        String str5;
        boolean z3;
        String str6;
        boolean z4;
        cea ceaVar;
        Object objE;
        boolean z5;
        String str7;
        Integer num5;
        String str8;
        cea ceaVar2;
        String str9;
        Integer num6;
        n0a n0aVar;
        wv0 wv0Var;
        woi woiVar;
        boolean z6;
        wh9 wh9Var;
        n0a n0aVar2;
        wv0 wv0Var2;
        boolean z7;
        String str10;
        wh9 wh9Var2;
        String str11;
        cea ceaVar3;
        String str12;
        boolean z8;
        wv0 wv0Var3;
        Integer num7;
        String str13;
        Integer num8;
        n0a n0aVar3;
        vtg vtgVar;
        String strB;
        String str14;
        boolean z9;
        wv0 wv0Var4;
        wh9 wh9Var3;
        boolean z10;
        n0a n0aVar4;
        wv0 wv0Var5;
        String str15;
        ym9 ym9Var;
        Integer num9;
        String str16;
        String str17;
        Integer num10;
        String str18;
        Integer num11;
        if (la3Var instanceof oea) {
            oeaVar = (oea) la3Var;
            int i = oeaVar.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                oeaVar.I = i - Integer.MIN_VALUE;
            } else {
                oeaVar = new oea(this, la3Var);
            }
        } else {
            oeaVar = new oea(this, la3Var);
        }
        Object objH = oeaVar.G;
        int i2 = oeaVar.I;
        woi woiVar2 = woi.a;
        aea aeaVar = this.b;
        String str19 = null;
        Object obj = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objH);
                wh9 wh9Var4 = wh9.t;
                oeaVar.v = str;
                num3 = num;
                oeaVar.w = num3;
                str4 = str2;
                oeaVar.x = str4;
                num4 = num2;
                oeaVar.y = num4;
                str5 = str3;
                oeaVar.z = str5;
                z3 = z;
                oeaVar.D = z3;
                oeaVar.E = z2;
                oeaVar.I = 1;
                objH = aeaVar.h(oeaVar, wh9Var4, str);
                if (objH != obj) {
                    str6 = str;
                    z4 = z2;
                    ceaVar = (cea) objH;
                    oeaVar.v = str6;
                    oeaVar.w = num3;
                    oeaVar.x = str4;
                    oeaVar.y = num4;
                    oeaVar.z = str5;
                    oeaVar.A = ceaVar;
                    oeaVar.D = z3;
                    oeaVar.E = z4;
                    oeaVar.I = 2;
                    objE = this.g.e(str6, oeaVar);
                    if (objE != obj) {
                        Integer num12 = num3;
                        z5 = z4;
                        str7 = str6;
                        num5 = num4;
                        str8 = str5;
                        ceaVar2 = ceaVar;
                        objH = objE;
                        str9 = str4;
                        num6 = num12;
                        n0aVar = (n0a) objH;
                        wv0Var = this.a;
                        if (z3 || ceaVar2 == null) {
                            woiVar = woiVar2;
                        } else {
                            woiVar = woiVar2;
                            int iOrdinal = wv0Var.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            qp3.c();
                                            return str19;
                                        }
                                    }
                                }
                            } else {
                                z6 = ceaVar2.b() != null;
                            }
                            if (z6) {
                                wh9Var2 = wh9.t;
                                oeaVar.v = str7;
                                oeaVar.w = num6;
                                oeaVar.x = str9;
                                oeaVar.y = num5;
                                oeaVar.z = str8;
                                oeaVar.A = ceaVar2;
                                oeaVar.B = n0aVar;
                                oeaVar.C = wv0Var;
                                oeaVar.D = z3;
                                oeaVar.E = z5;
                                oeaVar.F = z6;
                                oeaVar.I = 3;
                                if (h(oeaVar, wh9Var2, str7) != obj) {
                                    cea ceaVar4 = ceaVar2;
                                    str11 = str8;
                                    ceaVar3 = ceaVar4;
                                    str12 = str7;
                                    z8 = z6;
                                    wv0Var3 = wv0Var;
                                    z7 = z3;
                                    num7 = num5;
                                    str13 = str9;
                                    num8 = num6;
                                    n0aVar3 = n0aVar;
                                    wh9 wh9Var5 = wh9.t;
                                    if (ceaVar3 != null) {
                                        strB = ceaVar3.b();
                                    } else {
                                        strB = str19;
                                    }
                                    vtgVar = new vtg(rmg.N, wh9Var5, str12, null, null, null, null, null, null, 0L, null, null, strB, null, false, 229361);
                                    str14 = str12;
                                    oeaVar.v = str14;
                                    oeaVar.w = num8;
                                    oeaVar.x = str13;
                                    oeaVar.y = num7;
                                    oeaVar.z = str11;
                                    oeaVar.A = ceaVar3;
                                    oeaVar.B = n0aVar3;
                                    oeaVar.C = wv0Var3;
                                    oeaVar.D = z7;
                                    oeaVar.E = z5;
                                    oeaVar.F = z8;
                                    oeaVar.I = 4;
                                    if (this.i.b(wv0Var3, vtgVar, oeaVar) != obj) {
                                        z9 = z8;
                                        str7 = str14;
                                        wv0Var4 = wv0Var3;
                                        z6 = z9;
                                        wh9Var3 = wh9.t;
                                        oeaVar.v = str19;
                                        oeaVar.w = num8;
                                        oeaVar.x = str13;
                                        oeaVar.y = num7;
                                        oeaVar.z = str11;
                                        oeaVar.A = ceaVar3;
                                        oeaVar.B = n0aVar3;
                                        oeaVar.C = wv0Var4;
                                        oeaVar.D = z7;
                                        oeaVar.E = z5;
                                        oeaVar.F = z6;
                                        oeaVar.I = 6;
                                        if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                            z10 = z6;
                                            n0aVar4 = n0aVar3;
                                            wv0Var5 = wv0Var4;
                                            if (n0aVar4 != null && (num11 = n0aVar4.c) != null) {
                                                num8 = num11;
                                            }
                                            if (n0aVar4 != null || (str18 = n0aVar4.f) == null) {
                                                str15 = str13;
                                            } else {
                                                str15 = str18;
                                            }
                                            if (z5 && ceaVar3 != null && num8 != null && str15 != null && !xcg.X0(str15)) {
                                                bn9 bn9Var = bn9.A;
                                                int iIntValue = num8.intValue();
                                                if (n0aVar4 != null || (num10 = n0aVar4.g) == null) {
                                                    num9 = num7;
                                                } else {
                                                    num9 = num10;
                                                }
                                                if (n0aVar4 != null || (str17 = n0aVar4.d) == null) {
                                                    str16 = str11;
                                                } else {
                                                    str16 = str17;
                                                }
                                                ym9Var = new ym9(bn9Var, wv0Var5, true, iIntValue, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                                oeaVar.v = null;
                                                oeaVar.w = null;
                                                oeaVar.x = null;
                                                oeaVar.y = null;
                                                oeaVar.z = null;
                                                oeaVar.A = null;
                                                oeaVar.B = null;
                                                oeaVar.C = null;
                                                oeaVar.D = z7;
                                                oeaVar.E = z5;
                                                oeaVar.F = z10;
                                                oeaVar.I = 7;
                                                if (this.n.a(ym9Var, oeaVar) == obj) {
                                                }
                                            }
                                            return woiVar;
                                        }
                                    }
                                }
                            } else {
                                wh9Var = wh9.t;
                                oeaVar.v = str7;
                                oeaVar.w = num6;
                                oeaVar.x = str9;
                                oeaVar.y = num5;
                                oeaVar.z = str8;
                                oeaVar.A = ceaVar2;
                                oeaVar.B = n0aVar;
                                oeaVar.C = wv0Var;
                                oeaVar.D = z3;
                                oeaVar.E = z5;
                                oeaVar.F = z6;
                                oeaVar.I = 5;
                                if (h(oeaVar, wh9Var, str7) != obj) {
                                    String str20 = str8;
                                    n0aVar2 = n0aVar;
                                    wv0Var2 = wv0Var;
                                    z7 = z3;
                                    str10 = str20;
                                    String str21 = str9;
                                    num8 = num6;
                                    n0aVar3 = n0aVar2;
                                    ceaVar3 = ceaVar2;
                                    str11 = str10;
                                    num7 = num5;
                                    str13 = str21;
                                    wv0Var4 = wv0Var2;
                                    wh9Var3 = wh9.t;
                                    oeaVar.v = str19;
                                    oeaVar.w = num8;
                                    oeaVar.x = str13;
                                    oeaVar.y = num7;
                                    oeaVar.z = str11;
                                    oeaVar.A = ceaVar3;
                                    oeaVar.B = n0aVar3;
                                    oeaVar.C = wv0Var4;
                                    oeaVar.D = z7;
                                    oeaVar.E = z5;
                                    oeaVar.F = z6;
                                    oeaVar.I = 6;
                                    if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                        z10 = z6;
                                        n0aVar4 = n0aVar3;
                                        wv0Var5 = wv0Var4;
                                        if (n0aVar4 != null) {
                                            num8 = num11;
                                        }
                                        if (n0aVar4 != null) {
                                            str15 = str13;
                                        } else {
                                            str15 = str13;
                                        }
                                        if (z5) {
                                            bn9 bn9Var2 = bn9.A;
                                            int iIntValue2 = num8.intValue();
                                            if (n0aVar4 != null) {
                                                num9 = num7;
                                            } else {
                                                num9 = num7;
                                            }
                                            if (n0aVar4 != null) {
                                                str16 = str11;
                                            } else {
                                                str16 = str11;
                                            }
                                            ym9Var = new ym9(bn9Var2, wv0Var5, true, iIntValue2, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                            oeaVar.v = null;
                                            oeaVar.w = null;
                                            oeaVar.x = null;
                                            oeaVar.y = null;
                                            oeaVar.z = null;
                                            oeaVar.A = null;
                                            oeaVar.B = null;
                                            oeaVar.C = null;
                                            oeaVar.D = z7;
                                            oeaVar.E = z5;
                                            oeaVar.F = z10;
                                            oeaVar.I = 7;
                                            if (this.n.a(ym9Var, oeaVar) == obj) {
                                            }
                                        }
                                        return woiVar;
                                    }
                                }
                            }
                        }
                        if (z6) {
                            wh9Var2 = wh9.t;
                            oeaVar.v = str7;
                            oeaVar.w = num6;
                            oeaVar.x = str9;
                            oeaVar.y = num5;
                            oeaVar.z = str8;
                            oeaVar.A = ceaVar2;
                            oeaVar.B = n0aVar;
                            oeaVar.C = wv0Var;
                            oeaVar.D = z3;
                            oeaVar.E = z5;
                            oeaVar.F = z6;
                            oeaVar.I = 3;
                            if (h(oeaVar, wh9Var2, str7) != obj) {
                                cea ceaVar5 = ceaVar2;
                                str11 = str8;
                                ceaVar3 = ceaVar5;
                                str12 = str7;
                                z8 = z6;
                                wv0Var3 = wv0Var;
                                z7 = z3;
                                num7 = num5;
                                str13 = str9;
                                num8 = num6;
                                n0aVar3 = n0aVar;
                                wh9 wh9Var6 = wh9.t;
                                if (ceaVar3 != null) {
                                    strB = ceaVar3.b();
                                } else {
                                    strB = str19;
                                }
                                vtgVar = new vtg(rmg.N, wh9Var6, str12, null, null, null, null, null, null, 0L, null, null, strB, null, false, 229361);
                                str14 = str12;
                                oeaVar.v = str14;
                                oeaVar.w = num8;
                                oeaVar.x = str13;
                                oeaVar.y = num7;
                                oeaVar.z = str11;
                                oeaVar.A = ceaVar3;
                                oeaVar.B = n0aVar3;
                                oeaVar.C = wv0Var3;
                                oeaVar.D = z7;
                                oeaVar.E = z5;
                                oeaVar.F = z8;
                                oeaVar.I = 4;
                                if (this.i.b(wv0Var3, vtgVar, oeaVar) != obj) {
                                    z9 = z8;
                                    str7 = str14;
                                    wv0Var4 = wv0Var3;
                                    z6 = z9;
                                    wh9Var3 = wh9.t;
                                    oeaVar.v = str19;
                                    oeaVar.w = num8;
                                    oeaVar.x = str13;
                                    oeaVar.y = num7;
                                    oeaVar.z = str11;
                                    oeaVar.A = ceaVar3;
                                    oeaVar.B = n0aVar3;
                                    oeaVar.C = wv0Var4;
                                    oeaVar.D = z7;
                                    oeaVar.E = z5;
                                    oeaVar.F = z6;
                                    oeaVar.I = 6;
                                    if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                        z10 = z6;
                                        n0aVar4 = n0aVar3;
                                        wv0Var5 = wv0Var4;
                                        if (n0aVar4 != null) {
                                            num8 = num11;
                                        }
                                        if (n0aVar4 != null) {
                                            str15 = str13;
                                        } else {
                                            str15 = str13;
                                        }
                                        if (z5) {
                                            bn9 bn9Var3 = bn9.A;
                                            int iIntValue3 = num8.intValue();
                                            if (n0aVar4 != null) {
                                                num9 = num7;
                                            } else {
                                                num9 = num7;
                                            }
                                            if (n0aVar4 != null) {
                                                str16 = str11;
                                            } else {
                                                str16 = str11;
                                            }
                                            ym9Var = new ym9(bn9Var3, wv0Var5, true, iIntValue3, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                            oeaVar.v = null;
                                            oeaVar.w = null;
                                            oeaVar.x = null;
                                            oeaVar.y = null;
                                            oeaVar.z = null;
                                            oeaVar.A = null;
                                            oeaVar.B = null;
                                            oeaVar.C = null;
                                            oeaVar.D = z7;
                                            oeaVar.E = z5;
                                            oeaVar.F = z10;
                                            oeaVar.I = 7;
                                            if (this.n.a(ym9Var, oeaVar) == obj) {
                                            }
                                        }
                                        return woiVar;
                                    }
                                }
                            }
                        } else {
                            wh9Var = wh9.t;
                            oeaVar.v = str7;
                            oeaVar.w = num6;
                            oeaVar.x = str9;
                            oeaVar.y = num5;
                            oeaVar.z = str8;
                            oeaVar.A = ceaVar2;
                            oeaVar.B = n0aVar;
                            oeaVar.C = wv0Var;
                            oeaVar.D = z3;
                            oeaVar.E = z5;
                            oeaVar.F = z6;
                            oeaVar.I = 5;
                            if (h(oeaVar, wh9Var, str7) != obj) {
                                String str22 = str8;
                                n0aVar2 = n0aVar;
                                wv0Var2 = wv0Var;
                                z7 = z3;
                                str10 = str22;
                                String str23 = str9;
                                num8 = num6;
                                n0aVar3 = n0aVar2;
                                ceaVar3 = ceaVar2;
                                str11 = str10;
                                num7 = num5;
                                str13 = str23;
                                wv0Var4 = wv0Var2;
                                wh9Var3 = wh9.t;
                                oeaVar.v = str19;
                                oeaVar.w = num8;
                                oeaVar.x = str13;
                                oeaVar.y = num7;
                                oeaVar.z = str11;
                                oeaVar.A = ceaVar3;
                                oeaVar.B = n0aVar3;
                                oeaVar.C = wv0Var4;
                                oeaVar.D = z7;
                                oeaVar.E = z5;
                                oeaVar.F = z6;
                                oeaVar.I = 6;
                                if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                    z10 = z6;
                                    n0aVar4 = n0aVar3;
                                    wv0Var5 = wv0Var4;
                                    if (n0aVar4 != null) {
                                        num8 = num11;
                                    }
                                    if (n0aVar4 != null) {
                                        str15 = str13;
                                    } else {
                                        str15 = str13;
                                    }
                                    if (z5) {
                                        bn9 bn9Var4 = bn9.A;
                                        int iIntValue4 = num8.intValue();
                                        if (n0aVar4 != null) {
                                            num9 = num7;
                                        } else {
                                            num9 = num7;
                                        }
                                        if (n0aVar4 != null) {
                                            str16 = str11;
                                        } else {
                                            str16 = str11;
                                        }
                                        ym9Var = new ym9(bn9Var4, wv0Var5, true, iIntValue4, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                        oeaVar.v = null;
                                        oeaVar.w = null;
                                        oeaVar.x = null;
                                        oeaVar.y = null;
                                        oeaVar.z = null;
                                        oeaVar.A = null;
                                        oeaVar.B = null;
                                        oeaVar.C = null;
                                        oeaVar.D = z7;
                                        oeaVar.E = z5;
                                        oeaVar.F = z10;
                                        oeaVar.I = 7;
                                        if (this.n.a(ym9Var, oeaVar) == obj) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                z4 = oeaVar.E;
                boolean z11 = oeaVar.D;
                String str24 = oeaVar.z;
                num4 = oeaVar.y;
                String str25 = oeaVar.x;
                Integer num13 = oeaVar.w;
                str6 = oeaVar.v;
                d26.N(objH);
                z3 = z11;
                num3 = num13;
                str5 = str24;
                str4 = str25;
                ceaVar = (cea) objH;
                oeaVar.v = str6;
                oeaVar.w = num3;
                oeaVar.x = str4;
                oeaVar.y = num4;
                oeaVar.z = str5;
                oeaVar.A = ceaVar;
                oeaVar.D = z3;
                oeaVar.E = z4;
                oeaVar.I = 2;
                objE = this.g.e(str6, oeaVar);
                if (objE != obj) {
                    Integer num14 = num3;
                    z5 = z4;
                    str7 = str6;
                    num5 = num4;
                    str8 = str5;
                    ceaVar2 = ceaVar;
                    objH = objE;
                    str9 = str4;
                    num6 = num14;
                    n0aVar = (n0a) objH;
                    wv0Var = this.a;
                    if (z3) {
                        woiVar = woiVar2;
                    } else {
                        woiVar = woiVar2;
                    }
                    if (z6) {
                        wh9Var2 = wh9.t;
                        oeaVar.v = str7;
                        oeaVar.w = num6;
                        oeaVar.x = str9;
                        oeaVar.y = num5;
                        oeaVar.z = str8;
                        oeaVar.A = ceaVar2;
                        oeaVar.B = n0aVar;
                        oeaVar.C = wv0Var;
                        oeaVar.D = z3;
                        oeaVar.E = z5;
                        oeaVar.F = z6;
                        oeaVar.I = 3;
                        if (h(oeaVar, wh9Var2, str7) != obj) {
                            cea ceaVar6 = ceaVar2;
                            str11 = str8;
                            ceaVar3 = ceaVar6;
                            str12 = str7;
                            z8 = z6;
                            wv0Var3 = wv0Var;
                            z7 = z3;
                            num7 = num5;
                            str13 = str9;
                            num8 = num6;
                            n0aVar3 = n0aVar;
                            wh9 wh9Var7 = wh9.t;
                            if (ceaVar3 != null) {
                                strB = ceaVar3.b();
                            } else {
                                strB = str19;
                            }
                            vtgVar = new vtg(rmg.N, wh9Var7, str12, null, null, null, null, null, null, 0L, null, null, strB, null, false, 229361);
                            str14 = str12;
                            oeaVar.v = str14;
                            oeaVar.w = num8;
                            oeaVar.x = str13;
                            oeaVar.y = num7;
                            oeaVar.z = str11;
                            oeaVar.A = ceaVar3;
                            oeaVar.B = n0aVar3;
                            oeaVar.C = wv0Var3;
                            oeaVar.D = z7;
                            oeaVar.E = z5;
                            oeaVar.F = z8;
                            oeaVar.I = 4;
                            if (this.i.b(wv0Var3, vtgVar, oeaVar) != obj) {
                                z9 = z8;
                                str7 = str14;
                                wv0Var4 = wv0Var3;
                                z6 = z9;
                                wh9Var3 = wh9.t;
                                oeaVar.v = str19;
                                oeaVar.w = num8;
                                oeaVar.x = str13;
                                oeaVar.y = num7;
                                oeaVar.z = str11;
                                oeaVar.A = ceaVar3;
                                oeaVar.B = n0aVar3;
                                oeaVar.C = wv0Var4;
                                oeaVar.D = z7;
                                oeaVar.E = z5;
                                oeaVar.F = z6;
                                oeaVar.I = 6;
                                if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                    z10 = z6;
                                    n0aVar4 = n0aVar3;
                                    wv0Var5 = wv0Var4;
                                    if (n0aVar4 != null) {
                                        num8 = num11;
                                    }
                                    if (n0aVar4 != null) {
                                        str15 = str13;
                                    } else {
                                        str15 = str13;
                                    }
                                    if (z5) {
                                        bn9 bn9Var5 = bn9.A;
                                        int iIntValue5 = num8.intValue();
                                        if (n0aVar4 != null) {
                                            num9 = num7;
                                        } else {
                                            num9 = num7;
                                        }
                                        if (n0aVar4 != null) {
                                            str16 = str11;
                                        } else {
                                            str16 = str11;
                                        }
                                        ym9Var = new ym9(bn9Var5, wv0Var5, true, iIntValue5, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                        oeaVar.v = null;
                                        oeaVar.w = null;
                                        oeaVar.x = null;
                                        oeaVar.y = null;
                                        oeaVar.z = null;
                                        oeaVar.A = null;
                                        oeaVar.B = null;
                                        oeaVar.C = null;
                                        oeaVar.D = z7;
                                        oeaVar.E = z5;
                                        oeaVar.F = z10;
                                        oeaVar.I = 7;
                                        if (this.n.a(ym9Var, oeaVar) == obj) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    } else {
                        wh9Var = wh9.t;
                        oeaVar.v = str7;
                        oeaVar.w = num6;
                        oeaVar.x = str9;
                        oeaVar.y = num5;
                        oeaVar.z = str8;
                        oeaVar.A = ceaVar2;
                        oeaVar.B = n0aVar;
                        oeaVar.C = wv0Var;
                        oeaVar.D = z3;
                        oeaVar.E = z5;
                        oeaVar.F = z6;
                        oeaVar.I = 5;
                        if (h(oeaVar, wh9Var, str7) != obj) {
                            String str26 = str8;
                            n0aVar2 = n0aVar;
                            wv0Var2 = wv0Var;
                            z7 = z3;
                            str10 = str26;
                            String str27 = str9;
                            num8 = num6;
                            n0aVar3 = n0aVar2;
                            ceaVar3 = ceaVar2;
                            str11 = str10;
                            num7 = num5;
                            str13 = str27;
                            wv0Var4 = wv0Var2;
                            wh9Var3 = wh9.t;
                            oeaVar.v = str19;
                            oeaVar.w = num8;
                            oeaVar.x = str13;
                            oeaVar.y = num7;
                            oeaVar.z = str11;
                            oeaVar.A = ceaVar3;
                            oeaVar.B = n0aVar3;
                            oeaVar.C = wv0Var4;
                            oeaVar.D = z7;
                            oeaVar.E = z5;
                            oeaVar.F = z6;
                            oeaVar.I = 6;
                            if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                z10 = z6;
                                n0aVar4 = n0aVar3;
                                wv0Var5 = wv0Var4;
                                if (n0aVar4 != null) {
                                    num8 = num11;
                                }
                                if (n0aVar4 != null) {
                                    str15 = str13;
                                } else {
                                    str15 = str13;
                                }
                                if (z5) {
                                    bn9 bn9Var6 = bn9.A;
                                    int iIntValue6 = num8.intValue();
                                    if (n0aVar4 != null) {
                                        num9 = num7;
                                    } else {
                                        num9 = num7;
                                    }
                                    if (n0aVar4 != null) {
                                        str16 = str11;
                                    } else {
                                        str16 = str11;
                                    }
                                    ym9Var = new ym9(bn9Var6, wv0Var5, true, iIntValue6, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                    oeaVar.v = null;
                                    oeaVar.w = null;
                                    oeaVar.x = null;
                                    oeaVar.y = null;
                                    oeaVar.z = null;
                                    oeaVar.A = null;
                                    oeaVar.B = null;
                                    oeaVar.C = null;
                                    oeaVar.D = z7;
                                    oeaVar.E = z5;
                                    oeaVar.F = z10;
                                    oeaVar.I = 7;
                                    if (this.n.a(ym9Var, oeaVar) == obj) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                }
                return obj;
            case 2:
                str19 = null;
                boolean z12 = oeaVar.E;
                boolean z13 = oeaVar.D;
                cea ceaVar7 = oeaVar.A;
                str8 = oeaVar.z;
                Integer num15 = oeaVar.y;
                String str28 = oeaVar.x;
                Integer num16 = oeaVar.w;
                String str29 = oeaVar.v;
                d26.N(objH);
                z5 = z12;
                str7 = str29;
                str9 = str28;
                z3 = z13;
                ceaVar2 = ceaVar7;
                num6 = num16;
                num5 = num15;
                n0aVar = (n0a) objH;
                wv0Var = this.a;
                if (z3) {
                    woiVar = woiVar2;
                } else {
                    woiVar = woiVar2;
                }
                if (z6) {
                    wh9Var2 = wh9.t;
                    oeaVar.v = str7;
                    oeaVar.w = num6;
                    oeaVar.x = str9;
                    oeaVar.y = num5;
                    oeaVar.z = str8;
                    oeaVar.A = ceaVar2;
                    oeaVar.B = n0aVar;
                    oeaVar.C = wv0Var;
                    oeaVar.D = z3;
                    oeaVar.E = z5;
                    oeaVar.F = z6;
                    oeaVar.I = 3;
                    if (h(oeaVar, wh9Var2, str7) != obj) {
                        cea ceaVar8 = ceaVar2;
                        str11 = str8;
                        ceaVar3 = ceaVar8;
                        str12 = str7;
                        z8 = z6;
                        wv0Var3 = wv0Var;
                        z7 = z3;
                        num7 = num5;
                        str13 = str9;
                        num8 = num6;
                        n0aVar3 = n0aVar;
                        wh9 wh9Var8 = wh9.t;
                        if (ceaVar3 != null) {
                            strB = ceaVar3.b();
                        } else {
                            strB = str19;
                        }
                        vtgVar = new vtg(rmg.N, wh9Var8, str12, null, null, null, null, null, null, 0L, null, null, strB, null, false, 229361);
                        str14 = str12;
                        oeaVar.v = str14;
                        oeaVar.w = num8;
                        oeaVar.x = str13;
                        oeaVar.y = num7;
                        oeaVar.z = str11;
                        oeaVar.A = ceaVar3;
                        oeaVar.B = n0aVar3;
                        oeaVar.C = wv0Var3;
                        oeaVar.D = z7;
                        oeaVar.E = z5;
                        oeaVar.F = z8;
                        oeaVar.I = 4;
                        if (this.i.b(wv0Var3, vtgVar, oeaVar) != obj) {
                            z9 = z8;
                            str7 = str14;
                            wv0Var4 = wv0Var3;
                            z6 = z9;
                            wh9Var3 = wh9.t;
                            oeaVar.v = str19;
                            oeaVar.w = num8;
                            oeaVar.x = str13;
                            oeaVar.y = num7;
                            oeaVar.z = str11;
                            oeaVar.A = ceaVar3;
                            oeaVar.B = n0aVar3;
                            oeaVar.C = wv0Var4;
                            oeaVar.D = z7;
                            oeaVar.E = z5;
                            oeaVar.F = z6;
                            oeaVar.I = 6;
                            if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                                z10 = z6;
                                n0aVar4 = n0aVar3;
                                wv0Var5 = wv0Var4;
                                if (n0aVar4 != null) {
                                    num8 = num11;
                                }
                                if (n0aVar4 != null) {
                                    str15 = str13;
                                } else {
                                    str15 = str13;
                                }
                                if (z5) {
                                    bn9 bn9Var7 = bn9.A;
                                    int iIntValue7 = num8.intValue();
                                    if (n0aVar4 != null) {
                                        num9 = num7;
                                    } else {
                                        num9 = num7;
                                    }
                                    if (n0aVar4 != null) {
                                        str16 = str11;
                                    } else {
                                        str16 = str11;
                                    }
                                    ym9Var = new ym9(bn9Var7, wv0Var5, true, iIntValue7, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                    oeaVar.v = null;
                                    oeaVar.w = null;
                                    oeaVar.x = null;
                                    oeaVar.y = null;
                                    oeaVar.z = null;
                                    oeaVar.A = null;
                                    oeaVar.B = null;
                                    oeaVar.C = null;
                                    oeaVar.D = z7;
                                    oeaVar.E = z5;
                                    oeaVar.F = z10;
                                    oeaVar.I = 7;
                                    if (this.n.a(ym9Var, oeaVar) == obj) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                } else {
                    wh9Var = wh9.t;
                    oeaVar.v = str7;
                    oeaVar.w = num6;
                    oeaVar.x = str9;
                    oeaVar.y = num5;
                    oeaVar.z = str8;
                    oeaVar.A = ceaVar2;
                    oeaVar.B = n0aVar;
                    oeaVar.C = wv0Var;
                    oeaVar.D = z3;
                    oeaVar.E = z5;
                    oeaVar.F = z6;
                    oeaVar.I = 5;
                    if (h(oeaVar, wh9Var, str7) != obj) {
                        String str210 = str8;
                        n0aVar2 = n0aVar;
                        wv0Var2 = wv0Var;
                        z7 = z3;
                        str10 = str210;
                        String str211 = str9;
                        num8 = num6;
                        n0aVar3 = n0aVar2;
                        ceaVar3 = ceaVar2;
                        str11 = str10;
                        num7 = num5;
                        str13 = str211;
                        wv0Var4 = wv0Var2;
                        wh9Var3 = wh9.t;
                        oeaVar.v = str19;
                        oeaVar.w = num8;
                        oeaVar.x = str13;
                        oeaVar.y = num7;
                        oeaVar.z = str11;
                        oeaVar.A = ceaVar3;
                        oeaVar.B = n0aVar3;
                        oeaVar.C = wv0Var4;
                        oeaVar.D = z7;
                        oeaVar.E = z5;
                        oeaVar.F = z6;
                        oeaVar.I = 6;
                        if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                            z10 = z6;
                            n0aVar4 = n0aVar3;
                            wv0Var5 = wv0Var4;
                            if (n0aVar4 != null) {
                                num8 = num11;
                            }
                            if (n0aVar4 != null) {
                                str15 = str13;
                            } else {
                                str15 = str13;
                            }
                            if (z5) {
                                bn9 bn9Var8 = bn9.A;
                                int iIntValue8 = num8.intValue();
                                if (n0aVar4 != null) {
                                    num9 = num7;
                                } else {
                                    num9 = num7;
                                }
                                if (n0aVar4 != null) {
                                    str16 = str11;
                                } else {
                                    str16 = str11;
                                }
                                ym9Var = new ym9(bn9Var8, wv0Var5, true, iIntValue8, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                                oeaVar.v = null;
                                oeaVar.w = null;
                                oeaVar.x = null;
                                oeaVar.y = null;
                                oeaVar.z = null;
                                oeaVar.A = null;
                                oeaVar.B = null;
                                oeaVar.C = null;
                                oeaVar.D = z7;
                                oeaVar.E = z5;
                                oeaVar.F = z10;
                                oeaVar.I = 7;
                                if (this.n.a(ym9Var, oeaVar) == obj) {
                                }
                            }
                            return woiVar;
                        }
                    }
                }
                return obj;
            case 3:
                str19 = null;
                boolean z14 = oeaVar.F;
                z5 = oeaVar.E;
                z7 = oeaVar.D;
                wv0Var3 = oeaVar.C;
                n0aVar3 = oeaVar.B;
                ceaVar3 = oeaVar.A;
                str11 = oeaVar.z;
                num7 = oeaVar.y;
                str13 = oeaVar.x;
                num8 = oeaVar.w;
                String str30 = oeaVar.v;
                d26.N(objH);
                str12 = str30;
                woiVar = woiVar2;
                z8 = z14;
                wh9 wh9Var9 = wh9.t;
                if (ceaVar3 != null) {
                    strB = ceaVar3.b();
                } else {
                    strB = str19;
                }
                vtgVar = new vtg(rmg.N, wh9Var9, str12, null, null, null, null, null, null, 0L, null, null, strB, null, false, 229361);
                str14 = str12;
                oeaVar.v = str14;
                oeaVar.w = num8;
                oeaVar.x = str13;
                oeaVar.y = num7;
                oeaVar.z = str11;
                oeaVar.A = ceaVar3;
                oeaVar.B = n0aVar3;
                oeaVar.C = wv0Var3;
                oeaVar.D = z7;
                oeaVar.E = z5;
                oeaVar.F = z8;
                oeaVar.I = 4;
                if (this.i.b(wv0Var3, vtgVar, oeaVar) != obj) {
                    z9 = z8;
                    str7 = str14;
                    wv0Var4 = wv0Var3;
                    z6 = z9;
                    wh9Var3 = wh9.t;
                    oeaVar.v = str19;
                    oeaVar.w = num8;
                    oeaVar.x = str13;
                    oeaVar.y = num7;
                    oeaVar.z = str11;
                    oeaVar.A = ceaVar3;
                    oeaVar.B = n0aVar3;
                    oeaVar.C = wv0Var4;
                    oeaVar.D = z7;
                    oeaVar.E = z5;
                    oeaVar.F = z6;
                    oeaVar.I = 6;
                    if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                        z10 = z6;
                        n0aVar4 = n0aVar3;
                        wv0Var5 = wv0Var4;
                        if (n0aVar4 != null) {
                            num8 = num11;
                        }
                        if (n0aVar4 != null) {
                            str15 = str13;
                        } else {
                            str15 = str13;
                        }
                        if (z5) {
                            bn9 bn9Var9 = bn9.A;
                            int iIntValue9 = num8.intValue();
                            if (n0aVar4 != null) {
                                num9 = num7;
                            } else {
                                num9 = num7;
                            }
                            if (n0aVar4 != null) {
                                str16 = str11;
                            } else {
                                str16 = str11;
                            }
                            ym9Var = new ym9(bn9Var9, wv0Var5, true, iIntValue9, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                            oeaVar.v = null;
                            oeaVar.w = null;
                            oeaVar.x = null;
                            oeaVar.y = null;
                            oeaVar.z = null;
                            oeaVar.A = null;
                            oeaVar.B = null;
                            oeaVar.C = null;
                            oeaVar.D = z7;
                            oeaVar.E = z5;
                            oeaVar.F = z10;
                            oeaVar.I = 7;
                            if (this.n.a(ym9Var, oeaVar) == obj) {
                            }
                        }
                        return woiVar;
                    }
                }
                return obj;
            case 4:
                str19 = null;
                boolean z15 = oeaVar.F;
                z5 = oeaVar.E;
                z7 = oeaVar.D;
                wv0Var3 = oeaVar.C;
                n0aVar3 = oeaVar.B;
                ceaVar3 = oeaVar.A;
                str11 = oeaVar.z;
                num7 = oeaVar.y;
                str13 = oeaVar.x;
                num8 = oeaVar.w;
                str7 = oeaVar.v;
                d26.N(objH);
                z9 = z15;
                woiVar = woiVar2;
                aeaVar = aeaVar;
                wv0Var4 = wv0Var3;
                z6 = z9;
                wh9Var3 = wh9.t;
                oeaVar.v = str19;
                oeaVar.w = num8;
                oeaVar.x = str13;
                oeaVar.y = num7;
                oeaVar.z = str11;
                oeaVar.A = ceaVar3;
                oeaVar.B = n0aVar3;
                oeaVar.C = wv0Var4;
                oeaVar.D = z7;
                oeaVar.E = z5;
                oeaVar.F = z6;
                oeaVar.I = 6;
                if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                    z10 = z6;
                    n0aVar4 = n0aVar3;
                    wv0Var5 = wv0Var4;
                    if (n0aVar4 != null) {
                        num8 = num11;
                    }
                    if (n0aVar4 != null) {
                        str15 = str13;
                    } else {
                        str15 = str13;
                    }
                    if (z5) {
                        bn9 bn9Var10 = bn9.A;
                        int iIntValue10 = num8.intValue();
                        if (n0aVar4 != null) {
                            num9 = num7;
                        } else {
                            num9 = num7;
                        }
                        if (n0aVar4 != null) {
                            str16 = str11;
                        } else {
                            str16 = str11;
                        }
                        ym9Var = new ym9(bn9Var10, wv0Var5, true, iIntValue10, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                        oeaVar.v = null;
                        oeaVar.w = null;
                        oeaVar.x = null;
                        oeaVar.y = null;
                        oeaVar.z = null;
                        oeaVar.A = null;
                        oeaVar.B = null;
                        oeaVar.C = null;
                        oeaVar.D = z7;
                        oeaVar.E = z5;
                        oeaVar.F = z10;
                        oeaVar.I = 7;
                        if (this.n.a(ym9Var, oeaVar) == obj) {
                        }
                    }
                    return woiVar;
                }
                return obj;
            case 5:
                boolean z16 = oeaVar.F;
                z5 = oeaVar.E;
                z7 = oeaVar.D;
                wv0 wv0Var6 = oeaVar.C;
                n0aVar2 = oeaVar.B;
                ceaVar2 = oeaVar.A;
                str10 = oeaVar.z;
                num5 = oeaVar.y;
                str9 = oeaVar.x;
                str19 = null;
                num6 = oeaVar.w;
                str7 = oeaVar.v;
                d26.N(objH);
                woiVar = woiVar2;
                wv0Var2 = wv0Var6;
                z6 = z16;
                String str212 = str9;
                num8 = num6;
                n0aVar3 = n0aVar2;
                ceaVar3 = ceaVar2;
                str11 = str10;
                num7 = num5;
                str13 = str212;
                wv0Var4 = wv0Var2;
                wh9Var3 = wh9.t;
                oeaVar.v = str19;
                oeaVar.w = num8;
                oeaVar.x = str13;
                oeaVar.y = num7;
                oeaVar.z = str11;
                oeaVar.A = ceaVar3;
                oeaVar.B = n0aVar3;
                oeaVar.C = wv0Var4;
                oeaVar.D = z7;
                oeaVar.E = z5;
                oeaVar.F = z6;
                oeaVar.I = 6;
                if (aeaVar.a(oeaVar, wh9Var3, str7) != obj) {
                    z10 = z6;
                    n0aVar4 = n0aVar3;
                    wv0Var5 = wv0Var4;
                    if (n0aVar4 != null) {
                        num8 = num11;
                    }
                    if (n0aVar4 != null) {
                        str15 = str13;
                    } else {
                        str15 = str13;
                    }
                    if (z5) {
                        bn9 bn9Var11 = bn9.A;
                        int iIntValue11 = num8.intValue();
                        if (n0aVar4 != null) {
                            num9 = num7;
                        } else {
                            num9 = num7;
                        }
                        if (n0aVar4 != null) {
                            str16 = str11;
                        } else {
                            str16 = str11;
                        }
                        ym9Var = new ym9(bn9Var11, wv0Var5, true, iIntValue11, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                        oeaVar.v = null;
                        oeaVar.w = null;
                        oeaVar.x = null;
                        oeaVar.y = null;
                        oeaVar.z = null;
                        oeaVar.A = null;
                        oeaVar.B = null;
                        oeaVar.C = null;
                        oeaVar.D = z7;
                        oeaVar.E = z5;
                        oeaVar.F = z10;
                        oeaVar.I = 7;
                        if (this.n.a(ym9Var, oeaVar) == obj) {
                        }
                    }
                    return woiVar;
                }
                return obj;
            case 6:
                z10 = oeaVar.F;
                z5 = oeaVar.E;
                z7 = oeaVar.D;
                wv0Var4 = oeaVar.C;
                n0aVar4 = oeaVar.B;
                ceaVar3 = oeaVar.A;
                str11 = oeaVar.z;
                num7 = oeaVar.y;
                str13 = oeaVar.x;
                num8 = oeaVar.w;
                d26.N(objH);
                woiVar = woiVar2;
                wv0Var5 = wv0Var4;
                if (n0aVar4 != null) {
                    num8 = num11;
                }
                if (n0aVar4 != null) {
                    str15 = str13;
                } else {
                    str15 = str13;
                }
                if (z5) {
                    bn9 bn9Var12 = bn9.A;
                    int iIntValue12 = num8.intValue();
                    if (n0aVar4 != null) {
                        num9 = num7;
                    } else {
                        num9 = num7;
                    }
                    if (n0aVar4 != null) {
                        str16 = str11;
                    } else {
                        str16 = str11;
                    }
                    ym9Var = new ym9(bn9Var12, wv0Var5, true, iIntValue12, str15, num9, str16, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                    oeaVar.v = null;
                    oeaVar.w = null;
                    oeaVar.x = null;
                    oeaVar.y = null;
                    oeaVar.z = null;
                    oeaVar.A = null;
                    oeaVar.B = null;
                    oeaVar.C = null;
                    oeaVar.D = z7;
                    oeaVar.E = z5;
                    oeaVar.F = z10;
                    oeaVar.I = 7;
                    if (this.n.a(ym9Var, oeaVar) == obj) {
                        return obj;
                    }
                }
                return woiVar;
            case 7:
                d26.N(objH);
                return woiVar2;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (r1.h(defpackage.rmg.N, r3, r4, r5, r6) == r10) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(int r12, int r13, defpackage.la3 r14, java.lang.String r15) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.pea
            if (r0 == 0) goto L14
            r0 = r14
            pea r0 = (defpackage.pea) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.A = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            pea r0 = new pea
            r0.<init>(r11, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.y
            int r0 = r6.A
            r7 = 0
            r8 = 3
            r9 = 2
            r1 = 1
            utg r11 = r11.d
            jc3 r10 = defpackage.jc3.q
            if (r0 == 0) goto L55
            if (r0 == r1) goto L47
            if (r0 == r9) goto L39
            if (r0 != r8) goto L33
            defpackage.d26.N(r14)
            goto L93
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r7
        L39:
            int r12 = r6.x
            int r13 = r6.w
            java.lang.String r15 = r6.v
            defpackage.d26.N(r14)
            r1 = r11
            r5 = r12
            r4 = r13
            r3 = r15
            goto L80
        L47:
            int r13 = r6.x
            int r12 = r6.w
            java.lang.String r15 = r6.v
            defpackage.d26.N(r14)
            r1 = r11
            r4 = r12
            r5 = r13
            r3 = r15
            goto L6e
        L55:
            defpackage.d26.N(r14)
            vh9 r14 = defpackage.wh9.Companion
            r6.v = r15
            r6.w = r12
            r6.x = r13
            r6.A = r1
            rmg r2 = defpackage.rmg.L
            r1 = r11
            r4 = r12
            r5 = r13
            r3 = r15
            java.lang.Object r11 = r1.h(r2, r3, r4, r5, r6)
            if (r11 == r10) goto L92
        L6e:
            vh9 r11 = defpackage.wh9.Companion
            r6.v = r3
            r6.w = r4
            r6.x = r5
            r6.A = r9
            rmg r2 = defpackage.rmg.M
            java.lang.Object r11 = r1.h(r2, r3, r4, r5, r6)
            if (r11 == r10) goto L92
        L80:
            vh9 r11 = defpackage.wh9.Companion
            r6.v = r7
            r6.w = r4
            r6.x = r5
            r6.A = r8
            rmg r2 = defpackage.rmg.N
            java.lang.Object r11 = r1.h(r2, r3, r4, r5, r6)
            if (r11 != r10) goto L93
        L92:
            return r10
        L93:
            woi r11 = defpackage.woi.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.g(int, int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r8.k(defpackage.rmg.N, r11, r10, r0) == r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r9, defpackage.wh9 r10, java.lang.String r11) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.qea
            if (r0 == 0) goto L13
            r0 = r9
            qea r0 = (defpackage.qea) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            qea r0 = new qea
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            utg r8 = r8.d
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L46
            if (r1 == r5) goto L3e
            if (r1 == r4) goto L36
            if (r1 != r3) goto L30
            defpackage.d26.N(r9)
            goto L77
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L36:
            java.lang.String r10 = r0.w
            wh9 r11 = r0.v
            defpackage.d26.N(r9)
            goto L68
        L3e:
            java.lang.String r11 = r0.w
            wh9 r10 = r0.v
            defpackage.d26.N(r9)
            goto L57
        L46:
            defpackage.d26.N(r9)
            r0.v = r10
            r0.w = r11
            r0.z = r5
            rmg r9 = defpackage.rmg.L
            java.lang.Object r9 = r8.k(r9, r10, r11, r0)
            if (r9 == r6) goto L76
        L57:
            r0.v = r10
            r0.w = r11
            r0.z = r4
            rmg r9 = defpackage.rmg.M
            java.lang.Object r9 = r8.k(r9, r10, r11, r0)
            if (r9 == r6) goto L76
            r7 = r11
            r11 = r10
            r10 = r7
        L68:
            r0.v = r2
            r0.w = r2
            r0.z = r3
            rmg r9 = defpackage.rmg.N
            java.lang.Object r8 = r8.k(r9, r11, r10, r0)
            if (r8 != r6) goto L77
        L76:
            return r6
        L77:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.h(la3, wh9, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r7.l(defpackage.rmg.N, r10, r8, r0) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(int r8, defpackage.la3 r9, java.lang.String r10) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.rea
            if (r0 == 0) goto L13
            r0 = r9
            rea r0 = (defpackage.rea) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            rea r0 = new rea
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            utg r7 = r7.d
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L46
            if (r1 == r5) goto L3e
            if (r1 == r4) goto L36
            if (r1 != r3) goto L30
            defpackage.d26.N(r9)
            goto L7a
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L36:
            int r8 = r0.w
            java.lang.String r10 = r0.v
            defpackage.d26.N(r9)
            goto L69
        L3e:
            int r8 = r0.w
            java.lang.String r10 = r0.v
            defpackage.d26.N(r9)
            goto L59
        L46:
            defpackage.d26.N(r9)
            vh9 r9 = defpackage.wh9.Companion
            r0.v = r10
            r0.w = r8
            r0.z = r5
            rmg r9 = defpackage.rmg.L
            java.lang.Object r9 = r7.l(r9, r10, r8, r0)
            if (r9 == r6) goto L79
        L59:
            vh9 r9 = defpackage.wh9.Companion
            r0.v = r10
            r0.w = r8
            r0.z = r4
            rmg r9 = defpackage.rmg.M
            java.lang.Object r9 = r7.l(r9, r10, r8, r0)
            if (r9 == r6) goto L79
        L69:
            vh9 r9 = defpackage.wh9.Companion
            r0.v = r2
            r0.w = r8
            r0.z = r3
            rmg r9 = defpackage.rmg.N
            java.lang.Object r7 = r7.l(r9, r10, r8, r0)
            if (r7 != r6) goto L7a
        L79:
            return r6
        L7a:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.i(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7 A[PHI: r2 r4 r15
      0x00f7: PHI (r2v5 boolean) = (r2v3 boolean), (r2v7 boolean) binds: [B:37:0x00ae, B:45:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r4v5 boolean) = (r4v3 boolean), (r4v7 boolean) binds: [B:37:0x00ae, B:45:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v3 java.lang.String) binds: [B:37:0x00ae, B:45:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0109, code lost:
    
        if (r5.a(r3, r0, r15) == r11) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.la3 r32, java.lang.String r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.j(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006a A[PHI: r1 r2 r4 r9 r10
      0x006a: PHI (r1v9 boolean) = (r1v7 boolean), (r1v10 boolean) binds: [B:38:0x00ef, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r2v9 boolean) = (r2v7 boolean), (r2v10 boolean) binds: [B:38:0x00ef, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r4v13 int) = (r4v11 int), (r4v14 int) binds: [B:38:0x00ef, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r9v10 cea) = (r9v7 cea), (r9v12 cea) binds: [B:38:0x00ef, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r10v10 java.lang.String) = (r10v8 java.lang.String), (r10v12 java.lang.String) binds: [B:38:0x00ef, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:43:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0179  */
    /* JADX WARN: Code duplicated, block: B:52:0x017c  */
    /* JADX WARN: Code duplicated, block: B:53:0x017e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0153, code lost:
    
        if (i(r4, r6, r9) == r8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r36, int r37, boolean r38, boolean r39, defpackage.la3 r40) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.k(java.lang.String, int, boolean, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0151  */
    /* JADX WARN: Code duplicated, block: B:30:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x0186  */
    /* JADX WARN: Code duplicated, block: B:46:0x018b  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x020c  */
    /* JADX WARN: Code duplicated, block: B:57:0x021c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0267  */
    /* JADX WARN: Code duplicated, block: B:64:0x026d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0276  */
    /* JADX WARN: Code duplicated, block: B:71:0x027f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0299  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x02af  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:93:0x02be  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c5  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x023d, code lost:
    
        if (h(r3, r5, r1) != r11) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r45, boolean r46, boolean r47, java.lang.Integer r48, java.lang.String r49, java.lang.Integer r50, java.lang.String r51, defpackage.la3 r52) {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfa.l(java.lang.String, boolean, boolean, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(int i, int i2, la3 la3Var, String str) {
        vea veaVar;
        if (la3Var instanceof vea) {
            veaVar = (vea) la3Var;
            int i3 = veaVar.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                veaVar.A = i3 - Integer.MIN_VALUE;
            } else {
                veaVar = new vea(this, la3Var);
            }
        } else {
            veaVar = new vea(this, la3Var);
        }
        Object objF = veaVar.y;
        int i4 = veaVar.A;
        if (i4 == 0) {
            d26.N(objF);
            veaVar.v = str;
            veaVar.w = i;
            veaVar.x = i2;
            veaVar.A = 1;
            objF = this.b.f(veaVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = veaVar.x;
            i = veaVar.w;
            str = veaVar.v;
            d26.N(objF);
        }
        for (Object obj : (Iterable) objF) {
            cea ceaVar = (cea) obj;
            if (ceaVar.g() == wh9.w && e77.i(ceaVar.a(), str) && ceaVar.i() == i && ceaVar.d() == i2) {
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX WARN: Code duplicated, block: B:39:0x0119  */
    /* JADX WARN: Code duplicated, block: B:41:0x013a  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [ja3, lv4, zwh] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.String, lv4, zwh] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String, lv4, zwh] */
    public final Object o(int i, int i2, la3 la3Var, String str) {
        wea weaVar;
        lv4 lv4Var;
        wea weaVar2;
        jc3 jc3Var;
        ?? r5;
        Object objE;
        int i3;
        int i4;
        String str2;
        lv4 lv4Var2;
        String str3;
        zwh zwhVar;
        int i5;
        String strValueOf;
        String str4;
        int i6;
        int i7;
        String str5;
        wea weaVar3;
        wea weaVar4;
        int i8;
        int i9;
        String str6;
        int i10;
        ?? r6;
        lv4 lv4Var3;
        String str7;
        int i11;
        int i12;
        String str8;
        String str9;
        ?? r7;
        int i13;
        int i14;
        int i15 = i;
        int i16 = i2;
        String str10 = str;
        if (la3Var instanceof wea) {
            weaVar = (wea) la3Var;
            int i17 = weaVar.E;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                weaVar.E = i17 - Integer.MIN_VALUE;
            } else {
                weaVar = new wea(this, la3Var);
            }
        } else {
            weaVar = new wea(this, la3Var);
        }
        wea weaVar5 = weaVar;
        Object objH = weaVar5.C;
        int i18 = weaVar5.E;
        byte b = 6;
        byte b2 = 4;
        wu4 wu4Var = this.f;
        jc3 jc3Var2 = jc3.q;
        switch (i18) {
            case 0:
                d26.N(objH);
                weaVar5.v = str10;
                weaVar5.z = i15;
                weaVar5.A = i16;
                weaVar5.E = 1;
                objH = wu4Var.h(i15, i16, weaVar5, str10);
                if (objH == jc3Var2) {
                    return jc3Var2;
                }
                lv4Var = (lv4) objH;
                if (lv4Var == null && (str3 = lv4Var.e) != null) {
                    return new Integer(Integer.parseInt(str3));
                }
                weaVar5.v = str10;
                weaVar5.w = lv4Var;
                weaVar5.z = i15;
                weaVar5.A = i16;
                weaVar5.E = 2;
                bm2 bm2Var = this.j.a;
                qo6 qo6Var = qo6.b;
                weaVar2 = weaVar5;
                vmh vmhVar = new vmh(str10, i15, i16, b2);
                s9i s9iVar = new s9i(bm2Var, (byte) 9);
                jc3Var = jc3Var2;
                r5 = 0;
                objE = bm2Var.e(qo6Var, "shows/{id}/seasons/{season}/episodes/{episode}", vmhVar, s9iVar, weaVar2);
                if (objE != jc3Var) {
                    return jc3Var;
                }
                i3 = i15;
                i4 = i16;
                str2 = str10;
                lv4Var2 = lv4Var;
                objH = objE;
                zwhVar = (zwh) ((pbd) objH).d;
                if (zwhVar == null) {
                    StringBuilder sbN = b3.n("Failed to get episode Trakt ID: showBackendId=", i3, str2, ", s=", ", e=");
                    sbN.append(i4);
                    throw new IllegalStateException(sbN.toString().toString());
                }
                i5 = zwhVar.f.a;
                strValueOf = String.valueOf(i5);
                if (lv4Var2 != null) {
                    weaVar2.v = r5;
                    weaVar2.w = r5;
                    weaVar2.x = r5;
                    weaVar2.y = r5;
                    weaVar2.z = i3;
                    weaVar2.A = i4;
                    weaVar2.B = i5;
                    weaVar2.E = 3;
                    if (wu4Var.E(i3, i4, weaVar2, str2, strValueOf) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                } else {
                    str4 = strValueOf;
                    i6 = i4;
                    i7 = i3;
                    str5 = str2;
                    weaVar2.v = str5;
                    weaVar2.w = r5;
                    weaVar2.x = zwhVar;
                    weaVar2.y = str4;
                    weaVar2.z = i7;
                    weaVar2.A = i6;
                    weaVar2.B = i5;
                    weaVar2.E = 4;
                    weaVar3 = weaVar2;
                    weaVar4 = weaVar3;
                    if (rud.f(this.e, str5, i7, null, weaVar3, 12) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                    i9 = i6;
                    str6 = str5;
                    i10 = i7;
                    r6 = r5;
                    String str11 = str4;
                    yyh yyhVar = zwhVar.f;
                    lv4Var3 = new lv4(str6, i10, i9, str11, yyhVar.d, yyhVar.c, zwhVar.l, zwhVar.d, false, null, null, null, null, zwhVar.h, zwhVar.i, 0, null, null, null, 4144641);
                    str7 = str6;
                    i11 = i10;
                    i12 = i9;
                    str8 = str11;
                    weaVar4.v = str7;
                    weaVar4.w = r6;
                    weaVar4.x = r6;
                    weaVar4.y = str8;
                    weaVar4.z = i11;
                    weaVar4.A = i12;
                    weaVar4.B = i8;
                    weaVar4.E = 5;
                    if (leg.M0(weaVar4, new xg3(b, r6, wu4Var, lv4Var3), wu4Var.a, false, true) != jc3Var) {
                        return jc3Var;
                    }
                    str9 = str7;
                    r7 = r6;
                    i13 = i12;
                    i14 = i11;
                    weaVar4.v = r7;
                    weaVar4.w = r7;
                    weaVar4.x = r7;
                    weaVar4.y = r7;
                    weaVar4.z = i14;
                    weaVar4.A = i13;
                    weaVar4.B = i8;
                    weaVar4.E = 6;
                    if (wu4Var.E(i14, i13, weaVar4, str9, str8) == jc3Var) {
                        return jc3Var;
                    }
                }
                return new Integer(i8);
            case 1:
                int i19 = weaVar5.A;
                int i20 = weaVar5.z;
                str10 = weaVar5.v;
                d26.N(objH);
                i16 = i19;
                i15 = i20;
                lv4Var = (lv4) objH;
                if (lv4Var == null) {
                    break;
                }
                weaVar5.v = str10;
                weaVar5.w = lv4Var;
                weaVar5.z = i15;
                weaVar5.A = i16;
                weaVar5.E = 2;
                bm2 bm2Var2 = this.j.a;
                qo6 qo6Var2 = qo6.b;
                weaVar2 = weaVar5;
                vmh vmhVar2 = new vmh(str10, i15, i16, b2);
                s9i s9iVar2 = new s9i(bm2Var2, (byte) 9);
                jc3Var = jc3Var2;
                r5 = 0;
                objE = bm2Var2.e(qo6Var2, "shows/{id}/seasons/{season}/episodes/{episode}", vmhVar2, s9iVar2, weaVar2);
                if (objE != jc3Var) {
                    return jc3Var;
                }
                i3 = i15;
                i4 = i16;
                str2 = str10;
                lv4Var2 = lv4Var;
                objH = objE;
                zwhVar = (zwh) ((pbd) objH).d;
                if (zwhVar == null) {
                    StringBuilder sbN2 = b3.n("Failed to get episode Trakt ID: showBackendId=", i3, str2, ", s=", ", e=");
                    sbN2.append(i4);
                    throw new IllegalStateException(sbN2.toString().toString());
                }
                i5 = zwhVar.f.a;
                strValueOf = String.valueOf(i5);
                if (lv4Var2 != null) {
                    weaVar2.v = r5;
                    weaVar2.w = r5;
                    weaVar2.x = r5;
                    weaVar2.y = r5;
                    weaVar2.z = i3;
                    weaVar2.A = i4;
                    weaVar2.B = i5;
                    weaVar2.E = 3;
                    if (wu4Var.E(i3, i4, weaVar2, str2, strValueOf) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                } else {
                    str4 = strValueOf;
                    i6 = i4;
                    i7 = i3;
                    str5 = str2;
                    weaVar2.v = str5;
                    weaVar2.w = r5;
                    weaVar2.x = zwhVar;
                    weaVar2.y = str4;
                    weaVar2.z = i7;
                    weaVar2.A = i6;
                    weaVar2.B = i5;
                    weaVar2.E = 4;
                    weaVar3 = weaVar2;
                    weaVar4 = weaVar3;
                    if (rud.f(this.e, str5, i7, null, weaVar3, 12) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                    i9 = i6;
                    str6 = str5;
                    i10 = i7;
                    r6 = r5;
                    String str12 = str4;
                    yyh yyhVar2 = zwhVar.f;
                    lv4Var3 = new lv4(str6, i10, i9, str12, yyhVar2.d, yyhVar2.c, zwhVar.l, zwhVar.d, false, null, null, null, null, zwhVar.h, zwhVar.i, 0, null, null, null, 4144641);
                    str7 = str6;
                    i11 = i10;
                    i12 = i9;
                    str8 = str12;
                    weaVar4.v = str7;
                    weaVar4.w = r6;
                    weaVar4.x = r6;
                    weaVar4.y = str8;
                    weaVar4.z = i11;
                    weaVar4.A = i12;
                    weaVar4.B = i8;
                    weaVar4.E = 5;
                    if (leg.M0(weaVar4, new xg3(b, r6, wu4Var, lv4Var3), wu4Var.a, false, true) != jc3Var) {
                        return jc3Var;
                    }
                    str9 = str7;
                    r7 = r6;
                    i13 = i12;
                    i14 = i11;
                    weaVar4.v = r7;
                    weaVar4.w = r7;
                    weaVar4.x = r7;
                    weaVar4.y = r7;
                    weaVar4.z = i14;
                    weaVar4.A = i13;
                    weaVar4.B = i8;
                    weaVar4.E = 6;
                    if (wu4Var.E(i14, i13, weaVar4, str9, str8) == jc3Var) {
                        return jc3Var;
                    }
                }
                return new Integer(i8);
            case 2:
                int i21 = weaVar5.A;
                int i22 = weaVar5.z;
                lv4Var2 = weaVar5.w;
                String str13 = weaVar5.v;
                d26.N(objH);
                i4 = i21;
                str2 = str13;
                r5 = 0;
                jc3Var = jc3Var2;
                weaVar2 = weaVar5;
                i3 = i22;
                zwhVar = (zwh) ((pbd) objH).d;
                if (zwhVar == null) {
                    StringBuilder sbN3 = b3.n("Failed to get episode Trakt ID: showBackendId=", i3, str2, ", s=", ", e=");
                    sbN3.append(i4);
                    throw new IllegalStateException(sbN3.toString().toString());
                }
                i5 = zwhVar.f.a;
                strValueOf = String.valueOf(i5);
                if (lv4Var2 != null) {
                    weaVar2.v = r5;
                    weaVar2.w = r5;
                    weaVar2.x = r5;
                    weaVar2.y = r5;
                    weaVar2.z = i3;
                    weaVar2.A = i4;
                    weaVar2.B = i5;
                    weaVar2.E = 3;
                    if (wu4Var.E(i3, i4, weaVar2, str2, strValueOf) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                } else {
                    str4 = strValueOf;
                    i6 = i4;
                    i7 = i3;
                    str5 = str2;
                    weaVar2.v = str5;
                    weaVar2.w = r5;
                    weaVar2.x = zwhVar;
                    weaVar2.y = str4;
                    weaVar2.z = i7;
                    weaVar2.A = i6;
                    weaVar2.B = i5;
                    weaVar2.E = 4;
                    weaVar3 = weaVar2;
                    weaVar4 = weaVar3;
                    if (rud.f(this.e, str5, i7, null, weaVar3, 12) == jc3Var) {
                        return jc3Var;
                    }
                    i8 = i5;
                    i9 = i6;
                    str6 = str5;
                    i10 = i7;
                    r6 = r5;
                    String str14 = str4;
                    yyh yyhVar3 = zwhVar.f;
                    lv4Var3 = new lv4(str6, i10, i9, str14, yyhVar3.d, yyhVar3.c, zwhVar.l, zwhVar.d, false, null, null, null, null, zwhVar.h, zwhVar.i, 0, null, null, null, 4144641);
                    str7 = str6;
                    i11 = i10;
                    i12 = i9;
                    str8 = str14;
                    weaVar4.v = str7;
                    weaVar4.w = r6;
                    weaVar4.x = r6;
                    weaVar4.y = str8;
                    weaVar4.z = i11;
                    weaVar4.A = i12;
                    weaVar4.B = i8;
                    weaVar4.E = 5;
                    if (leg.M0(weaVar4, new xg3(b, r6, wu4Var, lv4Var3), wu4Var.a, false, true) != jc3Var) {
                        return jc3Var;
                    }
                    str9 = str7;
                    r7 = r6;
                    i13 = i12;
                    i14 = i11;
                    weaVar4.v = r7;
                    weaVar4.w = r7;
                    weaVar4.x = r7;
                    weaVar4.y = r7;
                    weaVar4.z = i14;
                    weaVar4.A = i13;
                    weaVar4.B = i8;
                    weaVar4.E = 6;
                    if (wu4Var.E(i14, i13, weaVar4, str9, str8) == jc3Var) {
                        return jc3Var;
                    }
                }
                return new Integer(i8);
            case 3:
            case 6:
                i8 = weaVar5.B;
                d26.N(objH);
                return new Integer(i8);
            case 4:
                i8 = weaVar5.B;
                int i23 = weaVar5.A;
                int i24 = weaVar5.z;
                str4 = weaVar5.y;
                zwh zwhVar2 = weaVar5.x;
                String str15 = weaVar5.v;
                d26.N(objH);
                i9 = i23;
                i10 = i24;
                zwhVar = zwhVar2;
                r6 = 0;
                jc3Var = jc3Var2;
                str6 = str15;
                weaVar4 = weaVar5;
                String str16 = str4;
                yyh yyhVar4 = zwhVar.f;
                lv4Var3 = new lv4(str6, i10, i9, str16, yyhVar4.d, yyhVar4.c, zwhVar.l, zwhVar.d, false, null, null, null, null, zwhVar.h, zwhVar.i, 0, null, null, null, 4144641);
                str7 = str6;
                i11 = i10;
                i12 = i9;
                str8 = str16;
                weaVar4.v = str7;
                weaVar4.w = r6;
                weaVar4.x = r6;
                weaVar4.y = str8;
                weaVar4.z = i11;
                weaVar4.A = i12;
                weaVar4.B = i8;
                weaVar4.E = 5;
                if (leg.M0(weaVar4, new xg3(b, r6, wu4Var, lv4Var3), wu4Var.a, false, true) != jc3Var) {
                    return jc3Var;
                }
                str9 = str7;
                r7 = r6;
                i13 = i12;
                i14 = i11;
                weaVar4.v = r7;
                weaVar4.w = r7;
                weaVar4.x = r7;
                weaVar4.y = r7;
                weaVar4.z = i14;
                weaVar4.A = i13;
                weaVar4.B = i8;
                weaVar4.E = 6;
                if (wu4Var.E(i14, i13, weaVar4, str9, str8) == jc3Var) {
                    return jc3Var;
                }
                return new Integer(i8);
            case 5:
                i8 = weaVar5.B;
                i12 = weaVar5.A;
                i11 = weaVar5.z;
                str8 = weaVar5.y;
                String str17 = weaVar5.v;
                d26.N(objH);
                str9 = str17;
                r7 = 0;
                jc3Var = jc3Var2;
                weaVar4 = weaVar5;
                i13 = i12;
                i14 = i11;
                weaVar4.v = r7;
                weaVar4.w = r7;
                weaVar4.x = r7;
                weaVar4.y = r7;
                weaVar4.z = i14;
                weaVar4.A = i13;
                weaVar4.B = i8;
                weaVar4.E = 6;
                if (wu4Var.E(i14, i13, weaVar4, str9, str8) == jc3Var) {
                    return jc3Var;
                }
                return new Integer(i8);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(int i, la3 la3Var, String str) {
        xea xeaVar;
        if (la3Var instanceof xea) {
            xeaVar = (xea) la3Var;
            int i2 = xeaVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xeaVar.z = i2 - Integer.MIN_VALUE;
            } else {
                xeaVar = new xea(this, la3Var);
            }
        } else {
            xeaVar = new xea(this, la3Var);
        }
        Object objF = xeaVar.x;
        int i3 = xeaVar.z;
        if (i3 == 0) {
            d26.N(objF);
            xeaVar.v = str;
            xeaVar.w = i;
            xeaVar.z = 1;
            objF = this.b.f(xeaVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = xeaVar.w;
            str = xeaVar.v;
            d26.N(objF);
        }
        for (Object obj : (Iterable) objF) {
            cea ceaVar = (cea) obj;
            if (ceaVar.g() == wh9.v && e77.i(ceaVar.a(), str) && ceaVar.i() == i) {
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object q(int i, la3 la3Var, String str) {
        yea yeaVar;
        yea yeaVar2;
        jc3 jc3Var;
        String str2;
        xzd xzdVar;
        String strB;
        int i2;
        p8i p8iVar;
        yyh yyhVarE;
        yea yeaVar3;
        int i3;
        int i4;
        String str3;
        int i5 = i;
        String str4 = str;
        if (la3Var instanceof yea) {
            yeaVar = (yea) la3Var;
            int i6 = yeaVar.C;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                yeaVar.C = i6 - Integer.MIN_VALUE;
            } else {
                yeaVar = new yea(this, la3Var);
            }
        } else {
            yeaVar = new yea(this, la3Var);
        }
        yea yeaVar4 = yeaVar;
        Object objH = yeaVar4.A;
        int i7 = yeaVar4.C;
        rud rudVar = this.e;
        jc3 jc3Var2 = jc3.q;
        if (i7 != 0) {
            if (i7 == 1) {
                i5 = yeaVar4.y;
                str4 = yeaVar4.v;
                d26.N(objH);
            } else if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 == 4) {
                        i3 = yeaVar4.z;
                        i4 = yeaVar4.y;
                        str3 = yeaVar4.x;
                        String str5 = yeaVar4.v;
                        d26.N(objH);
                        str2 = str5;
                        jc3Var = jc3Var2;
                        yeaVar3 = yeaVar4;
                        yeaVar3.v = null;
                        yeaVar3.w = null;
                        yeaVar3.x = null;
                        yeaVar3.y = i4;
                        yeaVar3.z = i3;
                        yeaVar3.C = 5;
                        if (rudVar.r(i4, yeaVar3, str2, str3) == jc3Var) {
                            return jc3Var;
                        }
                    } else if (i7 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                i3 = yeaVar4.z;
                d26.N(objH);
            } else {
                i5 = yeaVar4.y;
                xzdVar = yeaVar4.w;
                String str6 = yeaVar4.v;
                d26.N(objH);
                str2 = str6;
                jc3Var = jc3Var2;
                yeaVar2 = yeaVar4;
                i2 = i5;
                p8iVar = (p8i) ((pbd) objH).d;
                if (p8iVar != null || (yyhVarE = p8iVar.e()) == null) {
                    throw new IllegalStateException(("Failed to get season Trakt ID: showBackendId=" + str2 + ", season=" + i2).toString());
                }
                int i8 = yyhVarE.a;
                String strValueOf = String.valueOf(i8);
                rud rudVar2 = this.e;
                if (xzdVar != null) {
                    yeaVar2.v = null;
                    yeaVar2.w = null;
                    yeaVar2.x = null;
                    yeaVar2.y = i2;
                    yeaVar2.z = i8;
                    yeaVar2.C = 3;
                    if (rudVar2.r(i2, yeaVar2, str2, strValueOf) == jc3Var) {
                        return jc3Var;
                    }
                    i3 = i8;
                } else {
                    yeaVar2.v = str2;
                    yeaVar2.w = null;
                    yeaVar2.x = strValueOf;
                    yeaVar2.y = i2;
                    yeaVar2.z = i8;
                    yeaVar2.C = 4;
                    yea yeaVar5 = yeaVar2;
                    yeaVar3 = yeaVar5;
                    if (rud.f(rudVar2, str2, i2, strValueOf, yeaVar5, 8) == jc3Var) {
                        return jc3Var;
                    }
                    i3 = i8;
                    i4 = i2;
                    str3 = strValueOf;
                    yeaVar3.v = null;
                    yeaVar3.w = null;
                    yeaVar3.x = null;
                    yeaVar3.y = i4;
                    yeaVar3.z = i3;
                    yeaVar3.C = 5;
                    if (rudVar.r(i4, yeaVar3, str2, str3) == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            return new Integer(i3);
        }
        d26.N(objH);
        yeaVar4.v = str4;
        yeaVar4.y = i5;
        yeaVar4.C = 1;
        objH = rudVar.h(i5, yeaVar4, str4);
        if (objH == jc3Var2) {
            return jc3Var2;
        }
        xzd xzdVar2 = (xzd) objH;
        if (xzdVar2 != null && (strB = xzdVar2.b()) != null) {
            return new Integer(Integer.parseInt(strB));
        }
        yeaVar4.v = str4;
        yeaVar4.w = xzdVar2;
        yeaVar4.y = i5;
        yeaVar4.C = 2;
        bm2 bm2Var = this.j.a;
        yeaVar2 = yeaVar4;
        jc3Var = jc3Var2;
        Object objE = bm2Var.e(qo6.b, "shows/{id}/seasons/{season}/info", new xn8(str4, i5, (byte) 12), new t9i(bm2Var, (byte) 15), yeaVar2);
        if (objE == jc3Var) {
            return jc3Var;
        }
        str2 = str4;
        xzdVar = xzdVar2;
        objH = objE;
        i2 = i5;
        p8iVar = (p8i) ((pbd) objH).d;
        if (p8iVar != null) {
        }
        throw new IllegalStateException(("Failed to get season Trakt ID: showBackendId=" + str2 + ", season=" + i2).toString());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3 A[PHI: r1 r3 r11 r12 r13 r14
      0x00e3: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v1 java.lang.Object) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r3v5 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r11v4 int) = (r11v2 int), (r11v5 int) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r12v4 java.lang.String) = (r12v2 java.lang.String), (r12v5 java.lang.String) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r13v4 java.lang.Integer) = (r13v2 java.lang.Integer), (r13v5 java.lang.Integer) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r14v5 java.lang.String) = (r14v3 java.lang.String), (r14v6 java.lang.String) binds: [B:26:0x00e1, B:18:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0100 A[PHI: r1 r3 r11 r12 r13 r14
      0x0100: PHI (r1v12 java.lang.Object) = (r1v11 java.lang.Object), (r1v1 java.lang.Object) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r3v7 boolean) = (r3v5 boolean), (r3v9 boolean) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r11v6 int) = (r11v4 int), (r11v8 int) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r12v6 java.lang.String) = (r12v4 java.lang.String), (r12v9 java.lang.String) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r13v6 java.lang.Integer) = (r13v4 java.lang.Integer), (r13v9 java.lang.Integer) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r14v7 java.lang.String) = (r14v5 java.lang.String), (r14v9 java.lang.String) binds: [B:28:0x00fe, B:17:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0104  */
    /* JADX WARN: Code duplicated, block: B:33:0x010a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0160  */
    /* JADX WARN: Code duplicated, block: B:37:0x0174  */
    /* JADX WARN: Code duplicated, block: B:39:0x017e  */
    /* JADX WARN: Code duplicated, block: B:41:0x019f  */
    /* JADX WARN: Code duplicated, block: B:44:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x01af  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01de  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x020b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0253 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Integer, java.lang.String, pp9] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [rm9] */
    public final Object r(String str, int i, Integer num, String str2, boolean z, la3 la3Var) {
        zea zeaVar;
        String str3;
        Integer num2;
        boolean z2;
        String str4;
        int i2;
        pp9 pp9Var;
        int iC;
        kfa kfaVar;
        String str5;
        int i3;
        String str6;
        boolean z3;
        Integer num3;
        String str7;
        pp9 pp9Var2;
        String str8;
        Object objR;
        pp9 pp9Var3;
        boolean z4;
        int i4;
        int i5;
        String str9;
        Integer num4;
        String str10;
        Integer num5;
        ?? rm9Var;
        int iIntValue;
        int i6;
        Integer num6;
        ?? r15;
        int i7;
        boolean z5;
        String str11;
        Integer num7;
        ?? B;
        ?? E;
        ?? F;
        ym9 ym9Var;
        String str12;
        lv4 lv4Var;
        ?? r17;
        String str13;
        String str14;
        if (la3Var instanceof zea) {
            zeaVar = (zea) la3Var;
            int i8 = zeaVar.G;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                zeaVar.G = i8 - Integer.MIN_VALUE;
            } else {
                zeaVar = new zea(this, la3Var);
            }
        } else {
            zeaVar = new zea(this, la3Var);
        }
        Object objK = zeaVar.E;
        int i9 = zeaVar.G;
        mua muaVar = this.n;
        woi woiVar = woi.a;
        Integer num8 = null;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        jc3 jc3Var = jc3.q;
        switch (i9) {
            case 0:
                d26.N(objK);
                zeaVar.v = str;
                zeaVar.w = num;
                zeaVar.x = str2;
                zeaVar.A = i;
                zeaVar.D = z;
                zeaVar.G = 1;
                Object objC = muaVar.c(this.a, zeaVar);
                if (objC != jc3Var) {
                    str3 = str;
                    objK = objC;
                    num2 = num;
                    z2 = z;
                    str4 = str2;
                    i2 = i;
                    if (((Boolean) objK).booleanValue()) {
                        zeaVar.v = str3;
                        zeaVar.w = num2;
                        zeaVar.x = str4;
                        zeaVar.A = i2;
                        zeaVar.D = z2;
                        zeaVar.G = 2;
                        objK = this.h.k(str3, zeaVar);
                        if (objK != jc3Var) {
                            c8 c8Var = new c8((byte) 17, z6 ? 1 : 0, this, str3);
                            zeaVar.v = str3;
                            zeaVar.w = num2;
                            zeaVar.x = str4;
                            zeaVar.A = i2;
                            zeaVar.D = z2;
                            zeaVar.G = 3;
                            objK = k2a.Q((cze) objK, c8Var, zeaVar);
                            if (objK != jc3Var) {
                                pp9Var = (pp9) objK;
                                if (pp9Var != null) {
                                    iC = pp9Var.c();
                                    if (num2 == null) {
                                        int i10 = i2;
                                        String str15 = str3;
                                        str8 = null;
                                        kfaVar = this;
                                        gt5[] gt5VarArr = {new afa(this, str15, i10, z9 ? 1 : 0, (byte) 0), new afa(this, str15, i10, z8 ? 1 : 0, (byte) 1), new bfa(this, iC, i10, z7 ? 1 : 0, (byte) 0)};
                                        zeaVar.v = str3;
                                        zeaVar.w = num2;
                                        zeaVar.x = str4;
                                        zeaVar.y = pp9Var;
                                        zeaVar.A = i2;
                                        zeaVar.D = z2;
                                        zeaVar.B = iC;
                                        zeaVar.G = 4;
                                        objR = yg7.R(iC, gt5VarArr, zeaVar);
                                        if (objR != jc3Var) {
                                            objK = objR;
                                            pp9Var3 = pp9Var;
                                            z4 = z2;
                                            i4 = iC;
                                            i5 = i2;
                                            str9 = str4;
                                            num4 = num2;
                                            str10 = str3;
                                            num8 = (Integer) objK;
                                            num3 = num4;
                                            pp9Var2 = pp9Var3;
                                            str6 = str10;
                                            str7 = str9;
                                            i2 = i5;
                                            z3 = z4;
                                            i3 = i4;
                                            str5 = str8;
                                            if (num3 == null) {
                                                iIntValue = num3.intValue();
                                                zeaVar.v = str5;
                                                zeaVar.w = num3;
                                                zeaVar.x = str7;
                                                zeaVar.y = pp9Var2;
                                                zeaVar.z = num8;
                                                zeaVar.A = i2;
                                                zeaVar.D = z3;
                                                zeaVar.B = i3;
                                                zeaVar.C = iIntValue;
                                                zeaVar.G = 5;
                                                objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                                if (objK != jc3Var) {
                                                    i6 = i2;
                                                    num6 = num8;
                                                    str12 = str5;
                                                    int i11 = iIntValue;
                                                    lv4Var = (lv4) objK;
                                                    if (lv4Var != null) {
                                                        r17 = lv4Var.f;
                                                    } else {
                                                        r17 = str12;
                                                    }
                                                    if (lv4Var != null) {
                                                        str13 = lv4Var.i;
                                                        str14 = lv4Var.h;
                                                    } else {
                                                        String str16 = str12;
                                                        str13 = str16;
                                                        str14 = str16;
                                                    }
                                                    num5 = num6;
                                                    rm9Var = new rm9((Integer) r17, i6, i11, (Long) null, str13, dr4.q(str14), 72);
                                                    i2 = i6;
                                                    r15 = str12;
                                                    i7 = i3;
                                                    z5 = z3;
                                                    str11 = str7;
                                                    num7 = num3;
                                                    if (rm9Var != 0 || rm9Var.h()) {
                                                        bn9 bn9Var = bn9.A;
                                                        String strB = pp9Var2.b();
                                                        Integer numE = pp9Var2.e();
                                                        String strA = pp9Var2.a();
                                                        Integer numD = pp9Var2.d();
                                                        if (rm9Var != 0) {
                                                            F = rm9Var.f();
                                                            E = rm9Var.e();
                                                            B = rm9Var.b();
                                                        } else {
                                                            ?? r32 = r15;
                                                            ?? r33 = r32;
                                                            B = r33;
                                                            F = r32;
                                                            E = r33;
                                                        }
                                                        ym9Var = new ym9(bn9Var, kfaVar.a, false, i7, strB, numE, strA, numD, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                        zeaVar.v = r15;
                                                        zeaVar.w = r15;
                                                        zeaVar.x = r15;
                                                        zeaVar.y = r15;
                                                        zeaVar.z = r15;
                                                        zeaVar.A = i2;
                                                        zeaVar.D = z5;
                                                        zeaVar.B = i7;
                                                        zeaVar.G = 6;
                                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                num5 = num8;
                                                rm9Var = str5;
                                                r15 = str5;
                                                i7 = i3;
                                                z5 = z3;
                                                str11 = str7;
                                                num7 = num3;
                                                if (rm9Var != 0) {
                                                    bn9 bn9Var2 = bn9.A;
                                                    String strB2 = pp9Var2.b();
                                                    Integer numE2 = pp9Var2.e();
                                                    String strA2 = pp9Var2.a();
                                                    Integer numD2 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r34 = r15;
                                                        ?? r35 = r34;
                                                        B = r35;
                                                        F = r34;
                                                        E = r35;
                                                    }
                                                    ym9Var = new ym9(bn9Var2, kfaVar.a, false, i7, strB2, numE2, strA2, numD2, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                } else {
                                                    bn9 bn9Var3 = bn9.A;
                                                    String strB3 = pp9Var2.b();
                                                    Integer numE3 = pp9Var2.e();
                                                    String strA3 = pp9Var2.a();
                                                    Integer numD3 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r36 = r15;
                                                        ?? r37 = r36;
                                                        B = r37;
                                                        F = r36;
                                                        E = r37;
                                                    }
                                                    ym9Var = new ym9(bn9Var3, kfaVar.a, false, i7, strB3, numE3, strA3, numD3, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        kfaVar = this;
                                        str5 = null;
                                        i3 = iC;
                                        str6 = str3;
                                        z3 = z2;
                                        num3 = num2;
                                        str7 = str4;
                                        pp9Var2 = pp9Var;
                                        if (num3 == null) {
                                            iIntValue = num3.intValue();
                                            zeaVar.v = str5;
                                            zeaVar.w = num3;
                                            zeaVar.x = str7;
                                            zeaVar.y = pp9Var2;
                                            zeaVar.z = num8;
                                            zeaVar.A = i2;
                                            zeaVar.D = z3;
                                            zeaVar.B = i3;
                                            zeaVar.C = iIntValue;
                                            zeaVar.G = 5;
                                            objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                            if (objK != jc3Var) {
                                                i6 = i2;
                                                num6 = num8;
                                                str12 = str5;
                                                int i12 = iIntValue;
                                                lv4Var = (lv4) objK;
                                                if (lv4Var != null) {
                                                    r17 = lv4Var.f;
                                                } else {
                                                    r17 = str12;
                                                }
                                                if (lv4Var != null) {
                                                    str13 = lv4Var.i;
                                                    str14 = lv4Var.h;
                                                } else {
                                                    String str17 = str12;
                                                    str13 = str17;
                                                    str14 = str17;
                                                }
                                                num5 = num6;
                                                rm9Var = new rm9((Integer) r17, i6, i12, (Long) null, str13, dr4.q(str14), 72);
                                                i2 = i6;
                                                r15 = str12;
                                                i7 = i3;
                                                z5 = z3;
                                                str11 = str7;
                                                num7 = num3;
                                                if (rm9Var != 0) {
                                                    bn9 bn9Var4 = bn9.A;
                                                    String strB4 = pp9Var2.b();
                                                    Integer numE4 = pp9Var2.e();
                                                    String strA4 = pp9Var2.a();
                                                    Integer numD4 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r38 = r15;
                                                        ?? r39 = r38;
                                                        B = r39;
                                                        F = r38;
                                                        E = r39;
                                                    }
                                                    ym9Var = new ym9(bn9Var4, kfaVar.a, false, i7, strB4, numE4, strA4, numD4, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                } else {
                                                    bn9 bn9Var5 = bn9.A;
                                                    String strB5 = pp9Var2.b();
                                                    Integer numE5 = pp9Var2.e();
                                                    String strA5 = pp9Var2.a();
                                                    Integer numD5 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r310 = r15;
                                                        ?? r311 = r310;
                                                        B = r311;
                                                        F = r310;
                                                        E = r311;
                                                    }
                                                    ym9Var = new ym9(bn9Var5, kfaVar.a, false, i7, strB5, numE5, strA5, numD5, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                }
                                            }
                                        } else {
                                            num5 = num8;
                                            rm9Var = str5;
                                            r15 = str5;
                                            i7 = i3;
                                            z5 = z3;
                                            str11 = str7;
                                            num7 = num3;
                                            if (rm9Var != 0) {
                                                bn9 bn9Var6 = bn9.A;
                                                String strB6 = pp9Var2.b();
                                                Integer numE6 = pp9Var2.e();
                                                String strA6 = pp9Var2.a();
                                                Integer numD6 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r312 = r15;
                                                    ?? r313 = r312;
                                                    B = r313;
                                                    F = r312;
                                                    E = r313;
                                                }
                                                ym9Var = new ym9(bn9Var6, kfaVar.a, false, i7, strB6, numE6, strA6, numD6, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            } else {
                                                bn9 bn9Var7 = bn9.A;
                                                String strB7 = pp9Var2.b();
                                                Integer numE7 = pp9Var2.e();
                                                String strA7 = pp9Var2.a();
                                                Integer numD7 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r314 = r15;
                                                    ?? r315 = r314;
                                                    B = r315;
                                                    F = r314;
                                                    E = r315;
                                                }
                                                ym9Var = new ym9(bn9Var7, kfaVar.a, false, i7, strB7, numE7, strA7, numD7, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 1:
                z2 = zeaVar.D;
                i2 = zeaVar.A;
                str4 = zeaVar.x;
                num2 = zeaVar.w;
                str3 = zeaVar.v;
                d26.N(objK);
                if (((Boolean) objK).booleanValue()) {
                    zeaVar.v = str3;
                    zeaVar.w = num2;
                    zeaVar.x = str4;
                    zeaVar.A = i2;
                    zeaVar.D = z2;
                    zeaVar.G = 2;
                    objK = this.h.k(str3, zeaVar);
                    if (objK != jc3Var) {
                        c8 c8Var2 = new c8((byte) 17, z6 ? 1 : 0, this, str3);
                        zeaVar.v = str3;
                        zeaVar.w = num2;
                        zeaVar.x = str4;
                        zeaVar.A = i2;
                        zeaVar.D = z2;
                        zeaVar.G = 3;
                        objK = k2a.Q((cze) objK, c8Var2, zeaVar);
                        if (objK != jc3Var) {
                            pp9Var = (pp9) objK;
                            if (pp9Var != null) {
                                iC = pp9Var.c();
                                if (num2 == null) {
                                    int i13 = i2;
                                    String str18 = str3;
                                    str8 = null;
                                    kfaVar = this;
                                    gt5[] gt5VarArr2 = {new afa(this, str18, i13, z9 ? 1 : 0, (byte) 0), new afa(this, str18, i13, z8 ? 1 : 0, (byte) 1), new bfa(this, iC, i13, z7 ? 1 : 0, (byte) 0)};
                                    zeaVar.v = str3;
                                    zeaVar.w = num2;
                                    zeaVar.x = str4;
                                    zeaVar.y = pp9Var;
                                    zeaVar.A = i2;
                                    zeaVar.D = z2;
                                    zeaVar.B = iC;
                                    zeaVar.G = 4;
                                    objR = yg7.R(iC, gt5VarArr2, zeaVar);
                                    if (objR != jc3Var) {
                                        objK = objR;
                                        pp9Var3 = pp9Var;
                                        z4 = z2;
                                        i4 = iC;
                                        i5 = i2;
                                        str9 = str4;
                                        num4 = num2;
                                        str10 = str3;
                                        num8 = (Integer) objK;
                                        num3 = num4;
                                        pp9Var2 = pp9Var3;
                                        str6 = str10;
                                        str7 = str9;
                                        i2 = i5;
                                        z3 = z4;
                                        i3 = i4;
                                        str5 = str8;
                                        if (num3 == null) {
                                            iIntValue = num3.intValue();
                                            zeaVar.v = str5;
                                            zeaVar.w = num3;
                                            zeaVar.x = str7;
                                            zeaVar.y = pp9Var2;
                                            zeaVar.z = num8;
                                            zeaVar.A = i2;
                                            zeaVar.D = z3;
                                            zeaVar.B = i3;
                                            zeaVar.C = iIntValue;
                                            zeaVar.G = 5;
                                            objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                            if (objK != jc3Var) {
                                                i6 = i2;
                                                num6 = num8;
                                                str12 = str5;
                                                int i14 = iIntValue;
                                                lv4Var = (lv4) objK;
                                                if (lv4Var != null) {
                                                    r17 = lv4Var.f;
                                                } else {
                                                    r17 = str12;
                                                }
                                                if (lv4Var != null) {
                                                    str13 = lv4Var.i;
                                                    str14 = lv4Var.h;
                                                } else {
                                                    String str19 = str12;
                                                    str13 = str19;
                                                    str14 = str19;
                                                }
                                                num5 = num6;
                                                rm9Var = new rm9((Integer) r17, i6, i14, (Long) null, str13, dr4.q(str14), 72);
                                                i2 = i6;
                                                r15 = str12;
                                                i7 = i3;
                                                z5 = z3;
                                                str11 = str7;
                                                num7 = num3;
                                                if (rm9Var != 0) {
                                                    bn9 bn9Var8 = bn9.A;
                                                    String strB8 = pp9Var2.b();
                                                    Integer numE8 = pp9Var2.e();
                                                    String strA8 = pp9Var2.a();
                                                    Integer numD8 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r316 = r15;
                                                        ?? r317 = r316;
                                                        B = r317;
                                                        F = r316;
                                                        E = r317;
                                                    }
                                                    ym9Var = new ym9(bn9Var8, kfaVar.a, false, i7, strB8, numE8, strA8, numD8, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                } else {
                                                    bn9 bn9Var9 = bn9.A;
                                                    String strB9 = pp9Var2.b();
                                                    Integer numE9 = pp9Var2.e();
                                                    String strA9 = pp9Var2.a();
                                                    Integer numD9 = pp9Var2.d();
                                                    if (rm9Var != 0) {
                                                        F = rm9Var.f();
                                                        E = rm9Var.e();
                                                        B = rm9Var.b();
                                                    } else {
                                                        ?? r318 = r15;
                                                        ?? r319 = r318;
                                                        B = r319;
                                                        F = r318;
                                                        E = r319;
                                                    }
                                                    ym9Var = new ym9(bn9Var9, kfaVar.a, false, i7, strB9, numE9, strA9, numD9, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                    zeaVar.v = r15;
                                                    zeaVar.w = r15;
                                                    zeaVar.x = r15;
                                                    zeaVar.y = r15;
                                                    zeaVar.z = r15;
                                                    zeaVar.A = i2;
                                                    zeaVar.D = z5;
                                                    zeaVar.B = i7;
                                                    zeaVar.G = 6;
                                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                    }
                                                }
                                            }
                                        } else {
                                            num5 = num8;
                                            rm9Var = str5;
                                            r15 = str5;
                                            i7 = i3;
                                            z5 = z3;
                                            str11 = str7;
                                            num7 = num3;
                                            if (rm9Var != 0) {
                                                bn9 bn9Var10 = bn9.A;
                                                String strB10 = pp9Var2.b();
                                                Integer numE10 = pp9Var2.e();
                                                String strA10 = pp9Var2.a();
                                                Integer numD10 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r3110 = r15;
                                                    ?? r3111 = r3110;
                                                    B = r3111;
                                                    F = r3110;
                                                    E = r3111;
                                                }
                                                ym9Var = new ym9(bn9Var10, kfaVar.a, false, i7, strB10, numE10, strA10, numD10, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            } else {
                                                bn9 bn9Var11 = bn9.A;
                                                String strB11 = pp9Var2.b();
                                                Integer numE11 = pp9Var2.e();
                                                String strA11 = pp9Var2.a();
                                                Integer numD11 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r3112 = r15;
                                                    ?? r3113 = r3112;
                                                    B = r3113;
                                                    F = r3112;
                                                    E = r3113;
                                                }
                                                ym9Var = new ym9(bn9Var11, kfaVar.a, false, i7, strB11, numE11, strA11, numD11, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    kfaVar = this;
                                    str5 = null;
                                    i3 = iC;
                                    str6 = str3;
                                    z3 = z2;
                                    num3 = num2;
                                    str7 = str4;
                                    pp9Var2 = pp9Var;
                                    if (num3 == null) {
                                        iIntValue = num3.intValue();
                                        zeaVar.v = str5;
                                        zeaVar.w = num3;
                                        zeaVar.x = str7;
                                        zeaVar.y = pp9Var2;
                                        zeaVar.z = num8;
                                        zeaVar.A = i2;
                                        zeaVar.D = z3;
                                        zeaVar.B = i3;
                                        zeaVar.C = iIntValue;
                                        zeaVar.G = 5;
                                        objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                        if (objK != jc3Var) {
                                            i6 = i2;
                                            num6 = num8;
                                            str12 = str5;
                                            int i15 = iIntValue;
                                            lv4Var = (lv4) objK;
                                            if (lv4Var != null) {
                                                r17 = lv4Var.f;
                                            } else {
                                                r17 = str12;
                                            }
                                            if (lv4Var != null) {
                                                str13 = lv4Var.i;
                                                str14 = lv4Var.h;
                                            } else {
                                                String str110 = str12;
                                                str13 = str110;
                                                str14 = str110;
                                            }
                                            num5 = num6;
                                            rm9Var = new rm9((Integer) r17, i6, i15, (Long) null, str13, dr4.q(str14), 72);
                                            i2 = i6;
                                            r15 = str12;
                                            i7 = i3;
                                            z5 = z3;
                                            str11 = str7;
                                            num7 = num3;
                                            if (rm9Var != 0) {
                                                bn9 bn9Var12 = bn9.A;
                                                String strB12 = pp9Var2.b();
                                                Integer numE12 = pp9Var2.e();
                                                String strA12 = pp9Var2.a();
                                                Integer numD12 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r3114 = r15;
                                                    ?? r3115 = r3114;
                                                    B = r3115;
                                                    F = r3114;
                                                    E = r3115;
                                                }
                                                ym9Var = new ym9(bn9Var12, kfaVar.a, false, i7, strB12, numE12, strA12, numD12, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            } else {
                                                bn9 bn9Var13 = bn9.A;
                                                String strB13 = pp9Var2.b();
                                                Integer numE13 = pp9Var2.e();
                                                String strA13 = pp9Var2.a();
                                                Integer numD13 = pp9Var2.d();
                                                if (rm9Var != 0) {
                                                    F = rm9Var.f();
                                                    E = rm9Var.e();
                                                    B = rm9Var.b();
                                                } else {
                                                    ?? r3116 = r15;
                                                    ?? r3117 = r3116;
                                                    B = r3117;
                                                    F = r3116;
                                                    E = r3117;
                                                }
                                                ym9Var = new ym9(bn9Var13, kfaVar.a, false, i7, strB13, numE13, strA13, numD13, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                                zeaVar.v = r15;
                                                zeaVar.w = r15;
                                                zeaVar.x = r15;
                                                zeaVar.y = r15;
                                                zeaVar.z = r15;
                                                zeaVar.A = i2;
                                                zeaVar.D = z5;
                                                zeaVar.B = i7;
                                                zeaVar.G = 6;
                                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                                }
                                            }
                                        }
                                    } else {
                                        num5 = num8;
                                        rm9Var = str5;
                                        r15 = str5;
                                        i7 = i3;
                                        z5 = z3;
                                        str11 = str7;
                                        num7 = num3;
                                        if (rm9Var != 0) {
                                            bn9 bn9Var14 = bn9.A;
                                            String strB14 = pp9Var2.b();
                                            Integer numE14 = pp9Var2.e();
                                            String strA14 = pp9Var2.a();
                                            Integer numD14 = pp9Var2.d();
                                            if (rm9Var != 0) {
                                                F = rm9Var.f();
                                                E = rm9Var.e();
                                                B = rm9Var.b();
                                            } else {
                                                ?? r3118 = r15;
                                                ?? r3119 = r3118;
                                                B = r3119;
                                                F = r3118;
                                                E = r3119;
                                            }
                                            ym9Var = new ym9(bn9Var14, kfaVar.a, false, i7, strB14, numE14, strA14, numD14, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                            zeaVar.v = r15;
                                            zeaVar.w = r15;
                                            zeaVar.x = r15;
                                            zeaVar.y = r15;
                                            zeaVar.z = r15;
                                            zeaVar.A = i2;
                                            zeaVar.D = z5;
                                            zeaVar.B = i7;
                                            zeaVar.G = 6;
                                            if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                            }
                                        } else {
                                            bn9 bn9Var15 = bn9.A;
                                            String strB15 = pp9Var2.b();
                                            Integer numE15 = pp9Var2.e();
                                            String strA15 = pp9Var2.a();
                                            Integer numD15 = pp9Var2.d();
                                            if (rm9Var != 0) {
                                                F = rm9Var.f();
                                                E = rm9Var.e();
                                                B = rm9Var.b();
                                            } else {
                                                ?? r31110 = r15;
                                                ?? r31111 = r31110;
                                                B = r31111;
                                                F = r31110;
                                                E = r31111;
                                            }
                                            ym9Var = new ym9(bn9Var15, kfaVar.a, false, i7, strB15, numE15, strA15, numD15, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                            zeaVar.v = r15;
                                            zeaVar.w = r15;
                                            zeaVar.x = r15;
                                            zeaVar.y = r15;
                                            zeaVar.z = r15;
                                            zeaVar.A = i2;
                                            zeaVar.D = z5;
                                            zeaVar.B = i7;
                                            zeaVar.G = 6;
                                            if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 2:
                z2 = zeaVar.D;
                i2 = zeaVar.A;
                str4 = zeaVar.x;
                num2 = zeaVar.w;
                str3 = zeaVar.v;
                d26.N(objK);
                c8 c8Var3 = new c8((byte) 17, z6 ? 1 : 0, this, str3);
                zeaVar.v = str3;
                zeaVar.w = num2;
                zeaVar.x = str4;
                zeaVar.A = i2;
                zeaVar.D = z2;
                zeaVar.G = 3;
                objK = k2a.Q((cze) objK, c8Var3, zeaVar);
                if (objK != jc3Var) {
                    pp9Var = (pp9) objK;
                    if (pp9Var != null) {
                        iC = pp9Var.c();
                        if (num2 == null) {
                            int i16 = i2;
                            String str111 = str3;
                            str8 = null;
                            kfaVar = this;
                            gt5[] gt5VarArr3 = {new afa(this, str111, i16, z9 ? 1 : 0, (byte) 0), new afa(this, str111, i16, z8 ? 1 : 0, (byte) 1), new bfa(this, iC, i16, z7 ? 1 : 0, (byte) 0)};
                            zeaVar.v = str3;
                            zeaVar.w = num2;
                            zeaVar.x = str4;
                            zeaVar.y = pp9Var;
                            zeaVar.A = i2;
                            zeaVar.D = z2;
                            zeaVar.B = iC;
                            zeaVar.G = 4;
                            objR = yg7.R(iC, gt5VarArr3, zeaVar);
                            if (objR != jc3Var) {
                                objK = objR;
                                pp9Var3 = pp9Var;
                                z4 = z2;
                                i4 = iC;
                                i5 = i2;
                                str9 = str4;
                                num4 = num2;
                                str10 = str3;
                                num8 = (Integer) objK;
                                num3 = num4;
                                pp9Var2 = pp9Var3;
                                str6 = str10;
                                str7 = str9;
                                i2 = i5;
                                z3 = z4;
                                i3 = i4;
                                str5 = str8;
                                if (num3 == null) {
                                    iIntValue = num3.intValue();
                                    zeaVar.v = str5;
                                    zeaVar.w = num3;
                                    zeaVar.x = str7;
                                    zeaVar.y = pp9Var2;
                                    zeaVar.z = num8;
                                    zeaVar.A = i2;
                                    zeaVar.D = z3;
                                    zeaVar.B = i3;
                                    zeaVar.C = iIntValue;
                                    zeaVar.G = 5;
                                    objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                    if (objK != jc3Var) {
                                        i6 = i2;
                                        num6 = num8;
                                        str12 = str5;
                                        int i17 = iIntValue;
                                        lv4Var = (lv4) objK;
                                        if (lv4Var != null) {
                                            r17 = lv4Var.f;
                                        } else {
                                            r17 = str12;
                                        }
                                        if (lv4Var != null) {
                                            str13 = lv4Var.i;
                                            str14 = lv4Var.h;
                                        } else {
                                            String str112 = str12;
                                            str13 = str112;
                                            str14 = str112;
                                        }
                                        num5 = num6;
                                        rm9Var = new rm9((Integer) r17, i6, i17, (Long) null, str13, dr4.q(str14), 72);
                                        i2 = i6;
                                        r15 = str12;
                                        i7 = i3;
                                        z5 = z3;
                                        str11 = str7;
                                        num7 = num3;
                                        if (rm9Var != 0) {
                                            bn9 bn9Var16 = bn9.A;
                                            String strB16 = pp9Var2.b();
                                            Integer numE16 = pp9Var2.e();
                                            String strA16 = pp9Var2.a();
                                            Integer numD16 = pp9Var2.d();
                                            if (rm9Var != 0) {
                                                F = rm9Var.f();
                                                E = rm9Var.e();
                                                B = rm9Var.b();
                                            } else {
                                                ?? r31112 = r15;
                                                ?? r31113 = r31112;
                                                B = r31113;
                                                F = r31112;
                                                E = r31113;
                                            }
                                            ym9Var = new ym9(bn9Var16, kfaVar.a, false, i7, strB16, numE16, strA16, numD16, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                            zeaVar.v = r15;
                                            zeaVar.w = r15;
                                            zeaVar.x = r15;
                                            zeaVar.y = r15;
                                            zeaVar.z = r15;
                                            zeaVar.A = i2;
                                            zeaVar.D = z5;
                                            zeaVar.B = i7;
                                            zeaVar.G = 6;
                                            if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                            }
                                        } else {
                                            bn9 bn9Var17 = bn9.A;
                                            String strB17 = pp9Var2.b();
                                            Integer numE17 = pp9Var2.e();
                                            String strA17 = pp9Var2.a();
                                            Integer numD17 = pp9Var2.d();
                                            if (rm9Var != 0) {
                                                F = rm9Var.f();
                                                E = rm9Var.e();
                                                B = rm9Var.b();
                                            } else {
                                                ?? r31114 = r15;
                                                ?? r31115 = r31114;
                                                B = r31115;
                                                F = r31114;
                                                E = r31115;
                                            }
                                            ym9Var = new ym9(bn9Var17, kfaVar.a, false, i7, strB17, numE17, strA17, numD17, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                            zeaVar.v = r15;
                                            zeaVar.w = r15;
                                            zeaVar.x = r15;
                                            zeaVar.y = r15;
                                            zeaVar.z = r15;
                                            zeaVar.A = i2;
                                            zeaVar.D = z5;
                                            zeaVar.B = i7;
                                            zeaVar.G = 6;
                                            if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                            }
                                        }
                                    }
                                } else {
                                    num5 = num8;
                                    rm9Var = str5;
                                    r15 = str5;
                                    i7 = i3;
                                    z5 = z3;
                                    str11 = str7;
                                    num7 = num3;
                                    if (rm9Var != 0) {
                                        bn9 bn9Var18 = bn9.A;
                                        String strB18 = pp9Var2.b();
                                        Integer numE18 = pp9Var2.e();
                                        String strA18 = pp9Var2.a();
                                        Integer numD18 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r31116 = r15;
                                            ?? r31117 = r31116;
                                            B = r31117;
                                            F = r31116;
                                            E = r31117;
                                        }
                                        ym9Var = new ym9(bn9Var18, kfaVar.a, false, i7, strB18, numE18, strA18, numD18, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    } else {
                                        bn9 bn9Var19 = bn9.A;
                                        String strB19 = pp9Var2.b();
                                        Integer numE19 = pp9Var2.e();
                                        String strA19 = pp9Var2.a();
                                        Integer numD19 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r31118 = r15;
                                            ?? r31119 = r31118;
                                            B = r31119;
                                            F = r31118;
                                            E = r31119;
                                        }
                                        ym9Var = new ym9(bn9Var19, kfaVar.a, false, i7, strB19, numE19, strA19, numD19, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    }
                                }
                            }
                        } else {
                            kfaVar = this;
                            str5 = null;
                            i3 = iC;
                            str6 = str3;
                            z3 = z2;
                            num3 = num2;
                            str7 = str4;
                            pp9Var2 = pp9Var;
                            if (num3 == null) {
                                iIntValue = num3.intValue();
                                zeaVar.v = str5;
                                zeaVar.w = num3;
                                zeaVar.x = str7;
                                zeaVar.y = pp9Var2;
                                zeaVar.z = num8;
                                zeaVar.A = i2;
                                zeaVar.D = z3;
                                zeaVar.B = i3;
                                zeaVar.C = iIntValue;
                                zeaVar.G = 5;
                                objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                if (objK != jc3Var) {
                                    i6 = i2;
                                    num6 = num8;
                                    str12 = str5;
                                    int i18 = iIntValue;
                                    lv4Var = (lv4) objK;
                                    if (lv4Var != null) {
                                        r17 = lv4Var.f;
                                    } else {
                                        r17 = str12;
                                    }
                                    if (lv4Var != null) {
                                        str13 = lv4Var.i;
                                        str14 = lv4Var.h;
                                    } else {
                                        String str113 = str12;
                                        str13 = str113;
                                        str14 = str113;
                                    }
                                    num5 = num6;
                                    rm9Var = new rm9((Integer) r17, i6, i18, (Long) null, str13, dr4.q(str14), 72);
                                    i2 = i6;
                                    r15 = str12;
                                    i7 = i3;
                                    z5 = z3;
                                    str11 = str7;
                                    num7 = num3;
                                    if (rm9Var != 0) {
                                        bn9 bn9Var110 = bn9.A;
                                        String strB110 = pp9Var2.b();
                                        Integer numE110 = pp9Var2.e();
                                        String strA110 = pp9Var2.a();
                                        Integer numD110 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r311110 = r15;
                                            ?? r311111 = r311110;
                                            B = r311111;
                                            F = r311110;
                                            E = r311111;
                                        }
                                        ym9Var = new ym9(bn9Var110, kfaVar.a, false, i7, strB110, numE110, strA110, numD110, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    } else {
                                        bn9 bn9Var111 = bn9.A;
                                        String strB111 = pp9Var2.b();
                                        Integer numE111 = pp9Var2.e();
                                        String strA111 = pp9Var2.a();
                                        Integer numD111 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r311112 = r15;
                                            ?? r311113 = r311112;
                                            B = r311113;
                                            F = r311112;
                                            E = r311113;
                                        }
                                        ym9Var = new ym9(bn9Var111, kfaVar.a, false, i7, strB111, numE111, strA111, numD111, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    }
                                }
                            } else {
                                num5 = num8;
                                rm9Var = str5;
                                r15 = str5;
                                i7 = i3;
                                z5 = z3;
                                str11 = str7;
                                num7 = num3;
                                if (rm9Var != 0) {
                                    bn9 bn9Var112 = bn9.A;
                                    String strB112 = pp9Var2.b();
                                    Integer numE112 = pp9Var2.e();
                                    String strA112 = pp9Var2.a();
                                    Integer numD112 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r311114 = r15;
                                        ?? r311115 = r311114;
                                        B = r311115;
                                        F = r311114;
                                        E = r311115;
                                    }
                                    ym9Var = new ym9(bn9Var112, kfaVar.a, false, i7, strB112, numE112, strA112, numD112, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                } else {
                                    bn9 bn9Var113 = bn9.A;
                                    String strB113 = pp9Var2.b();
                                    Integer numE113 = pp9Var2.e();
                                    String strA113 = pp9Var2.a();
                                    Integer numD113 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r311116 = r15;
                                        ?? r311117 = r311116;
                                        B = r311117;
                                        F = r311116;
                                        E = r311117;
                                    }
                                    ym9Var = new ym9(bn9Var113, kfaVar.a, false, i7, strB113, numE113, strA113, numD113, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                }
                            }
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 3:
                z2 = zeaVar.D;
                i2 = zeaVar.A;
                str4 = zeaVar.x;
                num2 = zeaVar.w;
                str3 = zeaVar.v;
                d26.N(objK);
                pp9Var = (pp9) objK;
                if (pp9Var != null) {
                    iC = pp9Var.c();
                    if (num2 == null) {
                        int i19 = i2;
                        String str114 = str3;
                        str8 = null;
                        kfaVar = this;
                        gt5[] gt5VarArr4 = {new afa(this, str114, i19, z9 ? 1 : 0, (byte) 0), new afa(this, str114, i19, z8 ? 1 : 0, (byte) 1), new bfa(this, iC, i19, z7 ? 1 : 0, (byte) 0)};
                        zeaVar.v = str3;
                        zeaVar.w = num2;
                        zeaVar.x = str4;
                        zeaVar.y = pp9Var;
                        zeaVar.A = i2;
                        zeaVar.D = z2;
                        zeaVar.B = iC;
                        zeaVar.G = 4;
                        objR = yg7.R(iC, gt5VarArr4, zeaVar);
                        if (objR != jc3Var) {
                            objK = objR;
                            pp9Var3 = pp9Var;
                            z4 = z2;
                            i4 = iC;
                            i5 = i2;
                            str9 = str4;
                            num4 = num2;
                            str10 = str3;
                            num8 = (Integer) objK;
                            num3 = num4;
                            pp9Var2 = pp9Var3;
                            str6 = str10;
                            str7 = str9;
                            i2 = i5;
                            z3 = z4;
                            i3 = i4;
                            str5 = str8;
                            if (num3 == null) {
                                iIntValue = num3.intValue();
                                zeaVar.v = str5;
                                zeaVar.w = num3;
                                zeaVar.x = str7;
                                zeaVar.y = pp9Var2;
                                zeaVar.z = num8;
                                zeaVar.A = i2;
                                zeaVar.D = z3;
                                zeaVar.B = i3;
                                zeaVar.C = iIntValue;
                                zeaVar.G = 5;
                                objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                                if (objK != jc3Var) {
                                    i6 = i2;
                                    num6 = num8;
                                    str12 = str5;
                                    int i110 = iIntValue;
                                    lv4Var = (lv4) objK;
                                    if (lv4Var != null) {
                                        r17 = lv4Var.f;
                                    } else {
                                        r17 = str12;
                                    }
                                    if (lv4Var != null) {
                                        str13 = lv4Var.i;
                                        str14 = lv4Var.h;
                                    } else {
                                        String str115 = str12;
                                        str13 = str115;
                                        str14 = str115;
                                    }
                                    num5 = num6;
                                    rm9Var = new rm9((Integer) r17, i6, i110, (Long) null, str13, dr4.q(str14), 72);
                                    i2 = i6;
                                    r15 = str12;
                                    i7 = i3;
                                    z5 = z3;
                                    str11 = str7;
                                    num7 = num3;
                                    if (rm9Var != 0) {
                                        bn9 bn9Var114 = bn9.A;
                                        String strB114 = pp9Var2.b();
                                        Integer numE114 = pp9Var2.e();
                                        String strA114 = pp9Var2.a();
                                        Integer numD114 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r311118 = r15;
                                            ?? r311119 = r311118;
                                            B = r311119;
                                            F = r311118;
                                            E = r311119;
                                        }
                                        ym9Var = new ym9(bn9Var114, kfaVar.a, false, i7, strB114, numE114, strA114, numD114, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    } else {
                                        bn9 bn9Var115 = bn9.A;
                                        String strB115 = pp9Var2.b();
                                        Integer numE115 = pp9Var2.e();
                                        String strA115 = pp9Var2.a();
                                        Integer numD115 = pp9Var2.d();
                                        if (rm9Var != 0) {
                                            F = rm9Var.f();
                                            E = rm9Var.e();
                                            B = rm9Var.b();
                                        } else {
                                            ?? r3111110 = r15;
                                            ?? r3111111 = r3111110;
                                            B = r3111111;
                                            F = r3111110;
                                            E = r3111111;
                                        }
                                        ym9Var = new ym9(bn9Var115, kfaVar.a, false, i7, strB115, numE115, strA115, numD115, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                        zeaVar.v = r15;
                                        zeaVar.w = r15;
                                        zeaVar.x = r15;
                                        zeaVar.y = r15;
                                        zeaVar.z = r15;
                                        zeaVar.A = i2;
                                        zeaVar.D = z5;
                                        zeaVar.B = i7;
                                        zeaVar.G = 6;
                                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                        }
                                    }
                                }
                            } else {
                                num5 = num8;
                                rm9Var = str5;
                                r15 = str5;
                                i7 = i3;
                                z5 = z3;
                                str11 = str7;
                                num7 = num3;
                                if (rm9Var != 0) {
                                    bn9 bn9Var116 = bn9.A;
                                    String strB116 = pp9Var2.b();
                                    Integer numE116 = pp9Var2.e();
                                    String strA116 = pp9Var2.a();
                                    Integer numD116 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r3111112 = r15;
                                        ?? r3111113 = r3111112;
                                        B = r3111113;
                                        F = r3111112;
                                        E = r3111113;
                                    }
                                    ym9Var = new ym9(bn9Var116, kfaVar.a, false, i7, strB116, numE116, strA116, numD116, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                } else {
                                    bn9 bn9Var117 = bn9.A;
                                    String strB117 = pp9Var2.b();
                                    Integer numE117 = pp9Var2.e();
                                    String strA117 = pp9Var2.a();
                                    Integer numD117 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r3111114 = r15;
                                        ?? r3111115 = r3111114;
                                        B = r3111115;
                                        F = r3111114;
                                        E = r3111115;
                                    }
                                    ym9Var = new ym9(bn9Var117, kfaVar.a, false, i7, strB117, numE117, strA117, numD117, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                }
                            }
                        }
                    } else {
                        kfaVar = this;
                        str5 = null;
                        i3 = iC;
                        str6 = str3;
                        z3 = z2;
                        num3 = num2;
                        str7 = str4;
                        pp9Var2 = pp9Var;
                        if (num3 == null) {
                            iIntValue = num3.intValue();
                            zeaVar.v = str5;
                            zeaVar.w = num3;
                            zeaVar.x = str7;
                            zeaVar.y = pp9Var2;
                            zeaVar.z = num8;
                            zeaVar.A = i2;
                            zeaVar.D = z3;
                            zeaVar.B = i3;
                            zeaVar.C = iIntValue;
                            zeaVar.G = 5;
                            objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                            if (objK != jc3Var) {
                                i6 = i2;
                                num6 = num8;
                                str12 = str5;
                                int i111 = iIntValue;
                                lv4Var = (lv4) objK;
                                if (lv4Var != null) {
                                    r17 = lv4Var.f;
                                } else {
                                    r17 = str12;
                                }
                                if (lv4Var != null) {
                                    str13 = lv4Var.i;
                                    str14 = lv4Var.h;
                                } else {
                                    String str116 = str12;
                                    str13 = str116;
                                    str14 = str116;
                                }
                                num5 = num6;
                                rm9Var = new rm9((Integer) r17, i6, i111, (Long) null, str13, dr4.q(str14), 72);
                                i2 = i6;
                                r15 = str12;
                                i7 = i3;
                                z5 = z3;
                                str11 = str7;
                                num7 = num3;
                                if (rm9Var != 0) {
                                    bn9 bn9Var118 = bn9.A;
                                    String strB118 = pp9Var2.b();
                                    Integer numE118 = pp9Var2.e();
                                    String strA118 = pp9Var2.a();
                                    Integer numD118 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r3111116 = r15;
                                        ?? r3111117 = r3111116;
                                        B = r3111117;
                                        F = r3111116;
                                        E = r3111117;
                                    }
                                    ym9Var = new ym9(bn9Var118, kfaVar.a, false, i7, strB118, numE118, strA118, numD118, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                } else {
                                    bn9 bn9Var119 = bn9.A;
                                    String strB119 = pp9Var2.b();
                                    Integer numE119 = pp9Var2.e();
                                    String strA119 = pp9Var2.a();
                                    Integer numD119 = pp9Var2.d();
                                    if (rm9Var != 0) {
                                        F = rm9Var.f();
                                        E = rm9Var.e();
                                        B = rm9Var.b();
                                    } else {
                                        ?? r3111118 = r15;
                                        ?? r3111119 = r3111118;
                                        B = r3111119;
                                        F = r3111118;
                                        E = r3111119;
                                    }
                                    ym9Var = new ym9(bn9Var119, kfaVar.a, false, i7, strB119, numE119, strA119, numD119, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                    zeaVar.v = r15;
                                    zeaVar.w = r15;
                                    zeaVar.x = r15;
                                    zeaVar.y = r15;
                                    zeaVar.z = r15;
                                    zeaVar.A = i2;
                                    zeaVar.D = z5;
                                    zeaVar.B = i7;
                                    zeaVar.G = 6;
                                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                    }
                                }
                            }
                        } else {
                            num5 = num8;
                            rm9Var = str5;
                            r15 = str5;
                            i7 = i3;
                            z5 = z3;
                            str11 = str7;
                            num7 = num3;
                            if (rm9Var != 0) {
                                bn9 bn9Var1110 = bn9.A;
                                String strB1110 = pp9Var2.b();
                                Integer numE1110 = pp9Var2.e();
                                String strA1110 = pp9Var2.a();
                                Integer numD1110 = pp9Var2.d();
                                if (rm9Var != 0) {
                                    F = rm9Var.f();
                                    E = rm9Var.e();
                                    B = rm9Var.b();
                                } else {
                                    ?? r31111110 = r15;
                                    ?? r31111111 = r31111110;
                                    B = r31111111;
                                    F = r31111110;
                                    E = r31111111;
                                }
                                ym9Var = new ym9(bn9Var1110, kfaVar.a, false, i7, strB1110, numE1110, strA1110, numD1110, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                zeaVar.v = r15;
                                zeaVar.w = r15;
                                zeaVar.x = r15;
                                zeaVar.y = r15;
                                zeaVar.z = r15;
                                zeaVar.A = i2;
                                zeaVar.D = z5;
                                zeaVar.B = i7;
                                zeaVar.G = 6;
                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                }
                            } else {
                                bn9 bn9Var1111 = bn9.A;
                                String strB1111 = pp9Var2.b();
                                Integer numE1111 = pp9Var2.e();
                                String strA1111 = pp9Var2.a();
                                Integer numD1111 = pp9Var2.d();
                                if (rm9Var != 0) {
                                    F = rm9Var.f();
                                    E = rm9Var.e();
                                    B = rm9Var.b();
                                } else {
                                    ?? r31111112 = r15;
                                    ?? r31111113 = r31111112;
                                    B = r31111113;
                                    F = r31111112;
                                    E = r31111113;
                                }
                                ym9Var = new ym9(bn9Var1111, kfaVar.a, false, i7, strB1111, numE1111, strA1111, numD1111, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                                zeaVar.v = r15;
                                zeaVar.w = r15;
                                zeaVar.x = r15;
                                zeaVar.y = r15;
                                zeaVar.z = r15;
                                zeaVar.A = i2;
                                zeaVar.D = z5;
                                zeaVar.B = i7;
                                zeaVar.G = 6;
                                if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 4:
                i4 = zeaVar.B;
                z4 = zeaVar.D;
                i5 = zeaVar.A;
                pp9 pp9Var4 = zeaVar.y;
                str9 = zeaVar.x;
                num4 = zeaVar.w;
                str10 = zeaVar.v;
                d26.N(objK);
                kfaVar = this;
                pp9Var3 = pp9Var4;
                str8 = null;
                num8 = (Integer) objK;
                num3 = num4;
                pp9Var2 = pp9Var3;
                str6 = str10;
                str7 = str9;
                i2 = i5;
                z3 = z4;
                i3 = i4;
                str5 = str8;
                if (num3 == null) {
                    num5 = num8;
                    rm9Var = str5;
                    r15 = str5;
                    i7 = i3;
                    z5 = z3;
                    str11 = str7;
                    num7 = num3;
                    if (rm9Var != 0) {
                        bn9 bn9Var1112 = bn9.A;
                        String strB1112 = pp9Var2.b();
                        Integer numE1112 = pp9Var2.e();
                        String strA1112 = pp9Var2.a();
                        Integer numD1112 = pp9Var2.d();
                        if (rm9Var != 0) {
                            F = rm9Var.f();
                            E = rm9Var.e();
                            B = rm9Var.b();
                        } else {
                            ?? r31111114 = r15;
                            ?? r31111115 = r31111114;
                            B = r31111115;
                            F = r31111114;
                            E = r31111115;
                        }
                        ym9Var = new ym9(bn9Var1112, kfaVar.a, false, i7, strB1112, numE1112, strA1112, numD1112, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                        zeaVar.v = r15;
                        zeaVar.w = r15;
                        zeaVar.x = r15;
                        zeaVar.y = r15;
                        zeaVar.z = r15;
                        zeaVar.A = i2;
                        zeaVar.D = z5;
                        zeaVar.B = i7;
                        zeaVar.G = 6;
                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        }
                    } else {
                        bn9 bn9Var1113 = bn9.A;
                        String strB1113 = pp9Var2.b();
                        Integer numE1113 = pp9Var2.e();
                        String strA1113 = pp9Var2.a();
                        Integer numD1113 = pp9Var2.d();
                        if (rm9Var != 0) {
                            F = rm9Var.f();
                            E = rm9Var.e();
                            B = rm9Var.b();
                        } else {
                            ?? r31111116 = r15;
                            ?? r31111117 = r31111116;
                            B = r31111117;
                            F = r31111116;
                            E = r31111117;
                        }
                        ym9Var = new ym9(bn9Var1113, kfaVar.a, false, i7, strB1113, numE1113, strA1113, numD1113, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                        zeaVar.v = r15;
                        zeaVar.w = r15;
                        zeaVar.x = r15;
                        zeaVar.y = r15;
                        zeaVar.z = r15;
                        zeaVar.A = i2;
                        zeaVar.D = z5;
                        zeaVar.B = i7;
                        zeaVar.G = 6;
                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                iIntValue = num3.intValue();
                zeaVar.v = str5;
                zeaVar.w = num3;
                zeaVar.x = str7;
                zeaVar.y = pp9Var2;
                zeaVar.z = num8;
                zeaVar.A = i2;
                zeaVar.D = z3;
                zeaVar.B = i3;
                zeaVar.C = iIntValue;
                zeaVar.G = 5;
                objK = kfaVar.f.h(i2, iIntValue, zeaVar, str6);
                if (objK != jc3Var) {
                    i6 = i2;
                    num6 = num8;
                    str12 = str5;
                    int i112 = iIntValue;
                    lv4Var = (lv4) objK;
                    if (lv4Var != null) {
                        r17 = lv4Var.f;
                    } else {
                        r17 = str12;
                    }
                    if (lv4Var != null) {
                        str13 = lv4Var.i;
                        str14 = lv4Var.h;
                    } else {
                        String str117 = str12;
                        str13 = str117;
                        str14 = str117;
                    }
                    num5 = num6;
                    rm9Var = new rm9((Integer) r17, i6, i112, (Long) null, str13, dr4.q(str14), 72);
                    i2 = i6;
                    r15 = str12;
                    i7 = i3;
                    z5 = z3;
                    str11 = str7;
                    num7 = num3;
                    if (rm9Var != 0) {
                        bn9 bn9Var1114 = bn9.A;
                        String strB1114 = pp9Var2.b();
                        Integer numE1114 = pp9Var2.e();
                        String strA1114 = pp9Var2.a();
                        Integer numD1114 = pp9Var2.d();
                        if (rm9Var != 0) {
                            F = rm9Var.f();
                            E = rm9Var.e();
                            B = rm9Var.b();
                        } else {
                            ?? r31111118 = r15;
                            ?? r31111119 = r31111118;
                            B = r31111119;
                            F = r31111118;
                            E = r31111119;
                        }
                        ym9Var = new ym9(bn9Var1114, kfaVar.a, false, i7, strB1114, numE1114, strA1114, numD1114, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                        zeaVar.v = r15;
                        zeaVar.w = r15;
                        zeaVar.x = r15;
                        zeaVar.y = r15;
                        zeaVar.z = r15;
                        zeaVar.A = i2;
                        zeaVar.D = z5;
                        zeaVar.B = i7;
                        zeaVar.G = 6;
                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        }
                    } else {
                        bn9 bn9Var1115 = bn9.A;
                        String strB1115 = pp9Var2.b();
                        Integer numE1115 = pp9Var2.e();
                        String strA1115 = pp9Var2.a();
                        Integer numD1115 = pp9Var2.d();
                        if (rm9Var != 0) {
                            F = rm9Var.f();
                            E = rm9Var.e();
                            B = rm9Var.b();
                        } else {
                            ?? r311111110 = r15;
                            ?? r311111111 = r311111110;
                            B = r311111111;
                            F = r311111110;
                            E = r311111111;
                        }
                        ym9Var = new ym9(bn9Var1115, kfaVar.a, false, i7, strB1115, numE1115, strA1115, numD1115, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                        zeaVar.v = r15;
                        zeaVar.w = r15;
                        zeaVar.x = r15;
                        zeaVar.y = r15;
                        zeaVar.z = r15;
                        zeaVar.A = i2;
                        zeaVar.D = z5;
                        zeaVar.B = i7;
                        zeaVar.G = 6;
                        if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 5:
                iIntValue = zeaVar.C;
                i3 = zeaVar.B;
                z3 = zeaVar.D;
                int i20 = zeaVar.A;
                num6 = zeaVar.z;
                pp9Var2 = zeaVar.y;
                str7 = zeaVar.x;
                num3 = zeaVar.w;
                d26.N(objK);
                i6 = i20;
                str12 = null;
                kfaVar = this;
                int i113 = iIntValue;
                lv4Var = (lv4) objK;
                if (lv4Var != null) {
                    r17 = lv4Var.f;
                } else {
                    r17 = str12;
                }
                if (lv4Var != null) {
                    str13 = lv4Var.i;
                    str14 = lv4Var.h;
                } else {
                    String str118 = str12;
                    str13 = str118;
                    str14 = str118;
                }
                num5 = num6;
                rm9Var = new rm9((Integer) r17, i6, i113, (Long) null, str13, dr4.q(str14), 72);
                i2 = i6;
                r15 = str12;
                i7 = i3;
                z5 = z3;
                str11 = str7;
                num7 = num3;
                if (rm9Var != 0) {
                    bn9 bn9Var1116 = bn9.A;
                    String strB1116 = pp9Var2.b();
                    Integer numE1116 = pp9Var2.e();
                    String strA1116 = pp9Var2.a();
                    Integer numD1116 = pp9Var2.d();
                    if (rm9Var != 0) {
                        F = rm9Var.f();
                        E = rm9Var.e();
                        B = rm9Var.b();
                    } else {
                        ?? r311111112 = r15;
                        ?? r311111113 = r311111112;
                        B = r311111113;
                        F = r311111112;
                        E = r311111113;
                    }
                    ym9Var = new ym9(bn9Var1116, kfaVar.a, false, i7, strB1116, numE1116, strA1116, numD1116, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                    zeaVar.v = r15;
                    zeaVar.w = r15;
                    zeaVar.x = r15;
                    zeaVar.y = r15;
                    zeaVar.z = r15;
                    zeaVar.A = i2;
                    zeaVar.D = z5;
                    zeaVar.B = i7;
                    zeaVar.G = 6;
                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    bn9 bn9Var1117 = bn9.A;
                    String strB1117 = pp9Var2.b();
                    Integer numE1117 = pp9Var2.e();
                    String strA1117 = pp9Var2.a();
                    Integer numD1117 = pp9Var2.d();
                    if (rm9Var != 0) {
                        F = rm9Var.f();
                        E = rm9Var.e();
                        B = rm9Var.b();
                    } else {
                        ?? r311111114 = r15;
                        ?? r311111115 = r311111114;
                        B = r311111115;
                        F = r311111114;
                        E = r311111115;
                    }
                    ym9Var = new ym9(bn9Var1117, kfaVar.a, false, i7, strB1117, numE1117, strA1117, numD1117, z5, (Double) null, new Integer(i2), num7, (Integer) F, (String) E, (Long) B, num5, (Long) null, false, (List) null, false, str11, pp9Var2.f(), 5177856);
                    zeaVar.v = r15;
                    zeaVar.w = r15;
                    zeaVar.x = r15;
                    zeaVar.y = r15;
                    zeaVar.z = r15;
                    zeaVar.A = i2;
                    zeaVar.D = z5;
                    zeaVar.B = i7;
                    zeaVar.G = 6;
                    if (muaVar.a(ym9Var, zeaVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 6:
                d26.N(objK);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final c83 t() {
        aea aeaVar = this.b;
        return jn4.D(aeaVar.a, new String[]{"notes", "movies", "shows", "media_cache", "people"}, new yda(aeaVar, null, (byte) 1));
    }

    public final f42 u(int i, String str) {
        str.getClass();
        return di5.b(new ba0(this.a, (byte) 7), new re9(null, this, str, i, (byte) 1));
    }

    public final c83 v(String str) {
        str.getClass();
        return this.b.l(wh9.u, str);
    }

    public final Object w(LinkedHashSet linkedHashSet, k6i k6iVar) {
        boolean zIsEmpty = linkedHashSet.isEmpty();
        byte b = 1;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        aea aeaVar = this.b;
        if (zIsEmpty) {
            Object objL0 = leg.L0(k6iVar, new vda(aeaVar, mp4.q, ja3Var, b), aeaVar.a);
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return objL0;
            }
        } else {
            ArrayList arrayList = new ArrayList(rl2.t0(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            Object objL1 = leg.L0(k6iVar, new vda(aeaVar, arrayList, ja3Var, b), aeaVar.a);
            if (objL1 != jc3Var) {
                objL1 = woiVar;
            }
            if (objL1 == jc3Var) {
                return objL1;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0188  */
    /* JADX WARN: Code duplicated, block: B:57:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object x(int i, int i2, la3 la3Var, String str, String str2, boolean z) {
        efa efaVar;
        wv0 wv0Var;
        String strX1;
        int i3;
        boolean z2;
        String str3;
        long jE;
        String strB;
        String strC;
        String strJ;
        int i4;
        int i5;
        cea ceaVar;
        String str4;
        wv0 wv0Var2;
        String str5;
        boolean z3;
        boolean z4;
        long jLongValue;
        rmg rmgVar;
        rmg rmgVar2;
        boolean z5;
        boolean z6;
        long j;
        int i6;
        int i7;
        String str6;
        String str7;
        wh9 wh9Var;
        String strB2;
        vtg vtgVar;
        String str8;
        int i8;
        int i9;
        String str9;
        Integer num;
        int i10 = i2;
        if (la3Var instanceof efa) {
            efaVar = (efa) la3Var;
            int i11 = efaVar.H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                efaVar.H = i11 - Integer.MIN_VALUE;
            } else {
                efaVar = new efa(this, la3Var);
            }
        } else {
            efaVar = new efa(this, la3Var);
        }
        efa efaVar2 = efaVar;
        Object obj = efaVar2.F;
        int i12 = efaVar2.H;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i12 == 0) {
            d26.N(obj);
            wv0Var = this.a;
            strX1 = xcg.x1(v7h.g0(wv0Var), str2);
            efaVar2.v = str;
            efaVar2.w = wv0Var;
            efaVar2.x = strX1;
            efaVar2.A = i;
            efaVar2.B = i10;
            efaVar2.D = z;
            efaVar2.H = 1;
            Object objN = n(i, i10, efaVar2, str);
            if (objN != obj2) {
                i3 = i;
                z2 = z;
                str3 = str;
                obj = objN;
            }
            return obj2;
        }
        if (i12 == 1) {
            z2 = efaVar2.D;
            i10 = efaVar2.B;
            int i13 = efaVar2.A;
            strX1 = efaVar2.x;
            wv0Var = efaVar2.w;
            String str10 = efaVar2.v;
            d26.N(obj);
            i3 = i13;
            str3 = str10;
        } else {
            if (i12 == 2) {
                z4 = efaVar2.C;
                z3 = efaVar2.D;
                i5 = efaVar2.B;
                i4 = efaVar2.A;
                cea ceaVar2 = efaVar2.y;
                String str11 = efaVar2.x;
                wv0 wv0Var3 = efaVar2.w;
                String str12 = efaVar2.v;
                d26.N(obj);
                ceaVar = ceaVar2;
                str5 = str11;
                wv0Var2 = wv0Var3;
                str4 = str12;
                jLongValue = ((Number) obj).longValue();
                if (z4 || ceaVar.b() == null) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.M;
                }
                efaVar2.v = str4;
                efaVar2.w = wv0Var2;
                efaVar2.x = str5;
                efaVar2.y = ceaVar;
                efaVar2.z = rmgVar;
                efaVar2.A = i4;
                efaVar2.B = i5;
                efaVar2.D = z3;
                efaVar2.C = z4;
                efaVar2.E = jLongValue;
                efaVar2.H = 3;
                if (g(i4, i5, efaVar2, str4) != obj2) {
                    rmgVar2 = rmgVar;
                    int i14 = i5;
                    z5 = z4;
                    int i15 = i4;
                    z6 = z3;
                    j = jLongValue;
                    i6 = i14;
                    i7 = i15;
                    str6 = str5;
                    str7 = str4;
                    wh9Var = wh9.w;
                    if (this.k.b(wv0Var2, ty1.Y, wh9Var)) {
                        if (ceaVar != null) {
                            strB2 = ceaVar.b();
                        } else {
                            strB2 = null;
                        }
                        vtgVar = new vtg(rmgVar2, wh9Var, str7, new Integer(i7), new Integer(i6), String.valueOf(j), null, null, null, 0L, null, str6, strB2, null, false, 212865);
                        str8 = str7;
                        efaVar2.v = str8;
                        efaVar2.w = null;
                        efaVar2.x = str6;
                        efaVar2.y = null;
                        efaVar2.z = null;
                        efaVar2.A = i7;
                        efaVar2.B = i6;
                        efaVar2.D = z6;
                        efaVar2.C = z5;
                        efaVar2.E = j;
                        efaVar2.H = 4;
                        if (this.i.b(wv0Var2, vtgVar, efaVar2) != obj2) {
                            i8 = i6;
                            i9 = i7;
                            str9 = str6;
                        }
                    }
                    return woiVar;
                }
                return obj2;
            }
            if (i12 == 3) {
                j = efaVar2.E;
                z5 = efaVar2.C;
                z6 = efaVar2.D;
                i6 = efaVar2.B;
                i7 = efaVar2.A;
                rmg rmgVar3 = efaVar2.z;
                ceaVar = efaVar2.y;
                str5 = efaVar2.x;
                wv0Var2 = efaVar2.w;
                str4 = efaVar2.v;
                d26.N(obj);
                rmgVar2 = rmgVar3;
                str6 = str5;
                str7 = str4;
                wh9Var = wh9.w;
                if (this.k.b(wv0Var2, ty1.Y, wh9Var)) {
                    if (ceaVar != null) {
                        strB2 = ceaVar.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar2, wh9Var, str7, new Integer(i7), new Integer(i6), String.valueOf(j), null, null, null, 0L, null, str6, strB2, null, false, 212865);
                    str8 = str7;
                    efaVar2.v = str8;
                    efaVar2.w = null;
                    efaVar2.x = str6;
                    efaVar2.y = null;
                    efaVar2.z = null;
                    efaVar2.A = i7;
                    efaVar2.B = i6;
                    efaVar2.D = z6;
                    efaVar2.C = z5;
                    efaVar2.E = j;
                    efaVar2.H = 4;
                    if (this.i.b(wv0Var2, vtgVar, efaVar2) != obj2) {
                        i8 = i6;
                        i9 = i7;
                        str9 = str6;
                    }
                    return obj2;
                }
                return woiVar;
            }
            if (i12 != 4) {
                if (i12 == 5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = efaVar2.E;
            z5 = efaVar2.C;
            z6 = efaVar2.D;
            i8 = efaVar2.B;
            i9 = efaVar2.A;
            str9 = efaVar2.x;
            str8 = efaVar2.v;
            d26.N(obj);
        }
        if (z6) {
            num = new Integer(i8);
            efaVar2.v = null;
            efaVar2.w = null;
            efaVar2.x = null;
            efaVar2.y = null;
            efaVar2.z = null;
            efaVar2.A = i9;
            efaVar2.B = i8;
            efaVar2.D = z6;
            efaVar2.C = z5;
            efaVar2.E = j;
            efaVar2.H = 5;
            if (r(str8, i9, num, str9, true, efaVar2) == obj2) {
                return obj2;
            }
        }
        return woiVar;
        int i16 = i10;
        String str13 = strX1;
        cea ceaVar3 = (cea) obj;
        boolean z7 = ceaVar3 != null;
        if (ceaVar3 != null) {
            jE = ceaVar3.e();
            strB = ceaVar3.b();
        } else {
            jE = 0;
            strB = null;
        }
        long j2 = jE;
        wh9 wh9Var2 = wh9.w;
        if (ceaVar3 != null) {
            strC = ceaVar3.c();
            strJ = ceaVar3.j();
        } else {
            strC = null;
            strJ = null;
        }
        gu3 gu3Var = gu3.a;
        cea ceaVar4 = new cea(j2, strB, wh9Var2, str3, i3, i16, str13, strC, strJ, gu3.A());
        String str14 = str3;
        i4 = i3;
        i5 = i16;
        efaVar2.v = str14;
        efaVar2.w = wv0Var;
        efaVar2.x = str13;
        efaVar2.y = ceaVar3;
        efaVar2.A = i4;
        efaVar2.B = i5;
        efaVar2.D = z2;
        efaVar2.C = z7;
        efaVar2.H = 2;
        Object objN2 = this.b.n(ceaVar4, efaVar2);
        if (objN2 != obj2) {
            ceaVar = ceaVar3;
            str4 = str14;
            obj = objN2;
            wv0Var2 = wv0Var;
            str5 = str13;
            z3 = z2;
            z4 = z7;
            jLongValue = ((Number) obj).longValue();
            if (z4) {
                rmgVar = rmg.L;
            } else {
                rmgVar = rmg.L;
            }
            efaVar2.v = str4;
            efaVar2.w = wv0Var2;
            efaVar2.x = str5;
            efaVar2.y = ceaVar;
            efaVar2.z = rmgVar;
            efaVar2.A = i4;
            efaVar2.B = i5;
            efaVar2.D = z3;
            efaVar2.C = z4;
            efaVar2.E = jLongValue;
            efaVar2.H = 3;
            if (g(i4, i5, efaVar2, str4) != obj2) {
                rmgVar2 = rmgVar;
                int i17 = i5;
                z5 = z4;
                int i18 = i4;
                z6 = z3;
                j = jLongValue;
                i6 = i17;
                i7 = i18;
                str6 = str5;
                str7 = str4;
                wh9Var = wh9.w;
                if (this.k.b(wv0Var2, ty1.Y, wh9Var)) {
                    if (ceaVar != null) {
                        strB2 = ceaVar.b();
                    } else {
                        strB2 = null;
                    }
                    vtgVar = new vtg(rmgVar2, wh9Var, str7, new Integer(i7), new Integer(i6), String.valueOf(j), null, null, null, 0L, null, str6, strB2, null, false, 212865);
                    str8 = str7;
                    efaVar2.v = str8;
                    efaVar2.w = null;
                    efaVar2.x = str6;
                    efaVar2.y = null;
                    efaVar2.z = null;
                    efaVar2.A = i7;
                    efaVar2.B = i6;
                    efaVar2.D = z6;
                    efaVar2.C = z5;
                    efaVar2.E = j;
                    efaVar2.H = 4;
                    if (this.i.b(wv0Var2, vtgVar, efaVar2) != obj2) {
                        i8 = i6;
                        i9 = i7;
                        str9 = str6;
                        if (z6) {
                            num = new Integer(i8);
                            efaVar2.v = null;
                            efaVar2.w = null;
                            efaVar2.x = null;
                            efaVar2.y = null;
                            efaVar2.z = null;
                            efaVar2.A = i9;
                            efaVar2.B = i8;
                            efaVar2.D = z6;
                            efaVar2.C = z5;
                            efaVar2.E = j;
                            efaVar2.H = 5;
                            if (r(str8, i9, num, str9, true, efaVar2) == obj2) {
                            }
                        }
                    }
                }
                return woiVar;
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x028f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0291  */
    /* JADX WARN: Code duplicated, block: B:34:0x0296  */
    /* JADX WARN: Code duplicated, block: B:35:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x0309  */
    /* JADX WARN: Code duplicated, block: B:43:0x030c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0330  */
    /* JADX WARN: Code duplicated, block: B:48:0x036f  */
    /* JADX WARN: Code duplicated, block: B:50:0x038e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0394  */
    /* JADX WARN: Code duplicated, block: B:53:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0415  */
    /* JADX WARN: Code duplicated, block: B:58:0x0426  */
    /* JADX WARN: Code duplicated, block: B:61:0x0487  */
    /* JADX WARN: Code duplicated, block: B:63:0x0495  */
    /* JADX WARN: Code duplicated, block: B:67:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x0548  */
    /* JADX WARN: Code duplicated, block: B:79:0x0551  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0582  */
    /* JADX WARN: Code duplicated, block: B:84:0x0587  */
    /* JADX WARN: Code duplicated, block: B:85:0x0595  */
    /* JADX WARN: Code duplicated, block: B:86:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:88:0x05ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final Object y(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, Double d, String str6, String str7, boolean z, la3 la3Var) {
        ffa ffaVar;
        String str8;
        Integer num4;
        Integer num5;
        String str9;
        String str10;
        String str11;
        int i;
        String str12;
        Object obj;
        String str13;
        wv0 wv0Var;
        Integer num6;
        Double d2;
        String str14;
        boolean z2;
        cea ceaVar;
        boolean z3;
        long jE;
        String strB;
        String strC;
        String strJ;
        String str15;
        boolean z4;
        String str16;
        wv0 wv0Var2;
        Double d3;
        Object objN;
        int i2;
        String str17;
        String str18;
        String str19;
        boolean z5;
        Object obj2;
        jc3 jc3Var;
        Double d4;
        boolean z6;
        wv0 wv0Var3;
        boolean z7;
        cea ceaVar2;
        long jLongValue;
        boolean z8;
        cea ceaVar3;
        jc3 jc3Var2;
        mv9 mv9Var;
        long j;
        Integer num7;
        Integer num8;
        wv0 wv0Var4;
        String str20;
        String str21;
        boolean z9;
        Double d5;
        boolean z10;
        wv0 wv0Var5;
        mv9 mv9Var2;
        Object objE;
        String str22;
        String str23;
        String str24;
        String str25;
        Integer num9;
        Integer num10;
        String str26;
        Integer num11;
        Double d6;
        String str27;
        int i3;
        boolean z11;
        long j2;
        Object obj3;
        String str28;
        Integer num12;
        List listN;
        wh9 wh9Var;
        Integer num13;
        ffa ffaVar2;
        String str29;
        String str30;
        Integer num14;
        ffa ffaVar3;
        mv9 mv9Var3;
        String str31;
        String str32;
        wv0 wv0Var6;
        String str33;
        cea ceaVar4;
        boolean z12;
        int i4;
        String str34;
        rmg rmgVar;
        rmg rmgVar2;
        wh9 wh9Var2;
        String str35;
        kfa kfaVar;
        jc3 jc3Var3;
        String str36;
        String str37;
        rmg rmgVar3;
        String str38;
        String strB2;
        vtg vtgVar;
        String str39;
        String str40;
        Integer num15;
        Integer num16;
        String str41;
        wv0 wv0Var7;
        String str42;
        String str43;
        Integer num17;
        String str44;
        wv0 wv0Var8;
        String str45;
        Object objE2;
        String str46;
        ym9 ym9Var;
        n0a n0aVar;
        if (la3Var instanceof ffa) {
            ffaVar = (ffa) la3Var;
            int i5 = ffaVar.P;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ffaVar.P = i5 - Integer.MIN_VALUE;
            } else {
                ffaVar = new ffa(this, la3Var);
            }
        } else {
            ffaVar = new ffa(this, la3Var);
        }
        Object obj4 = ffaVar.N;
        int i6 = ffaVar.P;
        woi woiVar = woi.a;
        aea aeaVar = this.b;
        mv9 mv9Var4 = this.g;
        jc3 jc3Var4 = jc3.q;
        switch (i6) {
            case 0:
                d26.N(obj4);
                wv0 wv0Var9 = this.a;
                int iG0 = v7h.g0(wv0Var9);
                String strX1 = xcg.x1(iG0, str2);
                wh9 wh9Var3 = wh9.t;
                ffaVar.v = str;
                str8 = str3;
                ffaVar.w = str8;
                num4 = num;
                ffaVar.x = num4;
                num5 = num2;
                ffaVar.y = num5;
                str9 = str4;
                ffaVar.z = str9;
                ffaVar.A = str5;
                ffaVar.B = num3;
                ffaVar.C = d;
                ffaVar.D = str6;
                str10 = str7;
                ffaVar.E = str10;
                ffaVar.F = wv0Var9;
                ffaVar.G = strX1;
                ffaVar.J = z;
                ffaVar.K = iG0;
                ffaVar.P = 1;
                Object objH = aeaVar.h(ffaVar, wh9Var3, str);
                if (objH == jc3Var4) {
                    return jc3Var4;
                }
                str11 = str;
                i = iG0;
                str12 = strX1;
                obj = objH;
                str13 = str5;
                wv0Var = wv0Var9;
                num6 = num3;
                d2 = d;
                str14 = str6;
                z2 = z;
                ceaVar = (cea) obj;
                if (ceaVar != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ceaVar != null) {
                    jE = ceaVar.e();
                    strB = ceaVar.b();
                } else {
                    jE = 0;
                    strB = null;
                }
                wh9 wh9Var4 = wh9.t;
                if (ceaVar != null) {
                    strC = ceaVar.c();
                    strJ = ceaVar.j();
                } else {
                    strC = null;
                    strJ = null;
                }
                gu3 gu3Var = gu3.a;
                cea ceaVar5 = new cea(jE, strB, wh9Var4, str11, 0, 0, str12, strC, strJ, gu3.A(), 48);
                str15 = str12;
                z4 = z3;
                str16 = str11;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num4;
                ffaVar.y = num5;
                ffaVar.z = str9;
                ffaVar.A = str13;
                ffaVar.B = num6;
                ffaVar.C = d2;
                ffaVar.D = str14;
                ffaVar.E = str10;
                ffaVar.F = wv0Var;
                ffaVar.G = str15;
                ffaVar.H = ceaVar;
                ffaVar.J = z2;
                ffaVar.K = i;
                wv0Var2 = wv0Var;
                ffaVar.L = z4;
                ffaVar.P = 2;
                d3 = d2;
                objN = aeaVar.n(ceaVar5, ffaVar);
                if (objN == jc3Var4) {
                    return jc3Var4;
                }
                boolean z13 = z2;
                i2 = i;
                str17 = str10;
                str18 = str14;
                str19 = str15;
                z5 = z13;
                obj2 = objN;
                jc3Var = jc3Var4;
                d4 = d3;
                z6 = z4;
                wv0Var3 = wv0Var2;
                z7 = z5;
                ceaVar2 = ceaVar;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var3 == wv0.v) {
                    ffaVar.v = str16;
                    ffaVar.w = str8;
                    ffaVar.x = num4;
                    ffaVar.y = num5;
                    ffaVar.z = str9;
                    ffaVar.A = str13;
                    ffaVar.B = num6;
                    ffaVar.C = d4;
                    ffaVar.D = str18;
                    ffaVar.E = str17;
                    ffaVar.F = wv0Var3;
                    ffaVar.G = str19;
                    ceaVar3 = ceaVar2;
                    ffaVar.H = ceaVar3;
                    ffaVar.J = z7;
                    ffaVar.K = i2;
                    d5 = d4;
                    z10 = z6;
                    ffaVar.L = z10;
                    wv0Var5 = wv0Var3;
                    ffaVar.M = jLongValue;
                    ffaVar.P = 3;
                    mv9Var2 = mv9Var4;
                    objE = mv9Var2.e(str16, ffaVar);
                    str22 = str17;
                    jc3Var2 = jc3Var;
                    if (objE == jc3Var2) {
                        return jc3Var2;
                    }
                    str23 = str18;
                    str24 = str13;
                    str25 = str8;
                    num9 = num4;
                    num10 = num5;
                    str26 = str9;
                    num11 = num6;
                    wv0Var4 = wv0Var5;
                    d6 = d5;
                    str27 = str22;
                    str21 = str19;
                    i3 = i2;
                    z11 = z7;
                    z9 = z10;
                    j2 = jLongValue;
                    obj3 = objE;
                    str28 = str16;
                    if (obj3 == null) {
                        str16 = str28;
                        num12 = num10;
                        num7 = num9;
                        mv9Var = mv9Var2;
                    } else if (xcg.X0(str25)) {
                        leg.X0(this.q.a, null, lra.p("saveMovieNote: skipping Simkl stub seed for ", str28, " — blank title"), false);
                        str16 = str28;
                        mv9Var = mv9Var2;
                        num12 = num10;
                        num7 = num9;
                    } else {
                        String str47 = str28;
                        mv9 mv9Var5 = mv9Var2;
                        str16 = str47;
                        num12 = num10;
                        num7 = num9;
                        listN = bn1.N(new n0a(str47, num10, str26, str24, str25, num9, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num11, d6, str23, (Long) null, 0, false, false, 1982337));
                        ffaVar.v = str16;
                        ffaVar.w = str25;
                        ffaVar.x = num7;
                        ffaVar.y = num12;
                        ffaVar.z = str26;
                        ffaVar.A = null;
                        ffaVar.B = null;
                        ffaVar.C = null;
                        ffaVar.D = null;
                        ffaVar.E = str27;
                        ffaVar.F = wv0Var4;
                        ffaVar.G = str21;
                        ffaVar.H = ceaVar3;
                        ffaVar.J = z11;
                        ffaVar.K = i3;
                        ffaVar.L = z9;
                        ffaVar.M = j2;
                        ffaVar.P = 4;
                        mv9Var = mv9Var5;
                        jc3Var2 = jc3Var2;
                        if (mv9Var.l(listN, ffaVar) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                    num8 = num12;
                    i2 = i3;
                    j = j2;
                    z8 = z11;
                    str20 = str27;
                    str9 = str26;
                    str8 = str25;
                } else {
                    z8 = z7;
                    ceaVar3 = ceaVar2;
                    String str48 = str17;
                    jc3Var2 = jc3Var;
                    boolean z14 = z6;
                    wv0 wv0Var10 = wv0Var3;
                    mv9Var = mv9Var4;
                    j = jLongValue;
                    num7 = num4;
                    num8 = num5;
                    wv0Var4 = wv0Var10;
                    str20 = str48;
                    str21 = str19;
                    z9 = z14;
                }
                wh9Var = wh9.t;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num7;
                ffaVar.y = num8;
                ffaVar.z = str9;
                num13 = num8;
                ffaVar.A = null;
                ffaVar.B = null;
                ffaVar.C = null;
                ffaVar.D = null;
                ffaVar.E = null;
                ffaVar.F = wv0Var4;
                ffaVar.G = str21;
                ffaVar.H = ceaVar3;
                ffaVar.J = z8;
                ffaVar.K = i2;
                ffaVar.L = z9;
                ffaVar.M = j;
                ffaVar.P = 5;
                ffaVar2 = ffaVar;
                str29 = str8;
                str30 = str16;
                num14 = num13;
                ffaVar3 = ffaVar2;
                if (this.l.q(str30, wh9Var, str20, num13, str29, ffaVar2) == jc3Var2) {
                    return jc3Var2;
                }
                mv9Var3 = mv9Var;
                str31 = str9;
                str32 = str30;
                wv0Var6 = wv0Var4;
                str33 = str21;
                ceaVar4 = ceaVar3;
                z12 = z8;
                i4 = i2;
                str34 = str29;
                if (z9 || ceaVar4.b() == null) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.M;
                }
                jc3 jc3Var5 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var5;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var5 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var5, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num18 = num7;
                num15 = num14;
                num16 = num18;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12 && num15 != null && !xcg.X0(str43)) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 1:
                int i7 = ffaVar.K;
                boolean z15 = ffaVar.J;
                String str49 = ffaVar.G;
                wv0 wv0Var11 = ffaVar.F;
                String str50 = ffaVar.E;
                String str51 = ffaVar.D;
                Double d7 = ffaVar.C;
                num6 = ffaVar.B;
                str13 = ffaVar.A;
                String str52 = ffaVar.z;
                Integer num19 = ffaVar.y;
                Integer num20 = ffaVar.x;
                String str53 = ffaVar.w;
                String str54 = ffaVar.v;
                d26.N(obj4);
                str11 = str54;
                obj = obj4;
                str12 = str49;
                wv0Var = wv0Var11;
                str10 = str50;
                d2 = d7;
                i = i7;
                str9 = str52;
                num4 = num20;
                str8 = str53;
                z2 = z15;
                str14 = str51;
                num5 = num19;
                ceaVar = (cea) obj;
                if (ceaVar != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ceaVar != null) {
                    jE = ceaVar.e();
                    strB = ceaVar.b();
                } else {
                    jE = 0;
                    strB = null;
                }
                wh9 wh9Var6 = wh9.t;
                if (ceaVar != null) {
                    strC = ceaVar.c();
                    strJ = ceaVar.j();
                } else {
                    strC = null;
                    strJ = null;
                }
                gu3 gu3Var2 = gu3.a;
                cea ceaVar6 = new cea(jE, strB, wh9Var6, str11, 0, 0, str12, strC, strJ, gu3.A(), 48);
                str15 = str12;
                z4 = z3;
                str16 = str11;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num4;
                ffaVar.y = num5;
                ffaVar.z = str9;
                ffaVar.A = str13;
                ffaVar.B = num6;
                ffaVar.C = d2;
                ffaVar.D = str14;
                ffaVar.E = str10;
                ffaVar.F = wv0Var;
                ffaVar.G = str15;
                ffaVar.H = ceaVar;
                ffaVar.J = z2;
                ffaVar.K = i;
                wv0Var2 = wv0Var;
                ffaVar.L = z4;
                ffaVar.P = 2;
                d3 = d2;
                objN = aeaVar.n(ceaVar6, ffaVar);
                if (objN == jc3Var4) {
                    return jc3Var4;
                }
                boolean z16 = z2;
                i2 = i;
                str17 = str10;
                str18 = str14;
                str19 = str15;
                z5 = z16;
                obj2 = objN;
                jc3Var = jc3Var4;
                d4 = d3;
                z6 = z4;
                wv0Var3 = wv0Var2;
                z7 = z5;
                ceaVar2 = ceaVar;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var3 == wv0.v) {
                    ffaVar.v = str16;
                    ffaVar.w = str8;
                    ffaVar.x = num4;
                    ffaVar.y = num5;
                    ffaVar.z = str9;
                    ffaVar.A = str13;
                    ffaVar.B = num6;
                    ffaVar.C = d4;
                    ffaVar.D = str18;
                    ffaVar.E = str17;
                    ffaVar.F = wv0Var3;
                    ffaVar.G = str19;
                    ceaVar3 = ceaVar2;
                    ffaVar.H = ceaVar3;
                    ffaVar.J = z7;
                    ffaVar.K = i2;
                    d5 = d4;
                    z10 = z6;
                    ffaVar.L = z10;
                    wv0Var5 = wv0Var3;
                    ffaVar.M = jLongValue;
                    ffaVar.P = 3;
                    mv9Var2 = mv9Var4;
                    objE = mv9Var2.e(str16, ffaVar);
                    str22 = str17;
                    jc3Var2 = jc3Var;
                    if (objE == jc3Var2) {
                        return jc3Var2;
                    }
                    str23 = str18;
                    str24 = str13;
                    str25 = str8;
                    num9 = num4;
                    num10 = num5;
                    str26 = str9;
                    num11 = num6;
                    wv0Var4 = wv0Var5;
                    d6 = d5;
                    str27 = str22;
                    str21 = str19;
                    i3 = i2;
                    z11 = z7;
                    z9 = z10;
                    j2 = jLongValue;
                    obj3 = objE;
                    str28 = str16;
                    if (obj3 == null) {
                        str16 = str28;
                        num12 = num10;
                        num7 = num9;
                        mv9Var = mv9Var2;
                    } else if (xcg.X0(str25)) {
                        leg.X0(this.q.a, null, lra.p("saveMovieNote: skipping Simkl stub seed for ", str28, " — blank title"), false);
                        str16 = str28;
                        mv9Var = mv9Var2;
                        num12 = num10;
                        num7 = num9;
                    } else {
                        String str410 = str28;
                        mv9 mv9Var6 = mv9Var2;
                        str16 = str410;
                        num12 = num10;
                        num7 = num9;
                        listN = bn1.N(new n0a(str410, num10, str26, str24, str25, num9, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num11, d6, str23, (Long) null, 0, false, false, 1982337));
                        ffaVar.v = str16;
                        ffaVar.w = str25;
                        ffaVar.x = num7;
                        ffaVar.y = num12;
                        ffaVar.z = str26;
                        ffaVar.A = null;
                        ffaVar.B = null;
                        ffaVar.C = null;
                        ffaVar.D = null;
                        ffaVar.E = str27;
                        ffaVar.F = wv0Var4;
                        ffaVar.G = str21;
                        ffaVar.H = ceaVar3;
                        ffaVar.J = z11;
                        ffaVar.K = i3;
                        ffaVar.L = z9;
                        ffaVar.M = j2;
                        ffaVar.P = 4;
                        mv9Var = mv9Var6;
                        jc3Var2 = jc3Var2;
                        if (mv9Var.l(listN, ffaVar) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                    num8 = num12;
                    i2 = i3;
                    j = j2;
                    z8 = z11;
                    str20 = str27;
                    str9 = str26;
                    str8 = str25;
                } else {
                    z8 = z7;
                    ceaVar3 = ceaVar2;
                    String str411 = str17;
                    jc3Var2 = jc3Var;
                    boolean z17 = z6;
                    wv0 wv0Var12 = wv0Var3;
                    mv9Var = mv9Var4;
                    j = jLongValue;
                    num7 = num4;
                    num8 = num5;
                    wv0Var4 = wv0Var12;
                    str20 = str411;
                    str21 = str19;
                    z9 = z17;
                }
                wh9Var = wh9.t;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num7;
                ffaVar.y = num8;
                ffaVar.z = str9;
                num13 = num8;
                ffaVar.A = null;
                ffaVar.B = null;
                ffaVar.C = null;
                ffaVar.D = null;
                ffaVar.E = null;
                ffaVar.F = wv0Var4;
                ffaVar.G = str21;
                ffaVar.H = ceaVar3;
                ffaVar.J = z8;
                ffaVar.K = i2;
                ffaVar.L = z9;
                ffaVar.M = j;
                ffaVar.P = 5;
                ffaVar2 = ffaVar;
                str29 = str8;
                str30 = str16;
                num14 = num13;
                ffaVar3 = ffaVar2;
                if (this.l.q(str30, wh9Var, str20, num13, str29, ffaVar2) == jc3Var2) {
                    return jc3Var2;
                }
                mv9Var3 = mv9Var;
                str31 = str9;
                str32 = str30;
                wv0Var6 = wv0Var4;
                str33 = str21;
                ceaVar4 = ceaVar3;
                z12 = z8;
                i4 = i2;
                str34 = str29;
                if (z9) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                jc3 jc3Var6 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var6;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var7 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var7, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num110 = num7;
                num15 = num14;
                num16 = num110;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 2:
                boolean z18 = ffaVar.L;
                int i8 = ffaVar.K;
                boolean z19 = ffaVar.J;
                cea ceaVar7 = ffaVar.H;
                String str55 = ffaVar.G;
                wv0 wv0Var13 = ffaVar.F;
                String str56 = ffaVar.E;
                String str57 = ffaVar.D;
                Double d8 = ffaVar.C;
                num6 = ffaVar.B;
                String str58 = ffaVar.A;
                String str59 = ffaVar.z;
                Integer num21 = ffaVar.y;
                Integer num22 = ffaVar.x;
                String str60 = ffaVar.w;
                String str61 = ffaVar.v;
                d26.N(obj4);
                i2 = i8;
                str19 = str55;
                z5 = z19;
                z6 = z18;
                obj2 = obj4;
                woiVar = woiVar;
                jc3Var = jc3Var4;
                str17 = str56;
                str18 = str57;
                d4 = d8;
                str9 = str59;
                num5 = num21;
                num4 = num22;
                str16 = str61;
                ceaVar = ceaVar7;
                wv0Var3 = wv0Var13;
                str13 = str58;
                str8 = str60;
                z7 = z5;
                ceaVar2 = ceaVar;
                jLongValue = ((Number) obj2).longValue();
                if (wv0Var3 == wv0.v) {
                    ffaVar.v = str16;
                    ffaVar.w = str8;
                    ffaVar.x = num4;
                    ffaVar.y = num5;
                    ffaVar.z = str9;
                    ffaVar.A = str13;
                    ffaVar.B = num6;
                    ffaVar.C = d4;
                    ffaVar.D = str18;
                    ffaVar.E = str17;
                    ffaVar.F = wv0Var3;
                    ffaVar.G = str19;
                    ceaVar3 = ceaVar2;
                    ffaVar.H = ceaVar3;
                    ffaVar.J = z7;
                    ffaVar.K = i2;
                    d5 = d4;
                    z10 = z6;
                    ffaVar.L = z10;
                    wv0Var5 = wv0Var3;
                    ffaVar.M = jLongValue;
                    ffaVar.P = 3;
                    mv9Var2 = mv9Var4;
                    objE = mv9Var2.e(str16, ffaVar);
                    str22 = str17;
                    jc3Var2 = jc3Var;
                    if (objE == jc3Var2) {
                        return jc3Var2;
                    }
                    str23 = str18;
                    str24 = str13;
                    str25 = str8;
                    num9 = num4;
                    num10 = num5;
                    str26 = str9;
                    num11 = num6;
                    wv0Var4 = wv0Var5;
                    d6 = d5;
                    str27 = str22;
                    str21 = str19;
                    i3 = i2;
                    z11 = z7;
                    z9 = z10;
                    j2 = jLongValue;
                    obj3 = objE;
                    str28 = str16;
                    if (obj3 == null) {
                        str16 = str28;
                        num12 = num10;
                        num7 = num9;
                        mv9Var = mv9Var2;
                    } else if (xcg.X0(str25)) {
                        leg.X0(this.q.a, null, lra.p("saveMovieNote: skipping Simkl stub seed for ", str28, " — blank title"), false);
                        str16 = str28;
                        mv9Var = mv9Var2;
                        num12 = num10;
                        num7 = num9;
                    } else {
                        String str412 = str28;
                        mv9 mv9Var7 = mv9Var2;
                        str16 = str412;
                        num12 = num10;
                        num7 = num9;
                        listN = bn1.N(new n0a(str412, num10, str26, str24, str25, num9, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num11, d6, str23, (Long) null, 0, false, false, 1982337));
                        ffaVar.v = str16;
                        ffaVar.w = str25;
                        ffaVar.x = num7;
                        ffaVar.y = num12;
                        ffaVar.z = str26;
                        ffaVar.A = null;
                        ffaVar.B = null;
                        ffaVar.C = null;
                        ffaVar.D = null;
                        ffaVar.E = str27;
                        ffaVar.F = wv0Var4;
                        ffaVar.G = str21;
                        ffaVar.H = ceaVar3;
                        ffaVar.J = z11;
                        ffaVar.K = i3;
                        ffaVar.L = z9;
                        ffaVar.M = j2;
                        ffaVar.P = 4;
                        mv9Var = mv9Var7;
                        jc3Var2 = jc3Var2;
                        if (mv9Var.l(listN, ffaVar) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                    num8 = num12;
                    i2 = i3;
                    j = j2;
                    z8 = z11;
                    str20 = str27;
                    str9 = str26;
                    str8 = str25;
                } else {
                    z8 = z7;
                    ceaVar3 = ceaVar2;
                    String str413 = str17;
                    jc3Var2 = jc3Var;
                    boolean z110 = z6;
                    wv0 wv0Var14 = wv0Var3;
                    mv9Var = mv9Var4;
                    j = jLongValue;
                    num7 = num4;
                    num8 = num5;
                    wv0Var4 = wv0Var14;
                    str20 = str413;
                    str21 = str19;
                    z9 = z110;
                }
                wh9Var = wh9.t;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num7;
                ffaVar.y = num8;
                ffaVar.z = str9;
                num13 = num8;
                ffaVar.A = null;
                ffaVar.B = null;
                ffaVar.C = null;
                ffaVar.D = null;
                ffaVar.E = null;
                ffaVar.F = wv0Var4;
                ffaVar.G = str21;
                ffaVar.H = ceaVar3;
                ffaVar.J = z8;
                ffaVar.K = i2;
                ffaVar.L = z9;
                ffaVar.M = j;
                ffaVar.P = 5;
                ffaVar2 = ffaVar;
                str29 = str8;
                str30 = str16;
                num14 = num13;
                ffaVar3 = ffaVar2;
                if (this.l.q(str30, wh9Var, str20, num13, str29, ffaVar2) == jc3Var2) {
                    return jc3Var2;
                }
                mv9Var3 = mv9Var;
                str31 = str9;
                str32 = str30;
                wv0Var6 = wv0Var4;
                str33 = str21;
                ceaVar4 = ceaVar3;
                z12 = z8;
                i4 = i2;
                str34 = str29;
                if (z9) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                jc3 jc3Var7 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var7;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var8 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var8, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num111 = num7;
                num15 = num14;
                num16 = num111;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 3:
                j2 = ffaVar.M;
                boolean z20 = ffaVar.L;
                int i9 = ffaVar.K;
                z11 = ffaVar.J;
                cea ceaVar8 = ffaVar.H;
                String str62 = ffaVar.G;
                wv0 wv0Var15 = ffaVar.F;
                String str63 = ffaVar.E;
                String str64 = ffaVar.D;
                Double d9 = ffaVar.C;
                Integer num23 = ffaVar.B;
                String str65 = ffaVar.A;
                String str66 = ffaVar.z;
                Integer num24 = ffaVar.y;
                Integer num25 = ffaVar.x;
                String str67 = ffaVar.w;
                str28 = ffaVar.v;
                d26.N(obj4);
                d6 = d9;
                num11 = num23;
                str24 = str65;
                str26 = str66;
                num10 = num24;
                num9 = num25;
                str25 = str67;
                str23 = str64;
                woiVar = woiVar;
                mv9Var2 = mv9Var4;
                ceaVar3 = ceaVar8;
                str21 = str62;
                wv0Var4 = wv0Var15;
                str27 = str63;
                obj3 = obj4;
                i3 = i9;
                jc3Var2 = jc3Var4;
                z9 = z20;
                if (obj3 == null) {
                    str16 = str28;
                    num12 = num10;
                    num7 = num9;
                    mv9Var = mv9Var2;
                } else if (xcg.X0(str25)) {
                    leg.X0(this.q.a, null, lra.p("saveMovieNote: skipping Simkl stub seed for ", str28, " — blank title"), false);
                    str16 = str28;
                    mv9Var = mv9Var2;
                    num12 = num10;
                    num7 = num9;
                } else {
                    String str414 = str28;
                    mv9 mv9Var8 = mv9Var2;
                    str16 = str414;
                    num12 = num10;
                    num7 = num9;
                    listN = bn1.N(new n0a(str414, num10, str26, str24, str25, num9, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num11, d6, str23, (Long) null, 0, false, false, 1982337));
                    ffaVar.v = str16;
                    ffaVar.w = str25;
                    ffaVar.x = num7;
                    ffaVar.y = num12;
                    ffaVar.z = str26;
                    ffaVar.A = null;
                    ffaVar.B = null;
                    ffaVar.C = null;
                    ffaVar.D = null;
                    ffaVar.E = str27;
                    ffaVar.F = wv0Var4;
                    ffaVar.G = str21;
                    ffaVar.H = ceaVar3;
                    ffaVar.J = z11;
                    ffaVar.K = i3;
                    ffaVar.L = z9;
                    ffaVar.M = j2;
                    ffaVar.P = 4;
                    mv9Var = mv9Var8;
                    jc3Var2 = jc3Var2;
                    if (mv9Var.l(listN, ffaVar) == jc3Var2) {
                        return jc3Var2;
                    }
                }
                num8 = num12;
                i2 = i3;
                j = j2;
                z8 = z11;
                str20 = str27;
                str9 = str26;
                str8 = str25;
                wh9Var = wh9.t;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num7;
                ffaVar.y = num8;
                ffaVar.z = str9;
                num13 = num8;
                ffaVar.A = null;
                ffaVar.B = null;
                ffaVar.C = null;
                ffaVar.D = null;
                ffaVar.E = null;
                ffaVar.F = wv0Var4;
                ffaVar.G = str21;
                ffaVar.H = ceaVar3;
                ffaVar.J = z8;
                ffaVar.K = i2;
                ffaVar.L = z9;
                ffaVar.M = j;
                ffaVar.P = 5;
                ffaVar2 = ffaVar;
                str29 = str8;
                str30 = str16;
                num14 = num13;
                ffaVar3 = ffaVar2;
                if (this.l.q(str30, wh9Var, str20, num13, str29, ffaVar2) == jc3Var2) {
                    return jc3Var2;
                }
                mv9Var3 = mv9Var;
                str31 = str9;
                str32 = str30;
                wv0Var6 = wv0Var4;
                str33 = str21;
                ceaVar4 = ceaVar3;
                z12 = z8;
                i4 = i2;
                str34 = str29;
                if (z9) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                jc3 jc3Var8 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var8;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var9 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var9, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num112 = num7;
                num15 = num14;
                num16 = num112;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 4:
                long j3 = ffaVar.M;
                boolean z21 = ffaVar.L;
                int i10 = ffaVar.K;
                boolean z22 = ffaVar.J;
                cea ceaVar9 = ffaVar.H;
                str21 = ffaVar.G;
                wv0Var4 = ffaVar.F;
                str27 = ffaVar.E;
                String str68 = ffaVar.z;
                Integer num26 = ffaVar.y;
                Integer num27 = ffaVar.x;
                String str69 = ffaVar.w;
                String str70 = ffaVar.v;
                d26.N(obj4);
                str25 = str69;
                woiVar = woiVar;
                i3 = i10;
                jc3Var2 = jc3Var4;
                str26 = str68;
                num7 = num27;
                str16 = str70;
                mv9Var = mv9Var4;
                ceaVar3 = ceaVar9;
                z11 = z22;
                j2 = j3;
                z9 = z21;
                num12 = num26;
                num8 = num12;
                i2 = i3;
                j = j2;
                z8 = z11;
                str20 = str27;
                str9 = str26;
                str8 = str25;
                wh9Var = wh9.t;
                ffaVar.v = str16;
                ffaVar.w = str8;
                ffaVar.x = num7;
                ffaVar.y = num8;
                ffaVar.z = str9;
                num13 = num8;
                ffaVar.A = null;
                ffaVar.B = null;
                ffaVar.C = null;
                ffaVar.D = null;
                ffaVar.E = null;
                ffaVar.F = wv0Var4;
                ffaVar.G = str21;
                ffaVar.H = ceaVar3;
                ffaVar.J = z8;
                ffaVar.K = i2;
                ffaVar.L = z9;
                ffaVar.M = j;
                ffaVar.P = 5;
                ffaVar2 = ffaVar;
                str29 = str8;
                str30 = str16;
                num14 = num13;
                ffaVar3 = ffaVar2;
                if (this.l.q(str30, wh9Var, str20, num13, str29, ffaVar2) == jc3Var2) {
                    return jc3Var2;
                }
                mv9Var3 = mv9Var;
                str31 = str9;
                str32 = str30;
                wv0Var6 = wv0Var4;
                str33 = str21;
                ceaVar4 = ceaVar3;
                z12 = z8;
                i4 = i2;
                str34 = str29;
                if (z9) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                jc3 jc3Var9 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var9;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var10 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var10, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num113 = num7;
                num15 = num14;
                num16 = num113;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 5:
                long j4 = ffaVar.M;
                boolean z23 = ffaVar.L;
                int i11 = ffaVar.K;
                boolean z24 = ffaVar.J;
                cea ceaVar10 = ffaVar.H;
                String str71 = ffaVar.G;
                wv0 wv0Var16 = ffaVar.F;
                String str72 = ffaVar.z;
                Integer num28 = ffaVar.y;
                Integer num29 = ffaVar.x;
                String str73 = ffaVar.w;
                String str74 = ffaVar.v;
                d26.N(obj4);
                woiVar = woiVar;
                mv9Var3 = mv9Var4;
                jc3Var2 = jc3Var4;
                ffaVar3 = ffaVar;
                z12 = z24;
                str32 = str74;
                i4 = i11;
                str31 = str72;
                j = j4;
                wv0Var6 = wv0Var16;
                z9 = z23;
                str34 = str73;
                str33 = str71;
                ceaVar4 = ceaVar10;
                num14 = num28;
                num7 = num29;
                if (z9) {
                    rmgVar = rmg.L;
                } else {
                    rmgVar = rmg.L;
                }
                jc3 jc3Var10 = jc3Var2;
                rmgVar2 = rmgVar;
                wh9Var2 = wh9.t;
                ffaVar3.v = str32;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str31;
                str35 = str31;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str33;
                ffaVar3.H = ceaVar4;
                ffaVar3.I = rmgVar2;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 6;
                kfaVar = this;
                jc3Var3 = jc3Var10;
                if (kfaVar.h(ffaVar3, wh9Var2, str32) != jc3Var3) {
                    return jc3Var3;
                }
                str36 = str32;
                str37 = str35;
                rmgVar3 = rmgVar2;
                str38 = str33;
                wh9 wh9Var11 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var11, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num114 = num7;
                num15 = num14;
                num16 = num114;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 6:
                long j5 = ffaVar.M;
                boolean z25 = ffaVar.L;
                int i12 = ffaVar.K;
                boolean z26 = ffaVar.J;
                rmg rmgVar4 = ffaVar.I;
                ceaVar4 = ffaVar.H;
                str33 = ffaVar.G;
                wv0Var6 = ffaVar.F;
                String str75 = ffaVar.z;
                Integer num30 = ffaVar.y;
                Integer num31 = ffaVar.x;
                String str76 = ffaVar.w;
                String str77 = ffaVar.v;
                d26.N(obj4);
                str36 = str77;
                woiVar = woiVar;
                mv9Var3 = mv9Var4;
                rmgVar3 = rmgVar4;
                jc3Var3 = jc3Var4;
                num14 = num30;
                kfaVar = this;
                ffaVar3 = ffaVar;
                z12 = z26;
                str37 = str75;
                num7 = num31;
                i4 = i12;
                j = j5;
                z9 = z25;
                str34 = str76;
                str38 = str33;
                wh9 wh9Var12 = wh9.t;
                if (ceaVar4 != null) {
                    strB2 = ceaVar4.b();
                } else {
                    strB2 = null;
                }
                vtgVar = new vtg(rmgVar3, wh9Var12, str36, null, null, String.valueOf(j), null, null, null, 0L, null, str38, strB2, null, false, 212913);
                str39 = str36;
                ffaVar3.v = str39;
                ffaVar3.w = str34;
                ffaVar3.x = num7;
                ffaVar3.y = num14;
                ffaVar3.z = str37;
                str40 = str37;
                ffaVar3.A = null;
                ffaVar3.B = null;
                ffaVar3.C = null;
                ffaVar3.D = null;
                ffaVar3.E = null;
                ffaVar3.F = wv0Var6;
                ffaVar3.G = str38;
                ffaVar3.H = null;
                ffaVar3.I = null;
                ffaVar3.J = z12;
                ffaVar3.K = i4;
                ffaVar3.L = z9;
                ffaVar3.M = j;
                ffaVar3.P = 7;
                if (kfaVar.i.b(wv0Var6, vtgVar, ffaVar3) == jc3Var3) {
                    return jc3Var3;
                }
                Integer num115 = num7;
                num15 = num14;
                num16 = num115;
                str41 = str38;
                wv0Var7 = wv0Var6;
                str42 = str40;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 7:
                long j6 = ffaVar.M;
                boolean z27 = ffaVar.L;
                int i13 = ffaVar.K;
                boolean z28 = ffaVar.J;
                str41 = ffaVar.G;
                wv0Var7 = ffaVar.F;
                str42 = ffaVar.z;
                num15 = ffaVar.y;
                num16 = ffaVar.x;
                String str78 = ffaVar.w;
                String str79 = ffaVar.v;
                d26.N(obj4);
                woiVar = woiVar;
                mv9Var3 = mv9Var4;
                jc3Var3 = jc3Var4;
                ffaVar3 = ffaVar;
                z12 = z28;
                str39 = str79;
                i4 = i13;
                kfaVar = this;
                j = j6;
                z9 = z27;
                str34 = str78;
                if (num15 == null) {
                    ffaVar3.v = null;
                    ffaVar3.w = str34;
                    ffaVar3.x = num16;
                    ffaVar3.y = null;
                    ffaVar3.z = str42;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = wv0Var7;
                    ffaVar3.G = str41;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 8;
                    objE2 = mv9Var3.e(str39, ffaVar3);
                    if (objE2 != jc3Var3) {
                        return jc3Var3;
                    }
                    str46 = str34;
                    n0aVar = (n0a) objE2;
                    if (n0aVar != null) {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = n0aVar.c;
                    } else {
                        num17 = num16;
                        str44 = str41;
                        wv0Var8 = wv0Var7;
                        str45 = str42;
                        str43 = str46;
                        num15 = null;
                    }
                } else {
                    str43 = str34;
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 8:
                long j7 = ffaVar.M;
                boolean z29 = ffaVar.L;
                int i14 = ffaVar.K;
                boolean z30 = ffaVar.J;
                String str80 = ffaVar.G;
                wv0 wv0Var17 = ffaVar.F;
                String str81 = ffaVar.z;
                Integer num32 = ffaVar.x;
                str46 = ffaVar.w;
                d26.N(obj4);
                woiVar = woiVar;
                num16 = num32;
                str42 = str81;
                wv0Var7 = wv0Var17;
                str41 = str80;
                z12 = z30;
                i4 = i14;
                j = j7;
                z9 = z29;
                kfaVar = this;
                objE2 = obj4;
                jc3Var3 = jc3Var4;
                ffaVar3 = ffaVar;
                n0aVar = (n0a) objE2;
                if (n0aVar != null) {
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                    str43 = str46;
                    num15 = n0aVar.c;
                } else {
                    num17 = num16;
                    str44 = str41;
                    wv0Var8 = wv0Var7;
                    str45 = str42;
                    str43 = str46;
                    num15 = null;
                }
                if (z12) {
                    ym9Var = new ym9(bn9.A, wv0Var8, true, num15.intValue(), str43, num17, str45, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, str44, false, 7339904);
                    ffaVar3.v = null;
                    ffaVar3.w = null;
                    ffaVar3.x = null;
                    ffaVar3.y = null;
                    ffaVar3.z = null;
                    ffaVar3.A = null;
                    ffaVar3.B = null;
                    ffaVar3.C = null;
                    ffaVar3.D = null;
                    ffaVar3.E = null;
                    ffaVar3.F = null;
                    ffaVar3.G = null;
                    ffaVar3.H = null;
                    ffaVar3.I = null;
                    ffaVar3.J = z12;
                    ffaVar3.K = i4;
                    ffaVar3.L = z9;
                    ffaVar3.M = j;
                    ffaVar3.P = 9;
                    if (kfaVar.n.a(ym9Var, ffaVar3) == jc3Var3) {
                        return jc3Var3;
                    }
                }
                return woiVar;
            case 9:
                d26.N(obj4);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
