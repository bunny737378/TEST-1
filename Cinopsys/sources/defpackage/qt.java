package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class qt {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int[] b = new int[0];
    public static final long[] c = new long[0];
    public static final Object[] d = new Object[0];
    public static final dl6 e = new dl6(2);
    public static final a85 f;
    public static final a85[] g;
    public static jw6 h;

    static {
        a85 a85Var = new a85("CLIENT_TELEMETRY", 1L);
        f = a85Var;
        g = new a85[]{a85Var};
    }

    public static final jw6 A() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(7.41f, 8.59f));
        arrayList.add(new w6b(12.0f, 13.17f));
        arrayList.add(new e7b(4.59f, -4.58f));
        arrayList.add(new w6b(18.0f, 10.0f));
        arrayList.add(new e7b(-6.0f, 6.0f));
        arrayList.add(new e7b(-6.0f, -6.0f));
        arrayList.add(new e7b(1.41f, -1.41f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final es7 B(ns7 ns7Var) {
        ns7Var.getClass();
        ss7 ss7VarH = ns7Var.h();
        ss7VarH.getClass();
        p26 p26Var = ss7VarH.a;
        while (true) {
            es7 es7Var = (es7) ((AtomicReference) p26Var.t).get();
            if (es7Var != null) {
                return es7Var;
            }
            ufg ufgVarQ = jn4.q();
            ay3 ay3Var = xc4.a;
            es7 es7Var2 = new es7(ss7VarH, i53.G(ufgVarQ, ji8.a.x));
            AtomicReference atomicReference = (AtomicReference) p26Var.t;
            do {
                ja3 ja3Var = null;
                if (atomicReference.compareAndSet(null, es7Var2)) {
                    ay3 ay3Var2 = xc4.a;
                    i53.A(es7Var2, ji8.a.x, null, new vi(es7Var2, ja3Var, (byte) 11), 2);
                    return es7Var2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final long C(double d2) {
        return M((float) d2, 4294967296L);
    }

    public static final long D(int i) {
        return M(i, 4294967296L);
    }

    public static boolean G(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final int H(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final boolean I(w7e w7eVar) {
        k8e k8eVar = i8e.s;
        y3a y3aVar = w7eVar.q;
        Object objG = y3aVar.g(k8eVar);
        if (objG == null) {
            objG = null;
        }
        if (e77.i(objG, pp6.v)) {
            return false;
        }
        return y3aVar.b(u7e.g) || y3aVar.b(u7e.h);
    }

    public static final sr9 J(sr9 sr9Var, vt5 vt5Var) {
        return sr9Var.K(new fh7(vt5Var));
    }

    public static dh0 K(Iterable iterable) {
        Iterator it = iterable.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            char cCharValue = ((Character) it.next()).charValue();
            if (cCharValue >= 128) {
                throw new IllegalArgumentException(("Only ASCII characters are supported, got '" + cCharValue + "' (code " + ((int) cCharValue) + ')').toString());
            }
            long j3 = 1 << cCharValue;
            if (cCharValue < '@') {
                j |= j3;
            } else {
                j2 |= j3;
            }
        }
        return new dh0(j, j2);
    }

    public static dh0 L(String str) {
        return K(str.length() == 0 ? mp4.q : new nz6(str, (byte) 1));
    }

    public static final long M(float f2, long j) {
        return j | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static o83 N(String str) {
        List list;
        k3b k3bVar;
        if (xcg.X0(str)) {
            return o83.e;
        }
        my5 my5Var = new my5((byte) 18);
        ip7 ip7Var = ip7.u;
        zj7 zj7VarH = e77.H(ip7Var, my5Var);
        int i = 0;
        while (true) {
            int length = str.length() - 1;
            list = mp4.q;
            char c2 = ' ';
            if (i > length) {
                break;
            }
            zj7 zj7VarH2 = e77.H(ip7Var, new my5((byte) 19));
            Integer numValueOf = null;
            int i2 = i;
            while (true) {
                if (i2 > str.length() - 1) {
                    ArrayList arrayList = (ArrayList) zj7VarH.getValue();
                    String string = xcg.y1(str.substring(i, numValueOf != null ? numValueOf.intValue() : i2)).toString();
                    if (zj7VarH2.a()) {
                        list = (List) zj7VarH2.getValue();
                    }
                    arrayList.add(new ka6(string, list));
                    break;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt == ',') {
                    ArrayList arrayList2 = (ArrayList) zj7VarH.getValue();
                    String string2 = xcg.y1(str.substring(i, numValueOf != null ? numValueOf.intValue() : i2)).toString();
                    if (zj7VarH2.a()) {
                        list = (List) zj7VarH2.getValue();
                    }
                    arrayList2.add(new ka6(string2, list));
                    i2++;
                    break;
                }
                if (cCharAt != ';') {
                    i2++;
                } else {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i2);
                    }
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (true) {
                        if (i4 <= str.length() - 1) {
                            char cCharAt2 = str.charAt(i4);
                            if (cCharAt2 != ',' && cCharAt2 != ';') {
                                if (cCharAt2 == '=') {
                                    int i5 = i4 + 1;
                                    if (str.length() != i5) {
                                        char c3 = '\"';
                                        if (str.charAt(i5) != '\"') {
                                            int i6 = i5;
                                            while (true) {
                                                if (i6 > str.length() - 1) {
                                                    k3bVar = new k3b(Integer.valueOf(i6), xcg.y1(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                char cCharAt3 = str.charAt(i6);
                                                if (cCharAt3 == ',' || cCharAt3 == ';') {
                                                    k3bVar = new k3b(Integer.valueOf(i6), xcg.y1(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                i6++;
                                            }
                                        } else {
                                            int i7 = i4 + 2;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (i7 > str.length() - 1) {
                                                    k3bVar = new k3b(Integer.valueOf(i7), str.substring(i5, i7));
                                                    break;
                                                }
                                                char cCharAt4 = str.charAt(i7);
                                                if (cCharAt4 == c3) {
                                                    int i8 = i7 + 1;
                                                    int i9 = i8;
                                                    while (i9 < str.length() && str.charAt(i9) == c2) {
                                                        i9++;
                                                    }
                                                    if (i9 == str.length() || str.charAt(i9) == ';' || str.charAt(i9) == ',') {
                                                        k3bVar = new k3b(Integer.valueOf(i8), sb.toString());
                                                        break;
                                                    }
                                                }
                                                if (cCharAt4 != '\\' || i7 >= str.length() - 1) {
                                                    sb.append(cCharAt4);
                                                    i7++;
                                                } else {
                                                    sb.append(str.charAt(i7 + 1));
                                                    i7 += 2;
                                                }
                                                c2 = ' ';
                                                c3 = '\"';
                                            }
                                        }
                                    } else {
                                        k3bVar = new k3b(Integer.valueOf(i5), "");
                                    }
                                    int iIntValue = ((Number) k3bVar.q).intValue();
                                    tl8.H(zj7VarH2, str, i3, i4, (String) k3bVar.t);
                                    i2 = iIntValue;
                                    break;
                                }
                                i4++;
                            } else {
                                tl8.H(zj7VarH2, str, i3, i4, "");
                            }
                        } else {
                            tl8.H(zj7VarH2, str, i3, i4, "");
                        }
                        i2 = i4;
                        break;
                    }
                    c2 = ' ';
                }
            }
            i = i2;
        }
        if (zj7VarH.a()) {
            list = (List) zj7VarH.getValue();
        }
        ka6 ka6Var = (ka6) ql2.S0(list);
        String str2 = ka6Var.a;
        List list2 = ka6Var.b;
        int iT0 = xcg.T0(str2, '/', 0, 6);
        if (iT0 == -1) {
            if (e77.i(xcg.y1(str2).toString(), "*")) {
                return o83.e;
            }
            throw new o71(str, (byte) 0);
        }
        String string3 = xcg.y1(xcg.x1(iT0, str2)).toString();
        if (string3.length() == 0) {
            throw new o71(str, (byte) 0);
        }
        String string4 = xcg.y1(str2.substring(iT0 + 1)).toString();
        if (xcg.L0(string3, ' ') || xcg.L0(string4, ' ')) {
            throw new o71(str, (byte) 0);
        }
        if (string4.length() == 0 || xcg.L0(string4, '/')) {
            throw new o71(str, (byte) 0);
        }
        return new o83(string3, string4, list2);
    }

    public static final void O(float[] fArr, float[] fArr2) {
        float fS = s(fArr2, 0, fArr, 0);
        float fS2 = s(fArr2, 0, fArr, 1);
        float fS3 = s(fArr2, 0, fArr, 2);
        float fS4 = s(fArr2, 0, fArr, 3);
        float fS5 = s(fArr2, 1, fArr, 0);
        float fS6 = s(fArr2, 1, fArr, 1);
        float fS7 = s(fArr2, 1, fArr, 2);
        float fS8 = s(fArr2, 1, fArr, 3);
        float fS9 = s(fArr2, 2, fArr, 0);
        float fS10 = s(fArr2, 2, fArr, 1);
        float fS11 = s(fArr2, 2, fArr, 2);
        float fS12 = s(fArr2, 2, fArr, 3);
        float fS13 = s(fArr2, 3, fArr, 0);
        float fS14 = s(fArr2, 3, fArr, 1);
        float fS15 = s(fArr2, 3, fArr, 2);
        float fS16 = s(fArr2, 3, fArr, 3);
        fArr[0] = fS;
        fArr[1] = fS2;
        fArr[2] = fS3;
        fArr[3] = fS4;
        fArr[4] = fS5;
        fArr[5] = fS6;
        fArr[6] = fS7;
        fArr[7] = fS8;
        fArr[8] = fS9;
        fArr[9] = fS10;
        fArr[10] = fS11;
        fArr[11] = fS12;
        fArr[12] = fS13;
        fArr[13] = fS14;
        fArr[14] = fS15;
        fArr[15] = fS16;
    }

    public static final void P(float[] fArr, float f2, float f3, float[] fArr2) {
        vl8.e(fArr2);
        vl8.i(f2, f3, fArr2);
        O(fArr, fArr2);
    }

    public static final void Q(int i, String str) {
        if (i >= 0) {
            return;
        }
        ds.l(tb2.l("Illegal index ", i, ", ", str, " expects only non-negative indices"));
    }

    public static int R(s74 s74Var, vnd vndVar) {
        if (s74Var instanceof j74) {
            return ((j74) s74Var).a;
        }
        int iOrdinal = vndVar.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        qp3.c();
        return 0;
    }

    public static final Object S(t4a t4aVar, gt5 gt5Var, la3 la3Var) {
        i1d i1dVar = new i1d(t4aVar);
        return la3Var.s().R(i1dVar) != null ? gt5Var.j(la3Var) : i53.T(new h1d(i1dVar), new ji5(t4aVar, gt5Var, null, (byte) 4), la3Var);
    }

    public static final void a(sr9 sr9Var, rg1 rg1Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5Var.k0(380139498);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(rg1Var) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if ((i & 3072) == 0) {
            i6 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (uu5Var.Y(i6 & 1, (i6 & 1171) != 1170)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            if (i5 != 0) {
                rg1Var = xe8.u;
            }
            wa9 wa9VarC = tn1.c(rg1Var, false);
            boolean zG = ((i6 & 7168) == 2048) | uu5Var.g(wa9VarC);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new oa0(wa9VarC, cz2Var, b2);
                uu5Var.t0(objT);
            }
            v7h.G(sr9Var, (ut5) objT, uu5Var, i6 & 14, 0);
        } else {
            uu5Var.b0();
        }
        sr9 sr9Var2 = sr9Var;
        rg1 rg1Var2 = rg1Var;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zn1(sr9Var2, rg1Var2, cz2Var, i, i2);
        }
    }

    public static final void b(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static final int c(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int d(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static final void f(long j) {
        if ((j & 1095216660480L) == 0) {
            l17.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void g(long j, long j2) {
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            l17.a("Cannot perform operation for Unspecified type.");
        }
        if (f6h.a(e6h.b(j), e6h.b(j2))) {
            return;
        }
        l17.a("Cannot perform operation for " + f6h.b(e6h.b(j)) + " and " + f6h.b(e6h.b(j2)));
    }

    public static void h(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str);
    }

    public static final long i(int i, int i2, wsf wsfVar, vnd vndVar, wsf wsfVar2) {
        int i3;
        int i4;
        if (!e77.i(wsfVar, wsf.c)) {
            i = R(wsfVar.a, vndVar);
            i2 = R(wsfVar.b, vndVar);
        }
        s74 s74Var = wsfVar2.a;
        s74 s74Var2 = wsfVar2.b;
        if ((s74Var instanceof j74) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((j74) s74Var).a)) {
            i = i4;
        }
        if ((s74Var2 instanceof j74) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((j74) s74Var2).a)) {
            i2 = i3;
        }
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    public static final double j(int i, int i2, int i3, int i4, vnd vndVar, wsf wsfVar) {
        double dMax;
        double d2 = i;
        double d3 = ((double) i3) / d2;
        double d4 = i2;
        double d5 = ((double) i4) / d4;
        int iOrdinal = vndVar.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d3, d5);
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return 0.0d;
            }
            dMax = Math.min(d3, d5);
        }
        s74 s74Var = wsfVar.a;
        if (s74Var instanceof j74) {
            double d6 = ((double) ((j74) s74Var).a) / d2;
            if (dMax > d6) {
                dMax = d6;
            }
        }
        s74 s74Var2 = wsfVar.b;
        if (s74Var2 instanceof j74) {
            double d7 = ((double) ((j74) s74Var2).a) / d4;
            if (dMax > d7) {
                return d7;
            }
        }
        return dMax;
    }

    public static final boolean k(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static qgl l(kag kagVar) {
        int i = kla.a[kagVar.ordinal()];
        byte b2 = 2;
        byte b3 = 1;
        if (i == 1) {
            return new xn(b2);
        }
        if (i == 2) {
            return new i46();
        }
        if (i == 3) {
            return new xn((byte) 0);
        }
        if (i == 4) {
            return new xn(b3);
        }
        Log.e("[Purchases] - ERROR", "Incompatible store (" + kagVar + ") used");
        ds.h(kagVar, ") used", "Couldn't configure SDK. Incompatible store (");
        return null;
    }

    public static final rg5 p(rg5 rg5Var, final long j) {
        if (j >= 0) {
            return j == 0 ? rg5Var : q(rg5Var, new gt5(j) { // from class: yg5
                public final /* synthetic */ short q;

                /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
                {
                    this.q = (int) j;
                }

                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    return Long.valueOf(this.q);
                }
            });
        }
        ds.i("Debounce timeout should not be negative");
        return null;
    }

    public static final ba0 q(rg5 rg5Var, gt5 gt5Var) {
        return new ba0(new ch5(gt5Var, rg5Var, null), (byte) 6);
    }

    public static final void r(ja3 ja3Var, Throwable th) {
        if (th instanceof mc4) {
            th = ((mc4) th).q;
        }
        ja3Var.f(d26.q(th));
        throw th;
    }

    public static final float s(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i << 2;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final void t(ph4 ph4Var, j56 j56Var) {
        j56Var.c(ph4Var.E0().H(), (j56) ph4Var.E0().u);
    }

    public static final void u(bjd bjdVar, String str) {
        bjdVar.getClass();
        jjd jjdVarF0 = bjdVar.f0(str);
        try {
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static xh9 v(String str) {
        str.getClass();
        ol8 ol8VarC = xh9.e.c(0, str);
        if (ol8VarC == null) {
            ds.i(bjb.h('\"', "No subtype found for: \"", str));
            return null;
        }
        String str2 = (String) ((ml8) ol8VarC.a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = ((String) ((ml8) ol8VarC.a()).get(2)).toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        int i = ol8VarC.b().t;
        while (true) {
            int i2 = i + 1;
            if (i2 >= str.length()) {
                return new xh9(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            ol8 ol8VarC2 = xh9.f.c(i2, str);
            if (ol8VarC2 == null) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(i2) + "\" for: \"" + str + '\"').toString());
            }
            nl8 nl8Var = ol8VarC2.c;
            kl8 kl8VarD = nl8Var.d(1);
            String str3 = kl8VarD != null ? kl8VarD.a : null;
            if (str3 == null) {
                i = ol8VarC2.b().t;
            } else {
                kl8 kl8VarD2 = nl8Var.d(2);
                String strSubstring = kl8VarD2 != null ? kl8VarD2.a : null;
                if (strSubstring == null) {
                    kl8 kl8VarD3 = nl8Var.d(3);
                    kl8VarD3.getClass();
                    strSubstring = kl8VarD3.a;
                } else if (xcg.p1(strSubstring, '\'') && xcg.P0(strSubstring, '\'') && strSubstring.length() > 2) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                arrayList.add(str3);
                arrayList.add(strSubstring);
                i = ol8VarC2.b().t;
            }
        }
    }

    public static final long w(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static final float x(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = x4h.a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : iz6.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float y(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = x4h.a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? iz6.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final long z(double d2) {
        return M((float) d2, 8589934592L);
    }

    public final woi E(bjd bjdVar, Object obj) {
        woi woiVar = woi.a;
        if (obj == null) {
            return woiVar;
        }
        jjd jjdVarF0 = bjdVar.f0(m());
        try {
            e(jjdVarF0, obj);
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
            return woiVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public final woi F(bjd bjdVar, Iterable iterable) {
        woi woiVar = woi.a;
        if (iterable == null) {
            return woiVar;
        }
        jjd jjdVarF0 = bjdVar.f0(m());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    e(jjdVarF0, obj);
                    jjdVarF0.Z();
                    jjdVarF0.reset();
                }
            }
            bv3.l(jjdVarF0, null);
            return woiVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public abstract void e(jjd jjdVar, Object obj);

    public abstract String m();

    public o78 n(Context context, String str, WorkerParameters workerParameters) {
        str.getClass();
        workerParameters.getClass();
        return null;
    }

    public final o78 o(Context context, String str, WorkerParameters workerParameters) {
        str.getClass();
        workerParameters.getClass();
        o78 o78VarN = n(context, str, workerParameters);
        if (o78VarN == null) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(o78.class);
                clsAsSubclass.getClass();
                try {
                    Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                    objNewInstance.getClass();
                    o78VarN = (o78) objNewInstance;
                } catch (Throwable th) {
                    df8.e().d(kdk.a, "Could not instantiate ".concat(str), th);
                    throw th;
                }
            } catch (Throwable th2) {
                df8.e().d(kdk.a, "Invalid class: ".concat(str), th2);
                throw th2;
            }
        }
        if (!o78VarN.d) {
            return o78VarN;
        }
        ds.r(bjb.q("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        return null;
    }
}
