package defpackage;

import android.util.Log;
import com.cinopsys.movieshows.R;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p7b {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;

    public static final void A(s4c s4cVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-2016078210);
        byte b2 = 4;
        int i2 = (uu5Var.e(s4cVar == null ? -1 : s4cVar.ordinal()) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            u(0, uu5Var, null);
            D(48, uu5Var, null);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u(0, uu5Var, null);
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(-1364986271);
                for (int i3 = 0; i3 < 4; i3++) {
                    h(0, uu5Var, null);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw q8k.g(233061064, uu5Var, false);
                }
                uu5Var.i0(233066634);
                o(0, 0, uu5Var, null);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l9c(s4cVar, sr9Var, i, b2);
        }
    }

    public static final void B(uxf uxfVar, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uxfVar.getClass();
        i1gVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-2108295637);
        int i2 = i | (uu5Var.e(uxfVar.ordinal()) ? 4 : 2) | (uu5Var.e(i1gVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(2085897796, new d3c(uxfVar, i1gVar, gt5Var, et5Var, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Enum) uxfVar, i1gVar, gt5Var, et5Var, et5Var2, i, (byte) 2);
        }
    }

    public static final void C(String str, boolean z, i1g i1gVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z2, s1b s1bVar, uu5 uu5Var, int i) {
        i1g i1gVar2;
        sr9 sr9Var2;
        boolean z3;
        s1b s1bVar2;
        cz2 cz2VarN;
        uu5Var.k0(-1519202707);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(i1gVar.ordinal()) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | 14352384;
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            s1b s1bVar3 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
            if (z) {
                uu5Var.i0(1798074611);
                i1gVar2 = i1gVar;
                cz2VarN = ul8.N(-2060434256, new i3c(i1gVar2, et5Var2, b2), uu5Var);
                uu5Var.r(false);
            } else {
                i1gVar2 = i1gVar;
                uu5Var.i0(1798206361);
                uu5Var.r(false);
                cz2VarN = null;
            }
            cz2 cz2Var = cz2VarN;
            pr9 pr9Var = pr9.q;
            p7e.b(str, z, et5Var, pr9Var, false, s1bVar3, null, cz2Var, uu5Var, (i2 & 126) | ((i2 >> 3) & 896) | 199680, 80);
            sr9Var2 = pr9Var;
            s1bVar2 = s1bVar3;
            z3 = true;
        } else {
            i1gVar2 = i1gVar;
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z3 = z2;
            s1bVar2 = s1bVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ol1(str, z, i1gVar2, et5Var, et5Var2, sr9Var2, z3, s1bVar2, i);
        }
    }

    public static final void D(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(-229824435);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9Var2 = pr9.q;
            dq4.a(leg.H0(ttf.f(sr9Var2, 1.0f), 16.0f, 0.0f, 2), new ee0(12.0f, true, new ds()), new ee0(12.0f, true, new ds()), null, 3, 0, ul8.N(34371336, new np6((byte) 10), uu5Var), uu5Var, 1597872, 40);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 20);
        }
    }

    public static String E(int i, int i2, String str) {
        if (i < 0) {
            return h6e.p0("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return h6e.p0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ds.i(bjb.C(i2, "negative size: "));
        return null;
    }

    public static final long F(ArrayList arrayList) {
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j += (long) ((gn3) ((k3b) obj).t).c;
        }
        return j;
    }

    public static final long G(ArrayList arrayList) {
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j += (long) ((gn3) ((k3b) obj).t).b;
        }
        return j;
    }

    public static final String H(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(str.charAt(0));
        strValueOf.getClass();
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        sb.append((Object) upperCase);
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static void I(int i, int i2) {
        String strP0;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strP0 = h6e.p0("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ds.i(bjb.C(i2, "negative size: "));
                    return;
                }
                strP0 = h6e.p0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strP0);
        }
    }

    public static void J(int i, int i2, int i3) {
        String strE;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strE = E(i, i3, "start index");
            } else {
                strE = (i2 < 0 || i2 > i3) ? E(i2, i3, "end index") : h6e.p0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static final String K(String str) {
        return lra.p("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", str, "')");
    }

    public static final long L(float f2, long j) {
        return kg5.a(a0(j) / f2, b0(j) / f2);
    }

    public static final float M(long j, long j2) {
        return (b0(j2) * b0(j)) + (a0(j2) * a0(j));
    }

    public static final id7 N(y2 y2Var, h13 h13Var, String str) {
        id7 id7VarF = y2Var.f(h13Var, str);
        if (id7VarF != null) {
            return id7VarF;
        }
        rpe.e0(y2Var.h(), str);
        throw null;
    }

    public static final id7 O(y2 y2Var, yp4 yp4Var, Object obj) {
        obj.getClass();
        id7 id7VarG = y2Var.g(yp4Var, obj);
        if (id7VarG != null) {
            return id7VarG;
        }
        kg2 kg2VarA = r1d.a(obj.getClass());
        kg2 kg2VarH = y2Var.h();
        kg2VarH.getClass();
        String strD = kg2VarA.d();
        if (strD == null) {
            strD = String.valueOf(kg2VarA);
        }
        rpe.e0(kg2VarH, strD);
        throw null;
    }

    public static final String P(double d2) {
        long jRint;
        double dAbs = Math.abs(d2);
        String strValueOf = String.valueOf(dAbs);
        if (xcg.L0(strValueOf, 'E')) {
            jRint = (long) Math.rint(dAbs * 10.0d);
        } else {
            String strQ1 = xcg.q1('.', strValueOf, "0");
            long j = (Long.parseLong(xcg.t1(strValueOf, '.')) * 10) + ((long) (strQ1.charAt(0) - '0'));
            if ((1 < strQ1.length() ? strQ1.charAt(1) : '0') >= '5') {
                j++;
            }
            jRint = j;
        }
        StringBuilder sbU = bjb.u(jRint / 10, (d2 >= 0.0d || jRint == 0) ? "" : "-", ".");
        sbU.append(jRint % 10);
        return sbU.toString();
    }

    public static nrc Q(xqc xqcVar) {
        xqcVar.getClass();
        ixh ixhVar = xqcVar.d;
        hai haiVar = xqcVar.e;
        int i = xqcVar.b;
        String str = xqcVar.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        yyh yyhVar = haiVar.c;
        bzh bzhVar = haiVar.u;
        String strValueOf = String.valueOf(yyhVar.a);
        int i2 = ixhVar.a;
        int i3 = ixhVar.b;
        String str3 = ixhVar.c;
        String str4 = haiVar.a;
        String strB = bzhVar != null ? bzhVar.b() : null;
        String strA = bzhVar != null ? bzhVar.a() : null;
        bzh bzhVar2 = ixhVar.h;
        return new nrc(i, str2, strValueOf, i2, i3, str3, str4, strB, strA, bzhVar2 != null ? bzhVar2.d() : null, ixhVar.g, haiVar.c.d, (Double) null, 12288);
    }

    public static orc R(qsc qscVar) {
        qscVar.getClass();
        l1i l1iVar = qscVar.d;
        int i = qscVar.b;
        String str = qscVar.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        yyh yyhVar = l1iVar.c;
        bzh bzhVar = l1iVar.u;
        return new orc(i, str2, String.valueOf(yyhVar.a), l1iVar.a, l1iVar.b, bzhVar != null ? bzhVar.b() : null, bzhVar != null ? bzhVar.a() : null, l1iVar.k, l1iVar.c.d, (Double) null, 1536);
    }

    public static prc S(tsc tscVar) {
        tscVar.getClass();
        hai haiVar = tscVar.e;
        int i = tscVar.b;
        String str = tscVar.a;
        if (str == null) {
            str = "";
        }
        yyh yyhVar = haiVar.c;
        bzh bzhVar = haiVar.u;
        return new prc(i, str, String.valueOf(yyhVar.a), tscVar.d.a, haiVar.a, bzhVar != null ? bzhVar.b() : null, bzhVar != null ? bzhVar.a() : null, haiVar.k, haiVar.c.d, (Double) null, 1536);
    }

    public static qrc T(wsc wscVar) {
        wscVar.getClass();
        hai haiVar = wscVar.d;
        int i = wscVar.b;
        String str = wscVar.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        yyh yyhVar = haiVar.c;
        bzh bzhVar = haiVar.u;
        return new qrc(i, str2, String.valueOf(yyhVar.a), haiVar.a, haiVar.b, bzhVar != null ? bzhVar.b() : null, bzhVar != null ? bzhVar.a() : null, haiVar.k, haiVar.c.d, (Double) null, false, 3584);
    }

    public static final float U(long j) {
        return (float) Math.sqrt((b0(j) * b0(j)) + (a0(j) * a0(j)));
    }

    public static final jw6 V() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(8.0f, 19.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.h(10.0f, 7.0f);
        q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.o(10.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 7.0f);
        q6bVarI.o(10.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.h(18.0f, 7.0f);
        q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 W() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 12.0f);
        q6bVarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        q6bVarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        q6bVarI.m(-4.0f, 1.79f, -4.0f, 4.0f);
        q6bVarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 14.0f);
        q6bVarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        q6bVarI.o(2.0f);
        q6bVarI.g(16.0f);
        q6bVarI.o(-2.0f);
        q6bVarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 X() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(8.0f, 5.0f));
        arrayList.add(new j7b(14.0f));
        arrayList.add(new e7b(11.0f, -7.0f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 Y() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.PushPin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(19.0f, 12.87f);
        q6bVarI.e(0.0f, -0.47f, -0.34f, -0.85f, -0.8f, -0.98f);
        q6bVarI.d(16.93f, 11.54f, 16.0f, 10.38f, 16.0f, 9.0f);
        q6bVarI.n(4.0f);
        q6bVarI.i(1.0f, 0.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.f(7.0f);
        q6bVarI.d(6.45f, 2.0f, 6.0f, 2.45f, 6.0f, 3.0f);
        q6bVarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.i(1.0f, 0.0f);
        q6bVarI.o(5.0f);
        q6bVarI.e(0.0f, 1.38f, -0.93f, 2.54f, -2.2f, 2.89f);
        q6bVarI.d(5.34f, 12.02f, 5.0f, 12.4f, 5.0f, 12.87f);
        q6bVarI.n(13.0f);
        q6bVarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.g(4.98f);
        q6bVarI.h(11.0f, 21.0f);
        q6bVarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.i(-0.02f, -7.0f);
        q6bVarI.f(18.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.n(12.87f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 1, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 Z() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(17.65f, 6.35f);
        q6bVarI.d(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
        q6bVarI.e(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
        q6bVarI.m(3.57f, 8.0f, 7.99f, 8.0f);
        q6bVarI.e(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
        q6bVarI.g(-2.08f);
        q6bVarI.e(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
        q6bVarI.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        q6bVarI.m(2.69f, -6.0f, 6.0f, -6.0f);
        q6bVarI.e(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        q6bVarI.h(13.0f, 11.0f);
        q6bVarI.g(7.0f);
        q6bVarI.n(4.0f);
        q6bVarI.i(-2.35f, 2.35f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final void a(kv1 kv1Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        kv1 kv1Var2;
        kv1Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1200796471);
        int i2 = i | (uu5Var.e(kv1Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            kv1Var2 = kv1Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(302259216, new f3c(kv1Var2, gt5Var, et5Var, b2), uu5Var), uu5Var, 12582918, 126);
        } else {
            kv1Var2 = kv1Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((byte) 19, i, (qt5) et5Var, (Object) kv1Var2, (Object) gt5Var);
        }
    }

    public static final float a0(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a A[LOOP:0: B:42:0x0108->B:43:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0164  */
    /* JADX WARN: Code duplicated, block: B:48:0x016a  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void b(final int i, final int i2, final et5 et5Var, ut5 ut5Var, uu5 uu5Var, final int i3, final int i4) {
        ut5 ut5Var2;
        boolean z;
        uu5 uu5Var2;
        final ut5 ut5Var3;
        f0d f0dVarW;
        ut5 ut5Var4;
        String strB;
        String strV;
        long j;
        boolean zG;
        Object objT;
        StringBuilder sb;
        ArrayList arrayList;
        int iU0;
        ArrayList arrayList2;
        int size;
        int i5;
        uu5Var.k0(1858988087);
        int i6 = (uu5Var.e(i) ? 4 : 2) | i3 | (uu5Var.e(i2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        int i7 = i4 & 8;
        if (i7 == 0) {
            if ((i3 & 3072) == 0) {
                ut5Var2 = ut5Var;
                i6 |= uu5Var.i(ut5Var2) ? 2048 : 1024;
            }
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i7 != 0) {
                    ut5Var4 = wpa.N;
                } else {
                    ut5Var4 = ut5Var2;
                }
                z1d z1dVar = x7g.a;
                strB = x7g.b(i2, v7g.z, new k0g((byte) 17));
                strV = ual.V(i, i2, new Object[]{strB}, uu5Var);
                j = ((pl8) uu5Var.k(sl8.a)).a.o;
                zG = uu5Var.g(strV) | uu5Var.g(strB) | uu5Var.f(j);
                objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    sb = new StringBuilder(16);
                    arrayList = new ArrayList();
                    sb.append(strV);
                    iU0 = xcg.U0(strV, strB, 0, false, 6);
                    if (iU0 >= 0) {
                        arrayList.add(new y30(new f2g(j, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530), iU0, strB.length() + iU0, null, 8));
                    }
                    String string = sb.toString();
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    for (i5 = 0; i5 < size; i5++) {
                        arrayList2.add(((y30) arrayList.get(i5)).a(sb.length()));
                    }
                    objT = new b40(string, arrayList2);
                    uu5Var.t0(objT);
                }
                b40 b40Var = (b40) objT;
                sr9 sr9VarQ = ayc.q(ttf.b(pr9.q, 0.0f, 40.0f, 1), false, null, new hgd(0), et5Var, 11);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                zk4 zk4Var = sl8.a;
                ut5 ut5Var5 = ut5Var4;
                r4h.c(b40Var, null, ((pl8) uu5Var.k(zk4Var)).a.s, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 24576, 245754);
                uu5Var2 = uu5Var;
                ut5Var5.p(uu5Var2, Integer.valueOf((i6 >> 9) & 14));
                uu5Var2.r(true);
                ut5Var3 = ut5Var5;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                ut5Var3 = ut5Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ivb
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p7b.b(i, i2, et5Var, ut5Var3, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 3072;
        ut5Var2 = ut5Var;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i7 != 0) {
                ut5Var4 = wpa.N;
            } else {
                ut5Var4 = ut5Var2;
            }
            z1d z1dVar2 = x7g.a;
            strB = x7g.b(i2, v7g.z, new k0g((byte) 17));
            strV = ual.V(i, i2, new Object[]{strB}, uu5Var);
            j = ((pl8) uu5Var.k(sl8.a)).a.o;
            zG = uu5Var.g(strV) | uu5Var.g(strB) | uu5Var.f(j);
            objT = uu5Var.T();
            if (zG) {
                sb = new StringBuilder(16);
                arrayList = new ArrayList();
                sb.append(strV);
                iU0 = xcg.U0(strV, strB, 0, false, 6);
                if (iU0 >= 0) {
                    arrayList.add(new y30(new f2g(j, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530), iU0, strB.length() + iU0, null, 8));
                }
                String string2 = sb.toString();
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    arrayList2.add(((y30) arrayList.get(i5)).a(sb.length()));
                }
                objT = new b40(string2, arrayList2);
                uu5Var.t0(objT);
            } else {
                sb = new StringBuilder(16);
                arrayList = new ArrayList();
                sb.append(strV);
                iU0 = xcg.U0(strV, strB, 0, false, 6);
                if (iU0 >= 0) {
                    arrayList.add(new y30(new f2g(j, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530), iU0, strB.length() + iU0, null, 8));
                }
                String string3 = sb.toString();
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                    arrayList2.add(((y30) arrayList.get(i5)).a(sb.length()));
                }
                objT = new b40(string3, arrayList2);
                uu5Var.t0(objT);
            }
            b40 b40Var2 = (b40) objT;
            sr9 sr9VarQ2 = ayc.q(ttf.b(pr9.q, 0.0f, 40.0f, 1), false, null, new hgd(0), et5Var, 11);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarQ2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            zk4 zk4Var2 = sl8.a;
            ut5 ut5Var6 = ut5Var4;
            r4h.c(b40Var2, null, ((pl8) uu5Var.k(zk4Var2)).a.s, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, null, ((pl8) uu5Var.k(zk4Var2)).b.k, uu5Var, 0, 24576, 245754);
            uu5Var2 = uu5Var;
            ut5Var6.p(uu5Var2, Integer.valueOf((i6 >> 9) & 14));
            uu5Var2.r(true);
            ut5Var3 = ut5Var6;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            ut5Var3 = ut5Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ivb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    p7b.b(i, i2, et5Var, ut5Var3, (uu5) obj, nal.K(i3 | 1), i4);
                    return woi.a;
                }
            };
        }
    }

    public static final float b0(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final void c(rk4 rk4Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        rk4Var.getClass();
        i1gVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1777081893);
        int i2 = i | (uu5Var.e(rk4Var.ordinal()) ? 4 : 2) | (uu5Var.e(i1gVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(-1062045516, new h3c(rk4Var, i1gVar, gt5Var, et5Var, (byte) 1), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Enum) rk4Var, i1gVar, gt5Var, et5Var, et5Var2, i, (byte) 3);
        }
    }

    public static final long c0(long j, long j2) {
        return kg5.a(a0(j) - a0(j2), b0(j) - b0(j2));
    }

    public static final void d(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        et5 et5Var2 = et5Var;
        et5Var2.getClass();
        uu5Var.k0(940636471);
        int i2 = i | (uu5Var.i(et5Var2) ? 4 : 2) | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            ea6 ea6Var = (ea6) uu5Var.k(n86.d);
            lm9 lm9Var = lm9.q;
            pr9 pr9Var = pr9.q;
            if (ea6Var != null) {
                uu5Var.i0(2134893903);
                yk6 yk6Var = x57.a;
                jhd jhdVar = khd.a;
                sr9 sr9VarQ = ayc.q(bv3.B(dtk.g(q6e.T(lm9Var, 3.0f, jhdVar, wl2.c(0.18f, -72057594037927936L), wl2.c(0.18f, -72057594037927936L), 4), jhdVar), new j96(ea6Var, null, 6), ((w16) uu5Var.k(x16.a)).d), false, null, new hgd(0), et5Var, 11);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                String strD0 = ual.d0(R.string.edit_profile, uu5Var);
                zk4 zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                r4h.b(strD0, leg.G0(pr9Var, 14.0f, 7.0f), ((pl8) uu5Var.k(zk4Var)).a.o, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, 1572912, 24576, 114616);
                uu5Var.r(true);
                uu5Var.r(false);
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new xf(et5Var, pr9Var, i, (byte) 6);
                    return;
                }
                return;
            }
            uu5Var.i0(2135751115);
            uu5Var.r(false);
            jhd jhdVar2 = khd.a;
            zk4 zk4Var2 = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var2)).a.G;
            ll1 ll1VarC = h8e.c(1.0f, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var2)).a.B));
            yk6 yk6Var2 = x57.a;
            et5Var2 = et5Var;
            gjg.c(et5Var2, lm9Var, false, jhdVar2, j, 0L, 0.0f, 0.0f, ll1VarC, null, wpa.O, uu5Var, i2 & 14, 740);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new xf(et5Var2, sr9Var2, i, (byte) 7);
        }
    }

    public static qpc d0(byte[] bArr) {
        long j;
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr).asReadOnlyBuffer();
        byteBufferAsReadOnlyBuffer.getClass();
        ByteBuffer byteBufferOrder = byteBufferAsReadOnlyBuffer.slice().asReadOnlyBuffer().order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.getClass();
        char c2 = '\b';
        if (byteBufferOrder.remaining() < 8) {
            throw new rpc("Buffer too small for header: need at least 8 bytes, got " + byteBufferOrder.remaining() + '.', null);
        }
        if (byteBufferOrder.get() != 82 || byteBufferOrder.get() != 67) {
            throw new rpc("Invalid magic bytes. Expected ASCII \"RC\".", null);
        }
        int i = byteBufferOrder.get() & 255;
        if (i != 1) {
            throw new rpc(tb2.k(i, "Unsupported version ", ". Expected 1."), null);
        }
        int i2 = byteBufferOrder.get() & 255;
        if (i2 != 0) {
            jn4.y(16);
            String string = Integer.toString(i2, 16);
            string.getClass();
            se8 se8Var = se8.WARN;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "RC Container header flags non-zero (0x" + string + "); ignoring unknown flags.");
            }
        }
        byteBufferOrder.position(byteBufferOrder.position() + 4);
        ArrayList arrayList = new ArrayList();
        while (byteBufferOrder.hasRemaining()) {
            if (byteBufferOrder.remaining() < 32) {
                throw new rpc("Truncated element header: need 32 bytes, got " + byteBufferOrder.remaining() + '.', null);
            }
            byte[] bArr2 = new byte[24];
            byteBufferOrder.get(bArr2);
            long j2 = ((long) byteBufferOrder.getInt()) & 4294967295L;
            long j3 = byteBufferOrder.getInt();
            int i3 = (int) (255 & j3);
            long j4 = j3 & 4294967040L;
            char c3 = c2;
            if (j4 != 0) {
                se8 se8Var2 = se8.WARN;
                j = 0;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                    StringBuilder sb = new StringBuilder("RC element reserved bits non-zero (0x");
                    jn4.y(16);
                    String string2 = Long.toString(j4, 16);
                    string2.getClass();
                    sb.append(string2);
                    sb.append("); ignoring unknown reserved bits.");
                    Log.w(strL, sb.toString());
                }
            } else {
                j = 0;
            }
            if (j2 < j || j2 > byteBufferOrder.remaining()) {
                StringBuilder sbU = bjb.u(j2, "Declared element size ", " exceeds remaining ");
                sbU.append(byteBufferOrder.remaining());
                sbU.append(" bytes.");
                throw new rpc(sbU.toString(), null);
            }
            int iPosition = byteBufferOrder.position() + ((int) j2);
            ByteBuffer byteBufferDuplicate = byteBufferOrder.duplicate();
            byteBufferDuplicate.limit(iPosition);
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferDuplicate.slice().asReadOnlyBuffer();
            byteBufferOrder.position(iPosition);
            byteBufferAsReadOnlyBuffer2.getClass();
            int iPosition2 = byteBufferOrder.position() % 8;
            if (iPosition2 != 0) {
                int i4 = 8 - iPosition2;
                if (i4 > byteBufferOrder.remaining()) {
                    byteBufferOrder.position(byteBufferOrder.limit());
                } else {
                    byteBufferOrder.position(byteBufferOrder.position() + i4);
                }
            }
            arrayList.add(new vpc(bArr2, byteBufferAsReadOnlyBuffer2, i3));
            c2 = c3;
        }
        if (arrayList.isEmpty()) {
            throw new rpc("Missing config element (element 0).", null);
        }
        return new qpc(((vpc) ql2.K0(arrayList)).b(), ql2.G0(arrayList, 1));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    public static final void e(String str, String str2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        f0d f0dVarW;
        hvb hvbVar;
        uu5Var.k0(263600044);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            String str3 = null;
            if (z || objT == a13.a) {
                if (str != null) {
                    gu3 gu3Var = gu3.a;
                    ea8 ea8VarF = gu3.F(str);
                    if (ea8VarF != null) {
                        objT = x7g.e(ea8VarF, "yMMMM");
                    } else {
                        objT = null;
                    }
                } else {
                    objT = null;
                }
                uu5Var.t0(objT);
            }
            String str4 = (String) objT;
            if (str2 != null && !xcg.X0(str2)) {
                str3 = str2;
            }
            if (str4 == null && str3 == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    hvbVar = new hvb(str, str2, sr9Var, i, (byte) 1);
                }
            } else {
                dq4.a(sr9Var, new ee0(12.0f, true, new ds()), new ee0(4.0f, true, new ds()), null, 0, 0, ul8.N(752665511, new kvb(str4, str3, b2), uu5Var), uu5Var, ((i2 >> 6) & 14) | 1573296, 56);
            }
            f0dVarW.d = hvbVar;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            hvbVar = new hvb(str, str2, sr9Var, i, (byte) 0);
            f0dVarW.d = hvbVar;
        }
    }

    public static final long e0(long j, long j2) {
        return kg5.a(a0(j2) + a0(j), b0(j2) + b0(j));
    }

    public static final void f(boolean z, boolean z2, wt7 wt7Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1865092779);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.e(wt7Var.ordinal()) ? 256 : 128) | (uu5Var.e(i1gVar.ordinal()) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(-1558180668, new g3c(z2, z, wt7Var, i1gVar, gt5Var, et5Var, (byte) 1), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(z, z2, wt7Var, i1gVar, gt5Var, et5Var, et5Var2, i);
        }
    }

    public static final String f0(String str) {
        if (str != null) {
            return "https://image.tmdb.org/t/p/w154".concat(str);
        }
        return null;
    }

    public static final void g(List list, z78 z78Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        list.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1190510109);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(z78Var.ordinal()) ? 32 : 16) | (uu5Var.e(i1gVar.ordinal()) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(-499218902, new e3c(list, z78Var, i1gVar, gt5Var, et5Var, (byte) 1), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) list, (Object) z78Var, (Object) i1gVar, (Object) gt5Var, (Object) et5Var, (Object) et5Var2, i, (byte) 15);
        }
    }

    public static final d9d g0(ml7 ml7Var, wt5 wt5Var, uu5 uu5Var) {
        ml7Var.getClass();
        wt5Var.getClass();
        uu5Var.i0(1209098259);
        s1b s1bVar = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
        uu5Var.i0(-1246997158);
        boolean zG = uu5Var.g(ml7Var);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = new n8d(ml7Var, (byte) 1);
            uu5Var.t0(objT);
        }
        uu5Var.r(false);
        grd grdVarQ = fcb.Q(ml7Var, (et5) objT, uu5Var);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        float fY0 = w04Var.y0(48.0f);
        Object objT2 = uu5Var.T();
        if (objT2 == obj) {
            Object y13Var = new y13(jn4.B(uu5Var));
            uu5Var.t0(y13Var);
            objT2 = y13Var;
        }
        hc3 hc3Var = ((y13) objT2).q;
        e4a e4aVarN = tl8.N(wt5Var, uu5Var);
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        s sVar = new s(w04Var.y0(leg.U(s1bVar, eh7Var)), w04Var.y0(leg.T(s1bVar, eh7Var)), w04Var.y0(0.0f), w04Var.y0(0.0f));
        uu5Var.i0(-1246964004);
        boolean zG2 = uu5Var.g(hc3Var) | uu5Var.g(ml7Var) | uu5Var.d(48.0f) | uu5Var.g(s1bVar) | uu5Var.g(grdVarQ);
        Object objT3 = uu5Var.T();
        if (zG2 || objT3 == obj) {
            grdVarQ.getClass();
            eh7Var.getClass();
            Object d9dVar = new d9d(new z8a(ml7Var, (byte) 4), hc3Var, e4aVarN, fY0, sVar, grdVarQ, dqd.q, eh7Var, null, 768);
            uu5Var.t0(d9dVar);
            objT3 = d9dVar;
        }
        d9d d9dVar2 = (d9d) objT3;
        uu5Var.r(false);
        uu5Var.r(false);
        return d9dVar2;
    }

    public static final void h(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(2135205012);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9Var2 = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var2, 1.0f), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.6666667f, ttf.t(sr9Var2, 72.0f), false))));
            sr9 sr9VarH0 = leg.H0(new xj7(1.0f, true), 0.0f, 4.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarF = ttf.f(sr9Var2, 1.0f);
            xhd xhdVarA2 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            fk2.s(4.0f, ttf.h(ttf.t(sr9Var2, 80.0f), 14.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.t(sr9Var2, 40.0f), 14.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            fk2.s(4.0f, ttf.h(ttf.f(sr9Var2, 0.75f), 20.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.f(sr9Var2, 1.0f), 14.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.f(sr9Var2, 0.8f), 14.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 22);
        }
    }

    public static final String h0(List list, uu5 uu5Var, int i) {
        String strE0;
        list.getClass();
        String str = (i & 1) != 0 ? " · " : "  ·  ";
        uu5Var.i0(1331644540);
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rkd rkdVar = (rkd) it.next();
            rkdVar.getClass();
            if (rkdVar instanceof pkd) {
                uu5Var.i0(1355384389);
                uu5Var.r(false);
                strE0 = ((pkd) rkdVar).a;
            } else if (rkdVar instanceof qkd) {
                uu5Var.i0(1355385688);
                strE0 = ual.e0(R.string.smart_list_runtime_chip, new Object[]{((qkd) rkdVar).a}, uu5Var);
                uu5Var.r(false);
            } else {
                if (!(rkdVar instanceof okd)) {
                    throw q8k.g(1355383211, uu5Var, false);
                }
                uu5Var.i0(1355388603);
                strE0 = ual.e0(R.string.saved_filter_networks_chip, new Object[]{Integer.valueOf(((okd) rkdVar).a)}, uu5Var);
                uu5Var.r(false);
            }
            arrayList.add(strE0);
        }
        uu5Var.r(false);
        return ql2.R0(arrayList, str, null, null, null, 62);
    }

    public static final void i(s4c s4cVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(536891430);
        int i2 = (uu5Var.e(s4cVar == null ? -1 : s4cVar.ordinal()) ? 4 : 2) | i | 48;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            u(0, uu5Var, null);
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(728447525);
                for (int i3 = 0; i3 < 5; i3++) {
                    h(0, uu5Var, null);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw q8k.g(1963159172, uu5Var, false);
                }
                uu5Var.i0(1963164742);
                o(0, 0, uu5Var, null);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l9c(s4cVar, sr9Var, i, b2);
        }
    }

    public static final int i0(d0e d0eVar, h0e h0eVar) {
        int i;
        if (h0eVar != null) {
            Integer num = h0eVar.h;
            return num != null ? num.intValue() : h0eVar.c;
        }
        Integer numValueOf = d0eVar.e;
        if (numValueOf == null) {
            List list = d0eVar.g;
            numValueOf = null;
            if (list != null) {
                if (list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        ea8 ea8Var = ((nx4) it.next()).c;
                        if (ea8Var != null && ea8Var.compareTo(gu3.N()) <= 0 && (i = i + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                }
                numValueOf = Integer.valueOf(i);
            }
            if (numValueOf == null) {
                return 0;
            }
        }
        return numValueOf.intValue();
    }

    public static final void j(s4c s4cVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(899982343);
        int i2 = (uu5Var.e(s4cVar == null ? -1 : s4cVar.ordinal()) ? 4 : 2) | i | 48;
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            u(0, uu5Var, null);
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(-713406172);
                for (int i3 = 0; i3 < 5; i3++) {
                    h(0, uu5Var, null);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw q8k.g(392627109, uu5Var, false);
                }
                uu5Var.i0(392632679);
                o(0, 0, uu5Var, null);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l9c(s4cVar, sr9Var, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    public static final zzd j0(d0e d0eVar, h0e h0eVar) {
        Integer num;
        Integer num2;
        int i;
        int iIntValue;
        if (h0eVar != null) {
            int i2 = h0eVar.c;
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                num = d0eVar.e;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    num2 = d0eVar.b;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        i = 0;
                    }
                }
            }
            i = iIntValue;
        } else {
            num = d0eVar.e;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                num2 = d0eVar.b;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    i = 0;
                }
            }
            i = iIntValue;
        }
        int i3 = h0eVar != null ? h0eVar.b : 0;
        boolean z = h0eVar != null && h0eVar.d;
        boolean z2 = h0eVar != null && h0eVar.a();
        jsh jshVar = jsh.q;
        if (h0eVar != null && !h0eVar.d) {
            if (h0eVar.a()) {
                jshVar = jsh.v;
            } else if (h0eVar.b > 0) {
                jshVar = jsh.u;
            }
        }
        return new zzd(i, i3, z, z2, jshVar);
    }

    public static whb k() {
        x4.b();
        x4.b();
        whb whbVar = new whb();
        whbVar.a = rg.a;
        x4.b();
        whbVar.a = sg.a;
        return whbVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    public static final int k0(v2 v2Var, tdb tdbVar, boolean z) {
        int iI0;
        v2Var.getClass();
        tdbVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : v2Var) {
            d0e d0eVar = (d0e) obj;
            if (z || d0eVar.a > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            d0e d0eVar2 = (d0e) obj2;
            h0e h0eVar = (h0e) tdbVar.get(Integer.valueOf(d0eVar2.a));
            if (h0eVar == null || !h0eVar.d) {
                iI0 = i0(d0eVar2, h0eVar) - (h0eVar != null ? h0eVar.b : 0);
                if (iI0 < 0) {
                    iI0 = 0;
                }
            } else {
                iI0 = 0;
            }
            i += iI0;
        }
        return i;
    }

    public static final void l(String str, String str2, gvb gvbVar, String str3, String str4, sr9 sr9Var, String str5, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i, int i2) {
        String str6;
        int i3;
        cz2 cz2Var3;
        int i4;
        sr9 sr9Var2;
        cz2 cz2Var4;
        uu5 uu5Var2;
        cz2 cz2Var5;
        e00 e00Var;
        qg1 qg1Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        za7 za7Var;
        za7 za7Var2;
        pr9 pr9Var;
        boolean z;
        pr9 pr9Var2;
        sr9 sr9VarJ0;
        boolean z2;
        String str7 = str3;
        String str8 = str4;
        qg1 qg1Var2 = xe8.E;
        str.getClass();
        uu5Var.k0(2072557804);
        int i5 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.g(gvbVar) ? 256 : 128) | (uu5Var.g(str7) ? 2048 : 1024) | (uu5Var.g(str8) ? 16384 : 8192);
        int i6 = 196608 | i5;
        int i7 = i2 & 64;
        if (i7 != 0) {
            i3 = i5 | 1769472;
            str6 = str5;
        } else {
            str6 = str5;
            i3 = i6 | (uu5Var.g(str6) ? 1048576 : 524288);
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        int i8 = i2 & 256;
        if (i8 != 0) {
            i4 = i3 | 100663296;
            cz2Var3 = cz2Var2;
        } else {
            cz2Var3 = cz2Var2;
            i4 = i3 | (uu5Var.i(cz2Var3) ? 67108864 : 33554432);
        }
        int i9 = i4;
        if (uu5Var.Y(i9 & 1, (i9 & 38347923) != 38347922)) {
            if (i7 != 0) {
                str6 = null;
            }
            cz2 cz2Var6 = i8 == 0 ? cz2Var3 : null;
            pr9 pr9Var3 = pr9.q;
            sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var3, 1.0f), 16.0f, 0.0f, 16.0f, 12.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ1);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var3 = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var, bo2VarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var, sr9VarF0);
            boolean z4 = str2 == null || xcg.X0(str2);
            cz2 cz2VarN = ul8.N(870565370, new df2(str, (byte) 12), uu5Var);
            if (z4 || cz2Var6 == null) {
                cz2 cz2Var7 = cz2Var6;
                uu5Var2 = uu5Var;
                cz2Var5 = cz2Var7;
                e00Var = e00Var6;
                qg1Var = qg1Var2;
                e00Var2 = e00Var7;
                e00Var3 = e00Var5;
                e00Var4 = e00Var8;
                uu5Var2.i0(347882524);
                xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var3);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var = za7Var3;
                    uu5Var2.l(za7Var);
                } else {
                    za7Var = za7Var3;
                    uu5Var2.w0();
                }
                tl8.P(e00Var3, uu5Var2, xhdVarA);
                tl8.P(e00Var, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                cz2VarN.g(bvc.h(uu5Var2, sr9VarF1, e00Var4, 1.0f, false), uu5Var2, 48);
                if (z4) {
                    uu5Var2.i0(-642642026);
                    if (cz2Var == null) {
                        uu5Var2.i0(1552933675);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-642642026);
                        fk2.t((i9 >> 21) & 14, cz2Var, uu5Var2, false);
                    }
                } else {
                    uu5Var2.i0(1552941364);
                }
                uu5Var2.r(false);
                uu5Var2.r(true);
                if (!z4 || cz2Var5 == null) {
                    za7Var2 = za7Var;
                    pr9Var = pr9Var3;
                    z = false;
                    uu5Var2.i0(348410764);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(348254121);
                    za7Var2 = za7Var;
                    pr9Var = pr9Var3;
                    sr9 sr9VarB = ttf.b(leg.J0(pr9Var3, 0.0f, 4.0f, 0.0f, 0.0f, 13), 0.0f, 32.0f, 1);
                    wa9 wa9VarC = tn1.c(xe8.x, false);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarB);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var2);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var3, uu5Var2, wa9VarC);
                    tl8.P(e00Var, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    z = false;
                    bjb.v((i9 >> 24) & 14, cz2Var5, uu5Var2, true, false);
                }
                uu5Var2.r(z);
            } else {
                uu5Var.i0(347661246);
                cz2Var5 = cz2Var6;
                e00Var3 = e00Var5;
                dq4.a(null, new ee0(8.0f, true, new ds()), null, qg1Var2, 0, 0, ul8.N(41033526, new k08((Object) cz2VarN, (Object) cz2Var6, (byte) 16), uu5Var), uu5Var, 1575984, 53);
                qg1Var = qg1Var2;
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                e00Var4 = e00Var8;
                e00Var = e00Var6;
                e00Var2 = e00Var7;
                pr9Var = pr9Var3;
                za7Var2 = za7Var3;
            }
            if (z4) {
                uu5Var2.i0(349248012);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(348469602);
                sr9 sr9VarB2 = ttf.b(pr9Var, 0.0f, 32.0f, 1);
                xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var2, 54);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarB2);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var3, uu5Var2, xhdVarA2);
                tl8.P(e00Var, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF3);
                zk4 zk4Var = sl8.a;
                uu5 uu5Var3 = uu5Var2;
                r4h.b("@" + str2, new xj7(1.0f, false), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var3, 0, 24960, 110584);
                uu5Var2 = uu5Var3;
                if (cz2Var == null) {
                    uu5Var2.i0(1839916697);
                    z2 = false;
                    uu5Var2.r(false);
                } else {
                    z2 = false;
                    uu5Var2.i0(613541480);
                    fk2.t((i9 >> 21) & 14, cz2Var, uu5Var2, false);
                }
                uu5Var2.r(true);
                uu5Var2.r(z2);
            }
            if (str6 == 0 || xcg.X0(str6)) {
                str6 = str6;
                pr9Var2 = pr9Var;
                uu5Var2.i0(349533708);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(349303719);
                zk4 zk4Var2 = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var2)).b.k;
                long j = ((pl8) uu5Var2.k(zk4Var2)).a.o;
                pr9 pr9Var4 = pr9Var;
                pr9Var2 = pr9Var4;
                uu5 uu5Var4 = uu5Var2;
                String str9 = str6;
                r4h.b(str9, leg.J0(pr9Var4, 0.0f, 6.0f, 0.0f, 0.0f, 13), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var4, ((i9 >> 18) & 14) | 48, 0, 131064);
                str6 = str9;
                uu5Var2 = uu5Var4;
                uu5Var2.r(false);
            }
            if (gvbVar != null) {
                uu5Var2.i0(349593569);
                dq4.a(null, new ee0(16.0f, true, new ds()), null, qg1Var, 0, 0, ul8.N(1209169885, new t6((Object) gvbVar, (byte) 26), uu5Var2), uu5Var, 1575984, 53);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                sr9VarJ0 = pr9Var2;
            } else {
                uu5Var2.i0(350557452);
                uu5Var2.r(false);
                sr9VarJ0 = leg.J0(pr9Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13);
            }
            str7 = str3;
            str8 = str4;
            e(str7, str8, sr9VarJ0, uu5Var2, (i9 >> 9) & 126);
            uu5Var2.r(true);
            cz2Var4 = cz2Var5;
            sr9Var2 = pr9Var2;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            cz2Var4 = cz2Var3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jvb(str, str2, gvbVar, str7, str8, sr9Var2, str6, cz2Var, cz2Var4, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    public static final int l0(List list, tdb tdbVar, boolean z, Integer num, boolean z2) {
        List listQ1;
        int size;
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            d0e d0eVar = (d0e) obj;
            if (z || d0eVar.a > 0) {
                arrayListW.add(obj);
            }
        }
        int size2 = arrayListW.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayListW.get(i2);
            i2++;
            d0e d0eVar2 = (d0e) obj2;
            h0e h0eVar = (h0e) tdbVar.get(Integer.valueOf(d0eVar2.a));
            if (h0eVar == null || !h0eVar.d) {
                int iI0 = i0(d0eVar2, h0eVar);
                int i3 = iI0 - (h0eVar != null ? h0eVar.b : 0);
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 == 0) {
                    size = 0;
                } else {
                    List list2 = d0eVar2.g;
                    if (list2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list2) {
                            ea8 ea8Var = ((nx4) obj3).c;
                            if (ea8Var != null && ea8Var.compareTo(gu3.N()) <= 0) {
                                arrayList.add(obj3);
                            }
                        }
                        listQ1 = ql2.n1(arrayList, new fvc((byte) 19));
                    } else {
                        listQ1 = null;
                    }
                    if (!z2) {
                        listQ1 = listQ1 != null ? ql2.q1(listQ1, iI0) : null;
                    }
                    List listR1 = listQ1 != null ? ql2.r1(i3, listQ1) : null;
                    if (listR1 == null) {
                        listR1 = mp4.q;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = listR1.iterator();
                    while (it.hasNext()) {
                        Integer num2 = ((nx4) it.next()).g;
                        if (num2 == null || num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            arrayList2.add(num2);
                        }
                    }
                    size = ((i3 - arrayList2.size()) * (num != null ? num.intValue() : 45)) + ql2.p1(arrayList2);
                }
            } else {
                size = 0;
            }
            i += size;
        }
        return i;
    }

    public static final void m(final sr9 sr9Var, final opd opdVar, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        int i2;
        uu5Var.k0(-1288752178);
        byte b2 = 2;
        int i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i | 16;
        final byte b3 = 0;
        final byte b4 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                uu5Var2 = uu5Var;
                opdVar = (opd) d26.R(r1d.a(opd.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var2);
                i2 = i3 & (-113);
            } else {
                uu5Var.b0();
                i2 = i3 & (-113);
                uu5Var2 = uu5Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(opdVar.b, uu5Var2);
            Object[] objArr = new Object[0];
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new ngb((byte) 23);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var2, 48);
            jpd jpdVar = ((lpd) e4aVarB.getValue()).a;
            if (jpdVar == null) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5(sr9Var, opdVar, i, b3) { // from class: byb
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ sr9 t;
                        public final /* synthetic */ opd u;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = this.q;
                            woi woiVar = woi.a;
                            opd opdVar2 = this.u;
                            sr9 sr9Var2 = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b5) {
                                case 0:
                                    p7b.m(sr9Var2, opdVar2, uu5Var3, nal.K(1));
                                    break;
                                default:
                                    p7b.m(sr9Var2, opdVar2, uu5Var3, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                boolean zG = uu5Var2.g(e4aVar);
                Object objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new zxb(e4aVar, b4);
                    uu5Var2.t0(objT2);
                }
                n7b.E(jpdVar, (et5) objT2, sr9Var, uu5Var2, (i2 << 6) & 896);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    uu5Var2.i0(-503046750);
                    boolean zG2 = uu5Var2.g(e4aVar);
                    Object objT3 = uu5Var2.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new zxb(e4aVar, b2);
                        uu5Var2.t0(objT3);
                    }
                    q7b.v(jpdVar, (et5) objT3, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-502967948);
                    uu5Var2.r(false);
                }
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            ut5Var = new ut5(sr9Var, opdVar, i, b4) { // from class: byb
                public final /* synthetic */ byte q;
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ opd u;

                {
                    this.q = b4;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = this.q;
                    woi woiVar = woi.a;
                    opd opdVar2 = this.u;
                    sr9 sr9Var2 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b5) {
                        case 0:
                            p7b.m(sr9Var2, opdVar2, uu5Var3, nal.K(1));
                            break;
                        default:
                            p7b.m(sr9Var2, opdVar2, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int m0(tdb tdbVar) {
        tdbVar.getClass();
        Iterator it = ((l2) tdbVar).d().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((h0e) it.next()).i;
        }
        return i;
    }

    public static final void n(m9c m9cVar, i1g i1gVar, List list, th9 th9Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        m9cVar.getClass();
        i1gVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(316791574);
        int i2 = i | (uu5Var.e(m9cVar.ordinal()) ? 4 : 2) | (uu5Var.e(i1gVar.ordinal()) ? 32 : 16) | (uu5Var.g(list) ? 256 : 128) | (uu5Var.e(th9Var.ordinal()) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(697409519, new c3c(list, th9Var, m9cVar, i1gVar, gt5Var, et5Var, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(m9cVar, i1gVar, list, th9Var, gt5Var, et5Var, et5Var2, i);
        }
    }

    public static final void n0(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void o(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        int i3;
        sr9 sr9Var2;
        uu5Var.k0(-1327684706);
        int i4 = i2 | 54;
        byte b2 = 2;
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            sr9Var2 = pr9.q;
            dq4.a(leg.H0(ttf.f(sr9Var2, 1.0f), 16.0f, 0.0f, 2), new ee0(12.0f, true, new ds()), new ee0(12.0f, true, new ds()), null, 3, 0, ul8.N(-1063488935, new np6((byte) 11), uu5Var), uu5Var, 1597872, 40);
            i3 = 6;
        } else {
            uu5Var.b0();
            i3 = i;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o01(b2, i3, i2, sr9Var2);
        }
    }

    public static final void o0(String str) {
        throw new IllegalStateException(str);
    }

    public static final void p(ued uedVar, di0 di0Var, uu5 uu5Var, int i) {
        int i2;
        di0Var.getClass();
        uu5Var.k0(1246740314);
        byte b2 = 2;
        byte b3 = 4;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(di0Var) ? 32 : 16;
        }
        byte b4 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new ei0(di0Var, b4);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            boolean z2 = i3 == 32;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new ei0(di0Var, b2);
                uu5Var.t0(objT2);
            }
            vwg.a(uedVar, null, gt5Var, (gt5) objT2, uu5Var, i2 & 14);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new le1(uedVar, di0Var, i, b3);
        }
    }

    public static final void p0(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void q(qk7 qk7Var, d9d d9dVar, String str, sr9 sr9Var, boolean z, sr9 sr9Var2, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        pr9 pr9Var;
        int i3;
        sr9 sl7Var;
        boolean z2;
        sr9 sr9Var3;
        sr9 sr9VarZ;
        boolean z3;
        sr9 sr9Var4;
        sr9 sr9Var5;
        qk7Var.getClass();
        d9dVar.getClass();
        uu5Var.k0(-952947733);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qk7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(d9dVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(str) ? 256 : 128;
        }
        int i4 = i2 | 27648;
        if ((196608 & i) == 0) {
            i4 = 93184 | i2;
        }
        if ((1572864 & i) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && uu5Var.G()) {
            uu5Var.b0();
            sr9Var4 = sr9Var;
            z3 = z;
            sr9Var5 = sr9Var2;
        } else {
            uu5Var.d0();
            int i5 = i & 1;
            pr9 pr9Var2 = pr9.q;
            byte b2 = 1;
            if (i5 == 0 || uu5Var.D()) {
                pr9Var = pr9Var2;
                i3 = i4 & (-458753);
                sl7Var = new sl7(ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5));
                z2 = true;
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                sl7Var = sr9Var2;
                i3 = i4 & (-458753);
                pr9Var = pr9Var2;
                z2 = z;
            }
            uu5Var.s();
            m14 m14VarA = gzf.a(new i8d(str, d9dVar, b2));
            boolean zBooleanValue = ((Boolean) m14VarA.getValue()).booleanValue();
            jy1 jy1Var = a13.a;
            byte b3 = 0;
            if (zBooleanValue) {
                uu5Var.i0(-16669332);
                sr9 sr9VarO0 = bn1.o0(pr9Var, 1.0f);
                uu5Var.i0(-1663103542);
                boolean z4 = (i3 & 112) == 32;
                Object objT = uu5Var.T();
                if (z4 || objT == jy1Var) {
                    objT = new b9d(d9dVar, b3);
                    uu5Var.t0(objT);
                }
                uu5Var.r(false);
                sr9VarZ = ick.Z(sr9VarO0, (gt5) objT);
                uu5Var.r(false);
            } else {
                pr9 pr9Var3 = pr9Var;
                if (str.equals(d9dVar.s.getValue())) {
                    uu5Var.i0(-16414264);
                    sr9 sr9VarO1 = bn1.o0(pr9Var3, 1.0f);
                    uu5Var.i0(-1663095314);
                    boolean z5 = (i3 & 112) == 32;
                    Object objT2 = uu5Var.T();
                    if (z5 || objT2 == jy1Var) {
                        objT2 = new b9d(d9dVar, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    uu5Var.r(false);
                    sr9VarZ = ick.Z(sr9VarO1, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-16142952);
                    uu5Var.r(false);
                    sr9VarZ = sl7Var;
                }
            }
            n7b.z(d9dVar, str, sr9Var3.K(sr9VarZ), z2, ((Boolean) m14VarA.getValue()).booleanValue(), cz2Var, uu5Var, (i3 >> 3) & 466046);
            z3 = z2;
            sr9Var4 = sr9Var3;
            sr9Var5 = sl7Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a9d(qk7Var, d9dVar, str, sr9Var4, z3, sr9Var5, cz2Var, i, (byte) 0);
        }
    }

    public static final void q0(String str) {
        throw new NoSuchElementException(str);
    }

    public static final void r(qh9 qh9Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, wv0 wv0Var, uu5 uu5Var, int i) {
        qh9Var.getClass();
        Integer num = qh9Var.d;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-819879907);
        int i2 = i | (uu5Var.i(qh9Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = qh9Var.b == wh9.t;
            String str = (String) qh9Var.j.get(zs6.v);
            byte b2 = 10;
            String strValueOf = null;
            ksd ksdVar = new ksd(qh9Var.a, str != null ? edg.G0(10, str) : null, qh9Var.c, qh9Var.f, qh9Var.e, qh9Var.h);
            if (!z) {
                String strR0 = ql2.R0(ze0.M0(new String[]{qh9Var.o, num != null ? String.valueOf(num.intValue()) : null}), " · ", null, null, null, 62);
                if (strR0.length() != 0) {
                    strValueOf = strR0;
                }
            } else if (num != null) {
                strValueOf = String.valueOf(num.intValue());
            }
            yg7.j(ksdVar, strValueOf, et5Var, sr9Var, et5Var2, false, null, z, wv0Var, true, ul8.N(-1872800419, new c11(b2, ual.d0(z ? R.string.search_suggestion_icon_movie : R.string.search_suggestion_icon_show, uu5Var), z), uu5Var), false, null, uu5Var, ((i2 << 3) & 896) | 805306368 | (i2 & 7168) | ((i2 << 6) & 57344) | ((i2 << 12) & 234881024), 6, 6240);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) qh9Var, (Object) et5Var, (qt5) et5Var2, sr9Var, (Object) wv0Var, i, (byte) 8);
        }
    }

    public static final long r0(float f2, long j) {
        return kg5.a(a0(j) * f2, b0(j) * f2);
    }

    /* JADX WARN: Failed to calculate best type for var: r11v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v25 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r41v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r41v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r41v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r41v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void s(defpackage.sr9 r28, defpackage.cz2 r29, defpackage.cz2 r30, defpackage.cz2 r31, defpackage.cz2 r32, int r33, long r34, long r36, defpackage.e9k r38, defpackage.cz2 r39, defpackage.uu5 r40, int r41, int r42) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p7b.s(sr9, cz2, cz2, cz2, cz2, int, long, long, e9k, cz2, uu5, int, int):void");
    }

    public static final dm s0(xbb xbbVar) {
        kcb kcbVar;
        xbbVar.getClass();
        int i = xbbVar.q;
        wbb wbbVar = xbbVar.t;
        wbbVar.getClass();
        int i2 = lcb.a[wbbVar.ordinal()];
        if (i2 == 1) {
            kcbVar = kcb.DAY;
        } else if (i2 == 2) {
            kcbVar = kcb.WEEK;
        } else if (i2 == 3) {
            kcbVar = kcb.MONTH;
        } else if (i2 == 4) {
            kcbVar = kcb.YEAR;
        } else {
            if (i2 != 5) {
                qp3.c();
                return null;
            }
            kcbVar = kcb.UNKNOWN;
        }
        kcbVar.getClass();
        dm dmVar = new dm();
        dmVar.a = i;
        dmVar.b = kcbVar;
        return dmVar;
    }

    public static final void t(final int i, final cz2 cz2Var, final cz2 cz2Var2, final cz2 cz2Var3, final cz2 cz2Var4, final e9k e9kVar, final cz2 cz2Var5, uu5 uu5Var, int i2) {
        Object obj;
        int i3;
        uu5Var.k0(-280287501);
        int i4 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.i(cz2Var) ? 32 : 16) | (uu5Var.i(cz2Var2) ? 256 : 128) | (uu5Var.i(cz2Var3) ? 2048 : 1024) | (uu5Var.i(cz2Var4) ? 16384 : 8192) | (uu5Var.g(e9kVar) ? 131072 : 65536) | (uu5Var.i(cz2Var5) ? 1048576 : 524288);
        if (uu5Var.Y(i4 & 1, (599187 & i4) != 599186)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new tnd();
                uu5Var.t0(objT);
            }
            final tnd tndVar = (tnd) objT;
            boolean z = ((i4 & 458752) == 131072) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((i4 & 14) == 4) | ((3670016 & i4) == 1048576) | ((i4 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                i3 = 0;
                obj = new ut5() { // from class: rnd
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        Object obj4;
                        int i5;
                        Object obj5;
                        Object obj6;
                        wpc wpcVar;
                        Object obj7;
                        Integer numValueOf;
                        final int iIntValue;
                        int iN0;
                        int iC;
                        Object obj8;
                        Object obj9;
                        int iN1;
                        int iN2;
                        final xdg xdgVar = (xdg) obj2;
                        g63 g63Var = (g63) obj3;
                        int iH = g63.h(g63Var.a);
                        int iG = g63.g(g63Var.a);
                        long jA = g63.a(g63Var.a, 0, 0, 0, 0, 10);
                        eh7 layoutDirection = xdgVar.getLayoutDirection();
                        final e9k e9kVar2 = e9kVar;
                        int iD = e9kVar2.d(xdgVar, layoutDirection);
                        int iB = e9kVar2.b(xdgVar, xdgVar.getLayoutDirection());
                        int iC2 = e9kVar2.c(xdgVar);
                        List listJ = xdgVar.J(cz2Var, und.q);
                        ArrayList arrayList = new ArrayList(listJ.size());
                        int size = listJ.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            arrayList.add(((sa9) listJ.get(i6)).I(jA));
                        }
                        int i7 = 1;
                        if (!arrayList.isEmpty()) {
                            obj4 = arrayList.get(0);
                            int i8 = ((lib) obj4).t;
                            int size2 = arrayList.size() - 1;
                            i5 = 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj10 = arrayList.get(i7);
                                    int i9 = ((lib) obj10).t;
                                    if (i8 < i9) {
                                        i8 = i9;
                                        obj4 = obj10;
                                    }
                                    if (i7 == size2) {
                                        break;
                                    }
                                    i7++;
                                }
                            }
                        } else {
                            i5 = 1;
                            obj4 = null;
                        }
                        lib libVar = (lib) obj4;
                        int i10 = libVar != null ? libVar.t : 0;
                        List listJ2 = xdgVar.J(cz2Var3, und.u);
                        final ArrayList arrayList2 = new ArrayList(listJ2.size());
                        int size3 = listJ2.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            int i12 = iB;
                            arrayList2.add(((sa9) listJ2.get(i11)).I(h63.i((-iD) - i12, -iC2, jA)));
                            i11++;
                            iH = iH;
                            iB = i12;
                            iG = iG;
                            arrayList = arrayList;
                        }
                        int i13 = iB;
                        final int i14 = iH;
                        final int i15 = iG;
                        final ArrayList arrayList3 = arrayList;
                        if (arrayList2.isEmpty()) {
                            obj5 = null;
                        } else {
                            obj5 = arrayList2.get(0);
                            int i16 = ((lib) obj5).t;
                            int size4 = arrayList2.size() - 1;
                            if (i5 <= size4) {
                                Object obj11 = obj5;
                                int i17 = i16;
                                int i18 = 1;
                                while (true) {
                                    Object obj12 = arrayList2.get(i18);
                                    int i19 = ((lib) obj12).t;
                                    if (i17 < i19) {
                                        obj11 = obj12;
                                        i17 = i19;
                                    }
                                    if (i18 == size4) {
                                        break;
                                    }
                                    i18++;
                                }
                                obj5 = obj11;
                            }
                        }
                        lib libVar2 = (lib) obj5;
                        int i20 = libVar2 != null ? libVar2.t : 0;
                        if (arrayList2.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList2.get(0);
                            int i21 = ((lib) obj6).q;
                            int size5 = arrayList2.size() - 1;
                            if (1 <= size5) {
                                Object obj13 = obj6;
                                int i22 = i21;
                                int i23 = 1;
                                while (true) {
                                    Object obj14 = arrayList2.get(i23);
                                    int i24 = ((lib) obj14).q;
                                    if (i22 < i24) {
                                        obj13 = obj14;
                                        i22 = i24;
                                    }
                                    if (i23 == size5) {
                                        break;
                                    }
                                    i23++;
                                }
                                obj6 = obj13;
                            }
                        }
                        lib libVar3 = (lib) obj6;
                        int i25 = libVar3 != null ? libVar3.q : 0;
                        List listJ3 = xdgVar.J(cz2Var4, und.v);
                        final ArrayList arrayList4 = new ArrayList(listJ3.size());
                        int size6 = listJ3.size();
                        int i26 = 0;
                        while (i26 < size6) {
                            int i27 = i20;
                            int i28 = iD;
                            lib libVarI = ((sa9) listJ3.get(i26)).I(h63.i((-iD) - i13, -iC2, jA));
                            if (libVarI.t == 0 || libVarI.q == 0) {
                                libVarI = null;
                            }
                            if (libVarI != null) {
                                arrayList4.add(libVarI);
                            }
                            i26++;
                            i20 = i27;
                            iD = i28;
                        }
                        int i29 = iD;
                        int i30 = i20;
                        boolean zIsEmpty = arrayList4.isEmpty();
                        byte b2 = i;
                        if (zIsEmpty) {
                            wpcVar = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i31 = ((lib) obj8).q;
                                int size7 = arrayList4.size() - 1;
                                if (1 <= size7) {
                                    Object obj15 = obj8;
                                    int i32 = i31;
                                    int i33 = 1;
                                    while (true) {
                                        Object obj16 = arrayList4.get(i33);
                                        int i34 = ((lib) obj16).q;
                                        if (i32 < i34) {
                                            i32 = i34;
                                            obj15 = obj16;
                                        }
                                        if (i33 == size7) {
                                            break;
                                        }
                                        i33++;
                                    }
                                    obj8 = obj15;
                                }
                            }
                            obj8.getClass();
                            int i35 = ((lib) obj8).q;
                            if (arrayList4.isEmpty()) {
                                obj9 = null;
                            } else {
                                obj9 = arrayList4.get(0);
                                int i36 = ((lib) obj9).t;
                                int size8 = arrayList4.size() - 1;
                                if (1 <= size8) {
                                    Object obj17 = obj9;
                                    int i37 = i36;
                                    int i38 = 1;
                                    while (true) {
                                        Object obj18 = arrayList4.get(i38);
                                        int i39 = ((lib) obj18).t;
                                        if (i37 < i39) {
                                            i37 = i39;
                                            obj17 = obj18;
                                        }
                                        if (i38 == size8) {
                                            break;
                                        }
                                        i38++;
                                    }
                                    obj9 = obj17;
                                }
                            }
                            obj9.getClass();
                            int i40 = ((lib) obj9).t;
                            eh7 eh7Var = eh7.q;
                            if (b2 == 0) {
                                if (xdgVar.getLayoutDirection() == eh7Var) {
                                    iN1 = xdgVar.N0(16.0f);
                                    iN2 = iN1 + i29;
                                } else {
                                    iN2 = ((i14 - xdgVar.N0(16.0f)) - i35) - i13;
                                }
                            } else if (b2 != 2 && b2 != 3) {
                                iN2 = (((i14 - i35) + i29) - i13) / 2;
                            } else if (xdgVar.getLayoutDirection() == eh7Var) {
                                iN2 = ((i14 - xdgVar.N0(16.0f)) - i35) - i13;
                            } else {
                                iN1 = xdgVar.N0(16.0f);
                                iN2 = iN1 + i29;
                            }
                            wpcVar = new wpc(iN2, i40, (byte) 1);
                        }
                        List listJ4 = xdgVar.J(cz2Var5, und.w);
                        final ArrayList arrayList5 = new ArrayList(listJ4.size());
                        int size9 = listJ4.size();
                        for (int i41 = 0; i41 < size9; i41++) {
                            arrayList5.add(((sa9) listJ4.get(i41)).I(jA));
                        }
                        if (arrayList5.isEmpty()) {
                            obj7 = null;
                        } else {
                            obj7 = arrayList5.get(0);
                            int i42 = ((lib) obj7).t;
                            int size10 = arrayList5.size() - 1;
                            if (1 <= size10) {
                                Object obj19 = obj7;
                                int i43 = 1;
                                while (true) {
                                    Object obj20 = arrayList5.get(i43);
                                    Object obj21 = obj19;
                                    int i44 = ((lib) obj20).t;
                                    if (i42 < i44) {
                                        i42 = i44;
                                        obj19 = obj20;
                                    } else {
                                        obj19 = obj21;
                                    }
                                    if (i43 == size10) {
                                        break;
                                    }
                                    i43++;
                                }
                                obj7 = obj19;
                            }
                        }
                        lib libVar4 = (lib) obj7;
                        final Integer numValueOf2 = libVar4 != null ? Integer.valueOf(libVar4.t) : null;
                        if (wpcVar != null) {
                            int i45 = wpcVar.u;
                            if (numValueOf2 == null || b2 == 3) {
                                iN0 = xdgVar.N0(16.0f) + i45;
                                iC = e9kVar2.c(xdgVar);
                            } else {
                                iN0 = numValueOf2.intValue() + i45;
                                iC = xdgVar.N0(16.0f);
                            }
                            numValueOf = Integer.valueOf(iC + iN0);
                        } else {
                            numValueOf = null;
                        }
                        if (i30 != 0) {
                            iIntValue = i30 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : e9kVar2.c(xdgVar));
                        } else {
                            iIntValue = 0;
                        }
                        c37 c37Var = new c37(e9kVar2, xdgVar);
                        final Integer num = numValueOf;
                        s1b s1bVar = new s1b(leg.U(c37Var, xdgVar.getLayoutDirection()), arrayList3.isEmpty() ? c37Var.d() : xdgVar.h0(i10), leg.T(c37Var, xdgVar.getLayoutDirection()), numValueOf2 != null ? xdgVar.h0(numValueOf2.intValue()) : c37Var.a());
                        tnd tndVar2 = tndVar;
                        tndVar2.a.setValue(s1bVar);
                        List listJ5 = xdgVar.J(new cz2(-278021671, true, new jja(cz2Var2, tndVar2, (byte) 24)), und.t);
                        final ArrayList arrayList6 = new ArrayList(listJ5.size());
                        int size11 = listJ5.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            arrayList6.add(((sa9) listJ5.get(i46)).I(jA));
                        }
                        final int i47 = i25;
                        final wpc wpcVar2 = wpcVar;
                        return xdgVar.a0(i14, i15, np4.q, new gt5() { // from class: snd
                            @Override // defpackage.gt5
                            public final Object j(Object obj22) {
                                int i48;
                                kib kibVar = (kib) obj22;
                                ArrayList arrayList7 = arrayList3;
                                int size12 = arrayList7.size();
                                for (int i49 = 0; i49 < size12; i49++) {
                                    kibVar.g((lib) arrayList7.get(i49), 0, 0, 1.0f);
                                }
                                ArrayList arrayList8 = arrayList6;
                                int size13 = arrayList8.size();
                                for (int i50 = 0; i50 < size13; i50++) {
                                    kibVar.g((lib) arrayList8.get(i50), 0, 0, 0.0f);
                                }
                                ArrayList arrayList9 = arrayList2;
                                int size14 = arrayList9.size();
                                int i51 = 0;
                                while (true) {
                                    i48 = i15;
                                    if (i51 >= size14) {
                                        break;
                                    }
                                    lib libVar5 = (lib) arrayList9.get(i51);
                                    int i52 = i14 - i47;
                                    xdg xdgVar2 = xdgVar;
                                    eh7 layoutDirection2 = xdgVar2.getLayoutDirection();
                                    e9k e9kVar3 = e9kVar2;
                                    kibVar.g(libVar5, ((e9kVar3.d(xdgVar2, layoutDirection2) + i52) - e9kVar3.b(xdgVar2, xdgVar2.getLayoutDirection())) / 2, i48 - iIntValue, 2.0f);
                                    i51++;
                                }
                                wpc wpcVar3 = wpcVar2;
                                if (wpcVar3 != null) {
                                    ArrayList arrayList10 = arrayList4;
                                    int size15 = arrayList10.size();
                                    for (int i53 = 0; i53 < size15; i53++) {
                                        lib libVar6 = (lib) arrayList10.get(i53);
                                        int i54 = wpcVar3.t;
                                        Integer num2 = num;
                                        num2.getClass();
                                        kibVar.g(libVar6, i54, i48 - num2.intValue(), 4.0f);
                                    }
                                }
                                ArrayList arrayList11 = arrayList5;
                                int size16 = arrayList11.size();
                                for (int i55 = 0; i55 < size16; i55++) {
                                    lib libVar7 = (lib) arrayList11.get(i55);
                                    Integer num3 = numValueOf2;
                                    kibVar.g(libVar7, 0, i48 - (num3 != null ? num3.intValue() : 0), 3.0f);
                                }
                                return woi.a;
                            }
                        });
                    }
                };
                uu5Var.t0(obj);
            } else {
                obj = objT2;
                i3 = 0;
            }
            v7h.G(null, (ut5) obj, uu5Var, i3, 1);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pnd(i, cz2Var, cz2Var2, cz2Var3, cz2Var4, e9kVar, cz2Var5, i2);
        }
    }

    public static final LinkedHashMap t0(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Collection collectionValues = ((j33) entry.getValue()).q.values();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                String str = ((q4d) it.next()).a;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            linkedHashMap2.put(key, arrayList);
        }
        return linkedHashMap2;
    }

    public static final void u(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(264251972);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            fk2.s(4.0f, ttf.h(ttf.t(pr9Var, 120.0f), 20.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.t(pr9Var, 20.0f), 20.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 23);
        }
    }

    public static final void v(wv0 wv0Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        wv0Var.getClass();
        uu5Var.k0(-1141524819);
        int i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i | 48;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strM = cg5.m(e77.n(wv0Var, uu5Var), ", ", ual.d0(R.string.vip, uu5Var));
            h3b h3bVarO = ck7.O(e77.o(wv0Var).d, 0, uu5Var);
            sr9Var2 = pr9.q;
            dq4.d(h3bVarO, strM, ual.d(b3.h(4.5f, 4.5f, 4.5f, 4.5f, ttf.p(sr9Var2, 18.0f)), 1.5f, -2879517873930240L, new z3g(4.5f, 4.5f, 4.5f, 4.5f)), null, s73.a, 0.0f, null, uu5Var, 24584, 104);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new n01(wv0Var, sr9Var2, i, b2);
        }
    }

    public static final void w(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        int i3;
        sr9 sr9Var2;
        uu5Var.k0(198949889);
        int i4 = i2 | 54;
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            sr9Var2 = pr9.q;
            dq4.a(leg.H0(ttf.f(sr9Var2, 1.0f), 16.0f, 0.0f, 2), new ee0(12.0f, true, new ds()), new ee0(12.0f, true, new ds()), null, 3, 0, ul8.N(2039428412, new np6((byte) 12), uu5Var), uu5Var, 1597872, 40);
            i3 = 6;
        } else {
            uu5Var.b0();
            i3 = i;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o01((byte) 3, i3, i2, sr9Var2);
        }
    }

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
    public static final void x(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(-1808369777);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 10.0f);
            xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(10.0f, 10.0f, 10.0f, 10.0f, d26.f(0.6666667f, ttf.t(pr9Var, 80.0f), false))));
            aid aidVar = aid.a;
            sr9 sr9VarB = aidVar.b(1.0f, pr9Var, true);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarB);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA2 = uhd.a(xe8Var, qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            fk2.s(4.0f, ttf.h(ttf.f(aidVar.b(1.0f, pr9Var, false), 0.6f), 20.0f), uu5Var, uu5Var, 0);
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            fk2.s(4.0f, ttf.h(ttf.t(pr9Var, 50.0f), 14.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA3 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA3);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(aidVar.b(1.0f, pr9Var, true), 38.0f))));
            tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(18.0f, 18.0f, 18.0f, 18.0f, ttf.h(ttf.t(pr9Var, 36.0f), 36.0f))));
            uu5Var.r(true);
            fk2.s(2.0f, ttf.h(cg5.d(pr9Var, 2.0f, uu5Var, pr9Var, 1.0f), 4.0f), uu5Var, uu5Var, 0);
            fk2.s(4.0f, ttf.h(ttf.t(pr9Var, 120.0f), 12.0f), uu5Var, uu5Var, 0);
            uu5Var.r(true);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 21);
        }
    }

    public static final void y(s4c s4cVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1043794851);
        byte b2 = 2;
        int i2 = (uu5Var.e(s4cVar == null ? -1 : s4cVar.ordinal()) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            u(0, uu5Var, null);
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(1277489378);
                for (int i3 = 0; i3 < 5; i3++) {
                    h(0, uu5Var, null);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw q8k.g(1426680871, uu5Var, false);
                }
                uu5Var.i0(1426686441);
                o(0, 0, uu5Var, null);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l9c(s4cVar, sr9Var, i, b2);
        }
    }

    public static final void z(s4c s4cVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1011119640);
        int i2 = (uu5Var.e(s4cVar == null ? -1 : s4cVar.ordinal()) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            u(0, uu5Var, null);
            D(48, uu5Var, null);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u(0, uu5Var, null);
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(-1005294236);
                for (int i3 = 0; i3 < 4; i3++) {
                    x(0, uu5Var, null);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw q8k.g(383211369, uu5Var, false);
                }
                uu5Var.i0(383216908);
                w(0, 0, uu5Var, null);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l9c(s4cVar, sr9Var, i, (byte) 3);
        }
    }
}
