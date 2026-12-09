package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ncc {
    public static final List a = bn1.O("returning series", "airing", "in production", "planned", "canceled", "cancelled", "ended");

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:52:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0022 A[SYNTHETIC] */
    public static final List a(List list, qt7 qt7Var) {
        String lowerCase;
        list.getClass();
        qt7Var.getClass();
        String str = qt7Var.c;
        if (!xcg.X0(str)) {
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                kt7 kt7Var = (kt7) obj;
                String str2 = kt7Var.e;
                Locale locale = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale);
                lowerCase3.getClass();
                if (!xcg.K0(lowerCase3, lowerCase2, false)) {
                    String str3 = kt7Var.c;
                    if (str3 != null) {
                        String lowerCase4 = str3.toLowerCase(locale);
                        lowerCase4.getClass();
                        if (!xcg.K0(lowerCase4, lowerCase2, false)) {
                            lowerCase = kt7Var.b.toLowerCase(locale);
                            lowerCase.getClass();
                            if (xcg.K0(lowerCase, lowerCase2, false)) {
                            }
                        }
                    } else {
                        lowerCase = kt7Var.b.toLowerCase(locale);
                        lowerCase.getClass();
                        if (xcg.K0(lowerCase, lowerCase2, false)) {
                        }
                    }
                }
                arrayList.add(obj);
            }
            list = arrayList;
        }
        boolean z = qt7Var.b == i1g.q;
        int iOrdinal = qt7Var.a.ordinal();
        if (iOrdinal == 0) {
            return z ? ql2.n1(list, new c49((byte) 17)) : ql2.n1(list, new c49((byte) 21));
        }
        if (iOrdinal == 1) {
            return z ? ql2.n1(list, new c49((byte) 18)) : ql2.n1(list, new c49((byte) 22));
        }
        if (iOrdinal == 2) {
            return z ? ql2.n1(list, new c49((byte) 19)) : ql2.n1(list, new c49((byte) 23));
        }
        if (iOrdinal == 3) {
            return z ? ql2.n1(list, new c49((byte) 20)) : ql2.n1(list, new c49((byte) 24));
        }
        qp3.c();
        return null;
    }

    public static final y78 b(y78 y78Var, v58 v58Var) {
        y78Var.getClass();
        v58Var.getClass();
        return j(v58Var).contains(y78Var.a) ? y78Var : y78.a(y78Var, z78.q, null, 6);
    }

    public static final s4c c(lcc lccVar) {
        lccVar.getClass();
        return i(lccVar, d(lccVar));
    }

    public static final String d(lcc lccVar) {
        lccVar.getClass();
        int iOrdinal = lccVar.m0.ordinal();
        if (iOrdinal == 0) {
            return bjb.p("MOVIES_", lccVar.o0.name());
        }
        if (iOrdinal == 1) {
            return bjb.p("SHOWS_", lccVar.p0.name());
        }
        if (iOrdinal == 2) {
            return bjb.p("ANIME_", lccVar.q0.name());
        }
        if (iOrdinal == 3) {
            return bjb.p("LISTS_", lccVar.b0.name());
        }
        qp3.c();
        return null;
    }

    public static final boolean e(lcc lccVar) {
        lccVar.getClass();
        v2 v2Var = lccVar.R;
        if (v2Var == null || v2Var.isEmpty()) {
            return false;
        }
        Iterator<E> it = v2Var.iterator();
        while (it.hasNext()) {
            if (q((i38) it.next()) == v58.t) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(lcc lccVar) {
        lccVar.getClass();
        v2 v2Var = lccVar.R;
        if (v2Var == null || v2Var.isEmpty()) {
            return false;
        }
        Iterator<E> it = v2Var.iterator();
        while (it.hasNext()) {
            if (q((i38) it.next()) == v58.u) {
                return true;
            }
        }
        return false;
    }

    public static final boolean g(lcc lccVar) {
        lccVar.getClass();
        return lccVar.z0 == wv0.v;
    }

    public static final ArrayList h(lcc lccVar) {
        boolean z;
        lccVar.getClass();
        boolean z2 = lccVar.D0;
        boolean z3 = lccVar.E0;
        v2 v2Var = lccVar.a0;
        boolean z4 = v2Var != null && (v2Var.isEmpty() ^ true);
        boolean zG = g(lccVar);
        boolean zE = e(lccVar);
        boolean zF = f(lccVar);
        boolean z5 = lccVar.F0;
        mx6 mx6Var = lccVar.W;
        boolean z6 = mx6Var != null && (mx6Var.isEmpty() ^ true);
        ArrayList arrayList = new ArrayList();
        for (Object obj : v58.C) {
            switch (((v58) obj).ordinal()) {
                case 0:
                    z = true;
                    break;
                case 1:
                    z = zE;
                    break;
                case 2:
                    z = zF;
                    break;
                case 3:
                    z = z2 || zG;
                    break;
                case 4:
                    z = zG;
                    break;
                case 5:
                    z = z4;
                    break;
                case 6:
                    z = z5;
                    break;
                case 7:
                    z = z3;
                    break;
                case 8:
                    z = z6;
                    break;
                default:
                    qp3.c();
                    return null;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final s4c i(lcc lccVar, String str) {
        lccVar.getClass();
        s4c s4cVar = (s4c) lccVar.l0.get(str);
        if (s4cVar == null) {
            s4cVar = lccVar.k0;
        }
        return (edg.E0(str, "LISTS_", false) && s4cVar == s4c.u) ? s4c.t : s4cVar;
    }

    public static final List j(v58 v58Var) {
        v58Var.getClass();
        v58 v58Var2 = v58.q;
        ws4 ws4Var = z78.v;
        if (v58Var == v58Var2) {
            return ws4Var;
        }
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            if (((z78) next) != z78.t) {
                arrayListU.add(next);
            }
        }
        return arrayListU;
    }

    public static final String k(String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String string = xcg.y1(lowerCase).toString();
            if (string != null && !xcg.X0(string)) {
                return string;
            }
        }
        return null;
    }

    public static final Set l(String str) {
        Object acdVar;
        if (str == null || xcg.X0(str)) {
            return tp4.q;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            try {
                acdVar = a1a.valueOf(xcg.y1((String) it.next()).toString());
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            a1a a1aVar = (a1a) acdVar;
            if (a1aVar != null) {
                arrayList.add(a1aVar);
            }
        }
        return ql2.D1(arrayList);
    }

    public static final List m(String str) {
        Object acdVar;
        ws4 ws4Var = a1a.x;
        if (str == null || xcg.X0(str)) {
            return ql2.y1(ws4Var);
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            try {
                acdVar = a1a.valueOf(xcg.y1((String) it.next()).toString());
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            a1a a1aVar = (a1a) acdVar;
            if (a1aVar != null) {
                arrayList.add(a1aVar);
            }
        }
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            if (!arrayList.contains((a1a) next)) {
                arrayListU.add(next);
            }
        }
        return ql2.f1(arrayList, arrayListU);
    }

    public static final Set n(String str) {
        Object acdVar;
        if (str == null || xcg.X0(str)) {
            return tp4.q;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            try {
                acdVar = i1f.valueOf(xcg.y1((String) it.next()).toString());
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            i1f i1fVar = (i1f) acdVar;
            if (i1fVar != null) {
                arrayList.add(i1fVar);
            }
        }
        return ql2.D1(arrayList);
    }

    public static final List o(String str) {
        Object acdVar;
        ws4 ws4Var = i1f.y;
        if (str == null || xcg.X0(str)) {
            return ql2.y1(ws4Var);
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            try {
                acdVar = i1f.valueOf(xcg.y1((String) it.next()).toString());
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            i1f i1fVar = (i1f) acdVar;
            if (i1fVar != null) {
                arrayList.add(i1fVar);
            }
        }
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            if (!arrayList.contains((i1f) next)) {
                arrayListU.add(next);
            }
        }
        return ql2.f1(arrayList, arrayListU);
    }

    public static final ArrayList p(v58 v58Var, lcc lccVar) {
        lccVar.getClass();
        v2 v2Var = lccVar.R;
        if (v2Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : v2Var) {
            if (q((i38) obj) == v58Var) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r1.equals("recommendation") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r1.equals("recommendations") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        return defpackage.v58.w;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.v58 q(defpackage.i38 r1) {
        /*
            r1.getClass()
            java.lang.String r1 = r1.l
            if (r1 == 0) goto L44
            int r0 = r1.hashCode()
            switch(r0) {
                case -1822967846: goto L39;
                case -1820761141: goto L2e;
                case -1028636743: goto L25;
                case 3005871: goto L1a;
                case 2124767295: goto Lf;
                default: goto Le;
            }
        Le:
            goto L44
        Lf:
            java.lang.String r0 = "dynamic"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L44
            v58 r1 = defpackage.v58.t
            return r1
        L1a:
            java.lang.String r0 = "auto"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L44
            v58 r1 = defpackage.v58.v
            return r1
        L25:
            java.lang.String r0 = "recommendation"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L41
            goto L44
        L2e:
            java.lang.String r0 = "external"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L44
            v58 r1 = defpackage.v58.u
            return r1
        L39:
            java.lang.String r0 = "recommendations"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L44
        L41:
            v58 r1 = defpackage.v58.w
            return r1
        L44:
            v58 r1 = defpackage.v58.q
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncc.q(i38):v58");
    }

    public static final i38 r(i38 i38Var, d78 d78Var) {
        n58 n58VarA;
        int i;
        Float fValueOf = (d78Var == null || (i = d78Var.b) == 0) ? null : Float.valueOf(d78Var.a / i);
        if (d78Var == null || (n58VarA = d78Var.a()) == null || i38Var.k) {
            n58VarA = null;
        }
        return i38.a(i38Var, null, fValueOf, n58VarA, 24575);
    }
}
