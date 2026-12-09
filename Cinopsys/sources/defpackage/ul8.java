package defpackage;

import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class ul8 {
    public static final uv2 a = new uv2(2);
    public static final xw2 b = new xw2((byte) 11);
    public static final ona c = new ona();
    public static final Object d = new Object();
    public static jw6 e;

    public static final jw6 A() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(9.0f, 16.17f, 5.53f, 12.7f);
        q6bVarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        q6bVarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        q6bVarE.i(4.18f, 4.18f);
        q6bVarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        q6bVarE.h(20.29f, 7.71f);
        q6bVarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        q6bVarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        q6bVarE.h(9.0f, 16.17f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final String B(ksi ksiVar) {
        List listC = C(ksiVar);
        String str = ksiVar.b;
        if (listC.isEmpty()) {
            return null;
        }
        String str2 = ksiVar.e;
        str2.getClass();
        if (!edg.E0(str2, str, false)) {
            str = "";
        }
        return ql2.R0(listC, ksiVar.b, str, null, null, 60);
    }

    public static final List C(ksi ksiVar) {
        String str = ksiVar.e;
        if (str == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iT0 = xcg.T0(str, '/', i2, 4);
            if (iT0 == -1) {
                iT0 = str.length();
            }
            String strSubstring = str.substring(i2, iT0);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iT0;
        }
        return arrayList;
    }

    public static final int D(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                ds.i("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static final r5e E(Object obj) {
        if (obj != g23.a) {
            return (r5e) obj;
        }
        ds.r("Does not contain segment");
        return null;
    }

    public static long F(m1g m1gVar, byte b2, long j, int i) {
        String str;
        String str2;
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        m1gVar.getClass();
        if (0 > j) {
            if (j < 0) {
                str = "startIndex (0) and endIndex (";
                str2 = ") should be non negative";
            } else {
                str = "startIndex (0) is not within the range [0..endIndex(";
                str2 = "))";
            }
            ds.g(bjb.k(j, str, str2));
            return 0L;
        }
        if (0 != j) {
            long j2 = 0;
            while (j2 < j && m1gVar.request(1 + j2)) {
                byte b3 = b2;
                long jT = u6e.T(m1gVar.b(), b3, j2, Math.min(j, m1gVar.b().u));
                if (jT != -1) {
                    return jT;
                }
                j2 = m1gVar.b().u;
                b2 = b3;
            }
        }
        return -1L;
    }

    public static final boolean G(Object obj) {
        return obj == g23.a;
    }

    public static final boolean H(u2b u2bVar, float f) {
        u2bVar.l().getClass();
        return (u2bVar.s() ? -f : w(u2bVar)) <= 0.0f;
    }

    public static final boolean I(v66 v66Var) {
        v66Var.getClass();
        int i = v66Var.a;
        return 200 <= i && i < 300;
    }

    public static zj7 J(jgc jgcVar) {
        jgcVar.getClass();
        return jgcVar instanceof zj7 ? (zj7) jgcVar : new ne4(jgcVar);
    }

    public static final String K(String str, byte[] bArr) {
        int length = str.length();
        int i = 0;
        int iMax = Math.max(0, length - 2);
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    return edg.u0(bArr, i2, 5);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    jn4.y(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                    bArr[i2] = (byte) str.charAt(i);
                    i2++;
                    i++;
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    public static final byte[] L(m1g m1gVar, int i) {
        m1gVar.getClass();
        long j = i;
        if (j >= 0) {
            return M(m1gVar, i);
        }
        ds.g(bjb.k(j, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] M(m1g m1gVar, int i) throws EOFException {
        if (i == -1) {
            for (long j = 2147483647L; m1gVar.b().u < 2147483647L && m1gVar.request(j); j <<= 1) {
            }
            if (m1gVar.b().u >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + m1gVar.b().u).toString());
            }
            i = (int) m1gVar.b().u;
        } else {
            m1gVar.a0(i);
        }
        byte[] bArr = new byte[i];
        ep1 ep1VarB = m1gVar.b();
        ep1VarB.getClass();
        long j2 = i;
        qgl.s(j2, 0L, j2);
        int i2 = 0;
        while (i2 < i) {
            int iG = ep1VarB.g(bArr, i2, i);
            if (iG == -1) {
                throw new EOFException(cg5.j(i, iG, "Source exhausted before reading ", " bytes. Only ", " bytes were read."));
            }
            i2 += iG;
        }
        return bArr;
    }

    public static final cz2 N(int i, qt5 qt5Var, uu5 uu5Var) {
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new cz2(i, true, qt5Var);
            uu5Var.t0(objT);
        }
        cz2 cz2Var = (cz2) objT;
        if (!cz2Var.u.equals(qt5Var)) {
            cz2Var.u = qt5Var;
            if (cz2Var.t) {
                f0d f0dVar = cz2Var.v;
                if (f0dVar != null) {
                    f0dVar.b();
                    cz2Var.v = null;
                }
                ArrayList arrayList = cz2Var.w;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((f0d) arrayList.get(i2)).b();
                    }
                    arrayList.clear();
                }
            }
        }
        return cz2Var;
    }

    public static final aag O(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        po1 po1Var = (po1) uu5Var.k(ro1.a);
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        boolean zE = ((((i & 896) ^ 384) > 256 && uu5Var.g(et5Var)) || (i & 384) == 256) | ((((i & 14) ^ 6) > 4 && uu5Var.h(false)) || (i & 6) == 4) | uu5Var.e(eh7Var.ordinal()) | uu5Var.g(po1Var) | ((((i & 112) ^ 48) > 32 && uu5Var.h(z)) || (i & 48) == 32);
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            objT = new aag(et5Var, eh7Var, z, po1Var);
            uu5Var.t0(objT);
        }
        return (aag) objT;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:48|25|(1:27)) */
    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        r7 = r15;
        r15 = r7;
        r8 = r14;
        r14 = r13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ac -> B:38:0x00af). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P(defpackage.wc9 r13, defpackage.xc9 r14, defpackage.la3 r15) throws java.lang.Throwable {
        /*
            boolean r0 = r15 instanceof defpackage.p25
            if (r0 == 0) goto L13
            r0 = r15
            p25 r0 = (defpackage.p25) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            p25 r0 = new p25
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.A
            int r1 = r0.B
            r2 = 2
            r3 = 3
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L54
            if (r1 == r4) goto L44
            if (r1 == r2) goto L34
            if (r1 != r3) goto L2e
            defpackage.d26.N(r15)
            return r15
        L2e:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r5
        L34:
            int r13 = r0.y
            byte r14 = r0.x
            xc9 r1 = r0.w
            gt5 r7 = r0.v
            defpackage.d26.N(r15)
            r15 = r1
            r1 = r14
            r14 = r7
            goto Laf
        L44:
            int r13 = r0.z
            int r14 = r0.y
            byte r1 = r0.x
            xc9 r7 = r0.w
            gt5 r8 = r0.v
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> Lb2
            return r15
        L52:
            r15 = move-exception
            goto L78
        L54:
            defpackage.d26.N(r15)
            r15 = 0
            r1 = r14
            r14 = r13
            r13 = r15
            r15 = r1
            r1 = r3
        L5d:
            if (r13 >= r1) goto Lb4
            r0.v = r14     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            r0.w = r15     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            r0.x = r1     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            r0.y = r13     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            r0.z = r13     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            r0.B = r4     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            java.lang.Object r13 = r15.j(r0)     // Catch: java.lang.Throwable -> L72 java.util.concurrent.CancellationException -> Lb2
            if (r13 == r6) goto Lc0
            return r13
        L72:
            r7 = move-exception
            r8 = r7
            r7 = r15
            r15 = r8
            r8 = r14
            r14 = r13
        L78:
            java.lang.Object r9 = r8.j(r15)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lb1
            long r9 = (long) r13
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r9 = (double) r9
            double r9 = java.lang.Math.pow(r11, r9)
            r11 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r9 = r9 * r11
            long r9 = (long) r9
            r11 = 10000(0x2710, double:4.9407E-320)
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 <= 0) goto L9a
            r9 = r11
        L9a:
            r0.v = r8
            r0.w = r7
            r0.x = r1
            r0.y = r14
            r0.z = r13
            r0.B = r2
            java.lang.Object r13 = defpackage.bf3.p(r9, r0)
            if (r13 == r6) goto Lc0
            r13 = r14
            r15 = r7
            r14 = r8
        Laf:
            int r13 = r13 + r4
            goto L5d
        Lb1:
            throw r15
        Lb2:
            r13 = move-exception
            throw r13
        Lb4:
            r0.v = r5
            r0.w = r5
            r0.B = r3
            java.lang.Object r13 = r15.j(r0)
            if (r13 != r6) goto Lc1
        Lc0:
            return r6
        Lc1:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul8.P(wc9, xc9, la3):java.lang.Object");
    }

    public static int Q(double d2) {
        if (Double.isNaN(d2)) {
            ds.i("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int R(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        ds.i("Cannot round NaN value.");
        return 0;
    }

    public static long S(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        ds.i("Cannot round NaN value.");
        return 0L;
    }

    public static String T(wv0 wv0Var, String str) {
        return wv0Var == null ? str : lra.p(str, "_", wv0Var.name());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    public static final Object U(int i, Object obj, ebd ebdVar, po5 po5Var, int i2) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z3 = false;
        if ((i & 1) == 0 || e77.i(ebdVar.b, po5Var)) {
            z = false;
        } else {
            po5 po5Var2 = po5.t;
            if (po5Var.compareTo(hoe.E()) < 0 || ebdVar.b.compareTo(hoe.E()) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if ((i & 2) != 0) {
            ebdVar.getClass();
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!z2 && !z) {
            return obj;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (z2 && i2 == 1) {
                z3 = true;
            }
            return Typeface.create((Typeface) obj, hoe.F(z, z3));
        }
        int i3 = z ? po5Var.q : ebdVar.b.q;
        if (!z2) {
            ebdVar.getClass();
        } else if (i2 == 1) {
            z3 = true;
        }
        return l50.e((Typeface) obj, i3, z3);
    }

    public static final kr4 V(qgi qgiVar, gt5 gt5Var, Object obj, uu5 uu5Var) {
        uu5Var.f0(-422486566, qgiVar);
        boolean zH = qgiVar.h();
        znk znkVar = qgiVar.a;
        kr4 kr4Var = kr4.u;
        kr4 kr4Var2 = kr4.t;
        kr4 kr4Var3 = kr4.q;
        if (zH) {
            uu5Var.i0(-212166497);
            uu5Var.r(false);
            if (((Boolean) gt5Var.j(obj)).booleanValue()) {
                kr4Var = kr4Var2;
            } else if (!((Boolean) gt5Var.j(znkVar.q())).booleanValue()) {
                kr4Var = kr4Var3;
            }
        } else {
            uu5Var.i0(-211886815);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object value = qgiVar.d.getValue();
            if (((Boolean) gt5Var.j(znkVar.q())).booleanValue() || (value != null && ((Boolean) gt5Var.j(value)).booleanValue())) {
                e4aVar.setValue(Boolean.TRUE);
            }
            if (((Boolean) gt5Var.j(obj)).booleanValue()) {
                kr4Var = kr4Var2;
            } else if ((value != null && ((Boolean) gt5Var.j(value)).booleanValue()) || !((Boolean) e4aVar.getValue()).booleanValue()) {
                kr4Var = kr4Var3;
            }
            uu5Var.r(false);
        }
        uu5Var.r(false);
        return kr4Var;
    }

    public static final void W(tgd tgdVar) {
        if (((AtomicBoolean) tgdVar.e.v).get()) {
            ds.r("Database is closed");
        }
    }

    public static final String X(String str, boolean z) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String string = xcg.B1(lowerCase).toString();
        if (!z) {
            return string;
        }
        if (edg.E0(string, "the ", false)) {
            return xcg.B1(string.substring(4)).toString();
        }
        if (edg.E0(string, "an ", false)) {
            return xcg.B1(string.substring(3)).toString();
        }
        return edg.E0(string, "a ", false) ? xcg.B1(string.substring(2)).toString() : string;
    }

    public static final String Y(int i) {
        if (i == 0) {
            return null;
        }
        return String.valueOf(i);
    }

    public static final ol3 Z(pl3 pl3Var) {
        Map map = pl3Var.u;
        Set set = (Set) pl3Var.F.getValue();
        Map map2 = pl3Var.t;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map2.size()));
        Iterator it = map2.entrySet().iterator();
        while (true) {
            Long lValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Date date = (Date) entry.getValue();
            if (date != null) {
                lValueOf = Long.valueOf(date.getTime());
            }
            linkedHashMap.put(key, lValueOf);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry2 : map.entrySet()) {
            Object key2 = entry2.getKey();
            Date date2 = (Date) entry2.getValue();
            linkedHashMap2.put(key2, date2 != null ? Long.valueOf(date2.getTime()) : null);
        }
        Set setKeySet = map.keySet();
        ds4 ds4Var = pl3Var.q;
        ds4Var.getClass();
        Map map3 = ds4Var.q;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(kk8.Q(map3.size()));
        for (Map.Entry entry3 : map3.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), cs4.g0((yr4) entry3.getValue()));
        }
        kn3 kn3Var = new kn3(linkedHashMap3, rn3.d0(ds4Var.t));
        long time = pl3Var.x.getTime();
        Date date3 = (Date) pl3Var.H.getValue();
        Long lValueOf2 = date3 != null ? Long.valueOf(date3.getTime()) : null;
        Uri uri = pl3Var.z;
        if (uri != null) {
            uri.toString();
        }
        Map map4 = (Map) pl3Var.J.getValue();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(kk8.Q(map4.size()));
        for (Map.Entry entry4 : map4.entrySet()) {
            linkedHashMap4.put(entry4.getKey(), z6e.j0((weg) entry4.getValue()));
        }
        List list = (List) pl3Var.I.getValue();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(xuh.E((lfi) it2.next()));
        }
        String str = pl3Var.y;
        Date date4 = pl3Var.A;
        return new ol3(set, linkedHashMap, linkedHashMap2, setKeySet, kn3Var, time, lValueOf2, linkedHashMap4, arrayList, str, date4 != null ? Long.valueOf(date4.getTime()) : null, pl3Var.v.getTime());
    }

    public static final void a(qgi qgiVar, gt5 gt5Var, sr9 sr9Var, wr4 wr4Var, h15 h15Var, ut5 ut5Var, er4 er4Var, boolean z, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        wr4 wr4Var2;
        h15 h15Var2;
        boolean z2;
        boolean z3;
        v20 v20Var;
        kr4 kr4VarV;
        uu5Var.k0(978633943);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(qgiVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            wr4Var2 = wr4Var;
            i3 |= uu5Var.g(wr4Var2) ? 2048 : 1024;
        } else {
            wr4Var2 = wr4Var;
        }
        if ((i & 24576) == 0) {
            h15Var2 = h15Var;
            i3 |= uu5Var.g(h15Var2) ? 16384 : 8192;
        } else {
            h15Var2 = h15Var;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 131072 : 65536;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i) == 0) {
            i4 |= (16777216 & i) == 0 ? uu5Var.g(er4Var) : uu5Var.i(er4Var) ? 8388608 : 4194304;
        }
        int i5 = i2 & 256;
        if (i5 != 0) {
            i4 |= 100663296;
        } else if ((100663296 & i) == 0) {
            i4 |= uu5Var.h(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 536870912 : 268435456;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 306783379) != 306783378)) {
            boolean z4 = i5 != 0 ? false : z;
            f4b f4bVar = qgiVar.d;
            f4b f4bVar2 = qgiVar.c;
            znk znkVar = qgiVar.a;
            Object value = f4bVar.getValue();
            if (z4 || ((Boolean) gt5Var.j(f4bVar2.getValue())).booleanValue() || ((Boolean) gt5Var.j(znkVar.q())).booleanValue() || ((value != null && ((Boolean) gt5Var.j(value)).booleanValue()) || qgiVar.h() || qgiVar.d())) {
                uu5Var.i0(246688241);
                int i6 = (i4 & 14) | 48;
                int i7 = i6 & 14;
                int i8 = i4;
                boolean z5 = ((i7 ^ 6) > 4 && uu5Var.g(qgiVar)) || (i6 & 6) == 4;
                Object objT = uu5Var.T();
                Object obj = a13.a;
                if (z5 || objT == obj) {
                    objT = znkVar.q();
                    uu5Var.t0(objT);
                }
                if (qgiVar.h()) {
                    objT = znkVar.q();
                }
                uu5Var.i0(-1260162954);
                kr4 kr4VarV2 = V(qgiVar, gt5Var, objT, uu5Var);
                uu5Var.r(false);
                Object value2 = f4bVar2.getValue();
                uu5Var.i0(-1260162954);
                kr4 kr4VarV3 = V(qgiVar, gt5Var, value2, uu5Var);
                uu5Var.r(false);
                rgi rgiVarM = bki.m(qgiVar, kr4VarV2, kr4VarV3, uu5Var, i7 | 3072);
                if (qgiVar.h()) {
                    z3 = false;
                    uu5Var.i0(782538635);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(782386797);
                    Object value3 = qgiVar.d.getValue();
                    if (value3 == null) {
                        uu5Var.i0(782437481);
                        z3 = false;
                        uu5Var.r(false);
                        kr4VarV = null;
                    } else {
                        z3 = false;
                        uu5Var.i0(782437482);
                        uu5Var.i0(-1260162954);
                        kr4VarV = V(qgiVar, gt5Var, value3, uu5Var);
                        uu5Var.r(false);
                        uu5Var.r(false);
                    }
                    rgiVarM.r(kr4VarV);
                    uu5Var.r(z3);
                }
                boolean z6 = z3;
                w1 w1VarR = qr4.r(rgiVarM, wr4Var2, h15Var2, er4Var, uu5Var, ((i8 >> 6) & 1008) | 4096 | ((i8 >> 12) & 7168), 0);
                boolean zG = uu5Var.g(rgiVarM) | ((i8 & 458752) == 131072 ? true : z6);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj) {
                    objT2 = gzf.a(new e5(rgiVarM, ut5Var, (byte) 10));
                    uu5Var.t0(objT2);
                }
                d5g d5gVar = (d5g) objT2;
                Object objQ = rgiVarM.a.q();
                kr4 kr4Var = kr4.u;
                if (objQ == kr4Var && rgiVarM.c.getValue() == kr4Var && ((Boolean) d5gVar.getValue()).booleanValue()) {
                    uu5Var.i0(249444203);
                    uu5Var.r(z6);
                } else {
                    uu5Var.i0(248120906);
                    boolean zG2 = uu5Var.g(rgiVarM);
                    Object objT3 = uu5Var.T();
                    if (zG2 || objT3 == obj) {
                        objT3 = new v20(rgiVarM);
                        uu5Var.t0(objT3);
                    }
                    v20 v20Var2 = (v20) objT3;
                    sr9 sr9VarA = qr4.a(rgiVarM, w1VarR, null, "Built-in", uu5Var, 3136, 2);
                    uu5Var.i0(-130506145);
                    uu5Var.r(z6);
                    sr9 sr9VarK = sr9Var.K(sr9VarA.K(pr9.q));
                    Object objT4 = uu5Var.T();
                    if (objT4 == obj) {
                        v20Var = v20Var2;
                        objT4 = new v00(v20Var);
                        uu5Var.t0(objT4);
                    } else {
                        v20Var = v20Var2;
                    }
                    v00 v00Var = (v00) objT4;
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, v00Var);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var.g(v20Var, uu5Var, Integer.valueOf((i8 >> 24) & 112));
                    uu5Var.r(true);
                    uu5Var.r(z6);
                }
                uu5Var.r(z6);
            } else {
                uu5Var.i0(249450155);
                uu5Var.r(false);
            }
            z2 = z4;
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q20(qgiVar, gt5Var, sr9Var, wr4Var, h15Var, ut5Var, er4Var, z2, cz2Var, i, i2);
        }
    }

    public static final jn6 a0(hna hnaVar, String str, gt5 gt5Var) {
        str.getClass();
        gt5Var.getClass();
        nn6 nn6Var = new nn6();
        byte b2 = 0;
        nn6Var.d = new ju0((Object) nn6Var.d, (Object) new pna(hnaVar, b2), (byte) 17);
        o83 o83Var = g60.a;
        nn6Var.e = false;
        nn6Var.a(fti.b, new e60(str, b2));
        nn6Var.a(g60.b, new qz4((byte) 29));
        gt5Var.j(nn6Var);
        gt5 gt5Var2 = nn6Var.d;
        ina inaVar = new ina();
        inaVar.a = new x5a((byte) 8);
        gt5Var2.j(inaVar);
        return new jn6(new lna(inaVar), nn6Var);
    }

    public static final void b(wi5 wi5Var, f4a f4aVar, sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        wr4 wr4Var2;
        String str2;
        uu5Var.k0(1763490971);
        if ((i & 48) == 0) {
            i2 = ((i & 64) == 0 ? uu5Var.g(f4aVar) : uu5Var.i(f4aVar) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= uu5Var.g(h15Var) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i4 & 1, (599185 & i4) != 599184)) {
            wr4 wr4VarA = qr4.b(null, null, 15).a(qr4.f(null, 0.0f, 3));
            qgi qgiVarV = bki.V(f4aVar, "AnimatedVisibility", uu5Var, ((i4 >> 3) & 14) | ((i4 >> 12) & 112), 0);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new mh((byte) 27);
                uu5Var.t0(objT);
            }
            g(qgiVarV, (gt5) objT, sr9Var, wr4VarA, h15Var, cz2Var, uu5Var, (i4 & 896) | 48 | (i4 & 7168) | (57344 & i4) | (i4 & 3670016));
            wr4Var2 = wr4VarA;
            str2 = "AnimatedVisibility";
        } else {
            uu5Var.b0();
            wr4Var2 = wr4Var;
            str2 = str;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20((Object) wi5Var, (Object) f4aVar, (Object) sr9Var, (Object) wr4Var2, (Object) h15Var, (Object) str2, (qt5) cz2Var, i, (byte) 0);
        }
    }

    public static /* synthetic */ jn6 b0(hna hnaVar, ju0 ju0Var, int i) {
        String str = (i & 1) != 0 ? "okhttp/5.5.1" : "Cinopsys/2.2.114";
        gt5 x5aVar = ju0Var;
        if ((i & 2) != 0) {
            x5aVar = new x5a((byte) 10);
        }
        return a0(hnaVar, str, x5aVar);
    }

    public static final void c(f4a f4aVar, sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        h15 h15VarA;
        String str2;
        uu5Var.k0(657024243);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(f4aVar) : uu5Var.i(f4aVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(wr4Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= uu5Var.g(h15Var) ? 2048 : 1024;
        }
        int i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            i6 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i6 & 1, (74899 & i6) != 74898)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            h15VarA = i5 != 0 ? qr4.g(null, 0.0f, 3).a(qr4.l()) : h15Var;
            qgi qgiVarV = bki.V(f4aVar, "AnimatedVisibility", uu5Var, (i6 & 14) | ((i6 >> 9) & 112), 0);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new mh((byte) 27);
                uu5Var.t0(objT);
            }
            int i7 = i6 << 3;
            sr9Var2 = sr9Var;
            g(qgiVarV, (gt5) objT, sr9Var2, wr4Var, h15VarA, cz2Var, uu5Var, (i7 & 896) | 48 | (i7 & 7168) | (57344 & i7) | (i7 & 3670016));
            str2 = "AnimatedVisibility";
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            h15VarA = h15Var;
            str2 = str;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t20(f4aVar, sr9Var2, wr4Var, h15VarA, str2, cz2Var, i, i2);
        }
    }

    public static final int c0(String str) {
        str.getClass();
        return Integer.parseInt(str);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x003c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0040  */
    /* JADX WARN: Code duplicated, block: B:29:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x0057  */
    /* JADX WARN: Code duplicated, block: B:38:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0066  */
    /* JADX WARN: Code duplicated, block: B:45:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void d(final boolean z, final sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, final cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        wr4 wr4Var2;
        int i5;
        int i6;
        h15 h15Var2;
        int i7;
        int i8;
        cz2 cz2Var2;
        boolean z2;
        final String str2;
        final wr4 wr4VarA;
        final h15 h15VarA;
        f0d f0dVarW;
        Object objT;
        int i9;
        uu5Var.k0(-1448730565);
        if ((i & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                i3 |= uu5Var.g(sr9Var) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    wr4Var2 = wr4Var;
                    if (uu5Var.g(wr4Var2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        h15Var2 = h15Var;
                        if (uu5Var.g(h15Var2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i3 | 24576;
                    if ((196608 & i) == 0) {
                        cz2Var2 = cz2Var;
                        if (uu5Var.i(cz2Var2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i8 |= i9;
                    } else {
                        cz2Var2 = cz2Var;
                    }
                    if ((74899 & i8) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (uu5Var.Y(i8 & 1, z2)) {
                        if (i10 != 0) {
                            sr9Var = pr9.q;
                        }
                        if (i4 != 0) {
                            wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                        } else {
                            wr4VarA = wr4Var2;
                        }
                        if (i6 != 0) {
                            h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                        } else {
                            h15VarA = h15Var2;
                        }
                        rgi rgiVarF0 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                        objT = uu5Var.T();
                        if (objT == a13.a) {
                            objT = new n3((byte) 11);
                            uu5Var.t0(objT);
                        }
                        int i11 = i8 << 3;
                        g(rgiVarF0, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i11 & 896) | 48 | (i11 & 7168) | (57344 & i11) | (i11 & 3670016));
                        str2 = "AnimatedVisibility";
                    } else {
                        uu5Var.b0();
                        str2 = str;
                        wr4VarA = wr4Var2;
                        h15VarA = h15Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: p20
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                                return woi.a;
                            }
                        };
                    }
                }
                i3 |= 3072;
                h15Var2 = h15Var;
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((74899 & i8) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i10 != 0) {
                        sr9Var = pr9.q;
                    }
                    if (i4 != 0) {
                        wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                    } else {
                        wr4VarA = wr4Var2;
                    }
                    if (i6 != 0) {
                        h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                    } else {
                        h15VarA = h15Var2;
                    }
                    rgi rgiVarF1 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new n3((byte) 11);
                        uu5Var.t0(objT);
                    }
                    int i12 = i8 << 3;
                    g(rgiVarF1, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i12 & 896) | 48 | (i12 & 7168) | (57344 & i12) | (i12 & 3670016));
                    str2 = "AnimatedVisibility";
                } else {
                    uu5Var.b0();
                    str2 = str;
                    wr4VarA = wr4Var2;
                    h15VarA = h15Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: p20
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 384;
            wr4Var2 = wr4Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    h15Var2 = h15Var;
                    if (uu5Var.g(h15Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((74899 & i8) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i10 != 0) {
                        sr9Var = pr9.q;
                    }
                    if (i4 != 0) {
                        wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                    } else {
                        wr4VarA = wr4Var2;
                    }
                    if (i6 != 0) {
                        h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                    } else {
                        h15VarA = h15Var2;
                    }
                    rgi rgiVarF2 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new n3((byte) 11);
                        uu5Var.t0(objT);
                    }
                    int i13 = i8 << 3;
                    g(rgiVarF2, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i13 & 896) | 48 | (i13 & 7168) | (57344 & i13) | (i13 & 3670016));
                    str2 = "AnimatedVisibility";
                } else {
                    uu5Var.b0();
                    str2 = str;
                    wr4VarA = wr4Var2;
                    h15VarA = h15Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: p20
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            h15Var2 = h15Var;
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((74899 & i8) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i10 != 0) {
                    sr9Var = pr9.q;
                }
                if (i4 != 0) {
                    wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                } else {
                    wr4VarA = wr4Var2;
                }
                if (i6 != 0) {
                    h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                } else {
                    h15VarA = h15Var2;
                }
                rgi rgiVarF3 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new n3((byte) 11);
                    uu5Var.t0(objT);
                }
                int i14 = i8 << 3;
                g(rgiVarF3, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i14 & 896) | 48 | (i14 & 7168) | (57344 & i14) | (i14 & 3670016));
                str2 = "AnimatedVisibility";
            } else {
                uu5Var.b0();
                str2 = str;
                wr4VarA = wr4Var2;
                h15VarA = h15Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: p20
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                wr4Var2 = wr4Var;
                if (uu5Var.g(wr4Var2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    h15Var2 = h15Var;
                    if (uu5Var.g(h15Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((74899 & i8) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i10 != 0) {
                        sr9Var = pr9.q;
                    }
                    if (i4 != 0) {
                        wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                    } else {
                        wr4VarA = wr4Var2;
                    }
                    if (i6 != 0) {
                        h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                    } else {
                        h15VarA = h15Var2;
                    }
                    rgi rgiVarF4 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new n3((byte) 11);
                        uu5Var.t0(objT);
                    }
                    int i15 = i8 << 3;
                    g(rgiVarF4, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i15 & 896) | 48 | (i15 & 7168) | (57344 & i15) | (i15 & 3670016));
                    str2 = "AnimatedVisibility";
                } else {
                    uu5Var.b0();
                    str2 = str;
                    wr4VarA = wr4Var2;
                    h15VarA = h15Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: p20
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            h15Var2 = h15Var;
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((74899 & i8) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i10 != 0) {
                    sr9Var = pr9.q;
                }
                if (i4 != 0) {
                    wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                } else {
                    wr4VarA = wr4Var2;
                }
                if (i6 != 0) {
                    h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                } else {
                    h15VarA = h15Var2;
                }
                rgi rgiVarF5 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new n3((byte) 11);
                    uu5Var.t0(objT);
                }
                int i16 = i8 << 3;
                g(rgiVarF5, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i16 & 896) | 48 | (i16 & 7168) | (57344 & i16) | (i16 & 3670016));
                str2 = "AnimatedVisibility";
            } else {
                uu5Var.b0();
                str2 = str;
                wr4VarA = wr4Var2;
                h15VarA = h15Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: p20
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 384;
        wr4Var2 = wr4Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                h15Var2 = h15Var;
                if (uu5Var.g(h15Var2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((74899 & i8) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i10 != 0) {
                    sr9Var = pr9.q;
                }
                if (i4 != 0) {
                    wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
                } else {
                    wr4VarA = wr4Var2;
                }
                if (i6 != 0) {
                    h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
                } else {
                    h15VarA = h15Var2;
                }
                rgi rgiVarF6 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new n3((byte) 11);
                    uu5Var.t0(objT);
                }
                int i17 = i8 << 3;
                g(rgiVarF6, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i17 & 896) | 48 | (i17 & 7168) | (57344 & i17) | (i17 & 3670016));
                str2 = "AnimatedVisibility";
            } else {
                uu5Var.b0();
                str2 = str;
                wr4VarA = wr4Var2;
                h15VarA = h15Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: p20
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 3072;
        h15Var2 = h15Var;
        i8 = i3 | 24576;
        if ((196608 & i) == 0) {
            cz2Var2 = cz2Var;
            if (uu5Var.i(cz2Var2)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i8 |= i9;
        } else {
            cz2Var2 = cz2Var;
        }
        if ((74899 & i8) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i8 & 1, z2)) {
            if (i10 != 0) {
                sr9Var = pr9.q;
            }
            if (i4 != 0) {
                wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.c(xe8.C, ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1), new d24((byte) 23)));
            } else {
                wr4VarA = wr4Var2;
            }
            if (i6 != 0) {
                h15VarA = qr4.l().a(qr4.g(null, 0.0f, 3));
            } else {
                h15VarA = h15Var2;
            }
            rgi rgiVarF7 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, (i8 & 14) | ((i8 >> 9) & 112), 0);
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new n3((byte) 11);
                uu5Var.t0(objT);
            }
            int i18 = i8 << 3;
            g(rgiVarF7, (gt5) objT, sr9Var, wr4VarA, h15VarA, cz2Var2, uu5Var, (i18 & 896) | 48 | (i18 & 7168) | (57344 & i18) | (i18 & 3670016));
            str2 = "AnimatedVisibility";
        } else {
            uu5Var.b0();
            str2 = str;
            wr4VarA = wr4Var2;
            h15VarA = h15Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: p20
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ul8.d(z, sr9Var, wr4VarA, h15VarA, str2, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static ksi d0(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = p6b.t;
        String strB0 = !e77.i(str2, "/") ? edg.B0(str, str2, "/", false) : str;
        boolean z = true;
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strB0.length()) {
            char cCharAt = strB0.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/' && i3 == -1) {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strB0.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strB0.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strB0.substring(0, i6);
            strSubstring = strB0.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strB0.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strB0.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strB0.substring(i2, strB0.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String str3 = strSubstring4;
        String strK = strSubstring2 != null ? K(strSubstring2, bArr) : null;
        String strK2 = strSubstring != null ? K(strSubstring, bArr) : null;
        String strK3 = strSubstring3 != null ? K(strSubstring3, bArr) : null;
        if (str3 != null) {
            K(str3, bArr);
        }
        if (strSubstring5 != null) {
            K(strSubstring5, bArr);
        }
        return new ksi(strB0, str2, strK, strK2, strK3);
    }

    public static final void e(boolean z, sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        h15 h15Var2;
        String str2;
        uu5Var.k0(234057107);
        int i3 = (uu5Var.h(z) ? 32 : 16) | i | 384;
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(wr4Var) ? 2048 : 1024;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= uu5Var.g(h15Var) ? 16384 : 8192;
        }
        int i5 = i3 | 196608;
        if (uu5Var.Y(i5 & 1, (599185 & i5) != 599184)) {
            if (i4 != 0) {
                h15Var = qr4.g(null, 0.0f, 3).a(qr4.j(null, null, 15));
            }
            rgi rgiVarF0 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, ((i5 >> 3) & 14) | 48, 0);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new mh((byte) 27);
                uu5Var.t0(objT);
            }
            sr9Var2 = pr9.q;
            h15Var2 = h15Var;
            g(rgiVarF0, (gt5) objT, sr9Var2, wr4Var, h15Var2, cz2Var, uu5Var, 432 | (i5 & 7168) | (i5 & 57344) | 1572864);
            str2 = "AnimatedVisibility";
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            h15Var2 = h15Var;
            str2 = str;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s20(z, sr9Var2, wr4Var, h15Var2, str2, cz2Var, i, i2, (byte) 1);
        }
    }

    public static final void e0() {
        throw new UnsupportedOperationException();
    }

    public static final void f(boolean z, sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        wr4 wr4VarA;
        h15 h15VarA;
        String str2;
        int i3;
        uu5Var.k0(1799879339);
        int i4 = (uu5Var.h(z) ? 32 : 16) | i;
        int i5 = i4 | 384;
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 = i4 | 3456;
        } else if ((i & 3072) == 0) {
            i5 |= uu5Var.g(wr4Var) ? 2048 : 1024;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i5 |= 24576;
        } else if ((i & 24576) == 0) {
            i5 |= uu5Var.g(h15Var) ? 16384 : 8192;
        }
        int i8 = i5 | 196608;
        if (uu5Var.Y(i8 & 1, (599185 & i8) != 599184)) {
            if (i6 != 0) {
                wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.d(null, 15));
                i3 = i7;
            } else {
                i3 = i7;
                wr4VarA = wr4Var;
            }
            h15VarA = i3 != 0 ? qr4.g(null, 0.0f, 3).a(qr4.m(null, 15)) : h15Var;
            rgi rgiVarF0 = bki.f0(Boolean.valueOf(z), "AnimatedVisibility", uu5Var, ((i8 >> 3) & 14) | 48, 0);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new mh((byte) 27);
                uu5Var.t0(objT);
            }
            sr9Var2 = pr9.q;
            g(rgiVarF0, (gt5) objT, sr9Var2, wr4VarA, h15VarA, cz2Var, uu5Var, 432 | (i8 & 7168) | (i8 & 57344) | 1572864);
            str2 = "AnimatedVisibility";
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            wr4VarA = wr4Var;
            h15VarA = h15Var;
            str2 = str;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s20(z, sr9Var2, wr4VarA, h15VarA, str2, cz2Var, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r8 == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f0(defpackage.tgd r6, defpackage.om3 r7, defpackage.ja3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.wgd
            if (r0 == 0) goto L13
            r0 = r8
            wgd r0 = (defpackage.wgd) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            wgd r0 = new wgd
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.x
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            tgd r6 = r0.v
            defpackage.d26.N(r8)
            goto L66
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L33:
            om3 r7 = r0.w
            tgd r6 = r0.v
            defpackage.d26.N(r8)
            goto L4a
        L3b:
            defpackage.d26.N(r8)
            r0.v = r6
            r0.w = r7
            r0.y = r4
            yb3 r8 = defpackage.v7h.W(r6, r0)
            if (r8 == r5) goto L65
        L4a:
            yb3 r8 = (defpackage.yb3) r8
            ky1 r1 = defpackage.ky1.u
            yb3 r8 = r8.O(r1)
            vt r1 = new vt
            r4 = 20
            r1.<init>(r4, r2, r6, r7)
            r0.v = r6
            r0.w = r2
            r0.y = r3
            java.lang.Object r8 = defpackage.i53.T(r8, r1, r0)
            if (r8 != r5) goto L66
        L65:
            return r5
        L66:
            x87 r6 = r6.e()
            r6.b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul8.f0(tgd, om3, ja3):java.lang.Object");
    }

    public static final void g(qgi qgiVar, gt5 gt5Var, sr9 sr9Var, wr4 wr4Var, h15 h15Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        wr4 wr4Var2;
        cz2 cz2Var2;
        uu5Var.k0(-497872534);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qgiVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            wr4Var2 = wr4Var;
            i2 |= uu5Var.g(wr4Var2) ? 2048 : 1024;
        } else {
            wr4Var2 = wr4Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(h15Var) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            cz2Var2 = cz2Var;
            i3 |= uu5Var.i(cz2Var2) ? 1048576 : 524288;
        } else {
            cz2Var2 = cz2Var;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new n20(gt5Var, qgiVar, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarJ = qt.J(sr9Var, (vt5) objT);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new e00(b3);
                uu5Var.t0(objT2);
            }
            a(qgiVar, gt5Var, sr9VarJ, wr4Var2, h15Var, (ut5) objT2, null, false, cz2Var2, uu5Var, i5 | 196608 | i4 | (i3 & 7168) | (57344 & i3) | 16777216 | ((i3 << 6) & 29360128) | ((i3 << 9) & 1879048192), 320);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g00(qgiVar, gt5Var, sr9Var, wr4Var, h15Var, cz2Var, i);
        }
    }

    public static final void g0(Map map, List list, ut5 ut5Var, gt5 gt5Var, ut5 ut5Var2) {
        boolean[] zArr = new boolean[list.size()];
        for (Map.Entry entry : map.entrySet()) {
            Object obj = (kg2) entry.getKey();
            for (kg2 kg2Var : (List) entry.getValue()) {
                int size = list.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i = size - 1;
                    if (kg2Var.e(list.get(size))) {
                        zArr[size] = true;
                        break;
                    }
                    if (i < 0) {
                        size = -1;
                        break;
                    }
                    size = i;
                }
                if (size < 0) {
                    ds.g(ut5Var.p(kg2Var, obj));
                    return;
                }
                ut5Var2.p(kg2Var, list.get(size));
            }
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            if (!zArr[size2]) {
                ds.i((String) gt5Var.j(list.get(size2)));
                return;
            } else if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    public static final void h(lod lodVar, n6a n6aVar, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var3;
        et5 et5Var4;
        uu5Var.k0(-1784101165);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(lodVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(n6aVar) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            int i4 = i & 1;
            jy1 jy1Var = a13.a;
            if (i4 == 0 || uu5Var.D()) {
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new za7((byte) 26);
                    uu5Var.t0(objT);
                }
                et5Var4 = (et5) objT;
            } else {
                uu5Var.b0();
                et5Var4 = et5Var;
            }
            uu5Var.s();
            boolean z = !lodVar.c.c.isEmpty();
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 7168) == 2048);
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new f6a(lodVar, et5Var2, b2);
                uu5Var.t0(objT2);
            }
            tl8.c(n6aVar, z, et5Var4, (et5) objT2, uu5Var, ((i3 >> 3) & 14) | (i3 & 896));
            et5Var3 = et5Var4;
        } else {
            uu5Var.b0();
            et5Var3 = et5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nv3((byte) 2, i, lodVar, n6aVar, et5Var3, et5Var2);
        }
    }

    public static int h0(zt1 zt1Var, sz szVar) {
        zt1Var.getClass();
        if (zt1Var.c()) {
            return -1;
        }
        ep1 ep1VarF = zt1Var.f();
        ep1VarF.b();
        p5e p5eVarW = ep1VarF.w(1);
        byte[] bArr = p5eVarW.a;
        int i = p5eVarW.c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
        byteBufferWrap.getClass();
        szVar.j(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        int iPosition2 = byteBufferWrap.position() - i;
        if (iPosition2 == 1) {
            p5eVarW.c += iPosition2;
            ep1VarF.u += (long) iPosition2;
            return iPosition;
        }
        if (iPosition2 < 0 || iPosition2 > p5eVarW.a()) {
            StringBuilder sbT = lra.t(iPosition2, "Invalid number of bytes written: ", ". Should be in 0..");
            sbT.append(p5eVarW.a());
            throw new IllegalStateException(sbT.toString().toString());
        }
        if (iPosition2 != 0) {
            p5eVarW.c += iPosition2;
            ep1VarF.u += (long) iPosition2;
            return iPosition;
        }
        if (p5eVarW.b() == 0) {
            ep1VarF.m();
        }
        return iPosition;
    }

    public static ksi i(String str) {
        String str2 = p6b.t;
        StringBuilder sbH = q8k.h("file:");
        if (str != null) {
            sbH.append(str);
        }
        return new ksi(sbH.toString(), str2, "file", null, str);
    }

    public static final y9e i0(hc3 hc3Var, yb3 yb3Var, ps1 ps1Var, ut5 ut5Var) {
        hc3Var.getClass();
        yb3Var.getClass();
        p4g p4gVarA = i53.A(hc3Var, yb3Var, null, new ka0(ut5Var, ps1Var, (ja3) null), 2);
        p4gVarA.W(new vs1(ps1Var, (byte) 1));
        return new y9e((Object) ps1Var, (Object) p4gVarA, (byte) 14);
    }

    public static final n60 j(n60 n60Var) {
        n60Var.getClass();
        if (n60Var instanceof m60) {
            return new m60(new z0j(((Number) ((m60) n60Var).a).intValue(), true));
        }
        if (n60Var instanceof l60) {
            return n60Var;
        }
        qp3.c();
        return null;
    }

    public static final int k(int i, h4a h4aVar) {
        int i2 = h4aVar.u - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = h4aVar.q;
            int i5 = ((t67) objArr[i4]).a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((t67) objArr[i3]).a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static final int l(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final Charset m(po6 po6Var) {
        o83 o83VarN;
        po6Var.getClass();
        String strE = po6Var.a().e("Content-Type");
        if (strE != null) {
            o83 o83Var = o83.e;
            o83VarN = qt.N(strE);
        } else {
            o83VarN = null;
        }
        if (o83VarN != null) {
            return e93.a(o83VarN);
        }
        return null;
    }

    public static final ba0 n(ba0 ba0Var) {
        return new ba0(new l6(ba0Var, null, (byte) 14), (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [short] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int, short] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0091 -> B:33:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object o(java.util.List r7, int r8, defpackage.ut5 r9, defpackage.ja3 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.m25
            if (r0 == 0) goto L13
            r0 = r10
            m25 r0 = (defpackage.m25) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            m25 r0 = new m25
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.z
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L35
            short r7 = r0.y
            java.util.Iterator r8 = r0.x
            java.util.Collection r9 = r0.w
            java.util.Collection r9 = (java.util.Collection) r9
            ut5 r1 = r0.v
            defpackage.d26.N(r10)
            goto L94
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L3b:
            defpackage.d26.N(r10)
            return r10
        L3f:
            defpackage.d26.N(r10)
            boolean r10 = r7.isEmpty()
            if (r10 == 0) goto L4b
            mp4 r7 = defpackage.mp4.q
            return r7
        L4b:
            int r10 = r7.size()
            if (r10 > r8) goto L5e
            r0.v = r4
            r0.y = r8
            r0.A = r3
            java.lang.Object r7 = r9.p(r7, r0)
            if (r7 == r5) goto L90
            return r7
        L5e:
            java.util.ArrayList r7 = defpackage.ql2.D0(r7, r8)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r7.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
            r6 = r10
            r10 = r9
            r9 = r6
        L71:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r8.next()
            java.util.List r1 = (java.util.List) r1
            r0.v = r10
            r3 = r9
            java.util.Collection r3 = (java.util.Collection) r3
            r0.w = r3
            r0.x = r8
            r0.y = r7
            r0.A = r2
            java.lang.Object r1 = r10.p(r1, r0)
            if (r1 != r5) goto L91
        L90:
            return r5
        L91:
            r6 = r1
            r1 = r10
            r10 = r6
        L94:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            defpackage.vl2.x0(r9, r10)
            r10 = r1
            goto L71
        L9b:
            java.util.List r9 = (java.util.List) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul8.o(java.util.List, int, ut5, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [ut5] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [short] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int, short] */
    /* JADX WARN: Type inference failed for: r9v0, types: [av2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x008f -> B:33:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object q(java.util.List r7, int r8, defpackage.av2 r9, defpackage.la3 r10) throws java.lang.Exception {
        /*
            boolean r0 = r10 instanceof defpackage.n25
            if (r0 == 0) goto L13
            r0 = r10
            n25 r0 = (defpackage.n25) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            n25 r0 = new n25
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.A
            int r1 = r0.B
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L35
            short r7 = r0.z
            java.util.LinkedHashMap r8 = r0.y
            java.util.Iterator r9 = r0.x
            java.util.LinkedHashMap r1 = r0.w
            ut5 r3 = r0.v
            defpackage.d26.N(r10)
            goto L92
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L3b:
            defpackage.d26.N(r10)
            return r10
        L3f:
            defpackage.d26.N(r10)
            boolean r10 = r7.isEmpty()
            if (r10 == 0) goto L4b
            np4 r7 = defpackage.np4.q
            return r7
        L4b:
            int r10 = r7.size()
            if (r10 > r8) goto L5e
            r0.v = r4
            r0.z = r8
            r0.B = r3
            java.lang.Object r7 = r9.p(r7, r0)
            if (r7 == r5) goto L8e
            return r7
        L5e:
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            java.util.ArrayList r7 = defpackage.ql2.D0(r7, r8)
            java.util.Iterator r7 = r7.iterator()
            r6 = r9
            r9 = r7
            r7 = r8
            r8 = r10
            r10 = r6
        L70:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L9a
            java.lang.Object r1 = r9.next()
            java.util.List r1 = (java.util.List) r1
            r0.v = r10
            r0.w = r8
            r0.x = r9
            r0.y = r8
            r0.z = r7
            r0.B = r2
            java.lang.Object r1 = r10.p(r1, r0)
            if (r1 != r5) goto L8f
        L8e:
            return r5
        L8f:
            r3 = r10
            r10 = r1
            r1 = r8
        L92:
            java.util.Map r10 = (java.util.Map) r10
            r8.putAll(r10)
            r8 = r1
            r10 = r3
            goto L70
        L9a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul8.q(java.util.List, int, av2, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    public static String r(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            } else {
                ArrayList arrayList = vc8.j;
                int type = Character.getType(cCharAt);
                ae0 ae0Var = v42.q;
                ae0Var.getClass();
                if (ae0.q(type) != v42.t) {
                    int type2 = Character.getType(cCharAt);
                    ae0Var.getClass();
                    if (ae0.q(type2) == v42.v) {
                        if (65024 > cCharAt && cCharAt < 65040) {
                            if (cCharAt != '_' || cCharAt == '.') {
                            }
                        }
                    } else if (cCharAt != '_') {
                    }
                } else if (65024 > cCharAt) {
                }
                sb.append(cCharAt);
            }
        }
        return y(30, sb.toString());
    }

    public static final void s(zt1 zt1Var, Throwable th) {
        zt1Var.getClass();
        if (th != null) {
            zt1Var.a(th);
            return;
        }
        un unVar = new un(zt1Var, (byte) 8);
        uv2 uv2Var = a;
        try {
            oc4.a(ayc.J(new f77(unVar)), woi.a);
        } catch (Throwable th2) {
            qt.r(uv2Var, th2);
            throw null;
        }
    }

    public static final Long t(po6 po6Var) {
        String strE = po6Var.a().e("Content-Length");
        if (strE != null) {
            return edg.I0(10, strE);
        }
        return null;
    }

    public static final o83 u(ip6 ip6Var) {
        ip6Var.getClass();
        String strN = ip6Var.c.n("Content-Type");
        if (strN == null) {
            return null;
        }
        o83 o83Var = o83.e;
        return qt.N(strN);
    }

    public static final int v(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final float w(u2b u2bVar) {
        return u2bVar.l().e == dsa.t ? Float.intBitsToFloat((int) (u2bVar.r() >> 32)) : Float.intBitsToFloat((int) (u2bVar.r() & 4294967295L));
    }

    public static final String x(wv0 wv0Var, String str) {
        wv0Var.getClass();
        if (str == null) {
            return "";
        }
        if (xcg.X0(str)) {
            str = null;
        }
        if (str == null) {
            return "";
        }
        String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase + ":" + str;
    }

    public static String y(int i, String str) {
        str.getClass();
        if (str.length() <= i) {
            return str;
        }
        int i2 = i - 1;
        if (Character.isHighSurrogate(str.charAt(i2))) {
            i = i2;
        }
        return xcg.x1(i, str);
    }

    public static final cnd z(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            cnd cndVar = tag instanceof cnd ? (cnd) tag : null;
            if (cndVar != null) {
                return cndVar;
            }
            Object objC = e77.C(view);
            view = objC instanceof View ? (View) objC : null;
        }
        return null;
    }

    public long j0() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
