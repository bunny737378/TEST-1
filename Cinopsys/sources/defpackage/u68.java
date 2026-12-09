package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u68 implements w58 {
    public final wv0 a;
    public final utg b;
    public final ya8 c;
    public final ob8 d;
    public final m45 e;
    public final ahd f;
    public final mmg g;
    public final ydi h;
    public final lth i;
    public final b76 j;
    public final bug k;
    public final j4e l;
    public final aq1 m;
    public final h4d n;
    public final x58 o;
    public final ef8 p;
    public final hb7 q;

    public u68(wv0 wv0Var, utg utgVar, ya8 ya8Var, ob8 ob8Var, m45 m45Var, ahd ahdVar, mmg mmgVar, ydi ydiVar, lth lthVar, b76 b76Var, bug bugVar, j4e j4eVar, bg2 bg2Var, aq1 aq1Var, h4d h4dVar, x58 x58Var) {
        wv0Var.getClass();
        utgVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        m45Var.getClass();
        ahdVar.getClass();
        mmgVar.getClass();
        ydiVar.getClass();
        lthVar.getClass();
        b76Var.getClass();
        bugVar.getClass();
        j4eVar.getClass();
        aq1Var.getClass();
        h4dVar.getClass();
        x58Var.getClass();
        this.a = wv0Var;
        this.b = utgVar;
        this.c = ya8Var;
        this.d = ob8Var;
        this.e = m45Var;
        this.f = ahdVar;
        this.g = mmgVar;
        this.h = ydiVar;
        this.i = lthVar;
        this.j = b76Var;
        this.k = bugVar;
        this.l = j4eVar;
        this.m = aq1Var;
        this.n = h4dVar;
        this.o = x58Var;
        this.p = new ef8("ListSyncProcessor");
        this.q = dtk.b(new mn6((byte) 16));
    }

    public static final void u(m1d m1dVar, o1d o1dVar, Throwable th) {
        m1dVar.q++;
        if (o1dVar.q != null || th == null) {
            return;
        }
        o1dVar.q = th;
    }

    public static String y(String str) {
        return new z1d("\"traktId\"\\s*:\\s*(\\d+)").f(new z1d("\"listTraktId\"\\s*:\\s*(\\d+)").f(str, new rw7((byte) 19)), new rw7((byte) 20));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0152  */
    /* JADX WARN: Code duplicated, block: B:48:0x017e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0185  */
    /* JADX WARN: Code duplicated, block: B:54:0x019e  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0178, code lost:
    
        if (r1 != r11) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0235, code lost:
    
        if (r4.v(r5, r2, r0) == r11) goto L68;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0178 -> B:46:0x017a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.vtg r22, defpackage.z48 r23, java.util.Set r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.b(vtg, z48, java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[PHI: r1 r7
      0x0082: PHI (r1v3 java.util.Iterator) = (r1v2 java.util.Iterator), (r1v4 java.util.Iterator), (r1v4 java.util.Iterator) binds: [B:22:0x007a, B:28:0x00a0, B:30:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r7v2 m4i) = (r7v1 m4i), (r7v3 m4i), (r7v3 m4i) binds: [B:22:0x007a, B:28:0x00a0, B:30:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e A[PHI: r1 r7 r13 r14
      0x009e: PHI (r1v4 java.util.Iterator) = (r1v3 java.util.Iterator), (r1v9 java.util.Iterator) binds: [B:26:0x009c, B:18:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r7v3 m4i) = (r7v2 m4i), (r7v4 m4i) binds: [B:26:0x009c, B:18:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r13v5 za8) = (r13v4 za8), (r13v11 za8) binds: [B:26:0x009c, B:18:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r14v9 java.lang.Object) = (r14v8 java.lang.Object), (r14v1 java.lang.Object) binds: [B:26:0x009c, B:18:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.m4i r13, defpackage.ja3 r14) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.c(m4i, ja3):java.lang.Object");
    }

    public final Object d(ja3 ja3Var, m4i m4iVar, String str) {
        String strValueOf = String.valueOf(m4iVar.e().a);
        String strValueOf2 = m4iVar.e().b;
        if (strValueOf2 == null) {
            strValueOf2 = String.valueOf(m4iVar.e().a);
        }
        String strK = m4iVar.k();
        gu3 gu3Var = gu3.a;
        Object objH = this.c.h(str, strValueOf, strValueOf2, strK, gu3.B(), ja3Var);
        return objH == jc3.q ? objH : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ArrayList arrayList, HashSet hashSet, la3 la3Var) {
        a68 a68Var;
        Iterator it;
        if (la3Var instanceof a68) {
            a68Var = (a68) la3Var;
            int i = a68Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                a68Var.y = i - Integer.MIN_VALUE;
            } else {
                a68Var = new a68(this, la3Var);
            }
        } else {
            a68Var = new a68(this, la3Var);
        }
        Object obj = a68Var.w;
        int i2 = a68Var.y;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (!ql2.E0(hashSet, ((za8) obj2).c)) {
                    arrayListV.add(obj2);
                }
            }
            it = arrayListV.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = a68Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            za8 za8Var = (za8) it.next();
            String str = za8Var.c;
            String str2 = za8Var.b;
            a68Var.v = it;
            a68Var.y = 1;
            Object objA = this.c.a(str2, a68Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var, String str, List list) {
        b68 b68Var;
        Iterator it;
        String str2;
        if (la3Var instanceof b68) {
            b68Var = (b68) la3Var;
            int i = b68Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b68Var.z = i - Integer.MIN_VALUE;
            } else {
                b68Var = new b68(this, la3Var);
            }
        } else {
            b68Var = new b68(this, la3Var);
        }
        Object obj = b68Var.x;
        int i2 = b68Var.z;
        if (i2 == 0) {
            d26.N(obj);
            this.p.b(str + ": account limit reached (420) — dropping " + list.size() + " item(s) from queue");
            it = ql2.D0(list, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = b68Var.w;
            String str3 = b68Var.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            b68Var.v = str2;
            b68Var.w = it;
            b68Var.z = 1;
            Object objE = this.b.e(list2, b68Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        if (e77.i(str2, "CREATE_LIST") || e77.i(str2, "ADD_LIST_ITEM")) {
            this.o.a.l("error_list_limit_reached_backend");
        }
        return woi.a;
    }

    public final v68 g(pbd pbdVar) {
        this.j.getClass();
        a76 a76VarA = b76.a(pbdVar);
        leg.X0(this.p.a, null, bjb.k(a76VarA.b(), "Rate limited (429). Retry-After: ", "s"), false);
        return new v68(0, 0, true, a76VarA.a(), 0, 0, null, 112);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(ja3 ja3Var, m4i m4iVar, String str) {
        c68 c68Var;
        String string;
        String str2;
        m4i m4iVar2;
        String str3;
        c97 c97Var;
        int iA;
        String strB;
        c97 c97Var2;
        c97 c97Var3;
        if (ja3Var instanceof c68) {
            c68Var = (c68) ja3Var;
            int i = c68Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                c68Var.B = i - Integer.MIN_VALUE;
            } else {
                c68Var = new c68(this, ja3Var);
            }
        } else {
            c68Var = new c68(this, ja3Var);
        }
        Object objI = c68Var.z;
        int i2 = c68Var.B;
        ya8 ya8Var = this.c;
        int i3 = 0;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objI);
            string = bn1.Y().toString();
            String strValueOf = String.valueOf(m4iVar.e().a);
            String strValueOf2 = m4iVar.e().b;
            if (strValueOf2 == null) {
                strValueOf2 = String.valueOf(m4iVar.e().a);
            }
            String str4 = strValueOf2;
            String strH = m4iVar.h();
            String strC = m4iVar.c();
            String strJ = m4iVar.j();
            if (strJ == null) {
                strJ = "private";
            }
            String str5 = strJ;
            Boolean boolD = m4iVar.d();
            boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
            Boolean boolA = m4iVar.a();
            boolean zBooleanValue2 = boolA != null ? boolA.booleanValue() : true;
            String strL = m4iVar.l();
            if (strL == null) {
                strL = "rank";
            }
            String str6 = strL;
            String strM = m4iVar.m();
            if (strM == null) {
                strM = "asc";
            }
            String str7 = strM;
            String strK = m4iVar.k();
            int iF = m4iVar.f();
            String strB2 = m4iVar.b();
            if (strB2 == null) {
                gu3 gu3Var = gu3.a;
                strB2 = gu3.B();
            }
            String str8 = strB2;
            String strN = m4iVar.n();
            if (strN == null) {
                gu3 gu3Var2 = gu3.a;
                strN = gu3.B();
            }
            za8 za8Var = new za8(string, strValueOf, str4, strH, strC, str5, zBooleanValue, zBooleanValue2, str6, str7, strK, iF, str8, strN, false, null, null, 1015809);
            c68Var.v = m4iVar;
            str2 = str;
            c68Var.w = str2;
            c68Var.x = string;
            c68Var.B = 1;
            if (ya8Var.f(za8Var, c68Var) != obj) {
                m4iVar2 = m4iVar;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    c97Var3 = c68Var.y;
                    d26.N(objI);
                    return new c97(false, 0, c97Var3.c());
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c97Var2 = c68Var.y;
                d26.N(objI);
                c97Var = c97Var2;
                return new c97(c97Var.a());
            }
            str3 = c68Var.x;
            d26.N(objI);
            c97Var = (c97) objI;
            if (!c97Var.b()) {
                if (c97Var.a() > 0) {
                    iA = c97Var.a();
                    gu3 gu3Var3 = gu3.a;
                    strB = gu3.B();
                    c68Var.v = null;
                    c68Var.w = null;
                    c68Var.x = null;
                    c68Var.y = c97Var;
                    c68Var.B = 4;
                    if (ya8Var.j(iA, c68Var, str3, strB) != obj) {
                        c97Var2 = c97Var;
                        c97Var = c97Var2;
                    }
                }
                return new c97(c97Var.a());
            }
            c68Var.v = null;
            c68Var.w = null;
            c68Var.x = null;
            c68Var.y = c97Var;
            c68Var.B = 3;
            if (ya8Var.a(str3, c68Var) != obj) {
                c97Var3 = c97Var;
                return new c97(false, 0, c97Var3.c());
            }
            return obj;
        }
        String str9 = c68Var.x;
        String str10 = c68Var.w;
        m4iVar2 = c68Var.v;
        d26.N(objI);
        string = str9;
        str2 = str10;
        m4iVar2.getClass();
        if (m4iVar2.f() <= 0) {
            return new c97(i3);
        }
        String strValueOf3 = m4iVar2.e().b;
        if (strValueOf3 == null) {
            strValueOf3 = String.valueOf(m4iVar2.e().a);
        }
        c68Var.v = null;
        c68Var.w = null;
        c68Var.x = string;
        c68Var.B = 2;
        objI = i(string, strValueOf3, str2, c68Var);
        if (objI != obj) {
            str3 = string;
            c97Var = (c97) objI;
            if (!c97Var.b()) {
                if (c97Var.a() > 0) {
                    iA = c97Var.a();
                    gu3 gu3Var4 = gu3.a;
                    strB = gu3.B();
                    c68Var.v = null;
                    c68Var.w = null;
                    c68Var.x = null;
                    c68Var.y = c97Var;
                    c68Var.B = 4;
                    if (ya8Var.j(iA, c68Var, str3, strB) != obj) {
                        c97Var2 = c97Var;
                        c97Var = c97Var2;
                    }
                }
                return new c97(c97Var.a());
            }
            c68Var.v = null;
            c68Var.w = null;
            c68Var.x = null;
            c68Var.y = c97Var;
            c68Var.B = 3;
            if (ya8Var.a(str3, c68Var) != obj) {
                c97Var3 = c97Var;
                return new c97(false, 0, c97Var3.c());
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0100 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010c A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x0167 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x019c A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c7 A[Catch: Exception -> 0x01cd, TryCatch #1 {Exception -> 0x01cd, blocks: (B:61:0x0171, B:63:0x0177, B:66:0x0192, B:21:0x0054, B:33:0x0080, B:35:0x0086, B:37:0x0094, B:39:0x009a, B:41:0x00a6, B:43:0x00b4, B:45:0x0100, B:46:0x0106, B:48:0x010c, B:50:0x0113, B:52:0x0119, B:54:0x0134, B:57:0x015c, B:58:0x0161, B:60:0x0167, B:68:0x019c, B:70:0x01a0, B:72:0x01c7, B:73:0x01cc, B:26:0x0069, B:30:0x0072), top: B:82:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:0: B:61:0x0171->B:88:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01a0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object i(String str, String str2, String str3, ja3 ja3Var) {
        d68 d68Var;
        String str4;
        String str5;
        String str6;
        int i;
        z1b z1bVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i2;
        Iterator it;
        d0i d0iVar;
        t25 t25VarR;
        pb8 pb8Var;
        String strC;
        Long lF;
        long jLongValue;
        Long lB;
        long j;
        String strValueOf;
        List list;
        ob8 ob8Var;
        int i3;
        String str7 = this.p.a;
        if (ja3Var instanceof d68) {
            d68Var = (d68) ja3Var;
            i3 = d68Var.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                int i4 = i3 - Integer.MIN_VALUE;
                d68Var.C = i4;
                str4 = i4;
            } else {
                d68Var = new d68(this, ja3Var);
                str4 = i3;
            }
        } else {
            d68Var = new d68(this, ja3Var);
            str4 = i3;
        }
        d68 d68Var2 = d68Var;
        Object objA = d68Var2.A;
        int i5 = d68Var2.C;
        int i6 = 0;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i5 == 0) {
                d26.N(objA);
                try {
                    int iF = this.n.f();
                    e68 e68Var = new e68(this, str3, str2, ja3Var2, (byte) 0);
                    d68Var2.v = str;
                    str5 = str2;
                    d68Var2.w = str5;
                    d68Var2.z = iF;
                    d68Var2.C = 1;
                    objA = ayc.A(iF, e68Var, d68Var2);
                    if (objA != jc3Var) {
                        str6 = str;
                        i = iF;
                        z1bVar = (z1b) objA;
                        if (z1bVar instanceof y1b) {
                            if (z1bVar instanceof x1b) {
                                throw new wv2();
                            }
                            co6 co6VarC = ((x1b) z1bVar).c("Failed to fetch items for list " + str5);
                            leg.g0(str7, "Failed to fetch items for list " + str5, co6VarC);
                            return new c97(false, 0, co6VarC);
                        }
                        arrayList = (ArrayList) ((y1b) z1bVar).a();
                        if (arrayList.isEmpty()) {
                            return new c97(i6);
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            d0iVar = (d0i) obj;
                            t25VarR = bg2.r(d0iVar);
                            if (t25VarR != null) {
                                wh9 wh9VarD = t25VarR.d();
                                String strA = t25VarR.a();
                                String strO = t25VarR.o();
                                String strI = t25VarR.i();
                                Integer numR = t25VarR.r();
                                String strE = t25VarR.e();
                                Double dJ = t25VarR.j();
                                String strK = t25VarR.k();
                                Integer numL = t25VarR.l();
                                Integer numM = t25VarR.m();
                                Integer numB = t25VarR.b();
                                strC = d0iVar.c();
                                if (strC == null) {
                                    gu3 gu3Var = gu3.a;
                                    strC = gu3.B();
                                }
                                lF = d0iVar.f();
                                if (lF != null) {
                                    jLongValue = lF.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                lB = d0iVar.b();
                                if (lB != null) {
                                    strValueOf = String.valueOf(lB.longValue());
                                    j = jLongValue;
                                } else {
                                    j = jLongValue;
                                    strValueOf = null;
                                }
                                pb8Var = new pb8(str6, wh9VarD, strA, strO, strI, numR, strE, dJ, strK, numL, numM, numB, strC, j, strValueOf, r27.c(), r27.p(), r27.n(), r27.q(), false, r27.f(), r27.h(), t25VarR.g(), 1048577);
                            } else {
                                pb8Var = null;
                            }
                            if (pb8Var != null) {
                                arrayList2.add(pb8Var);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            it = ql2.D0(arrayList2, 50).iterator();
                            while (it.hasNext()) {
                                list = (List) it.next();
                                ob8Var = this.d;
                                d68Var2.v = null;
                                d68Var2.w = str5;
                                d68Var2.x = arrayList2;
                                d68Var2.y = it;
                                d68Var2.z = i;
                                d68Var2.C = 2;
                                if (ob8Var.e(list, d68Var2) == jc3Var) {
                                }
                            }
                        }
                        return new c97(arrayList2.size());
                    }
                    return jc3Var;
                } catch (Exception e) {
                    e = e;
                    str4 = str2;
                    leg.g0(str7, "Error fetching items for list " + str4, e);
                    return new c97(false, 0, e);
                }
            }
            if (i5 == 1) {
                i = d68Var2.z;
                str5 = d68Var2.w;
                String str8 = d68Var2.v;
                d26.N(objA);
                str6 = str8;
                z1bVar = (z1b) objA;
                if (z1bVar instanceof y1b) {
                    if (z1bVar instanceof x1b) {
                        throw new wv2();
                    }
                    co6 co6VarC2 = ((x1b) z1bVar).c("Failed to fetch items for list " + str5);
                    leg.g0(str7, "Failed to fetch items for list " + str5, co6VarC2);
                    return new c97(false, 0, co6VarC2);
                }
                arrayList = (ArrayList) ((y1b) z1bVar).a();
                if (arrayList.isEmpty()) {
                    return new c97(i6);
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    d0iVar = (d0i) obj2;
                    t25VarR = bg2.r(d0iVar);
                    if (t25VarR != null) {
                        wh9 wh9VarD2 = t25VarR.d();
                        String strA2 = t25VarR.a();
                        String strO2 = t25VarR.o();
                        String strI2 = t25VarR.i();
                        Integer numR2 = t25VarR.r();
                        String strE2 = t25VarR.e();
                        Double dJ2 = t25VarR.j();
                        String strK2 = t25VarR.k();
                        Integer numL2 = t25VarR.l();
                        Integer numM2 = t25VarR.m();
                        Integer numB2 = t25VarR.b();
                        strC = d0iVar.c();
                        if (strC == null) {
                            gu3 gu3Var2 = gu3.a;
                            strC = gu3.B();
                        }
                        lF = d0iVar.f();
                        if (lF != null) {
                            jLongValue = lF.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        lB = d0iVar.b();
                        if (lB != null) {
                            strValueOf = String.valueOf(lB.longValue());
                            j = jLongValue;
                        } else {
                            j = jLongValue;
                            strValueOf = null;
                        }
                        pb8Var = new pb8(str6, wh9VarD2, strA2, strO2, strI2, numR2, strE2, dJ2, strK2, numL2, numM2, numB2, strC, j, strValueOf, r27.c(), r27.p(), r27.n(), r27.q(), false, r27.f(), r27.h(), t25VarR.g(), 1048577);
                    } else {
                        pb8Var = null;
                    }
                    if (pb8Var != null) {
                        arrayList2.add(pb8Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    it = ql2.D0(arrayList2, 50).iterator();
                }
                return new c97(arrayList2.size());
            }
            if (i5 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = d68Var2.z;
            Iterator it2 = d68Var2.y;
            arrayList2 = d68Var2.x;
            String str9 = d68Var2.w;
            try {
                d26.N(objA);
                it = it2;
                str5 = str9;
            } catch (Exception e2) {
                e = e2;
                str4 = str9;
                leg.g0(str7, "Error fetching items for list " + str4, e);
                return new c97(false, 0, e);
            }
            while (it.hasNext()) {
                list = (List) it.next();
                ob8Var = this.d;
                d68Var2.v = null;
                d68Var2.w = str5;
                d68Var2.x = arrayList2;
                d68Var2.y = it;
                d68Var2.z = i;
                d68Var2.C = 2;
                if (ob8Var.e(list, d68Var2) == jc3Var) {
                    return jc3Var;
                }
            }
            return new c97(arrayList2.size());
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0804 A[LOOP:13: B:196:0x07fe->B:198:0x0804, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x0818  */
    /* JADX WARN: Code duplicated, block: B:203:0x0838  */
    /* JADX WARN: Code duplicated, block: B:208:0x0874  */
    /* JADX WARN: Code duplicated, block: B:210:0x088c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0895  */
    /* JADX WARN: Code duplicated, block: B:216:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:221:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x091e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0944 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:? A[LOOP:8: B:222:0x0918->B:267:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0944 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:? A[LOOP:9: B:214:0x08ba->B:271:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0944 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[LOOP:10: B:201:0x0832->B:275:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x023e  */
    /* JADX WARN: Code duplicated, block: B:53:0x024b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0283  */
    /* JADX WARN: Code duplicated, block: B:70:0x030e  */
    /* JADX WARN: Code duplicated, block: B:72:0x031b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0323  */
    /* JADX WARN: Code duplicated, block: B:76:0x033b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0368  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0372  */
    /* JADX WARN: Code duplicated, block: B:82:0x0375  */
    /* JADX WARN: Code duplicated, block: B:84:0x0378  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.lang.String, java.util.ArrayList, java.util.Iterator, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v57, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r31v0, types: [u68] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v61, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v70, types: [java.lang.Iterable, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v71, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v72, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v74, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v76, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v78, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v81, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Type inference failed for: r4v92 */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r4v94 */
    /* JADX WARN: Type inference failed for: r4v95 */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r4v99 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v36, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0297 -> B:67:0x0307). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x02f4 -> B:66:0x02ff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(java.util.List r32, defpackage.la3 r33) {
        /*
            Method dump skipped, instruction units count: 2434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.j(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0240 A[Catch: Exception -> 0x0579, TRY_ENTER, TryCatch #13 {Exception -> 0x0579, blocks: (B:92:0x01f0, B:94:0x01f4, B:101:0x0240, B:103:0x0244, B:110:0x0274, B:85:0x01d6, B:89:0x01e6), top: B:248:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0244 A[Catch: Exception -> 0x0579, TRY_LEAVE, TryCatch #13 {Exception -> 0x0579, blocks: (B:92:0x01f0, B:94:0x01f4, B:101:0x0240, B:103:0x0244, B:110:0x0274, B:85:0x01d6, B:89:0x01e6), top: B:248:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x025b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0274 A[Catch: Exception -> 0x0579, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x0579, blocks: (B:92:0x01f0, B:94:0x01f4, B:101:0x0240, B:103:0x0244, B:110:0x0274, B:85:0x01d6, B:89:0x01e6), top: B:248:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0291  */
    /* JADX WARN: Code duplicated, block: B:115:0x0299 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x029a A[Catch: Exception -> 0x056e, TRY_LEAVE, TryCatch #1 {Exception -> 0x056e, blocks: (B:113:0x0295, B:116:0x029a), top: B:232:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f9 A[Catch: Exception -> 0x054f, TRY_ENTER, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0300 A[Catch: Exception -> 0x054f, TRY_LEAVE, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0333 A[Catch: Exception -> 0x054f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0349  */
    /* JADX WARN: Code duplicated, block: B:143:0x034c A[Catch: Exception -> 0x0479, TRY_ENTER, TryCatch #14 {Exception -> 0x0479, blocks: (B:167:0x045a, B:152:0x03e0, B:143:0x034c, B:145:0x0372, B:146:0x037c, B:155:0x03fb, B:157:0x0417, B:158:0x0421), top: B:234:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0372 A[Catch: Exception -> 0x0479, TryCatch #14 {Exception -> 0x0479, blocks: (B:167:0x045a, B:152:0x03e0, B:143:0x034c, B:145:0x0372, B:146:0x037c, B:155:0x03fb, B:157:0x0417, B:158:0x0421), top: B:234:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03de  */
    /* JADX WARN: Code duplicated, block: B:155:0x03fb A[Catch: Exception -> 0x0479, TryCatch #14 {Exception -> 0x0479, blocks: (B:167:0x045a, B:152:0x03e0, B:143:0x034c, B:145:0x0372, B:146:0x037c, B:155:0x03fb, B:157:0x0417, B:158:0x0421), top: B:234:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0417 A[Catch: Exception -> 0x0479, TryCatch #14 {Exception -> 0x0479, blocks: (B:167:0x045a, B:152:0x03e0, B:143:0x034c, B:145:0x0372, B:146:0x037c, B:155:0x03fb, B:157:0x0417, B:158:0x0421), top: B:234:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x043e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0458  */
    /* JADX WARN: Code duplicated, block: B:173:0x047c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0480 A[Catch: Exception -> 0x054f, TRY_ENTER, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:177:0x049f A[Catch: Exception -> 0x054f, TRY_LEAVE, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:179:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:183:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:185:0x04c1 A[Catch: Exception -> 0x054f, TRY_ENTER, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:188:0x04cb A[Catch: Exception -> 0x054f, TRY_LEAVE, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:190:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04fd A[Catch: Exception -> 0x054f, TRY_ENTER, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0501 A[Catch: Exception -> 0x054f, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0507 A[Catch: Exception -> 0x054f, TryCatch #0 {Exception -> 0x054f, blocks: (B:129:0x02ef, B:132:0x02f9, B:134:0x0300, B:139:0x0333, B:175:0x0480, B:177:0x049f, B:185:0x04c1, B:188:0x04cb, B:193:0x04fd, B:195:0x0501, B:198:0x0509, B:197:0x0507), top: B:231:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0536  */
    /* JADX WARN: Code duplicated, block: B:248:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x009d A[PHI: r1 r2 r3 r4 r7 r8 r12 r13
      0x009d: PHI (r1v39 java.lang.String) = (r1v35 java.lang.String), (r1v42 java.lang.String) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r2v41 ??) = (r2v53 ??), (r2v43 ??) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r3v15 ??) = (r3v22 ??), (r3v23 ??) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r4v28 ??) = (r4v34 ??), (r4v29 ??) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r7v14 ??) = (r7v20 ??), (r7v21 ??) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r8v9 ??) = (r8v8 ??), (r8v17 ??) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r12v12 z48) = (r12v9 z48), (r12v13 z48) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r13v12 jc3) = (r13v11 jc3), (r13v0 jc3) binds: [B:147:0x03c2, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f4 A[Catch: Exception -> 0x0579, TRY_LEAVE, TryCatch #13 {Exception -> 0x0579, blocks: (B:92:0x01f0, B:94:0x01f4, B:101:0x0240, B:103:0x0244, B:110:0x0274, B:85:0x01d6, B:89:0x01e6), top: B:248:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0223  */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x059b, code lost:
    
        if (r4.v(r5, r11, r0) == r13) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0160, code lost:
    
        if (r7.v(r12, r11, "Missing payload") != r13) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b9, code lost:
    
        if (r7.v(r5, r11, r0) != r13) goto L80;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x01f4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v0, types: [ya8] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [u68] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40, types: [vtg] */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46, types: [vtg] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [vtg] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String, m4i, vtg, z48, za8] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34, types: [m4i, z48, za8] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v38, types: [ja3, java.lang.String, m4i, z48, za8] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [m4i, za8] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.String, z48, za8] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22, types: [utg] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object, utg] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [utg] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [utg] */
    /* JADX WARN: Type inference failed for: r4v31, types: [utg] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24, types: [ef8] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ef8] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v6, types: [bm2] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [vtg] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [utg] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v13, types: [rzd, ut5] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3, types: [qo6] */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7, types: [long] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v0, types: [ef8] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.vtg r37, defpackage.la3 r38) {
        /*
            Method dump skipped, instruction units count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.k(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7 A[Catch: Exception -> 0x01da, TRY_ENTER, TryCatch #2 {Exception -> 0x01da, blocks: (B:24:0x0054, B:46:0x011c, B:53:0x012e, B:60:0x0161, B:61:0x0167, B:63:0x016b, B:66:0x0173, B:65:0x0171, B:71:0x01b0, B:44:0x00f7), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011c A[Catch: Exception -> 0x01da, PHI: r0 r2
      0x011c: PHI (r0v27 java.lang.Object) = (r0v25 java.lang.Object), (r0v1 java.lang.Object) binds: [B:45:0x011a, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r2v6 vtg) = (r2v3 vtg), (r2v7 vtg) binds: [B:45:0x011a, B:24:0x0054] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x01da, blocks: (B:24:0x0054, B:46:0x011c, B:53:0x012e, B:60:0x0161, B:61:0x0167, B:63:0x016b, B:66:0x0173, B:65:0x0171, B:71:0x01b0, B:44:0x00f7), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0 A[Catch: Exception -> 0x01da, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01da, blocks: (B:24:0x0054, B:46:0x011c, B:53:0x012e, B:60:0x0161, B:61:0x0167, B:63:0x016b, B:66:0x0173, B:65:0x0171, B:71:0x01b0, B:44:0x00f7), top: B:88:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        if (r12.v(r5, r11, "Missing payload") == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00da, code lost:
    
        if (r12.v(r5, r11, r0) != r15) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01f2, code lost:
    
        if (r12.v(r1, r11, r0) == r15) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [u68] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.vtg r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.l(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0136 A[Catch: Exception -> 0x015b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x015b, blocks: (B:23:0x004e, B:37:0x00ac, B:44:0x00be, B:48:0x00c7, B:53:0x00f1, B:55:0x00f5, B:58:0x00fd, B:57:0x00fb, B:63:0x0136), top: B:84:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r5.v(r0, r3, "Missing owner slug") != r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017b, code lost:
    
        if (r5.v(r1, r3, r0) == r8) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.vtg r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.m(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0103  */
    /* JADX WARN: Code duplicated, block: B:37:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123 A[LOOP:0: B:33:0x00fb->B:42:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x013f  */
    /* JADX WARN: Code duplicated, block: B:49:0x016c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0189  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x0204  */
    /* JADX WARN: Code duplicated, block: B:69:0x0221  */
    /* JADX WARN: Code duplicated, block: B:73:0x023d  */
    /* JADX WARN: Code duplicated, block: B:77:0x025a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0277  */
    /* JADX WARN: Code duplicated, block: B:86:0x028d  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01bd -> B:58:0x01bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x013f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.n(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0191  */
    /* JADX WARN: Code duplicated, block: B:41:0x019e  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0257  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String, java.util.ArrayList, java.util.Iterator, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01e3 -> B:54:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x023d -> B:53:0x0248). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(java.util.List r32, defpackage.la3 r33) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.o(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff A[Catch: Exception -> 0x0162, PHI: r0 r2
      0x00ff: PHI (r0v17 java.lang.Object) = (r0v14 java.lang.Object), (r0v1 java.lang.Object) binds: [B:51:0x00fd, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r2v11 vtg) = (r2v8 vtg), (r2v12 vtg) binds: [B:51:0x00fd, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0107 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0129 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0134 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x013c A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:15:0x0038, B:69:0x014f, B:18:0x003f, B:56:0x0116, B:21:0x0046, B:52:0x00ff, B:54:0x0107, B:58:0x0129, B:60:0x012f, B:62:0x0134, B:64:0x013c, B:67:0x0144, B:66:0x0142, B:24:0x004d, B:38:0x0087, B:27:0x0053, B:34:0x0070, B:36:0x0078, B:40:0x009a, B:41:0x00a3, B:43:0x00a9, B:45:0x00b5, B:46:0x00b9, B:48:0x00c3, B:50:0x00d6, B:32:0x005e), top: B:82:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r9.d(r3, r8) != r11) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0114, code lost:
    
        if (r9.d(r3, r8) != r11) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014d, code lost:
    
        if (r9.v(r3, r8, r5) != r11) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017f, code lost:
    
        if (r9.v(r1, r8, r0) == r11) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.vtg r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.p(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211 A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x021b A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:110:0x0233 A[Catch: Exception -> 0x0485, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0247  */
    /* JADX WARN: Code duplicated, block: B:115:0x0252 A[Catch: Exception -> 0x0351, TryCatch #7 {Exception -> 0x0351, blocks: (B:113:0x024a, B:115:0x0252, B:117:0x0268), top: B:215:0x024a }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0268 A[Catch: Exception -> 0x0351, TRY_LEAVE, TryCatch #7 {Exception -> 0x0351, blocks: (B:113:0x024a, B:115:0x0252, B:117:0x0268), top: B:215:0x024a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x027f  */
    /* JADX WARN: Code duplicated, block: B:122:0x028a A[Catch: Exception -> 0x034d, TryCatch #0 {Exception -> 0x034d, blocks: (B:33:0x0072, B:120:0x0282, B:122:0x028a, B:124:0x02a0, B:36:0x007d, B:42:0x0092), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a0 A[Catch: Exception -> 0x034d, TRY_LEAVE, TryCatch #0 {Exception -> 0x034d, blocks: (B:33:0x0072, B:120:0x0282, B:122:0x028a, B:124:0x02a0, B:36:0x007d, B:42:0x0092), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c6 A[Catch: Exception -> 0x0349, TryCatch #1 {Exception -> 0x0349, blocks: (B:30:0x0067, B:127:0x02b5, B:128:0x02c0, B:130:0x02c6, B:132:0x02d0, B:135:0x02da, B:136:0x02de, B:138:0x02e4, B:143:0x030f, B:145:0x0319, B:57:0x00bc), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02d0 A[Catch: Exception -> 0x0349, TryCatch #1 {Exception -> 0x0349, blocks: (B:30:0x0067, B:127:0x02b5, B:128:0x02c0, B:130:0x02c6, B:132:0x02d0, B:135:0x02da, B:136:0x02de, B:138:0x02e4, B:143:0x030f, B:145:0x0319, B:57:0x00bc), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e4 A[Catch: Exception -> 0x0349, TRY_LEAVE, TryCatch #1 {Exception -> 0x0349, blocks: (B:30:0x0067, B:127:0x02b5, B:128:0x02c0, B:130:0x02c6, B:132:0x02d0, B:135:0x02da, B:136:0x02de, B:138:0x02e4, B:143:0x030f, B:145:0x0319, B:57:0x00bc), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x030f A[Catch: Exception -> 0x0349, TRY_ENTER, TryCatch #1 {Exception -> 0x0349, blocks: (B:30:0x0067, B:127:0x02b5, B:128:0x02c0, B:130:0x02c6, B:132:0x02d0, B:135:0x02da, B:136:0x02de, B:138:0x02e4, B:143:0x030f, B:145:0x0319, B:57:0x00bc), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0319 A[Catch: Exception -> 0x0349, TRY_LEAVE, TryCatch #1 {Exception -> 0x0349, blocks: (B:30:0x0067, B:127:0x02b5, B:128:0x02c0, B:130:0x02c6, B:132:0x02d0, B:135:0x02da, B:136:0x02de, B:138:0x02e4, B:143:0x030f, B:145:0x0319, B:57:0x00bc), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x032f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0346  */
    /* JADX WARN: Code duplicated, block: B:157:0x0355 A[Catch: Exception -> 0x0485, PHI: r2 r4 r5
      0x0355: PHI (r2v24 vtg) = (r2v16 vtg), (r2v26 vtg) binds: [B:109:0x0231, B:150:0x0346] A[DONT_GENERATE, DONT_INLINE]
      0x0355: PHI (r4v21 java.lang.String) = (r4v13 java.lang.String), (r4v26 java.lang.String) binds: [B:109:0x0231, B:150:0x0346] A[DONT_GENERATE, DONT_INLINE]
      0x0355: PHI (r5v11 java.util.ArrayList) = (r5v9 java.util.ArrayList), (r5v14 java.util.ArrayList) binds: [B:109:0x0231, B:150:0x0346] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0380 A[Catch: Exception -> 0x0485, PHI: r0 r2 r6
      0x0380: PHI (r0v73 java.lang.Object) = (r0v65 java.lang.Object), (r0v1 java.lang.Object) binds: [B:161:0x037e, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0380: PHI (r2v30 vtg) = (r2v24 vtg), (r2v31 vtg) binds: [B:161:0x037e, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0380: PHI (r6v6 m68) = (r6v5 m68), (r6v0 m68) binds: [B:161:0x037e, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0388 A[Catch: Exception -> 0x0485, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x039c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b4 A[Catch: Exception -> 0x0485, TRY_ENTER, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03ba A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03c0 A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03c4 A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03ca A[Catch: Exception -> 0x0485, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fd A[Catch: Exception -> 0x0485, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0410  */
    /* JADX WARN: Code duplicated, block: B:190:0x041a  */
    /* JADX WARN: Code duplicated, block: B:191:0x041c  */
    /* JADX WARN: Code duplicated, block: B:193:0x041f A[Catch: Exception -> 0x0483, TryCatch #5 {Exception -> 0x0483, blocks: (B:15:0x0042, B:180:0x03e1, B:18:0x0049, B:167:0x039d, B:24:0x0057, B:148:0x0330, B:27:0x005e, B:141:0x02f9, B:39:0x0087, B:97:0x01ec, B:45:0x009e, B:199:0x046d, B:48:0x00a5, B:195:0x0439, B:51:0x00ac, B:188:0x0411, B:193:0x041f, B:197:0x044f, B:54:0x00b3, B:85:0x019d), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x044f A[Catch: Exception -> 0x0483, TryCatch #5 {Exception -> 0x0483, blocks: (B:15:0x0042, B:180:0x03e1, B:18:0x0049, B:167:0x039d, B:24:0x0057, B:148:0x0330, B:27:0x005e, B:141:0x02f9, B:39:0x0087, B:97:0x01ec, B:45:0x009e, B:199:0x046d, B:48:0x00a5, B:195:0x0439, B:51:0x00ac, B:188:0x0411, B:193:0x041f, B:197:0x044f, B:54:0x00b3, B:85:0x019d), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0158  */
    /* JADX WARN: Code duplicated, block: B:77:0x016e A[Catch: Exception -> 0x0485, TRY_ENTER, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b A[Catch: Exception -> 0x0485, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x019c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3 A[Catch: Exception -> 0x0485, TRY_ENTER, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7 A[Catch: Exception -> 0x0485, TRY_LEAVE, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x0202 A[Catch: Exception -> 0x0485, TRY_ENTER, TryCatch #3 {Exception -> 0x0485, blocks: (B:21:0x0050, B:162:0x0380, B:164:0x0388, B:169:0x03b4, B:171:0x03ba, B:172:0x03c0, B:174:0x03c4, B:177:0x03cc, B:176:0x03ca, B:157:0x0355, B:92:0x01cf, B:94:0x01d7, B:99:0x0202, B:100:0x020b, B:102:0x0211, B:104:0x021b, B:107:0x0225, B:108:0x0229, B:110:0x0233, B:80:0x0187, B:82:0x018b, B:87:0x01b3, B:90:0x01bb, B:185:0x03fd, B:77:0x016e), top: B:210:0x0032 }] */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0437, code lost:
    
        if (r12.d(r2, r6) != r14) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x046b, code lost:
    
        if (r12.x(r6, "error_waiting_for_list_creation", r0) != r14) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04a3, code lost:
    
        if (r12.v(r1, r6, r0) == r14) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r12.v(r3, r6, "Missing payload") == r14) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0151, code lost:
    
        if (r12.v(r3, r6, r0) != r14) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [u68] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(defpackage.vtg r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.q(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0136 A[Catch: Exception -> 0x015b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x015b, blocks: (B:23:0x004e, B:37:0x00ac, B:44:0x00be, B:48:0x00c7, B:53:0x00f1, B:55:0x00f5, B:58:0x00fd, B:57:0x00fb, B:63:0x0136), top: B:84:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r5.v(r0, r3, "Missing owner slug") != r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017b, code lost:
    
        if (r5.v(r1, r3, r0) == r8) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.vtg r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.r(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0232  */
    /* JADX WARN: Code duplicated, block: B:103:0x0236 A[Catch: Exception -> 0x0356, TRY_ENTER, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x023c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0240 A[Catch: Exception -> 0x0356, TRY_LEAVE, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x025a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0272 A[Catch: Exception -> 0x0356, TRY_ENTER, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0276 A[Catch: Exception -> 0x0356, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x027c A[Catch: Exception -> 0x0356, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d6 A[Catch: Exception -> 0x0356, TRY_LEAVE, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:137:0x0313  */
    /* JADX WARN: Code duplicated, block: B:140:0x033d  */
    /* JADX WARN: Code duplicated, block: B:158:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x016d A[Catch: Exception -> 0x0358, TRY_LEAVE, TryCatch #1 {Exception -> 0x0358, blocks: (B:63:0x0169, B:65:0x016d, B:77:0x01a0, B:83:0x01d6, B:60:0x014f), top: B:158:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0172 A[Catch: Exception -> 0x01d2, TRY_ENTER, TryCatch #7 {Exception -> 0x01d2, blocks: (B:24:0x0065, B:35:0x008b, B:72:0x018c, B:68:0x0172, B:79:0x01cc), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0187  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b A[PHI: r0 r2
      0x019b: PHI (r0v39 za8) = (r0v31 za8), (r0v54 za8) binds: [B:64:0x016b, B:75:0x019a] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r2v15 vtg) = (r2v12 vtg), (r2v17 vtg) binds: [B:64:0x016b, B:75:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0 A[Catch: Exception -> 0x0358, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0358, blocks: (B:63:0x0169, B:65:0x016d, B:77:0x01a0, B:83:0x01d6, B:60:0x014f), top: B:158:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc A[Catch: Exception -> 0x01d2, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x01d2, blocks: (B:24:0x0065, B:35:0x008b, B:72:0x018c, B:68:0x0172, B:79:0x01cc), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Code duplicated, block: B:96:0x0206 A[Catch: Exception -> 0x0356, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0356, blocks: (B:93:0x01fc, B:96:0x0206, B:103:0x0236, B:106:0x0240, B:111:0x0272, B:113:0x0276, B:116:0x027e, B:115:0x027c, B:138:0x0315, B:131:0x02d6, B:91:0x01f6), top: B:160:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x021a  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        if (r11.v(r9, r14, "Missing payload") == r13) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        if (r11.v(r8, r14, r0) != r13) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [vtg, z48, za8] */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.Throwable, z48, za8] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r1v0, types: [u68] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [vtg] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [ha7, hb7] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [utg] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.vtg r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.s(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x01b2: MOVE (r11 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:435), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0361: MOVE (r11 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:866), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01bb: MOVE (r22 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:444), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x036a: MOVE (r22 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:875), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x01be: MOVE (r13 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:447), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x036d: MOVE (r13 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:878), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01c3: MOVE (r25 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:452), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0372: MOVE (r25 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:883), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x01ae: MOVE (r8 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]) (LINE:431), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x035d: MOVE (r8 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]) (LINE:862), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01aa: MOVE (r17 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:427), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0359: MOVE (r17 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:858), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x01b5: MOVE (r17 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:438), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0364: MOVE (r17 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:869), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x01b9: MOVE (r9 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]) (LINE:442), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0368: MOVE (r9 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]) (LINE:873), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0374: MOVE (r7 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]) (LINE:885), block:B:50:0x0354 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01ac: MOVE (r20 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:429), block:B:32:0x01a5 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x035b: MOVE (r20 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:860), block:B:50:0x0354 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x0795 -> B:98:0x050a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x07f2 -> B:98:0x050a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:279:0x09e4 -> B:98:0x050a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:345:0x0bb7 -> B:550:0x0bca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x04f3 -> B:98:0x050a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object t(boolean r32, defpackage.ja3 r33) {
        /*
            Method dump skipped, instruction units count: 3776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.t(boolean, ja3):java.lang.Object");
    }

    public final Object v(String str, f48 f48Var, f68 f68Var) {
        if (f48Var != null) {
            pw7 pw7VarW = bn1.w();
            List<q48> listB = f48Var.b();
            List<e58> list = mp4.q;
            if (listB == null) {
                listB = list;
            }
            for (q48 q48Var : listB) {
                vh9 vh9Var = wh9.Companion;
                String strValueOf = String.valueOf(q48Var.a().a());
                str.getClass();
                strValueOf.getClass();
                pw7VarW.add("ADD_LIST_ITEM:" + str + ":MOVIE:" + strValueOf);
            }
            List<q48> listE = f48Var.e();
            if (listE == null) {
                listE = list;
            }
            for (q48 q48Var2 : listE) {
                vh9 vh9Var2 = wh9.Companion;
                String strValueOf2 = String.valueOf(q48Var2.a().a());
                str.getClass();
                strValueOf2.getClass();
                pw7VarW.add("ADD_LIST_ITEM:" + str + ":SHOW:" + strValueOf2);
            }
            List<q58> listD = f48Var.d();
            if (listD == null) {
                listD = list;
            }
            for (q58 q58Var : listD) {
                vh9 vh9Var3 = wh9.Companion;
                String strValueOf3 = String.valueOf(q58Var.a().a());
                str.getClass();
                strValueOf3.getClass();
                pw7VarW.add("ADD_LIST_ITEM:" + str + ":SEASON:" + strValueOf3);
            }
            List<m38> listA = f48Var.a();
            if (listA == null) {
                listA = list;
            }
            for (m38 m38Var : listA) {
                vh9 vh9Var4 = wh9.Companion;
                String strValueOf4 = String.valueOf(m38Var.a().a());
                str.getClass();
                strValueOf4.getClass();
                pw7VarW.add("ADD_LIST_ITEM:" + str + ":EPISODE:" + strValueOf4);
            }
            List listC = f48Var.c();
            if (listC != null) {
                list = listC;
            }
            for (e58 e58Var : list) {
                vh9 vh9Var5 = wh9.Companion;
                String strValueOf5 = String.valueOf(e58Var.a().a());
                str.getClass();
                strValueOf5.getClass();
                pw7VarW.add("ADD_LIST_ITEM:" + str + ":PERSON:" + strValueOf5);
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            if (!pw7VarN.isEmpty()) {
                leg.X0(this.p.a, null, tb2.k(pw7VarN.t, "ADD_LIST_ITEM: Trakt rejected ", " id(s) as not_found"), false);
                Object objG = this.l.g(this.a, pw7VarN, f68Var);
                if (objG == jc3.q) {
                    return objG;
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0184  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x023e  */
    /* JADX WARN: Code duplicated, block: B:68:0x024b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0254  */
    /* JADX WARN: Code duplicated, block: B:73:0x025f  */
    /* JADX WARN: Code duplicated, block: B:76:0x027a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x023e -> B:66:0x0243). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(defpackage.la3 r45) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.w(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02de  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ee A[Catch: Exception -> 0x04b2, LOOP:2: B:104:0x02e8->B:106:0x02ee, LOOP_END, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x033d  */
    /* JADX WARN: Code duplicated, block: B:113:0x035e A[Catch: Exception -> 0x04b2, LOOP:0: B:111:0x0358->B:113:0x035e, LOOP_END, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0395 A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x03a1 A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03c7 A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0453  */
    /* JADX WARN: Code duplicated, block: B:139:0x045c A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x049f  */
    /* JADX WARN: Code duplicated, block: B:155:0x04be  */
    /* JADX WARN: Code duplicated, block: B:158:0x04c4 A[Catch: Exception -> 0x04fe, TRY_LEAVE, TryCatch #1 {Exception -> 0x04fe, blocks: (B:156:0x04c0, B:158:0x04c4), top: B:176:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x04f3 A[Catch: Exception -> 0x04fb, TryCatch #2 {Exception -> 0x04fb, blocks: (B:160:0x04e9, B:162:0x04f3, B:163:0x04fa), top: B:178:0x04c2 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0285 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153 A[Catch: Exception -> 0x01c4, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x01c4, blocks: (B:14:0x0047, B:57:0x0153, B:62:0x018a, B:64:0x0196, B:67:0x01bc), top: B:181:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x018a A[Catch: Exception -> 0x01c4, TRY_ENTER, TryCatch #8 {Exception -> 0x01c4, blocks: (B:14:0x0047, B:57:0x0153, B:62:0x018a, B:64:0x0196, B:67:0x01bc), top: B:181:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0196 A[Catch: Exception -> 0x01c4, TryCatch #8 {Exception -> 0x01c4, blocks: (B:14:0x0047, B:57:0x0153, B:62:0x018a, B:64:0x0196, B:67:0x01bc), top: B:181:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc A[Catch: Exception -> 0x01c4, TRY_LEAVE, TryCatch #8 {Exception -> 0x01c4, blocks: (B:14:0x0047, B:57:0x0153, B:62:0x018a, B:64:0x0196, B:67:0x01bc), top: B:181:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0214 A[Catch: Exception -> 0x04b2, LOOP:3: B:79:0x020e->B:81:0x0214, LOOP_END, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x024f A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0278 A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:145:0x04a0, B:110:0x0347, B:111:0x0358, B:113:0x035e, B:114:0x0382, B:115:0x038f, B:117:0x0395, B:119:0x03a1, B:121:0x03c7, B:123:0x03cd, B:125:0x0401, B:126:0x0407, B:128:0x040f, B:131:0x0419, B:133:0x041f, B:135:0x042c, B:139:0x045c, B:141:0x0467, B:96:0x02c5, B:100:0x02d2, B:103:0x02df, B:104:0x02e8, B:106:0x02ee, B:107:0x0317, B:78:0x0203, B:79:0x020e, B:81:0x0214, B:82:0x023c, B:83:0x0249, B:85:0x024f, B:87:0x0278, B:89:0x027e, B:91:0x0282, B:93:0x028c), top: B:190:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d0  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x02ee, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x035e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x03a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:158:0x04c4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0153, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0196, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0214, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x024f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    public final Object x(String str, String str2, String str3, boolean z, ja3 ja3Var) {
        r68 r68Var;
        ?? r3;
        ?? r12;
        String str4;
        ?? r13;
        String str5;
        int iF;
        boolean z2;
        z1b z1bVar;
        List listA;
        Object objC;
        String str6;
        int i;
        List list;
        String str7;
        ?? r14;
        List list2;
        ArrayList arrayList;
        Iterator it;
        Set setD1;
        ArrayList arrayList2;
        Iterator it2;
        Set set;
        Set setD2;
        Object objM;
        List list3;
        boolean z3;
        Set set2;
        Set set3;
        t25 t25VarR;
        String str8;
        Iterable iterable;
        ArrayList arrayList3;
        Set set4;
        Iterator it3;
        ArrayList arrayList4;
        Iterator it4;
        utg utgVar;
        boolean z4;
        Object objM0;
        jc3 jc3Var;
        Set set5;
        ArrayList arrayList5;
        String str9;
        ?? r15;
        boolean z5;
        int i2;
        int iQ;
        LinkedHashMap linkedHashMap;
        Iterator it5;
        Set set6;
        int i3;
        boolean z6;
        boolean z7;
        List list4;
        String str10;
        Set set7;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList6;
        ?? r16;
        ArrayList arrayList7;
        ArrayList arrayList8;
        Iterator it6;
        ahd ahdVar;
        s68 s68Var;
        ArrayList arrayList9;
        ArrayList arrayList10;
        t25 t25VarR2;
        boolean z8;
        ArrayList arrayList11;
        Iterator it7;
        pb8 pb8Var;
        String str11;
        int i4;
        String str12 = this.p.a;
        if (ja3Var instanceof r68) {
            r68Var = (r68) ja3Var;
            i4 = r68Var.J;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                int i5 = i4 - Integer.MIN_VALUE;
                r68Var.J = i5;
                r3 = i5;
            } else {
                r68Var = new r68(this, ja3Var);
                r3 = i4;
            }
        } else {
            r68Var = new r68(this, ja3Var);
            r3 = i4;
        }
        r68 r68Var2 = r68Var;
        Object objA = r68Var2.H;
        int i6 = r68Var2.J;
        utg utgVar2 = this.b;
        jc3 jc3Var2 = jc3.q;
        try {
            try {
                switch (i6) {
                    case 0:
                        d26.N(objA);
                        try {
                            iF = this.n.f();
                            str5 = str2;
                            try {
                                e68 e68Var = new e68(this, str3, str5, null, (byte) 1);
                                str4 = str;
                                r68Var2.v = str4;
                                str5 = str2;
                                r68Var2.w = str5;
                                z2 = z;
                                r68Var2.E = z2;
                                r68Var2.F = iF;
                                r68Var2.J = 1;
                                objA = ayc.A(iF, e68Var, r68Var2);
                                if (objA != jc3Var2) {
                                    z1bVar = (z1b) objA;
                                    if (z1bVar instanceof y1b) {
                                        try {
                                            try {
                                                if (z1bVar instanceof x1b) {
                                                    throw new wv2();
                                                }
                                                co6 co6VarC = ((x1b) z1bVar).c("Fetch incomplete for list " + str5);
                                                leg.g0(str12, "Fetch incomplete for list " + str5 + ", skipping item sync to prevent data loss", co6VarC);
                                                return new c97(false, 0, co6VarC);
                                            } catch (Exception e) {
                                                e = e;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            str4 = str12;
                                        }
                                        r13 = str5;
                                        leg.g0(str4, "Error syncing items for list " + r13, e);
                                        return new c97(false, 0, e);
                                    }
                                    try {
                                        listA = ((y1b) z1bVar).a();
                                        ob8 ob8Var = this.d;
                                        r68Var2.v = str4;
                                        r68Var2.w = str5;
                                        r68Var2.x = listA;
                                        r68Var2.E = z2;
                                        r68Var2.F = iF;
                                        r68Var2.J = 2;
                                        objC = ob8Var.c(str4, r68Var2);
                                        if (objC != jc3Var2) {
                                            str6 = str4;
                                            i = iF;
                                            list = listA;
                                            objA = objC;
                                            list2 = (List) objA;
                                            arrayList = new ArrayList(rl2.t0(list2, 10));
                                            it = list2.iterator();
                                            while (it.hasNext()) {
                                                pb8 pb8Var2 = (pb8) it.next();
                                                Iterator it8 = it;
                                                arrayList.add(pb8Var2.c + ":" + pb8Var2.d);
                                                it = it8;
                                            }
                                            setD1 = ql2.D1(arrayList);
                                            arrayList2 = new ArrayList();
                                            for (it2 = list.iterator(); it2.hasNext(); it2 = it2) {
                                                t25VarR = bg2.r((d0i) it2.next());
                                                if (t25VarR != null) {
                                                    str8 = t25VarR.d() + ":" + t25VarR.a();
                                                } else {
                                                    str8 = null;
                                                }
                                                if (str8 != null) {
                                                    arrayList2.add(str8);
                                                }
                                                setD1 = setD1;
                                            }
                                            set = setD1;
                                            setD2 = ql2.D1(arrayList2);
                                            r68Var2.v = str6;
                                            r68Var2.w = str5;
                                            r68Var2.x = list;
                                            r68Var2.y = list2;
                                            r68Var2.z = set;
                                            r68Var2.A = setD2;
                                            r68Var2.E = z2;
                                            r68Var2.F = i;
                                            r68Var2.J = 3;
                                            objM = utgVar2.m(str6, r68Var2);
                                            if (objM != jc3Var2) {
                                                list3 = list2;
                                                objA = objM;
                                                r14 = str5;
                                                z3 = z2;
                                                set2 = setD2;
                                                set3 = set;
                                                try {
                                                    iterable = (Iterable) objA;
                                                    set4 = set3;
                                                    str7 = str12;
                                                    try {
                                                        arrayList3 = new ArrayList(rl2.t0(iterable, 10));
                                                        for (it3 = iterable.iterator(); it3.hasNext(); it3 = it3) {
                                                            ebb ebbVar = (ebb) it3.next();
                                                            arrayList3.add(ebbVar.b() + ":" + ebbVar.a());
                                                        }
                                                        Set setD3 = ql2.D1(arrayList3);
                                                        arrayList4 = new ArrayList();
                                                        it4 = list3.iterator();
                                                        while (it4.hasNext()) {
                                                            Object next = it4.next();
                                                            Iterator it9 = it4;
                                                            pb8 pb8Var3 = (pb8) next;
                                                            jc3 jc3Var3 = jc3Var2;
                                                            utg utgVar3 = utgVar2;
                                                            str9 = pb8Var3.c + ":" + pb8Var3.d;
                                                            if (set2.contains(str9) && !setD3.contains(str9) && pb8Var3.p != null) {
                                                                arrayList4.add(next);
                                                            }
                                                            it4 = it9;
                                                            jc3Var2 = jc3Var3;
                                                            utgVar2 = utgVar3;
                                                        }
                                                        r68Var2.v = str6;
                                                        r68Var2.w = r14;
                                                        r68Var2.x = list;
                                                        r68Var2.y = list3;
                                                        r68Var2.z = set4;
                                                        r68Var2.A = null;
                                                        r68Var2.B = arrayList4;
                                                        r68Var2.E = z3;
                                                        r68Var2.F = i;
                                                        r68Var2.J = 4;
                                                        utgVar = utgVar2;
                                                        z4 = true;
                                                        objM0 = leg.M0(r68Var2, new sse(str6, null, (byte) 17), utgVar.a, true, false);
                                                        jc3Var = jc3Var2;
                                                        if (objM0 != jc3Var) {
                                                            return jc3Var;
                                                        }
                                                        set5 = set4;
                                                        arrayList5 = arrayList4;
                                                        r15 = r14;
                                                        z5 = z3;
                                                        i2 = i;
                                                        if (((Number) objM0).intValue() <= 0) {
                                                            z4 = false;
                                                        }
                                                        iQ = kk8.Q(rl2.t0(list3, 10));
                                                        if (iQ < 16) {
                                                            iQ = 16;
                                                        }
                                                        linkedHashMap = new LinkedHashMap(iQ);
                                                        it5 = list3.iterator();
                                                        while (it5.hasNext()) {
                                                            Object next2 = it5.next();
                                                            pb8 pb8Var4 = (pb8) next2;
                                                            Iterator it10 = it5;
                                                            linkedHashMap.put(pb8Var4.c + ":" + pb8Var4.d, next2);
                                                            it5 = it10;
                                                            set5 = set5;
                                                        }
                                                        set6 = set5;
                                                        r68Var2.v = str6;
                                                        r68Var2.w = r15;
                                                        r68Var2.x = list;
                                                        r68Var2.y = null;
                                                        r68Var2.z = set6;
                                                        r68Var2.A = null;
                                                        r68Var2.B = arrayList5;
                                                        r68Var2.C = linkedHashMap;
                                                        r68Var2.E = z5;
                                                        r68Var2.F = i2;
                                                        r68Var2.G = z4;
                                                        r68Var2.J = 5;
                                                        objA = utgVar.s(str6, r68Var2);
                                                        if (objA == jc3Var) {
                                                            return jc3Var;
                                                        }
                                                        i3 = i2;
                                                        z6 = z5;
                                                        z7 = z4;
                                                        list4 = list;
                                                        str10 = str6;
                                                        set7 = set6;
                                                        linkedHashMap2 = linkedHashMap;
                                                        arrayList6 = arrayList5;
                                                        r16 = r15;
                                                        Iterable<ebb> iterable2 = (Iterable) objA;
                                                        arrayList7 = new ArrayList(rl2.t0(iterable2, 10));
                                                        for (ebb ebbVar2 : iterable2) {
                                                            arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                                                        }
                                                        Set setD4 = ql2.D1(arrayList7);
                                                        arrayList8 = new ArrayList();
                                                        it6 = list4.iterator();
                                                        while (it6.hasNext()) {
                                                            d0i d0iVar = (d0i) it6.next();
                                                            t25VarR2 = bg2.r(d0iVar);
                                                            if (t25VarR2 != null) {
                                                                z8 = z6;
                                                                arrayList11 = arrayList6;
                                                                it7 = it6;
                                                                str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                                                if (set7.contains(str11) && !setD4.contains(str11)) {
                                                                    wh9 wh9VarD = t25VarR2.d();
                                                                    String strA = t25VarR2.a();
                                                                    String strO = t25VarR2.o();
                                                                    String strI = t25VarR2.i();
                                                                    Integer numR = t25VarR2.r();
                                                                    String strE = t25VarR2.e();
                                                                    Double dJ = t25VarR2.j();
                                                                    String strK = t25VarR2.k();
                                                                    Integer numL = t25VarR2.l();
                                                                    Integer numM = t25VarR2.m();
                                                                    Integer numB = t25VarR2.b();
                                                                    String strC = d0iVar.c();
                                                                    if (strC == null) {
                                                                        gu3 gu3Var = gu3.a;
                                                                        strC = gu3.B();
                                                                    }
                                                                    String str13 = strC;
                                                                    Long lF = d0iVar.f();
                                                                    long jLongValue = lF != null ? lF.longValue() : 0L;
                                                                    Long lB = d0iVar.b();
                                                                    pb8Var = new pb8(str10, wh9VarD, strA, strO, strI, numR, strE, dJ, strK, numL, numM, numB, str13, jLongValue, lB != null ? String.valueOf(lB.longValue()) : null, t25VarR2.c(), t25VarR2.p(), t25VarR2.n(), t25VarR2.q(), false, t25VarR2.f(), t25VarR2.h(), t25VarR2.g(), 1048577);
                                                                }
                                                                if (pb8Var != null) {
                                                                    arrayList8.add(pb8Var);
                                                                }
                                                                z6 = z8;
                                                                arrayList6 = arrayList11;
                                                                it6 = it7;
                                                            } else {
                                                                z8 = z6;
                                                                arrayList11 = arrayList6;
                                                                it7 = it6;
                                                            }
                                                            pb8Var = null;
                                                            if (pb8Var != null) {
                                                                arrayList8.add(pb8Var);
                                                            }
                                                            z6 = z8;
                                                            arrayList6 = arrayList11;
                                                            it6 = it7;
                                                        }
                                                        boolean z9 = z6;
                                                        ahdVar = this.f;
                                                        arrayList9 = arrayList6;
                                                        s68Var = new s68(z9, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                                                        r68Var2.v = null;
                                                        r68Var2.w = r16;
                                                        r68Var2.x = null;
                                                        r68Var2.y = null;
                                                        r68Var2.z = null;
                                                        r68Var2.A = null;
                                                        r68Var2.B = arrayList9;
                                                        r68Var2.C = null;
                                                        r68Var2.D = arrayList8;
                                                        r68Var2.E = z9;
                                                        r68Var2.F = i3;
                                                        r68Var2.G = z7;
                                                        r68Var2.J = 6;
                                                        if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                                                            return jc3Var;
                                                        }
                                                        arrayList10 = arrayList8;
                                                        r14 = r16;
                                                        return new c97(arrayList10.size() + arrayList9.size());
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str4 = str7;
                                                        r13 = r14;
                                                        leg.g0(str4, "Error syncing items for list " + r13, e);
                                                        return new c97(false, 0, e);
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    str7 = str12;
                                                    str4 = str7;
                                                    r13 = r14;
                                                    leg.g0(str4, "Error syncing items for list " + r13, e);
                                                    return new c97(false, 0, e);
                                                }
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        str7 = str12;
                                        r14 = str5;
                                        str4 = str7;
                                        r13 = r14;
                                        leg.g0(str4, "Error syncing items for list " + r13, e);
                                        return new c97(false, 0, e);
                                    }
                                }
                                return jc3Var2;
                            } catch (Exception e6) {
                                e = e6;
                                str4 = str12;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            str5 = str2;
                            str4 = str12;
                        }
                        break;
                    case 1:
                        int i7 = r68Var2.F;
                        boolean z10 = r68Var2.E;
                        String str14 = r68Var2.w;
                        String str15 = r68Var2.v;
                        d26.N(objA);
                        z2 = z10;
                        str5 = str14;
                        iF = i7;
                        str4 = str15;
                        z1bVar = (z1b) objA;
                        if (z1bVar instanceof y1b) {
                            if (z1bVar instanceof x1b) {
                                throw new wv2();
                            }
                            co6 co6VarC2 = ((x1b) z1bVar).c("Fetch incomplete for list " + str5);
                            leg.g0(str12, "Fetch incomplete for list " + str5 + ", skipping item sync to prevent data loss", co6VarC2);
                            return new c97(false, 0, co6VarC2);
                            r13 = str5;
                            leg.g0(str4, "Error syncing items for list " + r13, e);
                            return new c97(false, 0, e);
                        }
                        listA = ((y1b) z1bVar).a();
                        ob8 ob8Var2 = this.d;
                        r68Var2.v = str4;
                        r68Var2.w = str5;
                        r68Var2.x = listA;
                        r68Var2.E = z2;
                        r68Var2.F = iF;
                        r68Var2.J = 2;
                        objC = ob8Var2.c(str4, r68Var2);
                        if (objC != jc3Var2) {
                            str6 = str4;
                            i = iF;
                            list = listA;
                            objA = objC;
                            list2 = (List) objA;
                            arrayList = new ArrayList(rl2.t0(list2, 10));
                            it = list2.iterator();
                            while (it.hasNext()) {
                                pb8 pb8Var5 = (pb8) it.next();
                                Iterator it11 = it;
                                arrayList.add(pb8Var5.c + ":" + pb8Var5.d);
                                it = it11;
                            }
                            setD1 = ql2.D1(arrayList);
                            arrayList2 = new ArrayList();
                            while (it2.hasNext()) {
                                t25VarR = bg2.r((d0i) it2.next());
                                if (t25VarR != null) {
                                    str8 = t25VarR.d() + ":" + t25VarR.a();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    arrayList2.add(str8);
                                }
                                setD1 = setD1;
                            }
                            set = setD1;
                            setD2 = ql2.D1(arrayList2);
                            r68Var2.v = str6;
                            r68Var2.w = str5;
                            r68Var2.x = list;
                            r68Var2.y = list2;
                            r68Var2.z = set;
                            r68Var2.A = setD2;
                            r68Var2.E = z2;
                            r68Var2.F = i;
                            r68Var2.J = 3;
                            objM = utgVar2.m(str6, r68Var2);
                            if (objM != jc3Var2) {
                                list3 = list2;
                                objA = objM;
                                r14 = str5;
                                z3 = z2;
                                set2 = setD2;
                                set3 = set;
                                iterable = (Iterable) objA;
                                set4 = set3;
                                str7 = str12;
                                arrayList3 = new ArrayList(rl2.t0(iterable, 10));
                                while (it3.hasNext()) {
                                    ebb ebbVar3 = (ebb) it3.next();
                                    arrayList3.add(ebbVar3.b() + ":" + ebbVar3.a());
                                }
                                Set setD5 = ql2.D1(arrayList3);
                                arrayList4 = new ArrayList();
                                it4 = list3.iterator();
                                while (it4.hasNext()) {
                                    Object next3 = it4.next();
                                    Iterator it12 = it4;
                                    pb8 pb8Var6 = (pb8) next3;
                                    jc3 jc3Var4 = jc3Var2;
                                    utg utgVar4 = utgVar2;
                                    str9 = pb8Var6.c + ":" + pb8Var6.d;
                                    if (set2.contains(str9)) {
                                    }
                                    it4 = it12;
                                    jc3Var2 = jc3Var4;
                                    utgVar2 = utgVar4;
                                }
                                r68Var2.v = str6;
                                r68Var2.w = r14;
                                r68Var2.x = list;
                                r68Var2.y = list3;
                                r68Var2.z = set4;
                                r68Var2.A = null;
                                r68Var2.B = arrayList4;
                                r68Var2.E = z3;
                                r68Var2.F = i;
                                r68Var2.J = 4;
                                utgVar = utgVar2;
                                z4 = true;
                                objM0 = leg.M0(r68Var2, new sse(str6, null, (byte) 17), utgVar.a, true, false);
                                jc3Var = jc3Var2;
                                if (objM0 != jc3Var) {
                                    return jc3Var;
                                }
                                set5 = set4;
                                arrayList5 = arrayList4;
                                r15 = r14;
                                z5 = z3;
                                i2 = i;
                                if (((Number) objM0).intValue() <= 0) {
                                    z4 = false;
                                }
                                iQ = kk8.Q(rl2.t0(list3, 10));
                                if (iQ < 16) {
                                    iQ = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iQ);
                                it5 = list3.iterator();
                                while (it5.hasNext()) {
                                    Object next4 = it5.next();
                                    pb8 pb8Var7 = (pb8) next4;
                                    Iterator it13 = it5;
                                    linkedHashMap.put(pb8Var7.c + ":" + pb8Var7.d, next4);
                                    it5 = it13;
                                    set5 = set5;
                                }
                                set6 = set5;
                                r68Var2.v = str6;
                                r68Var2.w = r15;
                                r68Var2.x = list;
                                r68Var2.y = null;
                                r68Var2.z = set6;
                                r68Var2.A = null;
                                r68Var2.B = arrayList5;
                                r68Var2.C = linkedHashMap;
                                r68Var2.E = z5;
                                r68Var2.F = i2;
                                r68Var2.G = z4;
                                r68Var2.J = 5;
                                objA = utgVar.s(str6, r68Var2);
                                if (objA == jc3Var) {
                                    return jc3Var;
                                }
                                i3 = i2;
                                z6 = z5;
                                z7 = z4;
                                list4 = list;
                                str10 = str6;
                                set7 = set6;
                                linkedHashMap2 = linkedHashMap;
                                arrayList6 = arrayList5;
                                r16 = r15;
                                Iterable<ebb> iterable3 = (Iterable) objA;
                                arrayList7 = new ArrayList(rl2.t0(iterable3, 10));
                                while (r0.hasNext()) {
                                    arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                                }
                                Set setD6 = ql2.D1(arrayList7);
                                arrayList8 = new ArrayList();
                                it6 = list4.iterator();
                                while (it6.hasNext()) {
                                    d0i d0iVar2 = (d0i) it6.next();
                                    t25VarR2 = bg2.r(d0iVar2);
                                    if (t25VarR2 != null) {
                                        z8 = z6;
                                        arrayList11 = arrayList6;
                                        it7 = it6;
                                        str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                        if (set7.contains(str11)) {
                                        }
                                        if (pb8Var != null) {
                                            arrayList8.add(pb8Var);
                                        }
                                        z6 = z8;
                                        arrayList6 = arrayList11;
                                        it6 = it7;
                                    } else {
                                        z8 = z6;
                                        arrayList11 = arrayList6;
                                        it7 = it6;
                                    }
                                    pb8Var = null;
                                    if (pb8Var != null) {
                                        arrayList8.add(pb8Var);
                                    }
                                    z6 = z8;
                                    arrayList6 = arrayList11;
                                    it6 = it7;
                                    break;
                                }
                                boolean z11 = z6;
                                ahdVar = this.f;
                                arrayList9 = arrayList6;
                                s68Var = new s68(z11, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                                r68Var2.v = null;
                                r68Var2.w = r16;
                                r68Var2.x = null;
                                r68Var2.y = null;
                                r68Var2.z = null;
                                r68Var2.A = null;
                                r68Var2.B = arrayList9;
                                r68Var2.C = null;
                                r68Var2.D = arrayList8;
                                r68Var2.E = z11;
                                r68Var2.F = i3;
                                r68Var2.G = z7;
                                r68Var2.J = 6;
                                if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                                    return jc3Var;
                                }
                                arrayList10 = arrayList8;
                                r14 = r16;
                                return new c97(arrayList10.size() + arrayList9.size());
                            }
                        }
                        return jc3Var2;
                    case 2:
                        i = r68Var2.F;
                        boolean z12 = r68Var2.E;
                        List list5 = r68Var2.x;
                        String str16 = r68Var2.w;
                        String str17 = r68Var2.v;
                        try {
                            d26.N(objA);
                            list = list5;
                            str6 = str17;
                            z2 = z12;
                            str5 = str16;
                            list2 = (List) objA;
                            arrayList = new ArrayList(rl2.t0(list2, 10));
                            it = list2.iterator();
                            while (it.hasNext()) {
                                pb8 pb8Var8 = (pb8) it.next();
                                Iterator it14 = it;
                                arrayList.add(pb8Var8.c + ":" + pb8Var8.d);
                                it = it14;
                            }
                            setD1 = ql2.D1(arrayList);
                            arrayList2 = new ArrayList();
                            while (it2.hasNext()) {
                                t25VarR = bg2.r((d0i) it2.next());
                                if (t25VarR != null) {
                                    str8 = t25VarR.d() + ":" + t25VarR.a();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    arrayList2.add(str8);
                                }
                                setD1 = setD1;
                            }
                            set = setD1;
                            setD2 = ql2.D1(arrayList2);
                            r68Var2.v = str6;
                            r68Var2.w = str5;
                            r68Var2.x = list;
                            r68Var2.y = list2;
                            r68Var2.z = set;
                            r68Var2.A = setD2;
                            r68Var2.E = z2;
                            r68Var2.F = i;
                            r68Var2.J = 3;
                            objM = utgVar2.m(str6, r68Var2);
                            if (objM != jc3Var2) {
                                list3 = list2;
                                objA = objM;
                                r14 = str5;
                                z3 = z2;
                                set2 = setD2;
                                set3 = set;
                                iterable = (Iterable) objA;
                                set4 = set3;
                                str7 = str12;
                                arrayList3 = new ArrayList(rl2.t0(iterable, 10));
                                while (it3.hasNext()) {
                                    ebb ebbVar4 = (ebb) it3.next();
                                    arrayList3.add(ebbVar4.b() + ":" + ebbVar4.a());
                                }
                                Set setD7 = ql2.D1(arrayList3);
                                arrayList4 = new ArrayList();
                                it4 = list3.iterator();
                                while (it4.hasNext()) {
                                    Object next5 = it4.next();
                                    Iterator it15 = it4;
                                    pb8 pb8Var9 = (pb8) next5;
                                    jc3 jc3Var5 = jc3Var2;
                                    utg utgVar5 = utgVar2;
                                    str9 = pb8Var9.c + ":" + pb8Var9.d;
                                    if (set2.contains(str9)) {
                                    }
                                    it4 = it15;
                                    jc3Var2 = jc3Var5;
                                    utgVar2 = utgVar5;
                                }
                                r68Var2.v = str6;
                                r68Var2.w = r14;
                                r68Var2.x = list;
                                r68Var2.y = list3;
                                r68Var2.z = set4;
                                r68Var2.A = null;
                                r68Var2.B = arrayList4;
                                r68Var2.E = z3;
                                r68Var2.F = i;
                                r68Var2.J = 4;
                                utgVar = utgVar2;
                                z4 = true;
                                objM0 = leg.M0(r68Var2, new sse(str6, null, (byte) 17), utgVar.a, true, false);
                                jc3Var = jc3Var2;
                                if (objM0 != jc3Var) {
                                    return jc3Var;
                                }
                                set5 = set4;
                                arrayList5 = arrayList4;
                                r15 = r14;
                                z5 = z3;
                                i2 = i;
                                if (((Number) objM0).intValue() <= 0) {
                                    z4 = false;
                                }
                                iQ = kk8.Q(rl2.t0(list3, 10));
                                if (iQ < 16) {
                                    iQ = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iQ);
                                it5 = list3.iterator();
                                while (it5.hasNext()) {
                                    Object next6 = it5.next();
                                    pb8 pb8Var10 = (pb8) next6;
                                    Iterator it16 = it5;
                                    linkedHashMap.put(pb8Var10.c + ":" + pb8Var10.d, next6);
                                    it5 = it16;
                                    set5 = set5;
                                }
                                set6 = set5;
                                r68Var2.v = str6;
                                r68Var2.w = r15;
                                r68Var2.x = list;
                                r68Var2.y = null;
                                r68Var2.z = set6;
                                r68Var2.A = null;
                                r68Var2.B = arrayList5;
                                r68Var2.C = linkedHashMap;
                                r68Var2.E = z5;
                                r68Var2.F = i2;
                                r68Var2.G = z4;
                                r68Var2.J = 5;
                                objA = utgVar.s(str6, r68Var2);
                                if (objA == jc3Var) {
                                    return jc3Var;
                                }
                                i3 = i2;
                                z6 = z5;
                                z7 = z4;
                                list4 = list;
                                str10 = str6;
                                set7 = set6;
                                linkedHashMap2 = linkedHashMap;
                                arrayList6 = arrayList5;
                                r16 = r15;
                                Iterable<ebb> iterable4 = (Iterable) objA;
                                arrayList7 = new ArrayList(rl2.t0(iterable4, 10));
                                while (r0.hasNext()) {
                                    arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                                }
                                Set setD8 = ql2.D1(arrayList7);
                                arrayList8 = new ArrayList();
                                it6 = list4.iterator();
                                while (it6.hasNext()) {
                                    d0i d0iVar3 = (d0i) it6.next();
                                    t25VarR2 = bg2.r(d0iVar3);
                                    if (t25VarR2 != null) {
                                        z8 = z6;
                                        arrayList11 = arrayList6;
                                        it7 = it6;
                                        str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                        if (set7.contains(str11)) {
                                        }
                                        if (pb8Var != null) {
                                            arrayList8.add(pb8Var);
                                        }
                                        z6 = z8;
                                        arrayList6 = arrayList11;
                                        it6 = it7;
                                    } else {
                                        z8 = z6;
                                        arrayList11 = arrayList6;
                                        it7 = it6;
                                    }
                                    pb8Var = null;
                                    if (pb8Var != null) {
                                        arrayList8.add(pb8Var);
                                    }
                                    z6 = z8;
                                    arrayList6 = arrayList11;
                                    it6 = it7;
                                    break;
                                }
                                boolean z13 = z6;
                                ahdVar = this.f;
                                arrayList9 = arrayList6;
                                s68Var = new s68(z13, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                                r68Var2.v = null;
                                r68Var2.w = r16;
                                r68Var2.x = null;
                                r68Var2.y = null;
                                r68Var2.z = null;
                                r68Var2.A = null;
                                r68Var2.B = arrayList9;
                                r68Var2.C = null;
                                r68Var2.D = arrayList8;
                                r68Var2.E = z13;
                                r68Var2.F = i3;
                                r68Var2.G = z7;
                                r68Var2.J = 6;
                                if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                                    return jc3Var;
                                }
                                arrayList10 = arrayList8;
                                r14 = r16;
                                return new c97(arrayList10.size() + arrayList9.size());
                            }
                            return jc3Var2;
                        } catch (Exception e8) {
                            e = e8;
                            r12 = str16;
                            str4 = str12;
                            r13 = r12;
                            leg.g0(str4, "Error syncing items for list " + r13, e);
                            return new c97(false, 0, e);
                        }
                    case 3:
                        i = r68Var2.F;
                        z3 = r68Var2.E;
                        set2 = r68Var2.A;
                        set3 = r68Var2.z;
                        list3 = r68Var2.y;
                        list = r68Var2.x;
                        r12 = r68Var2.w;
                        str6 = r68Var2.v;
                        try {
                            d26.N(objA);
                            r14 = r12;
                            iterable = (Iterable) objA;
                            set4 = set3;
                            str7 = str12;
                            arrayList3 = new ArrayList(rl2.t0(iterable, 10));
                            while (it3.hasNext()) {
                                ebb ebbVar5 = (ebb) it3.next();
                                arrayList3.add(ebbVar5.b() + ":" + ebbVar5.a());
                            }
                            Set setD9 = ql2.D1(arrayList3);
                            arrayList4 = new ArrayList();
                            it4 = list3.iterator();
                            while (it4.hasNext()) {
                                Object next7 = it4.next();
                                Iterator it17 = it4;
                                pb8 pb8Var11 = (pb8) next7;
                                jc3 jc3Var6 = jc3Var2;
                                utg utgVar6 = utgVar2;
                                str9 = pb8Var11.c + ":" + pb8Var11.d;
                                if (set2.contains(str9)) {
                                }
                                it4 = it17;
                                jc3Var2 = jc3Var6;
                                utgVar2 = utgVar6;
                            }
                            r68Var2.v = str6;
                            r68Var2.w = r14;
                            r68Var2.x = list;
                            r68Var2.y = list3;
                            r68Var2.z = set4;
                            r68Var2.A = null;
                            r68Var2.B = arrayList4;
                            r68Var2.E = z3;
                            r68Var2.F = i;
                            r68Var2.J = 4;
                            utgVar = utgVar2;
                            z4 = true;
                            objM0 = leg.M0(r68Var2, new sse(str6, null, (byte) 17), utgVar.a, true, false);
                            jc3Var = jc3Var2;
                            if (objM0 != jc3Var) {
                                return jc3Var;
                            }
                            set5 = set4;
                            arrayList5 = arrayList4;
                            r15 = r14;
                            z5 = z3;
                            i2 = i;
                            if (((Number) objM0).intValue() <= 0) {
                                z4 = false;
                            }
                            iQ = kk8.Q(rl2.t0(list3, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            it5 = list3.iterator();
                            while (it5.hasNext()) {
                                Object next8 = it5.next();
                                pb8 pb8Var12 = (pb8) next8;
                                Iterator it18 = it5;
                                linkedHashMap.put(pb8Var12.c + ":" + pb8Var12.d, next8);
                                it5 = it18;
                                set5 = set5;
                            }
                            set6 = set5;
                            r68Var2.v = str6;
                            r68Var2.w = r15;
                            r68Var2.x = list;
                            r68Var2.y = null;
                            r68Var2.z = set6;
                            r68Var2.A = null;
                            r68Var2.B = arrayList5;
                            r68Var2.C = linkedHashMap;
                            r68Var2.E = z5;
                            r68Var2.F = i2;
                            r68Var2.G = z4;
                            r68Var2.J = 5;
                            objA = utgVar.s(str6, r68Var2);
                            if (objA == jc3Var) {
                                return jc3Var;
                            }
                            i3 = i2;
                            z6 = z5;
                            z7 = z4;
                            list4 = list;
                            str10 = str6;
                            set7 = set6;
                            linkedHashMap2 = linkedHashMap;
                            arrayList6 = arrayList5;
                            r16 = r15;
                            Iterable<ebb> iterable5 = (Iterable) objA;
                            arrayList7 = new ArrayList(rl2.t0(iterable5, 10));
                            while (r0.hasNext()) {
                                arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                            }
                            Set setD10 = ql2.D1(arrayList7);
                            arrayList8 = new ArrayList();
                            it6 = list4.iterator();
                            while (it6.hasNext()) {
                                d0i d0iVar4 = (d0i) it6.next();
                                t25VarR2 = bg2.r(d0iVar4);
                                if (t25VarR2 != null) {
                                    z8 = z6;
                                    arrayList11 = arrayList6;
                                    it7 = it6;
                                    str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                    if (set7.contains(str11)) {
                                    }
                                    if (pb8Var != null) {
                                        arrayList8.add(pb8Var);
                                    }
                                    z6 = z8;
                                    arrayList6 = arrayList11;
                                    it6 = it7;
                                } else {
                                    z8 = z6;
                                    arrayList11 = arrayList6;
                                    it7 = it6;
                                }
                                pb8Var = null;
                                if (pb8Var != null) {
                                    arrayList8.add(pb8Var);
                                }
                                z6 = z8;
                                arrayList6 = arrayList11;
                                it6 = it7;
                                break;
                            }
                            boolean z14 = z6;
                            ahdVar = this.f;
                            arrayList9 = arrayList6;
                            s68Var = new s68(z14, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                            r68Var2.v = null;
                            r68Var2.w = r16;
                            r68Var2.x = null;
                            r68Var2.y = null;
                            r68Var2.z = null;
                            r68Var2.A = null;
                            r68Var2.B = arrayList9;
                            r68Var2.C = null;
                            r68Var2.D = arrayList8;
                            r68Var2.E = z14;
                            r68Var2.F = i3;
                            r68Var2.G = z7;
                            r68Var2.J = 6;
                            if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                                return jc3Var;
                            }
                            arrayList10 = arrayList8;
                            r14 = r16;
                            return new c97(arrayList10.size() + arrayList9.size());
                        } catch (Exception e9) {
                            e = e9;
                            str4 = str12;
                            r13 = r12;
                            leg.g0(str4, "Error syncing items for list " + r13, e);
                            return new c97(false, 0, e);
                        }
                    case 4:
                        i = r68Var2.F;
                        z3 = r68Var2.E;
                        arrayList5 = r68Var2.B;
                        Set set8 = r68Var2.A;
                        Set set9 = r68Var2.z;
                        list3 = r68Var2.y;
                        List list6 = r68Var2.x;
                        String str18 = r68Var2.w;
                        String str19 = r68Var2.v;
                        try {
                            d26.N(objA);
                            str6 = str19;
                            list = list6;
                            r15 = str18;
                            objM0 = objA;
                            utgVar = utgVar2;
                            z4 = true;
                            str7 = str12;
                            jc3Var = jc3Var2;
                            set5 = set9;
                            z5 = z3;
                            i2 = i;
                            if (((Number) objM0).intValue() <= 0) {
                                z4 = false;
                            }
                            iQ = kk8.Q(rl2.t0(list3, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iQ);
                            it5 = list3.iterator();
                            while (it5.hasNext()) {
                                Object next9 = it5.next();
                                pb8 pb8Var13 = (pb8) next9;
                                Iterator it19 = it5;
                                linkedHashMap.put(pb8Var13.c + ":" + pb8Var13.d, next9);
                                it5 = it19;
                                set5 = set5;
                            }
                            set6 = set5;
                            r68Var2.v = str6;
                            r68Var2.w = r15;
                            r68Var2.x = list;
                            r68Var2.y = null;
                            r68Var2.z = set6;
                            r68Var2.A = null;
                            r68Var2.B = arrayList5;
                            r68Var2.C = linkedHashMap;
                            r68Var2.E = z5;
                            r68Var2.F = i2;
                            r68Var2.G = z4;
                            r68Var2.J = 5;
                            objA = utgVar.s(str6, r68Var2);
                            if (objA == jc3Var) {
                                return jc3Var;
                            }
                            i3 = i2;
                            z6 = z5;
                            z7 = z4;
                            list4 = list;
                            str10 = str6;
                            set7 = set6;
                            linkedHashMap2 = linkedHashMap;
                            arrayList6 = arrayList5;
                            r16 = r15;
                            Iterable<ebb> iterable6 = (Iterable) objA;
                            arrayList7 = new ArrayList(rl2.t0(iterable6, 10));
                            while (r0.hasNext()) {
                                arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                            }
                            Set setD11 = ql2.D1(arrayList7);
                            arrayList8 = new ArrayList();
                            it6 = list4.iterator();
                            while (it6.hasNext()) {
                                d0i d0iVar5 = (d0i) it6.next();
                                t25VarR2 = bg2.r(d0iVar5);
                                if (t25VarR2 != null) {
                                    z8 = z6;
                                    arrayList11 = arrayList6;
                                    it7 = it6;
                                    str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                    if (set7.contains(str11)) {
                                    }
                                    if (pb8Var != null) {
                                        arrayList8.add(pb8Var);
                                    }
                                    z6 = z8;
                                    arrayList6 = arrayList11;
                                    it6 = it7;
                                } else {
                                    z8 = z6;
                                    arrayList11 = arrayList6;
                                    it7 = it6;
                                }
                                pb8Var = null;
                                if (pb8Var != null) {
                                    arrayList8.add(pb8Var);
                                }
                                z6 = z8;
                                arrayList6 = arrayList11;
                                it6 = it7;
                                break;
                            }
                            boolean z15 = z6;
                            ahdVar = this.f;
                            arrayList9 = arrayList6;
                            s68Var = new s68(z15, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                            r68Var2.v = null;
                            r68Var2.w = r16;
                            r68Var2.x = null;
                            r68Var2.y = null;
                            r68Var2.z = null;
                            r68Var2.A = null;
                            r68Var2.B = arrayList9;
                            r68Var2.C = null;
                            r68Var2.D = arrayList8;
                            r68Var2.E = z15;
                            r68Var2.F = i3;
                            r68Var2.G = z7;
                            r68Var2.J = 6;
                            if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                                return jc3Var;
                            }
                            arrayList10 = arrayList8;
                            r14 = r16;
                            return new c97(arrayList10.size() + arrayList9.size());
                        } catch (Exception e10) {
                            e = e10;
                            str4 = str12;
                            r13 = str18;
                        }
                        break;
                    case 5:
                        boolean z16 = r68Var2.G;
                        int i8 = r68Var2.F;
                        boolean z17 = r68Var2.E;
                        LinkedHashMap linkedHashMap3 = r68Var2.C;
                        ArrayList arrayList12 = r68Var2.B;
                        Set set10 = r68Var2.A;
                        Set set11 = r68Var2.z;
                        List list7 = r68Var2.x;
                        String str20 = r68Var2.w;
                        String str21 = r68Var2.v;
                        d26.N(objA);
                        z6 = z17;
                        str7 = str12;
                        str10 = str21;
                        jc3Var = jc3Var2;
                        list4 = list7;
                        i3 = i8;
                        r16 = str20;
                        set7 = set11;
                        z7 = z16;
                        arrayList6 = arrayList12;
                        linkedHashMap2 = linkedHashMap3;
                        Iterable<ebb> iterable7 = (Iterable) objA;
                        arrayList7 = new ArrayList(rl2.t0(iterable7, 10));
                        while (r0.hasNext()) {
                            arrayList7.add(ebbVar2.b() + ":" + ebbVar2.a());
                        }
                        Set setD12 = ql2.D1(arrayList7);
                        arrayList8 = new ArrayList();
                        it6 = list4.iterator();
                        while (it6.hasNext()) {
                            d0i d0iVar6 = (d0i) it6.next();
                            t25VarR2 = bg2.r(d0iVar6);
                            if (t25VarR2 != null) {
                                z8 = z6;
                                arrayList11 = arrayList6;
                                it7 = it6;
                                str11 = t25VarR2.d() + ":" + t25VarR2.a();
                                if (set7.contains(str11)) {
                                }
                                if (pb8Var != null) {
                                    arrayList8.add(pb8Var);
                                }
                                z6 = z8;
                                arrayList6 = arrayList11;
                                it6 = it7;
                            } else {
                                z8 = z6;
                                arrayList11 = arrayList6;
                                it7 = it6;
                            }
                            pb8Var = null;
                            if (pb8Var != null) {
                                arrayList8.add(pb8Var);
                            }
                            z6 = z8;
                            arrayList6 = arrayList11;
                            it6 = it7;
                            break;
                        }
                        boolean z18 = z6;
                        ahdVar = this.f;
                        arrayList9 = arrayList6;
                        s68Var = new s68(z18, arrayList9, this, str10, list4, arrayList8, linkedHashMap2, z7, null);
                        r68Var2.v = null;
                        r68Var2.w = r16;
                        r68Var2.x = null;
                        r68Var2.y = null;
                        r68Var2.z = null;
                        r68Var2.A = null;
                        r68Var2.B = arrayList9;
                        r68Var2.C = null;
                        r68Var2.D = arrayList8;
                        r68Var2.E = z18;
                        r68Var2.F = i3;
                        r68Var2.G = z7;
                        r68Var2.J = 6;
                        if (ahdVar.a(r68Var2, s68Var) == jc3Var) {
                            return jc3Var;
                        }
                        arrayList10 = arrayList8;
                        r14 = r16;
                        return new c97(arrayList10.size() + arrayList9.size());
                    case 6:
                        arrayList10 = r68Var2.D;
                        arrayList9 = r68Var2.B;
                        Set set12 = r68Var2.A;
                        Set set13 = r68Var2.z;
                        String str22 = r68Var2.w;
                        d26.N(objA);
                        r14 = str22;
                        str7 = str12;
                        return new c97(arrayList10.size() + arrayList9.size());
                    default:
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Exception e11) {
                e = e11;
                r12 = -2147483648;
            }
        } catch (Exception e12) {
            e = e12;
            r12 = r3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0149, code lost:
    
        if (r7.j(r4, r5, r3, r2) == r11) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(defpackage.za8 r29, defpackage.m4i r30, java.lang.String r31, boolean r32, defpackage.ja3 r33) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u68.z(za8, m4i, java.lang.String, boolean, ja3):java.lang.Object");
    }
}
