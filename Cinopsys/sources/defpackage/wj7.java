package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wj7 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;

    public static Bundle A(Notification notification) {
        return notification.extras;
    }

    public static final Object B(sa9 sa9Var) {
        Object objO = sa9Var.O();
        jh7 jh7Var = objO instanceof jh7 ? (jh7) objO : null;
        if (jh7Var != null) {
            return jh7Var.G;
        }
        return null;
    }

    public static final jw6 C() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.LibraryAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(4.0f, 6.0f);
        q6bVar.h(2.0f, 6.0f);
        q6bVar.o(14.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.o(-2.0f);
        q6bVar.h(4.0f, 20.0f);
        tb2.y(q6bVar, 4.0f, 6.0f, 20.0f, 2.0f);
        q6bVar.h(8.0f, 2.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(12.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(12.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.h(22.0f, 4.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVar, 20.0f, 16.0f, 8.0f, 16.0f);
        tb2.C(q6bVar, 8.0f, 4.0f, 12.0f, 12.0f);
        cg5.B(q6bVar, 13.0f, 14.0f, 2.0f, -3.0f);
        q6bVar.g(3.0f);
        q6bVar.h(18.0f, 9.0f);
        q6bVar.g(-3.0f);
        q6bVar.h(15.0f, 6.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(3.0f);
        q6bVar.g(-3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(3.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 D() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.LiveTv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(21.0f, 6.0f);
        q6bVar.g(-7.59f);
        q6bVar.i(3.29f, -3.29f);
        q6bVar.h(16.0f, 2.0f);
        q6bVar.i(-4.0f, 4.0f);
        q6bVar.i(-4.0f, -4.0f);
        q6bVar.i(-0.71f, 0.71f);
        q6bVar.h(10.59f, 6.0f);
        q6bVar.h(3.0f, 6.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
        q6bVar.o(12.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(18.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.h(23.0f, 8.0f);
        q6bVar.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVar, 21.0f, 20.0f, 3.0f, 20.0f);
        tb2.C(q6bVar, 3.0f, 8.0f, 18.0f, 12.0f);
        q6bVar.j(9.0f, 10.0f);
        q6bVar.o(8.0f);
        q6bVar.i(7.0f, -4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 E() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.LocalFireDepartment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(12.0f, 12.9f));
        arrayList.add(new e7b(-2.13f, 2.09f));
        arrayList.add(new u6b(9.31f, 15.55f, 9.0f, 16.28f, 9.0f, 17.06f));
        arrayList.add(new u6b(9.0f, 18.68f, 10.35f, 20.0f, 12.0f, 20.0f));
        arrayList.add(new h7b(3.0f, -1.32f, 3.0f, -2.94f));
        arrayList.add(new c7b(0.0f, -0.78f, -0.31f, -1.52f, -0.87f, -2.07f));
        arrayList.add(new w6b(12.0f, 12.9f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(16.0f, 6.0f, -0.44f, 0.55f);
        q6bVarJ.d(14.38f, 8.02f, 12.0f, 7.19f, 12.0f, 5.3f);
        q6bVarJ.n(2.0f);
        q6bVarJ.e(0.0f, 0.0f, -8.0f, 4.0f, -8.0f, 11.0f);
        q6bVarJ.e(0.0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f);
        q6bVarJ.d(7.33f, 19.07f, 7.0f, 18.1f, 7.0f, 17.06f);
        q6bVarJ.e(0.0f, -1.32f, 0.52f, -2.56f, 1.47f, -3.5f);
        q6bVarJ.h(12.0f, 10.1f);
        q6bVarJ.i(3.53f, 3.47f);
        q6bVarJ.e(0.95f, 0.93f, 1.47f, 2.17f, 1.47f, 3.5f);
        q6bVarJ.e(0.0f, 1.02f, -0.31f, 1.96f, -0.85f, 2.75f);
        q6bVarJ.e(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f);
        q6bVarJ.d(20.52f, 10.97f, 18.79f, 7.62f, 16.0f, 6.0f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar2);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 F() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 8.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 10.0f);
        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 16.0f);
        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 G() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(18.0f, 4.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.g(-3.0f);
        q6bVar.i(-2.0f, -4.0f);
        q6bVar.g(-2.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.g(-3.0f);
        q6bVar.i(-2.0f, -4.0f);
        q6bVar.f(8.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.f(7.0f);
        q6bVar.h(5.0f, 4.0f);
        q6bVar.f(4.0f);
        q6bVar.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVar.h(2.0f, 18.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(16.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(4.0f);
        q6bVar.g(-4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final String H(pz7 pz7Var) {
        pz7Var.getClass();
        return pz7Var.b + "_" + pz7Var.a;
    }

    public static final boolean I(dl7 dl7Var, int i) {
        return i <= dl7Var.f() && dl7Var.c() <= i;
    }

    public static final boolean J(tp3 tp3Var, int i, int i2) {
        if (i <= i2 || !tp3Var.g) {
            return tp3Var.f && !tp3Var.h.contains(Integer.valueOf(i));
        }
        return false;
    }

    public static final boolean K(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        return !gu3.s(str) && str.length() >= 16;
    }

    public static final String L(String str, uu5 uu5Var) {
        str.getClass();
        return ual.d0(str.equals("followed") ? R.string.followed_list_locked_vip : R.string.followed_list_locked, uu5Var);
    }

    public static int M(rd0 rd0Var, od0 od0Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.t, kca.t, (byte) 2);
        long jB = h63.b(0, i, 0, 0, 13);
        return rd0Var.a.G0(new qd0(od0Var, od0Var.getLayoutDirection()), fx3Var, jB).a();
    }

    public static int N(oh7 oh7Var, og8 og8Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.t, kca.t, (byte) 2);
        long jB = h63.b(0, i, 0, 0, 13);
        return oh7Var.a.c(new k77(og8Var, og8Var.getLayoutDirection()), fx3Var, jB).a();
    }

    public static int O(sd0 sd0Var, od0 od0Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.t, kca.q, (byte) 2);
        long jB = h63.b(0, 0, 0, i, 7);
        return sd0Var.a.G0(new qd0(od0Var, od0Var.getLayoutDirection()), fx3Var, jB).b();
    }

    public static int P(ph7 ph7Var, og8 og8Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.t, kca.q, (byte) 2);
        long jB = h63.b(0, 0, 0, i, 7);
        return ph7Var.a.c(new k77(og8Var, og8Var.getLayoutDirection()), fx3Var, jB).b();
    }

    public static int Q(rd0 rd0Var, od0 od0Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.q, kca.t, (byte) 2);
        long jB = h63.b(0, i, 0, 0, 13);
        return rd0Var.a.G0(new qd0(od0Var, od0Var.getLayoutDirection()), fx3Var, jB).a();
    }

    public static int R(oh7 oh7Var, og8 og8Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.q, kca.t, (byte) 2);
        long jB = h63.b(0, i, 0, 0, 13);
        return oh7Var.a.c(new k77(og8Var, og8Var.getLayoutDirection()), fx3Var, jB).a();
    }

    public static int S(sd0 sd0Var, od0 od0Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.q, kca.q, (byte) 2);
        long jB = h63.b(0, 0, 0, i, 7);
        return sd0Var.a.G0(new qd0(od0Var, od0Var.getLayoutDirection()), fx3Var, jB).b();
    }

    public static int T(ph7 ph7Var, og8 og8Var, sa9 sa9Var, int i) {
        fx3 fx3Var = new fx3(sa9Var, jca.q, kca.q, (byte) 2);
        long jB = h63.b(0, 0, 0, i, 7);
        return ph7Var.a.c(new k77(og8Var, og8Var.getLayoutDirection()), fx3Var, jB).b();
    }

    public static final esf U(k3b k3bVar) {
        Object obj = k3bVar.q;
        esf esfVar = new esf((fgc) obj);
        esfVar.d0((fgc) obj, k3bVar.t);
        return esfVar;
    }

    public static qh9 V(vjh vjhVar) {
        int i = vjhVar.a;
        String strValueOf = String.valueOf(i);
        wh9 wh9Var = wh9.t;
        String str = vjhVar.c;
        String str2 = vjhVar.g;
        Integer numL0 = l0(str2);
        String str3 = vjhVar.e;
        if (str3 == null || xcg.X0(str3)) {
            str3 = null;
        }
        String str4 = vjhVar.k;
        String strConcat = str4 != null ? "https://image.tmdb.org/t/p/w500".concat(str4) : null;
        String str5 = vjhVar.l;
        String strConcat2 = str5 != null ? "https://image.tmdb.org/t/p/w780".concat(str5) : null;
        Double d2 = vjhVar.h;
        if (d2 == null || d2.doubleValue() <= 0.0d) {
            d2 = null;
        }
        zi8 zi8Var = new zi8();
        zi8Var.put(zs6.v, String.valueOf(i));
        String str6 = vjhVar.b;
        if (str6 != null) {
            if (xcg.X0(str6)) {
                str6 = null;
            }
            if (str6 != null) {
                zi8Var.put(zs6.u, str6);
            }
        }
        zi8 zi8VarB = zi8Var.b();
        Integer num = vjhVar.f;
        String str7 = (str2 == null || xcg.X0(str2)) ? null : str2;
        Iterable iterable = vjhVar.j;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((lih) it.next()).b);
        }
        return new qh9(strValueOf, wh9Var, str, numL0, str3, strConcat, strConcat2, d2, false, zi8VarB, num, null, str7, arrayList, null, vjhVar.n, null, 83968);
    }

    public static qh9 W(yjh yjhVar, Map map) {
        yjhVar.getClass();
        String str = yjhVar.g;
        map.getClass();
        int i = yjhVar.a;
        String strValueOf = String.valueOf(i);
        wh9 wh9Var = wh9.t;
        String str2 = yjhVar.b;
        if (str2 == null && (str2 = yjhVar.c) == null) {
            str2 = "";
        }
        String str3 = str2;
        Integer numL0 = l0(str);
        String str4 = yjhVar.d;
        if (str4 == null || xcg.X0(str4)) {
            str4 = null;
        }
        String str5 = yjhVar.e;
        String strConcat = str5 != null ? "https://image.tmdb.org/t/p/w500".concat(str5) : null;
        String str6 = yjhVar.f;
        String strConcat2 = str6 != null ? "https://image.tmdb.org/t/p/w780".concat(str6) : null;
        Double d2 = yjhVar.h;
        if (d2 == null || d2.doubleValue() <= 0.0d) {
            d2 = null;
        }
        Map mapSingletonMap = Collections.singletonMap(zs6.v, String.valueOf(i));
        mapSingletonMap.getClass();
        String str7 = (str == null || xcg.X0(str)) ? null : str;
        List list = yjhVar.i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str8 = (String) map.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (str8 != null) {
                arrayList.add(str8);
            }
        }
        return new qh9(strValueOf, wh9Var, str3, numL0, str4, strConcat, strConcat2, d2, false, mapSingletonMap, null, null, str7, arrayList, null, null, null, 117760);
    }

    public static final String X(byte[] bArr) {
        byte[] bArrDigest = new dh8().digest(bArr);
        bArrDigest[6] = (byte) ((bArrDigest[6] & 15) | 48);
        bArrDigest[8] = (byte) ((bArrDigest[8] & 63) | 128);
        return s06.R(bArrDigest).toString();
    }

    public static final vx5 Y(vx5 vx5Var, float f2) {
        m1b m1bVarK0 = k0(f2);
        return vx5Var.d(new o1b(m1bVarK0, m1bVarK0, m1bVarK0, m1bVarK0));
    }

    public static final vx5 Z(vx5 vx5Var, float f2, float f3) {
        return vx5Var.d(new o1b(k0(f2), k0(f3), k0(f2), k0(f3)));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[LOOP:0: B:21:0x0056->B:23:0x005c, LOOP_END] */
    public static final void a(ce9 ce9Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        ArrayList arrayList;
        Iterator<E> it;
        Object obj;
        uu5Var.k0(2116704417);
        int i2 = i | (uu5Var.i(ce9Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String str = ce9Var.b;
            v2 v2Var = ce9Var.h;
            boolean zG = uu5Var.g(v2Var);
            Object objT = uu5Var.T();
            if (zG) {
                arrayList = new ArrayList(rl2.t0(v2Var, 10));
                it = v2Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(new rqb(null, null, (String) it.next(), null));
                }
                uu5Var.t0(arrayList);
                obj = arrayList;
            } else {
                obj = objT;
                if (objT == a13.a) {
                    arrayList = new ArrayList(rl2.t0(v2Var, 10));
                    it = v2Var.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new rqb(null, null, (String) it.next(), null));
                    }
                    uu5Var.t0(arrayList);
                    obj = arrayList;
                }
            }
            yg7.e((i2 & 112) | 392, 8, et5Var, null, uu5Var, new qw7(str, (List) obj, ce9Var.g, null, ez1.H(ce9Var.e, 0, uu5Var), null, null, 0, null, null, 2004), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) ce9Var, (Object) et5Var, (Object) sr9Var, i, (byte) 0);
        }
    }

    public static vx5 a0(vx5 vx5Var, float f2) {
        return vx5Var.d(new o1b(k0(0.0f), k0(f2), k0(0.0f), k0(0.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static final void b(int i, uu5 uu5Var) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(-892412344);
        boolean z = true;
        boolean z2 = 0;
        if (uu5Var.Y(i & 1, i != 0)) {
            float f2 = 12.0f;
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(-1987555333);
            int i2 = 0;
            while (i2 < 2) {
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, z2);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, bo2VarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                sr9 sr9VarH = b3.h(f2, f2, f2, f2, d26.f(1.0f, ttf.t(pr9Var, 160.0f), z2));
                egc egcVar = sl8.a;
                long jC = wl2.c(0.5f, ((pl8) uu5Var.k(egcVar)).a.r);
                dl6 dl6Var = qt.e;
                tn1.a(z2, uu5Var, v76.w(sr9VarH, jC, dl6Var));
                ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
                tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 100.0f), 14.0f), khd.b(4.0f)), wl2.c(0.5f, ((pl8) uu5Var.k(egcVar)).a.r), dl6Var));
                ayc.k(uu5Var, ttf.h(pr9Var, 2.0f));
                tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 50.0f), 12.0f), khd.b(4.0f)), wl2.c(0.5f, ((pl8) uu5Var.k(egcVar)).a.r), dl6Var));
                z = true;
                uu5Var.r(true);
                i2++;
                f2 = 12.0f;
                z2 = 0;
            }
            uu5Var.r(z2);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 11);
        }
    }

    public static final String b0(String str, List list, u47 u47Var) {
        str.getClass();
        list.getClass();
        u47Var.getClass();
        return str.substring(((u47) list.get(u47Var.q)).q, ((u47) list.get(u47Var.t)).t + 1);
    }

    public static final void c(final v2 v2Var, final boolean z, final ut5 ut5Var, uu5 uu5Var, final int i) {
        f0d f0dVarW;
        ut5 ut5Var2;
        v2Var.getClass();
        ut5Var.getClass();
        uu5Var.k0(1509959439);
        int i2 = (uu5Var.i(v2Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(ut5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (z || !v2Var.isEmpty()) {
                jz1.e("collections", ual.d0(R.string.detail_in_lists, uu5Var), null, Integer.valueOf(v2Var.b()), null, ul8.N(707690796, new qd9(z, v2Var, ut5Var), uu5Var), uu5Var, 196614, 20);
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var2 = new ut5(v2Var, z, ut5Var, i, b2) { // from class: pd9
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ v2 t;
                    public final /* synthetic */ boolean u;
                    public final /* synthetic */ ut5 v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        ut5 ut5Var3 = this.v;
                        boolean z2 = this.u;
                        v2 v2Var2 = this.t;
                        uu5 uu5Var2 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                wj7.c(v2Var2, z2, ut5Var3, uu5Var2, nal.K(1));
                                break;
                            default:
                                wj7.c(v2Var2, z2, ut5Var3, uu5Var2, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var2;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var2 = new ut5(v2Var, z, ut5Var, i, b3) { // from class: pd9
                public final /* synthetic */ byte q;
                public final /* synthetic */ v2 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ ut5 v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    ut5 ut5Var3 = this.v;
                    boolean z2 = this.u;
                    v2 v2Var2 = this.t;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            wj7.c(v2Var2, z2, ut5Var3, uu5Var2, nal.K(1));
                            break;
                        default:
                            wj7.c(v2Var2, z2, ut5Var3, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var2;
        }
    }

    public static Bitmap c0(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static final void d(ArrayList arrayList, et5 et5Var, List list, uu5 uu5Var, int i, int i2) {
        int i3;
        Object obj = list;
        et5Var.getClass();
        uu5Var.k0(939196537);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(arrayList) : uu5Var.i(arrayList) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                obj = mp4.q;
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1257256238, new qa0((Object) arrayList, obj, uu5Var.k(st.b), (byte) 12), uu5Var), uu5Var, ((i3 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        Object obj2 = obj;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0((byte) 3, i, i2, (Object) arrayList, (Object) et5Var, obj2);
        }
    }

    public static final r14 d0(do7 do7Var, uu5 uu5Var) {
        w04 w04Var = (w04) uu5Var.k(x13.e);
        uu5Var.i0(251178634);
        WeakHashMap weakHashMap = mak.w;
        float fY0 = w04Var.y0(nal.c(e9e.j(uu5Var).f, uu5Var).d() + 56.0f + 0.0f);
        byte b2 = 0;
        uu5Var.r(false);
        float fY1 = w04Var.y0(48.0f);
        float fY2 = w04Var.y0(16.0f);
        boolean zG = uu5Var.g(do7Var) | uu5Var.d(fY1);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = new kd9(do7Var, fY1, b2);
            uu5Var.t0(objT);
        }
        et5 et5Var = (et5) objT;
        float fY3 = w04Var.y0(24.0f);
        boolean zD = uu5Var.d(fY0) | uu5Var.g(et5Var) | uu5Var.d(fY3);
        Object objT2 = uu5Var.T();
        if (zD || objT2 == obj) {
            objT2 = new pa1(fY0, et5Var, fY3);
            uu5Var.t0(objT2);
        }
        et5 et5Var2 = (et5) objT2;
        Object objT3 = uu5Var.T();
        if (objT3 == obj) {
            objT3 = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT3);
        }
        e4a e4aVar = (e4a) objT3;
        boolean zG2 = uu5Var.g(et5Var) | uu5Var.d(fY0) | uu5Var.d(fY2);
        Object objT4 = uu5Var.T();
        if (zG2 || objT4 == obj) {
            Object sd9Var = new sd9(et5Var, e4aVar, fY0, fY2, null);
            uu5Var.t0(sd9Var);
            objT4 = sd9Var;
        }
        jn4.h((ut5) objT4, uu5Var, do7Var);
        float fY4 = w04Var.y0(96.0f);
        Object objT5 = uu5Var.T();
        if (objT5 == obj) {
            objT5 = gzf.a(new od9(do7Var, fY0, fY4, b2));
            uu5Var.t0(objT5);
        }
        return new r14((d5g) objT5, e4aVar, et5Var2);
    }

    public static final void e(final rt6 rt6Var, final int i, long j, final oie oieVar, final int i2, final int i3, uu5 uu5Var, final int i4) {
        final long j2 = j;
        uu5Var.k0(552093208);
        int i5 = i4 | (uu5Var.g(rt6Var) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.g(oieVar) ? 2048 : 1024) | (uu5Var.e(i2) ? 16384 : 8192) | (uu5Var.e(i3) ? 131072 : 65536);
        if (uu5Var.Y(i5 & 1, (74899 & i5) != 74898)) {
            pr9 pr9Var = pr9.q;
            float f2 = i;
            float f3 = 1.0f;
            dq4.e(rt6Var, ttf.h(ttf.f(pr9Var, 1.0f), f2), null, s73.a, null, uu5Var, (i5 & 14) | 24624, 232);
            int i6 = i2 - 90;
            if (i6 < 0) {
                i6 = 0;
            }
            float f4 = i6 / f2;
            float f5 = i3 - i2;
            float f6 = ((0.25f * f5) + i2) / f2;
            k3b[] k3bVarArr = new k3b[7];
            int i7 = 0;
            for (int i8 = 7; i7 < i8; i8 = 7) {
                float f7 = i7 / 6.0f;
                Float fValueOf = Float.valueOf(((f6 - f4) * f7) + f4);
                long j3 = oieVar.a;
                float f8 = oieVar.b;
                ded dedVar = ch2.a;
                k3bVarArr[i7] = new k3b(fValueOf, new wl2(wl2.c(f8 * (3.0f - (f7 * 2.0f)) * f7 * f7, j3)));
                i7++;
                f3 = 1.0f;
            }
            float f9 = f3;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, f9), f2);
            q6b q6bVar = new q6b(2);
            q6bVar.b(k3bVarArr);
            q6bVar.a(new k3b(Float.valueOf(f9), new wl2(wl2.c(oieVar.b, oieVar.a))));
            ArrayList arrayList = q6bVar.a;
            tn1.a(0, uu5Var, v76.v(sr9VarH, pp6.B((k3b[]) arrayList.toArray(new k3b[arrayList.size()])), null, 6));
            j2 = j;
            tn1.a(0, uu5Var, v76.v(ttf.h(ttf.f(pr9Var, 1.0f), i + 3), ch2.n((i3 - (f5 * 0.35f)) / f2, j2), null, 6));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i, j2, oieVar, i2, i3, i4) { // from class: pf8
                public final /* synthetic */ int t;
                public final /* synthetic */ long u;
                public final /* synthetic */ oie v;
                public final /* synthetic */ int w;
                public final /* synthetic */ int x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    wj7.e(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void e0(xv xvVar) {
        xvVar.a.reset();
        xvVar.e(3);
    }

    public static final void f(fp7 fp7Var, final cp7 cp7Var, final sr9 sr9Var, final s1b s1bVar, final vw3 vw3Var, final boolean z, final vu vuVar, final float f2, final float f3, final ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        fp7 fp7Var2;
        Object xo7Var;
        boolean z2;
        fp7 fp7Var3;
        sr9 sr9VarC0;
        uu5Var.k0(2048737930);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(fp7Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.e(0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(cp7Var) : uu5Var.i(cp7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.g(s1bVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.h(false) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.g(vw3Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.h(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.g(vuVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.d(f2) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.d(f3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(ix3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i6 = i5 & 14;
            int i7 = ((i4 >> 3) & 112) | i6;
            e4a e4aVarN = tl8.N(gt5Var, uu5Var);
            int i8 = i4;
            boolean z3 = (((i7 & 14) ^ 6) > 4 && uu5Var.g(fp7Var)) || (i7 & 6) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z3 || objT == obj) {
                xe8 xe8Var = xe8.W;
                ss5 ss5Var = new ss5(e4aVarN, (byte) 10);
                fsc fscVar = gzf.a;
                objT = new on7(new m14(new ik5(new m14(ss5Var, xe8Var), fp7Var, (byte) 14), xe8Var), d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                uu5Var.t0(objT);
            }
            fd7 fd7Var = (fd7) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            f56 f56Var = (f56) uu5Var.k(x13.d);
            boolean z4 = (i6 == 4) | ((i8 & 112) == 32);
            Object objT3 = uu5Var.T();
            if (z4 || objT3 == obj) {
                syf syfVarR = xw2.r();
                gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    iv ivVar = fp7Var.t;
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    syf syfVarR2 = xw2.r();
                    gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                    syf syfVarU2 = xw2.u(syfVarR2);
                    try {
                        ym7 ym7Var = fp7Var.n;
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        objT3 = new lo7(ix3Var, ivVar, new ro7(fp7Var, (byte) 0), ym7Var, new ro7(fp7Var, (byte) 1));
                        uu5Var.t0(objT3);
                    } catch (Throwable th) {
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    throw th2;
                }
            }
            lo7 lo7Var = (lo7) objT3;
            int i9 = i5 >> 6;
            int i10 = i5 >> 12;
            int i11 = (i9 & 896) | i6 | (i9 & 7168) | ((i5 << 9) & 57344) | (i10 & 458752) | ((i8 << 18) & 3670016) | ((i5 << 18) & 234881024);
            boolean zG = ((((i11 & 14) ^ 6) > 4 && uu5Var.g(fp7Var)) || (i11 & 6) == 4) | uu5Var.g(fd7Var) | ((((i11 & 896) ^ 384) > 256 && uu5Var.g(s1bVar)) || (i11 & 384) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && uu5Var.h(false)) || (i11 & 3072) == 2048) | ((((i11 & 57344) ^ 24576) > 16384 && uu5Var.e(0)) || (i11 & 24576) == 16384) | ((((i11 & 458752) ^ 196608) > 131072 && uu5Var.d(f2)) || (i11 & 196608) == 131072) | ((((i11 & 3670016) ^ 1572864) > 1048576 && uu5Var.d(f3)) || (i11 & 1572864) == 1048576) | ((((i11 & 234881024) ^ 100663296) > 67108864 && uu5Var.g(cp7Var)) || (i11 & 100663296) == 67108864) | uu5Var.g(f56Var) | uu5Var.g(lo7Var);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj) {
                z2 = false;
                fp7Var3 = fp7Var;
                xo7Var = new xo7(fp7Var3, cp7Var, fd7Var, s1bVar, f2, hc3Var, f56Var, lo7Var);
                uu5Var.t0(xo7Var);
            } else {
                z2 = false;
                xo7Var = objT4;
                fp7Var3 = fp7Var;
            }
            nm7 nm7Var = (nm7) xo7Var;
            int i12 = i6 | (i10 & 112);
            boolean z5 = (((((i12 & 14) ^ 6) <= 4 || !uu5Var.g(fp7Var3)) && (i12 & 6) != 4) ? z2 : true) | (((((i12 & 112) ^ 48) <= 32 || !uu5Var.h(z2)) && (i12 & 48) != 32) ? z2 : true);
            Object objT5 = uu5Var.T();
            if (z5 || objT5 == obj) {
                objT5 = new bp7(fp7Var3);
                uu5Var.t0(objT5);
            }
            bp7 bp7Var = (bp7) objT5;
            dsa dsaVar = dsa.q;
            if (z) {
                uu5Var.i0(-1825692350);
                boolean z6 = (((i6 ^ 6) <= 4 || !uu5Var.g(fp7Var3)) && (i5 & 6) != 4) ? z2 : true;
                Object objT6 = uu5Var.T();
                if (z6 || objT6 == obj) {
                    objT6 = new ko7(fp7Var3);
                    uu5Var.t0(objT6);
                }
                sr9VarC0 = s06.c0((ko7) objT6, fp7Var3.j, dsaVar);
                uu5Var.r(z2);
            } else {
                uu5Var.i0(-1825387496);
                uu5Var.r(z2);
                sr9VarC0 = pr9.q;
            }
            fp7Var2 = fp7Var3;
            bki.b(fd7Var, i53.B(rn3.V(rn3.F(sr9Var.K(fp7Var3.h).K(fp7Var3.i), fd7Var, bp7Var, dsaVar, z).K(sr9VarC0), fp7Var3, dsaVar, vuVar, z, vw3Var, fp7Var3.p, null), fp7Var2.r), fp7Var2.n, nm7Var, uu5Var, 0);
        } else {
            fp7Var2 = fp7Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final fp7 fp7Var4 = fp7Var2;
            f0dVarW.d = new ut5() { // from class: so7
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    wj7.f(fp7Var4, cp7Var, sr9Var, s1bVar, vw3Var, z, vuVar, f2, f3, ix3Var, gt5Var, (uu5) obj2, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static qh9 f0(cnh cnhVar) {
        bkh bkhVar;
        int i = cnhVar.a;
        String strValueOf = String.valueOf(i);
        wh9 wh9Var = wh9.u;
        String str = cnhVar.b;
        String str2 = cnhVar.g;
        Integer numL0 = l0(str2);
        String str3 = cnhVar.e;
        String str4 = null;
        if (str3 == null || xcg.X0(str3)) {
            str3 = null;
        }
        String str5 = cnhVar.l;
        String strConcat = str5 != null ? "https://image.tmdb.org/t/p/w500".concat(str5) : null;
        String str6 = cnhVar.m;
        String strConcat2 = str6 != null ? "https://image.tmdb.org/t/p/w780".concat(str6) : null;
        Double d2 = cnhVar.i;
        if (d2 == null || d2.doubleValue() <= 0.0d) {
            d2 = null;
        }
        Map mapSingletonMap = Collections.singletonMap(zs6.v, String.valueOf(i));
        mapSingletonMap.getClass();
        List list = cnhVar.f;
        Integer num = list != null ? (Integer) ql2.M0(list) : null;
        String str7 = (str2 == null || xcg.X0(str2)) ? null : str2;
        Iterable iterable = cnhVar.k;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((lih) it.next()).b);
        }
        List list2 = cnhVar.p;
        if (list2 != null && (bkhVar = (bkh) ql2.M0(list2)) != null) {
            str4 = bkhVar.b;
        }
        return new qh9(strValueOf, wh9Var, str, numL0, str3, strConcat, strConcat2, d2, false, mapSingletonMap, num, null, str7, arrayList, str4, cnhVar.o, cnhVar.r, 2048);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x018a  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void g(String str, int i, et5 et5Var, sr9 sr9Var, boolean z, boolean z2, String str2, uu5 uu5Var, int i2, int i3) {
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        String str3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str4;
        sr9 sr9Var2;
        f0d f0dVarW;
        int i7;
        pr9 pr9Var;
        boolean z9;
        int i8;
        boolean z10;
        sr9 sr9Var3;
        String str5;
        Object objT;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(-1875312489);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i9 = i4 | 3072;
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                z3 = z;
                i9 |= uu5Var.h(z3) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (uu5Var.h(z4)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i9 |= i6;
                }
                if ((i2 & 1572864) == 0) {
                    if ((i3 & 64) == 0) {
                        str3 = str2;
                        int i11 = uu5Var.g(str3) ? 1048576 : 524288;
                        i9 |= i11;
                    } else {
                        str3 = str2;
                    }
                    i9 |= i11;
                } else {
                    str3 = str2;
                }
                z5 = true;
                if ((599187 & i9) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (uu5Var.Y(i9 & 1, z6)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0 || uu5Var.D()) {
                        if (i10 != 0) {
                            z3 = false;
                        }
                        if (i5 != 0) {
                            z4 = false;
                        }
                        i7 = i3 & 64;
                        pr9Var = pr9.q;
                        if (i7 != 0) {
                            z9 = z4;
                            i8 = i9 & (-3670017);
                            z10 = z3;
                            sr9Var3 = pr9Var;
                            str5 = str;
                        } else {
                            z9 = z4;
                            i8 = i9;
                            z10 = z3;
                            sr9Var3 = pr9Var;
                            str5 = str3;
                        }
                    } else {
                        uu5Var.b0();
                        if ((i3 & 64) != 0) {
                            i9 &= -3670017;
                        }
                        z9 = z4;
                        str5 = str3;
                        i8 = i9;
                        z10 = z3;
                        sr9Var3 = sr9Var;
                    }
                    uu5Var.s();
                    sr9 sr9VarH = ttf.h(ttf.f(sr9Var3, 1.0f), 56.0f);
                    if ((((3670016 & i8) ^ 1572864) > 1048576 || !uu5Var.g(str5)) && (1572864 & i8) != 1048576) {
                    }
                    objT = uu5Var.T();
                    if (z5 || objT == a13.a) {
                        objT = new bf6(str5, (byte) 7);
                        uu5Var.t0(objT);
                    }
                    gjg.c(et5Var, a8e.b(sr9VarH, false, (gt5) objT), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var), 0L, 0.0f, 0.0f, null, null, ul8.N(-1609757076, new kti(i, str, z9, z10), uu5Var), uu5Var, (i8 >> 6) & 14, 996);
                    z7 = z10;
                    z8 = z9;
                    str4 = str5;
                    sr9Var2 = sr9Var3;
                } else {
                    uu5Var.b0();
                    z7 = z3;
                    z8 = z4;
                    str4 = str3;
                    sr9Var2 = sr9Var;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new tv7(str, i, et5Var, sr9Var2, z7, z8, str4, i2, i3);
                }
            }
            i9 |= 196608;
            z4 = z2;
            if ((i2 & 1572864) == 0) {
                if ((i3 & 64) == 0) {
                    str3 = str2;
                    if (uu5Var.g(str3)) {
                    }
                    i9 |= i11;
                } else {
                    str3 = str2;
                }
                i9 |= i11;
            } else {
                str3 = str2;
            }
            z5 = true;
            if ((599187 & i9) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (uu5Var.Y(i9 & 1, z6)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    i7 = i3 & 64;
                    pr9Var = pr9.q;
                    if (i7 != 0) {
                        z9 = z4;
                        i8 = i9 & (-3670017);
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str;
                    } else {
                        z9 = z4;
                        i8 = i9;
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str3;
                    }
                } else {
                    if (i10 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    i7 = i3 & 64;
                    pr9Var = pr9.q;
                    if (i7 != 0) {
                        z9 = z4;
                        i8 = i9 & (-3670017);
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str;
                    } else {
                        z9 = z4;
                        i8 = i9;
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str3;
                    }
                }
                uu5Var.s();
                sr9 sr9VarH2 = ttf.h(ttf.f(sr9Var3, 1.0f), 56.0f);
                z5 = ((3670016 & i8) ^ 1572864) > 1048576 ? false : false;
                objT = uu5Var.T();
                if (z5) {
                    objT = new bf6(str5, (byte) 7);
                    uu5Var.t0(objT);
                } else {
                    objT = new bf6(str5, (byte) 7);
                    uu5Var.t0(objT);
                }
                gjg.c(et5Var, a8e.b(sr9VarH2, false, (gt5) objT), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var), 0L, 0.0f, 0.0f, null, null, ul8.N(-1609757076, new kti(i, str, z9, z10), uu5Var), uu5Var, (i8 >> 6) & 14, 996);
                z7 = z10;
                z8 = z9;
                str4 = str5;
                sr9Var2 = sr9Var3;
            } else {
                uu5Var.b0();
                z7 = z3;
                z8 = z4;
                str4 = str3;
                sr9Var2 = sr9Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new tv7(str, i, et5Var, sr9Var2, z7, z8, str4, i2, i3);
            }
        }
        i9 = i4 | 27648;
        z3 = z;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z2;
                if (uu5Var.h(z4)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i9 |= i6;
            }
            if ((i2 & 1572864) == 0) {
                if ((i3 & 64) == 0) {
                    str3 = str2;
                    if (uu5Var.g(str3)) {
                    }
                    i9 |= i11;
                } else {
                    str3 = str2;
                }
                i9 |= i11;
            } else {
                str3 = str2;
            }
            z5 = true;
            if ((599187 & i9) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (uu5Var.Y(i9 & 1, z6)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    i7 = i3 & 64;
                    pr9Var = pr9.q;
                    if (i7 != 0) {
                        z9 = z4;
                        i8 = i9 & (-3670017);
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str;
                    } else {
                        z9 = z4;
                        i8 = i9;
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str3;
                    }
                } else {
                    if (i10 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    i7 = i3 & 64;
                    pr9Var = pr9.q;
                    if (i7 != 0) {
                        z9 = z4;
                        i8 = i9 & (-3670017);
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str;
                    } else {
                        z9 = z4;
                        i8 = i9;
                        z10 = z3;
                        sr9Var3 = pr9Var;
                        str5 = str3;
                    }
                }
                uu5Var.s();
                sr9 sr9VarH3 = ttf.h(ttf.f(sr9Var3, 1.0f), 56.0f);
                if (((3670016 & i8) ^ 1572864) > 1048576) {
                }
                objT = uu5Var.T();
                if (z5) {
                    objT = new bf6(str5, (byte) 7);
                    uu5Var.t0(objT);
                } else {
                    objT = new bf6(str5, (byte) 7);
                    uu5Var.t0(objT);
                }
                gjg.c(et5Var, a8e.b(sr9VarH3, false, (gt5) objT), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var), 0L, 0.0f, 0.0f, null, null, ul8.N(-1609757076, new kti(i, str, z9, z10), uu5Var), uu5Var, (i8 >> 6) & 14, 996);
                z7 = z10;
                z8 = z9;
                str4 = str5;
                sr9Var2 = sr9Var3;
            } else {
                uu5Var.b0();
                z7 = z3;
                z8 = z4;
                str4 = str3;
                sr9Var2 = sr9Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new tv7(str, i, et5Var, sr9Var2, z7, z8, str4, i2, i3);
            }
        }
        i9 |= 196608;
        z4 = z2;
        if ((i2 & 1572864) == 0) {
            if ((i3 & 64) == 0) {
                str3 = str2;
                if (uu5Var.g(str3)) {
                }
                i9 |= i11;
            } else {
                str3 = str2;
            }
            i9 |= i11;
        } else {
            str3 = str2;
        }
        z5 = true;
        if ((599187 & i9) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (uu5Var.Y(i9 & 1, z6)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                i7 = i3 & 64;
                pr9Var = pr9.q;
                if (i7 != 0) {
                    z9 = z4;
                    i8 = i9 & (-3670017);
                    z10 = z3;
                    sr9Var3 = pr9Var;
                    str5 = str;
                } else {
                    z9 = z4;
                    i8 = i9;
                    z10 = z3;
                    sr9Var3 = pr9Var;
                    str5 = str3;
                }
            } else {
                if (i10 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                i7 = i3 & 64;
                pr9Var = pr9.q;
                if (i7 != 0) {
                    z9 = z4;
                    i8 = i9 & (-3670017);
                    z10 = z3;
                    sr9Var3 = pr9Var;
                    str5 = str;
                } else {
                    z9 = z4;
                    i8 = i9;
                    z10 = z3;
                    sr9Var3 = pr9Var;
                    str5 = str3;
                }
            }
            uu5Var.s();
            sr9 sr9VarH4 = ttf.h(ttf.f(sr9Var3, 1.0f), 56.0f);
            if (((3670016 & i8) ^ 1572864) > 1048576) {
            }
            objT = uu5Var.T();
            if (z5) {
                objT = new bf6(str5, (byte) 7);
                uu5Var.t0(objT);
            } else {
                objT = new bf6(str5, (byte) 7);
                uu5Var.t0(objT);
            }
            gjg.c(et5Var, a8e.b(sr9VarH4, false, (gt5) objT), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var), 0L, 0.0f, 0.0f, null, null, ul8.N(-1609757076, new kti(i, str, z9, z10), uu5Var), uu5Var, (i8 >> 6) & 14, 996);
            z7 = z10;
            z8 = z9;
            str4 = str5;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            z7 = z3;
            z8 = z4;
            str4 = str3;
            sr9Var2 = sr9Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tv7(str, i, et5Var, sr9Var2, z7, z8, str4, i2, i3);
        }
    }

    public static qh9 g0(inh inhVar, Map map) {
        inhVar.getClass();
        String str = inhVar.g;
        map.getClass();
        int i = inhVar.a;
        String strValueOf = String.valueOf(i);
        wh9 wh9Var = wh9.u;
        String str2 = inhVar.b;
        if (str2 == null && (str2 = inhVar.c) == null) {
            str2 = "";
        }
        String str3 = str2;
        Integer numL0 = l0(str);
        String str4 = inhVar.d;
        if (str4 == null || xcg.X0(str4)) {
            str4 = null;
        }
        String str5 = inhVar.e;
        String strConcat = str5 != null ? "https://image.tmdb.org/t/p/w500".concat(str5) : null;
        String str6 = inhVar.f;
        String strConcat2 = str6 != null ? "https://image.tmdb.org/t/p/w780".concat(str6) : null;
        Double d2 = inhVar.h;
        if (d2 == null || d2.doubleValue() <= 0.0d) {
            d2 = null;
        }
        Map mapSingletonMap = Collections.singletonMap(zs6.v, String.valueOf(i));
        mapSingletonMap.getClass();
        String str7 = (str == null || xcg.X0(str)) ? null : str;
        List list = inhVar.i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str8 = (String) map.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (str8 != null) {
                arrayList.add(str8);
            }
        }
        return new qh9(strValueOf, wh9Var, str3, numL0, str4, strConcat, strConcat2, d2, false, mapSingletonMap, null, null, str7, arrayList, null, null, null, 117760);
    }

    public static final void h(rke rkeVar, fz1 fz1Var, final rt6 rt6Var, final rt6 rt6Var2, gt5 gt5Var, uu5 uu5Var, int i) {
        ir5 ir5Var;
        nf8 nf8Var;
        int i2;
        long j;
        long j2;
        long j3;
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = rkeVar.b;
        bz1 bz1Var = rkeVar.a;
        rt6Var.getClass();
        rt6Var2.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-522186240);
        int i3 = i | (uu5Var2.g(rkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(rt6Var) ? 256 : 128) | (uu5Var2.g(rt6Var2) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            d17 d17VarW = dq4.w(nz1Var);
            long jV = ch2.v(nz1Var, fz1Var, uu5Var2);
            ir5 ir5VarE = tz1.e(bz1Var);
            boolean z = rkeVar.m != null;
            int iOrdinal = bz1Var.ordinal();
            if (iOrdinal != 0) {
                ir5Var = ir5VarE;
                if (iOrdinal == 1) {
                    nf8Var = z ? new nf8(540, 600, 240) : new nf8(900, 660, 270);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    nf8Var = z ? new nf8(300, 420, 150) : new nf8(620, 600, 220);
                }
            } else {
                ir5Var = ir5VarE;
                nf8Var = z ? new nf8(780, 720, 300) : new nf8(1140, 720, 300);
            }
            final nf8 nf8Var2 = nf8Var;
            boolean zF = ((i3 & 7168) == 2048) | uu5Var2.f(jV);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zF || objT == jy1Var) {
                Bitmap bitmap = ((hv) rt6Var2).a;
                int height = bitmap.getHeight() * bitmap.getWidth();
                int[] iArr = new int[height];
                rt6.a(rt6Var2, iArr, 0, 0, 126);
                int i4 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                while (i4 < height) {
                    int i5 = iArr[i4];
                    int i6 = i3;
                    long j8 = i5 >>> 24;
                    j4 += j8;
                    j5 = (((long) ((i5 >> 16) & 255)) * j8) + j5;
                    j6 = (((long) ((i5 >> 8) & 255)) * j8) + j6;
                    j7 = (((long) (i5 & 255)) * j8) + j7;
                    i4++;
                    i3 = i6;
                    jV = jV;
                }
                i2 = i3;
                j = jV;
                if (j4 == 0) {
                    j3 = 4294967295L;
                    j2 = 4294967295L;
                } else {
                    j2 = 4294967295L;
                    j3 = (((long) ((int) (j5 / j4))) << 16) | 4278190080L | (((long) ((int) (j6 / j4))) << 8) | ((long) ((int) (j7 / j4)));
                }
                long jY = ((long) rn3.Y(j)) & j2;
                k3b k3bVar = rn3.I(j) < 0.5f ? new k3b(new wl2(-72057594037927936L), new wl2(-4294967296L)) : new k3b(new wl2(-4294967296L), new wl2(-72057594037927936L));
                long j9 = ((wl2) k3bVar.q).a;
                oie oieVar = (ick.D(j3, ((long) rn3.Y(j9)) & j2) < 1.6d && ick.D(j3, jY) < 1.6d) ? new oie(0.7f, ((wl2) k3bVar.t).a) : new oie(0.6f, j9);
                uu5Var2 = uu5Var;
                objT = oieVar;
                uu5Var2.t0(objT);
            } else {
                i2 = i3;
                j = jV;
            }
            final oie oieVar2 = (oie) objT;
            int i7 = i2 & 14;
            int i8 = i2;
            ir5 ir5Var2 = ir5Var;
            final long j10 = j;
            j27 j27VarS = ch2.s(rkeVar, ch2.a, 936, qf8.a[bz1Var.ordinal()] == 1 ? 3 : 2, false, uu5Var2, i7 | 448, 48);
            uu5 uu5Var3 = uu5Var2;
            int i9 = ((int) (nf8Var2.a * 0.9f)) + 48;
            rke rkeVar2 = new rke(bz1Var, nz1Var, rkeVar.c, rkeVar.d, rkeVar.e, rkeVar.f, rkeVar.g, "", rkeVar.i, rkeVar.j, rkeVar.k, rkeVar.l, rkeVar.m, rkeVar.n, rkeVar.o, rkeVar.p, rkeVar.q, rkeVar.r, rkeVar.s, rkeVar.t, rkeVar.u, rkeVar.v, rkeVar.w, rkeVar.x, rkeVar.y, rkeVar.z, rkeVar.A, rkeVar.B);
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), j10, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarW);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, wa9VarC);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            ir5 ir5Var3 = new ir5(i9, ir5Var2.b, ir5Var2.c);
            int size = ((List) j27VarS.t).size() - 1;
            boolean zI = ((i8 & 57344) == 16384) | uu5Var3.i(j27VarS);
            Object objT2 = uu5Var3.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new xa2(gt5Var, j27VarS, (byte) 2);
                uu5Var3.t0(objT2);
            }
            tz1.d(ir5Var3, size, jq.u, (gt5) objT2, ul8.N(2058544019, new wt5() { // from class: of8
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj).intValue();
                    ((Integer) obj2).getClass();
                    uu5 uu5Var4 = (uu5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= uu5Var4.e(iIntValue) ? 4 : 2;
                    }
                    if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                        nf8 nf8Var3 = nf8Var2;
                        short s = nf8Var3.a;
                        short s2 = nf8Var3.b;
                        short s3 = nf8Var3.c;
                        int iMin = Math.min((int) s, Math.max(iIntValue - 48, s3 + 180));
                        int i10 = (iMin - 48) - (iMin / 16);
                        int i11 = i10 - s3;
                        wj7.e(rt6Var, iMin + 24, j10, oieVar2, i11, i10, uu5Var4, 0);
                        dq4.e(rt6Var2, ttf.q(tl8.e((1080 - s2) / 2, i11), s2, s3), xe8.B, s73.b, null, uu5Var4, 27696, 224);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var3), ul8.N(1654907663, new vh((Object) j27VarS, (Object) rkeVar2, (Object) d17VarW, (Object) rkeVar, (byte) 18), uu5Var3), uu5Var3, 221568, 0);
            uu5Var2 = uu5Var;
            fke.d(rkeVar, ir5Var2.c, d17VarW.b, fz1Var, uu5Var2, i7 | ((i8 << 6) & 7168), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((Object) rkeVar, (Object) fz1Var, (Object) rt6Var, (Object) rt6Var2, (Object) gt5Var, i, (byte) 17);
        }
    }

    public static final int h0(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public static final void i(ued uedVar, String str, gv2 gv2Var, uu5 uu5Var, int i) {
        int i2;
        gv2 gv2Var2;
        str.getClass();
        uu5Var.k0(-312389850);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(uedVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        int i3 = i2 | 3456;
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 896) == 256;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            gv2 gv2Var3 = gv2.a;
            if (z || objT == obj) {
                objT = new jv2(gv2Var3);
                uu5Var.t0(objT);
            }
            Object obj2 = (jv2) objT;
            boolean zI = uu5Var.i(obj2) | ((i3 & 112) == 32);
            Object objT2 = uu5Var.T();
            ja3 ja3Var = null;
            if (zI || objT2 == obj) {
                objT2 = new iw1((byte) 19, ja3Var, obj2, (Object) str);
                uu5Var.t0(objT2);
            }
            ut5 ut5Var = (ut5) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            boolean zI2 = uu5Var.i(ut5Var);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                objT4 = new hzf(ut5Var, e4aVar, ja3Var, b2);
                uu5Var.t0(objT4);
            }
            jn4.i(obj2, str, (ut5) objT4, uu5Var);
            di0 di0Var = (di0) e4aVar.getValue();
            if (di0Var == null) {
                uu5Var.i0(788622629);
                uu5Var.r(false);
            } else {
                uu5Var.i0(788622630);
                lyb.a(uedVar, di0Var, uu5Var, (i3 & 14) | ((i3 >> 3) & 896));
                uu5Var.r(false);
            }
            gv2Var2 = gv2Var3;
        } else {
            uu5Var.b0();
            gv2Var2 = gv2Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) uedVar, (Object) str, (Object) gv2Var2, i, (byte) 16);
        }
    }

    public static final float i0(List list, Resources resources) {
        Iterator it = list.iterator();
        float dimension = 0.0f;
        while (it.hasNext()) {
            dimension += resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density;
        }
        return dimension;
    }

    public static final void j(boolean z, t8g t8gVar, sr9 sr9Var, float f2, uu5 uu5Var, int i) {
        t8gVar.getClass();
        uu5Var.k0(-898186235);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.g(t8gVar) ? 32 : 16) | 3456;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9Var = pr9.q;
            f2 = 8.0f;
            sr9 sr9VarP = ttf.p(sr9Var, 8.0f);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new h97(z, t8gVar, b2);
                uu5Var.t0(objT);
            }
            ayc.k(uu5Var, bv3.r(sr9VarP, (gt5) objT));
        } else {
            uu5Var.b0();
        }
        sr9 sr9Var2 = sr9Var;
        float f3 = f2;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pl1(z, t8gVar, sr9Var2, f3, i);
        }
    }

    public static final sv7 j0(jdh jdhVar) {
        int i;
        jdhVar.getClass();
        kdh kdhVar = jdhVar.a;
        switch (kdhVar.ordinal()) {
            case 0:
            case 7:
            case 8:
                i = R.drawable.ic_link;
                break;
            case 1:
                i = R.drawable.ic_google;
                break;
            case 2:
                i = R.drawable.ic_trakt_icon_red;
                break;
            case 3:
                i = R.drawable.ic_simkl_icon;
                break;
            case 4:
                i = R.drawable.ic_wetrakr_icon;
                break;
            case 5:
                i = R.drawable.ic_imdb;
                break;
            case 6:
                i = R.drawable.ic_tmdb;
                break;
            case 9:
                i = R.drawable.ic_letterboxd;
                break;
            case 10:
                i = R.drawable.ic_wikipedia;
                break;
            default:
                qp3.c();
                return null;
        }
        return new sv7(i, kdhVar.q, jdhVar.b, kdhVar == kdh.w);
    }

    public static final void k(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(907625880);
        int i3 = (uu5Var2.e(i) ? 4 : 2) | i2 | 48;
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            long j = ((hc2) uu5Var2.k(p6h.g)).i;
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            tn1.a(0, uu5Var2, v76.w(ttf.p(pr9Var, 6.0f), j, khd.a));
            r4h.b(ual.V(R.plurals.list_new_items, i, new Object[]{Integer.valueOf(i)}, uu5Var2), null, j, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new b58((byte) 0, i, i2, sr9Var2);
        }
    }

    public static final m1b k0(float f2) {
        return new m1b(2, f2);
    }

    public static final void l(final y3h y3hVar, final sr9 sr9Var, boolean z, t5h t5hVar, z1h z1hVar, final cz2 cz2Var, final cz2 cz2Var2, final cz2 cz2Var3, final boolean z2, final uq3 uq3Var, final xq3 xq3Var, final xd7 xd7Var, final f2h f2hVar, lqd lqdVar, fje fjeVar, final s0h s0hVar, s1b s1bVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        boolean z3;
        t5h t5hVar2;
        z1h z1hVar2;
        lqd lqdVar2;
        fje fjeVar2;
        s1b s1bVar2;
        t5h t5hVar3;
        final fje fjeVarB;
        final z1h z1hVar3;
        final lqd lqdVar3;
        final s1b s1bVar3;
        uu5Var.k0(-2007078942);
        int i2 = i | (uu5Var.g(y3hVar) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16) | 77184 | (uu5Var.i(cz2Var) ? 1048576 : 524288) | 905969664;
        boolean z4 = true;
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (((((438 | (uu5Var.h(z2) ? (char) 2048 : (char) 1024)) | (uu5Var.g(uq3Var) ? 16384 : 8192)) | (uu5Var.g(xq3Var) ? 131072 : 65536)) | 817889280) & 306783379) == 306783378 && (((uu5Var.g(s0hVar) ? (char) 256 : (char) 128) | 25618) & 9363) == 9362) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                t5hVar3 = (t5h) uu5Var.k(r4h.a);
                z1h z1hVar4 = new z1h(0);
                lqd lqdVarA0 = bf3.a0(uu5Var);
                fjeVarB = kje.b(4, uu5Var);
                z1hVar3 = z1hVar4;
                lqdVar3 = lqdVarA0;
                s1bVar3 = new s1b(16.0f, 16.0f, 16.0f, 16.0f);
            } else {
                uu5Var.b0();
                z4 = z;
                t5hVar3 = t5hVar;
                z1hVar3 = z1hVar;
                lqdVar3 = lqdVar;
                fjeVarB = fjeVar;
                s1bVar3 = s1bVar;
            }
            uu5Var.s();
            uu5Var.i0(1647396217);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            final c3a c3aVar = (c3a) objT;
            uu5Var.r(false);
            uu5Var.i0(-362494724);
            long jC = t5hVar3.c();
            if (jC == 16) {
                jC = s0hVar.b(z4, z2, ((Boolean) zr4.z(c3aVar, uu5Var, 0).getValue()).booleanValue());
            }
            long j = jC;
            uu5Var.r(false);
            final t5h t5hVarE = t5hVar3.e(new t5h(j, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
            t5h t5hVar4 = t5hVar3;
            final boolean z5 = z4;
            uu5Var2 = uu5Var;
            ick.c(k5h.a.a(s0hVar.k), ul8.N(-416142558, new ut5() { // from class: fva
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        cz2 cz2Var4 = cz2Var;
                        boolean z6 = cz2Var4 != null;
                        z1h z1hVar5 = z1hVar3;
                        sr9 sr9VarJ0 = pr9.q;
                        if (!z6 || z1hVar5 == null) {
                            uu5Var3.i0(-2119398202);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-2119688641);
                            Object objT2 = uu5Var3.T();
                            if (objT2 == a13.a) {
                                objT2 = new f9g((byte) 20);
                                uu5Var3.t0(objT2);
                            }
                            sr9VarJ0 = leg.J0(a8e.b(sr9VarJ0, true, (gt5) objT2), 0.0f, h7e.b0(uu5Var3), 0.0f, 0.0f, 13);
                            uu5Var3.r(false);
                        }
                        sr9 sr9VarK = sr9Var.K(sr9VarJ0);
                        String strA = bv3.A(R.string.default_error_message, uu5Var3);
                        boolean z7 = z2;
                        if (z7) {
                            sr9VarK = a8e.b(sr9VarK, false, new b5f(strA, (byte) 18));
                        }
                        sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                        s0h s0hVar2 = s0hVar;
                        h1g h1gVar = new h1g(z7 ? s0hVar2.j : s0hVar2.i);
                        boolean z8 = z5;
                        c3a c3aVar2 = c3aVar;
                        cz2 cz2VarN = ul8.N(-98391231, new bva(z8, z7, c3aVar2, s0hVar2, fjeVarB, (byte) 0), uu5Var3);
                        xq3 xq3Var2 = xq3Var;
                        y3h y3hVar2 = y3hVar;
                        f2h f2hVar2 = f2hVar;
                        dbg.f(y3hVar2, sr9VarA, z8, uq3Var, t5hVarE, xd7Var, f2hVar2, c3aVar2, h1gVar, xq3Var2, new yua(xq3Var2, y3hVar2, z1hVar5, f2hVar2, cz2Var4, cz2Var2, cz2Var3, z8, z7, c3aVar2, s1bVar3, s0hVar2, cz2VarN), lqdVar3, uu5Var3, 0);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 56);
            z1hVar2 = z1hVar3;
            z3 = z5;
            lqdVar2 = lqdVar3;
            fjeVar2 = fjeVarB;
            t5hVar2 = t5hVar4;
            s1bVar2 = s1bVar3;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            z3 = z;
            t5hVar2 = t5hVar;
            z1hVar2 = z1hVar;
            lqdVar2 = lqdVar;
            fjeVar2 = fjeVar;
            s1bVar2 = s1bVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ava(y3hVar, sr9Var, z3, t5hVar2, z1hVar2, cz2Var, cz2Var2, cz2Var3, z2, uq3Var, xq3Var, xd7Var, f2hVar, lqdVar2, fjeVar2, s0hVar, s1bVar2, i);
        }
    }

    public static Integer l0(String str) {
        if (str != null) {
            return edg.G0(10, xcg.x1(4, str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015a  */
    /* JADX WARN: Code duplicated, block: B:104:0x015f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0162  */
    /* JADX WARN: Code duplicated, block: B:109:0x0180  */
    /* JADX WARN: Code duplicated, block: B:113:0x019d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0210  */
    /* JADX WARN: Code duplicated, block: B:118:0x0225  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x0124  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:96:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x014e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0157  */
    public static final void m(final c4h c4hVar, final gt5 gt5Var, final sr9 sr9Var, final boolean z, t5h t5hVar, final cz2 cz2Var, boolean z2, vbd vbdVar, xd7 xd7Var, vd7 vd7Var, int i, int i2, final fje fjeVar, final s0h s0hVar, uu5 uu5Var, final int i3, final int i4, final int i5, final int i6) {
        c4h c4hVar2;
        int i7;
        t5h t5hVar2;
        boolean z3;
        int i8;
        xd7 xd7Var2;
        int i9;
        boolean z4;
        uu5 uu5Var2;
        final vbd vbdVar2;
        final vd7 vd7Var2;
        final int i10;
        final t5h t5hVar3;
        final xd7 xd7Var3;
        final boolean z5;
        final int i11;
        f0d f0dVarW;
        t5h t5hVar4;
        xd7 xd7Var4;
        final vbd vbdVar3;
        final xd7 xd7Var5;
        final int i12;
        final int i13;
        final vd7 vd7Var3;
        final boolean z6;
        Object objT;
        final c3a c3aVar;
        long jC;
        int i14;
        int i15;
        uu5Var.k0(2057288437);
        if ((i3 & 6) == 0) {
            c4hVar2 = c4hVar;
            i7 = (uu5Var.g(c4hVar2) ? 4 : 2) | i3;
        } else {
            c4hVar2 = c4hVar;
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i7 |= uu5Var.h(z) ? 2048 : 1024;
        }
        int i16 = i7 | 24576;
        if ((i3 & 196608) == 0) {
            t5hVar2 = t5hVar;
            i16 |= ((i6 & 32) == 0 && uu5Var.g(t5hVar2)) ? 131072 : 65536;
        } else {
            t5hVar2 = t5hVar;
        }
        int i17 = i16 | 1572864;
        if ((i3 & 12582912) == 0) {
            i17 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        int i18 = i17 | 905969664;
        int i19 = i4 | 438;
        int i20 = i6 & 8192;
        if (i20 != 0) {
            i8 = i4 | 3510;
            z3 = z2;
        } else {
            z3 = z2;
            i8 = i19 | (uu5Var.h(z3) ? 2048 : 1024);
        }
        int i21 = i8 | 24576;
        int i22 = i6 & 32768;
        if (i22 == 0) {
            if ((i4 & 196608) == 0) {
                xd7Var2 = xd7Var;
                i21 |= uu5Var.g(xd7Var2) ? 131072 : 65536;
            }
            int i23 = i21 | 853016576;
            i9 = i5 | 6;
            if ((i5 & 48) != 0) {
                if (uu5Var.g(fjeVar)) {
                    i15 = 32;
                } else {
                    i15 = 16;
                }
                i9 |= i15;
            }
            if ((i5 & 384) == 0) {
                if (uu5Var.g(s0hVar)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i9 |= i14;
            }
            int i24 = i9;
            if ((i18 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i24 & 147) == 146) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (uu5Var.Y(i18 & 1, z4)) {
                uu5Var.d0();
                if ((i3 & 1) != 0 || uu5Var.D()) {
                    if ((i6 & 32) != 0) {
                        t5hVar4 = (t5h) uu5Var.k(r4h.a);
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i20 != 0) {
                        z3 = false;
                    }
                    vbd vbdVar4 = bgd.O;
                    if (i22 != 0) {
                        xd7Var4 = xd7.e;
                    } else {
                        xd7Var4 = xd7Var2;
                    }
                    vbdVar3 = vbdVar4;
                    xd7Var5 = xd7Var4;
                    i12 = Integer.MAX_VALUE;
                    i13 = 1;
                    vd7Var3 = vd7.e;
                } else {
                    uu5Var.b0();
                    i12 = i;
                    i13 = i2;
                    t5hVar4 = t5hVar2;
                    xd7Var5 = xd7Var2;
                    vbdVar3 = vbdVar;
                    vd7Var3 = vd7Var;
                }
                z6 = z3;
                uu5Var.s();
                uu5Var.i0(-502301594);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                uu5Var.r(false);
                uu5Var.i0(1369275503);
                jC = t5hVar4.c();
                if (jC == 16) {
                    jC = s0hVar.b(z, z6, ((Boolean) zr4.z(c3aVar, uu5Var, 0).getValue()).booleanValue());
                }
                long j = jC;
                uu5Var.r(false);
                final t5h t5hVarE = t5hVar4.e(new t5h(j, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
                final c4h c4hVar3 = c4hVar2;
                uu5Var2 = uu5Var;
                ick.c(k5h.a.a(s0hVar.k), ul8.N(-2094276683, new ut5() { // from class: dva
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var3 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            uu5Var3.i0(-2119398202);
                            uu5Var3.r(false);
                            sr9 sr9VarK = sr9Var.K(pr9.q);
                            String strA = bv3.A(R.string.default_error_message, uu5Var3);
                            boolean z7 = z6;
                            if (z7) {
                                sr9VarK = a8e.b(sr9VarK, false, new b5f(strA, (byte) 18));
                            }
                            sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                            s0h s0hVar2 = s0hVar;
                            h1g h1gVar = new h1g(z7 ? s0hVar2.j : s0hVar2.i);
                            c4h c4hVar4 = c4hVar3;
                            boolean z8 = z;
                            vbd vbdVar5 = vbdVar3;
                            c3a c3aVar2 = c3aVar;
                            dbg.h(c4hVar4, gt5Var, sr9VarA, z8, t5hVarE, xd7Var5, vd7Var3, false, i12, i13 ? 1 : 0, vbdVar5, null, c3aVar2, h1gVar, ul8.N(674541106, new hc5(c4hVar4, z8, vbdVar5, c3aVar2, z7, cz2Var, s0hVar2, fjeVar), uu5Var3), uu5Var3, 0, 196608, 4096);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var2), uu5Var2, 56);
                vd7 vd7Var4 = vd7Var3;
                xd7Var3 = xd7Var5;
                vbdVar2 = vbdVar3;
                i11 = i13;
                i10 = i12;
                vd7Var2 = vd7Var4;
                z5 = z6;
                t5hVar3 = t5hVar4;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                vbdVar2 = vbdVar;
                vd7Var2 = vd7Var;
                i10 = i;
                t5hVar3 = t5hVar2;
                xd7Var3 = xd7Var2;
                z5 = z3;
                i11 = i2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: eva
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i3 | 1);
                        int iK2 = nal.K(i4);
                        int iK3 = nal.K(i5);
                        c4h c4hVar4 = c4hVar;
                        gt5 gt5Var2 = gt5Var;
                        sr9 sr9Var2 = sr9Var;
                        boolean z7 = z;
                        t5h t5hVar5 = t5hVar3;
                        cz2 cz2Var2 = cz2Var;
                        boolean z8 = z5;
                        vbd vbdVar5 = vbdVar2;
                        xd7 xd7Var6 = xd7Var3;
                        vd7 vd7Var5 = vd7Var2;
                        int i25 = i10;
                        boolean z9 = i11;
                        fje fjeVar2 = fjeVar;
                        s0h s0hVar2 = s0hVar;
                        int i26 = i6;
                        wj7.m(c4hVar4, gt5Var2, sr9Var2, z7, t5hVar5, cz2Var2, z8, vbdVar5, xd7Var6, vd7Var5, i25, z9 ? 1 : 0, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i26);
                        return woi.a;
                    }
                };
            }
        }
        i21 = 221184 | i8;
        xd7Var2 = xd7Var;
        int i25 = i21 | 853016576;
        i9 = i5 | 6;
        if ((i5 & 48) != 0) {
            if (uu5Var.g(fjeVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i9 |= i15;
        }
        if ((i5 & 384) == 0) {
            if (uu5Var.g(s0hVar)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i9 |= i14;
        }
        int i26 = i9;
        if ((i18 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i18 & 1, z4)) {
            uu5Var.d0();
            if ((i3 & 1) != 0) {
                if ((i6 & 32) != 0) {
                    t5hVar4 = (t5h) uu5Var.k(r4h.a);
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i20 != 0) {
                    z3 = false;
                }
                vbd vbdVar5 = bgd.O;
                if (i22 != 0) {
                    xd7Var4 = xd7.e;
                } else {
                    xd7Var4 = xd7Var2;
                }
                vbdVar3 = vbdVar5;
                xd7Var5 = xd7Var4;
                i12 = Integer.MAX_VALUE;
                i13 = 1;
                vd7Var3 = vd7.e;
            } else {
                if ((i6 & 32) != 0) {
                    t5hVar4 = (t5h) uu5Var.k(r4h.a);
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i20 != 0) {
                    z3 = false;
                }
                vbd vbdVar6 = bgd.O;
                if (i22 != 0) {
                    xd7Var4 = xd7.e;
                } else {
                    xd7Var4 = xd7Var2;
                }
                vbdVar3 = vbdVar6;
                xd7Var5 = xd7Var4;
                i12 = Integer.MAX_VALUE;
                i13 = 1;
                vd7Var3 = vd7.e;
            }
            z6 = z3;
            uu5Var.s();
            uu5Var.i0(-502301594);
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3aVar = (c3a) objT;
            uu5Var.r(false);
            uu5Var.i0(1369275503);
            jC = t5hVar4.c();
            if (jC == 16) {
                jC = s0hVar.b(z, z6, ((Boolean) zr4.z(c3aVar, uu5Var, 0).getValue()).booleanValue());
            }
            long j2 = jC;
            uu5Var.r(false);
            final t5h t5hVarE2 = t5hVar4.e(new t5h(j2, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
            final c4h c4hVar4 = c4hVar2;
            uu5Var2 = uu5Var;
            ick.c(k5h.a.a(s0hVar.k), ul8.N(-2094276683, new ut5() { // from class: dva
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        uu5Var3.i0(-2119398202);
                        uu5Var3.r(false);
                        sr9 sr9VarK = sr9Var.K(pr9.q);
                        String strA = bv3.A(R.string.default_error_message, uu5Var3);
                        boolean z7 = z6;
                        if (z7) {
                            sr9VarK = a8e.b(sr9VarK, false, new b5f(strA, (byte) 18));
                        }
                        sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                        s0h s0hVar2 = s0hVar;
                        h1g h1gVar = new h1g(z7 ? s0hVar2.j : s0hVar2.i);
                        c4h c4hVar5 = c4hVar4;
                        boolean z8 = z;
                        vbd vbdVar7 = vbdVar3;
                        c3a c3aVar2 = c3aVar;
                        dbg.h(c4hVar5, gt5Var, sr9VarA, z8, t5hVarE2, xd7Var5, vd7Var3, false, i12, i13 ? 1 : 0, vbdVar7, null, c3aVar2, h1gVar, ul8.N(674541106, new hc5(c4hVar5, z8, vbdVar7, c3aVar2, z7, cz2Var, s0hVar2, fjeVar), uu5Var3), uu5Var3, 0, 196608, 4096);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 56);
            vd7 vd7Var5 = vd7Var3;
            xd7Var3 = xd7Var5;
            vbdVar2 = vbdVar3;
            i11 = i13;
            i10 = i12;
            vd7Var2 = vd7Var5;
            z5 = z6;
            t5hVar3 = t5hVar4;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            vbdVar2 = vbdVar;
            vd7Var2 = vd7Var;
            i10 = i;
            t5hVar3 = t5hVar2;
            xd7Var3 = xd7Var2;
            z5 = z3;
            i11 = i2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: eva
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i3 | 1);
                    int iK2 = nal.K(i4);
                    int iK3 = nal.K(i5);
                    c4h c4hVar5 = c4hVar;
                    gt5 gt5Var2 = gt5Var;
                    sr9 sr9Var2 = sr9Var;
                    boolean z7 = z;
                    t5h t5hVar5 = t5hVar3;
                    cz2 cz2Var2 = cz2Var;
                    boolean z8 = z5;
                    vbd vbdVar7 = vbdVar2;
                    xd7 xd7Var6 = xd7Var3;
                    vd7 vd7Var6 = vd7Var2;
                    int i27 = i10;
                    boolean z9 = i11;
                    fje fjeVar2 = fjeVar;
                    s0h s0hVar2 = s0hVar;
                    int i28 = i6;
                    wj7.m(c4hVar5, gt5Var2, sr9Var2, z7, t5hVar5, cz2Var2, z8, vbdVar7, xd7Var6, vd7Var6, i27, z9 ? 1 : 0, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i28);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0135  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:108:0x0148  */
    /* JADX WARN: Code duplicated, block: B:110:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0154  */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0162  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x0178  */
    /* JADX WARN: Code duplicated, block: B:128:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0184  */
    /* JADX WARN: Code duplicated, block: B:134:0x0190  */
    /* JADX WARN: Code duplicated, block: B:136:0x0194  */
    /* JADX WARN: Code duplicated, block: B:139:0x019f  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01da  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:162:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0209  */
    /* JADX WARN: Code duplicated, block: B:166:0x020f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0218  */
    /* JADX WARN: Code duplicated, block: B:170:0x021d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0220  */
    /* JADX WARN: Code duplicated, block: B:174:0x0223  */
    /* JADX WARN: Code duplicated, block: B:175:0x0225  */
    /* JADX WARN: Code duplicated, block: B:177:0x0229  */
    /* JADX WARN: Code duplicated, block: B:180:0x022e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0231  */
    /* JADX WARN: Code duplicated, block: B:183:0x0235  */
    /* JADX WARN: Code duplicated, block: B:184:0x0238  */
    /* JADX WARN: Code duplicated, block: B:186:0x023c  */
    /* JADX WARN: Code duplicated, block: B:187:0x023e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0244 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0246  */
    /* JADX WARN: Code duplicated, block: B:192:0x0249  */
    /* JADX WARN: Code duplicated, block: B:193:0x024d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0251  */
    /* JADX WARN: Code duplicated, block: B:198:0x0257  */
    /* JADX WARN: Code duplicated, block: B:199:0x025d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0263  */
    /* JADX WARN: Code duplicated, block: B:204:0x0283  */
    /* JADX WARN: Code duplicated, block: B:207:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:211:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:213:0x0337  */
    /* JADX WARN: Code duplicated, block: B:216:0x0358  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0123  */
    /* JADX WARN: Code duplicated, block: B:94:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0131  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v33 */
    public static final void n(final String str, final gt5 gt5Var, final sr9 sr9Var, boolean z, t5h t5hVar, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, vbd vbdVar, xd7 xd7Var, vd7 vd7Var, boolean z2, int i, int i2, fje fjeVar, s0h s0hVar, uu5 uu5Var, final int i3, final int i4, final int i5, final int i6) {
        int i7;
        final boolean z3;
        int i8;
        int i9;
        cz2 cz2Var5;
        int i10;
        int i11;
        final cz2 cz2Var6;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        cz2 cz2Var7;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z4;
        final cz2 cz2Var8;
        final vbd vbdVar2;
        final xd7 xd7Var2;
        final vd7 vd7Var2;
        final boolean z5;
        final int i28;
        final fje fjeVar2;
        final s0h s0hVar2;
        final cz2 cz2Var9;
        final cz2 cz2Var10;
        final boolean z6;
        final int i29;
        final cz2 cz2Var11;
        final t5h t5hVar2;
        f0d f0dVarW;
        t5h t5hVar3;
        final cz2 cz2Var12;
        final cz2 cz2Var13;
        final vbd vbdVar3;
        xd7 xd7Var3;
        final vd7 vd7Var3;
        final boolean z7;
        final int i30;
        final int i31;
        final fje fjeVarB;
        boolean z8;
        s0h s0hVarK;
        final xd7 xd7Var4;
        final cz2 cz2Var14;
        final s0h s0hVar3;
        ?? r2;
        Object objT;
        final c3a c3aVar;
        long jC;
        int i32;
        int i33;
        int i34;
        uu5Var.k0(1901501544);
        if ((i3 & 6) == 0) {
            i7 = (uu5Var.g(str) ? 4 : 2) | i3;
        } else {
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i35 = i6 & 8;
        if (i35 == 0) {
            if ((i3 & 3072) == 0) {
                z3 = z;
                i7 |= uu5Var.h(z3) ? 2048 : 1024;
            }
            i8 = i7 | 24576;
            if ((i3 & 196608) == 0) {
                if ((i6 & 32) == 0 || !uu5Var.g(t5hVar)) {
                    i34 = 65536;
                } else {
                    i34 = 131072;
                }
                i8 |= i34;
            }
            i9 = i6 & 64;
            if (i9 != 0) {
                i8 |= 1572864;
                cz2Var5 = cz2Var;
            } else {
                cz2Var5 = cz2Var;
                if ((i3 & 1572864) == 0) {
                    if (uu5Var.i(cz2Var5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i8 |= i10;
                }
            }
            i11 = i6 & 128;
            if (i11 != 0) {
                i8 |= 12582912;
                cz2Var6 = cz2Var2;
            } else {
                cz2Var6 = cz2Var2;
                if ((i3 & 12582912) == 0) {
                    if (uu5Var.i(cz2Var6)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
            }
            i13 = i8 | 100663296;
            i14 = i6 & 512;
            if (i14 != 0) {
                i13 = i8 | 905969664;
            } else if ((i3 & 805306368) == 0) {
                if (uu5Var.i(cz2Var3)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 |= i15;
            }
            i16 = i6 & 1024;
            if (i16 != 0) {
                cz2Var7 = cz2Var4;
                if ((i4 & 6) == 0) {
                    if (uu5Var.i(cz2Var7)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i19 = i4 | i18;
                } else {
                    i17 = i4;
                }
                i20 = i17 | 28080;
                i21 = i6 & 32768;
                if (i21 != 0) {
                    i20 = 224688 | i17;
                } else if ((i4 & 196608) == 0) {
                    if (uu5Var.g(xd7Var)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i20 |= i22;
                }
                i23 = i6 & 65536;
                if (i23 != 0) {
                    i20 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    i20 |= uu5Var.g(vd7Var) ? 1048576 : 524288;
                }
                i24 = i6 & 131072;
                if (i24 != 0) {
                    i20 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    i20 |= uu5Var.h(z2) ? 8388608 : 4194304;
                }
                if ((i4 & 100663296) == 0) {
                    if ((i6 & 262144) == 0 || !uu5Var.e(i)) {
                        i33 = 33554432;
                    } else {
                        i33 = 67108864;
                    }
                    i20 |= i33;
                }
                i25 = i6 & 524288;
                if (i25 != 0) {
                    i20 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i20 |= uu5Var.e(i2) ? 536870912 : 268435456;
                }
                i26 = i5 | 6;
                if ((i5 & 48) == 0) {
                    if ((i6 & 2097152) == 0 || !uu5Var.g(fjeVar)) {
                        i32 = 16;
                    } else {
                        i32 = 32;
                    }
                    i26 |= i32;
                }
                if ((i6 & 4194304) == 0 || !uu5Var.g(s0hVar)) {
                    i27 = 128;
                } else {
                    i27 = 256;
                }
                int i36 = i26 | i27;
                int i37 = i20;
                if ((i13 & 306783379) != 306783378 && (i37 & 306783379) == 306783378 && (i36 & 147) == 146) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (uu5Var.Y(i13 & 1, z4)) {
                    uu5Var.d0();
                    if ((i3 & 1) != 0 || uu5Var.D()) {
                        if (i35 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 32) != 0) {
                            t5hVar3 = (t5h) uu5Var.k(r4h.a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        if (i9 != 0) {
                            cz2Var5 = null;
                        }
                        if (i11 != 0) {
                            cz2Var6 = null;
                        }
                        if (i14 != 0) {
                            cz2Var12 = null;
                        } else {
                            cz2Var12 = cz2Var3;
                        }
                        cz2Var13 = i16 == 0 ? cz2Var7 : null;
                        vbdVar3 = bgd.O;
                        if (i21 != 0) {
                            xd7Var3 = xd7.e;
                        } else {
                            xd7Var3 = xd7Var;
                        }
                        if (i23 != 0) {
                            vd7Var3 = vd7.e;
                        } else {
                            vd7Var3 = vd7Var;
                        }
                        if (i24 != 0) {
                            z7 = false;
                        } else {
                            z7 = z2;
                        }
                        if ((i6 & 262144) == 0) {
                            i30 = i;
                        } else if (z7) {
                            i30 = 1;
                        } else {
                            i30 = Integer.MAX_VALUE;
                        }
                        i31 = i25 == 0 ? i2 : 1;
                        if ((i6 & 2097152) != 0) {
                            fjeVarB = kje.b(4, uu5Var);
                        } else {
                            fjeVarB = fjeVar;
                        }
                        if ((i6 & 4194304) != 0) {
                            z8 = false;
                            s0hVarK = g.k(6, uu5Var);
                            t5hVar3 = t5hVar3;
                        } else {
                            z8 = false;
                            s0hVarK = s0hVar;
                        }
                        xd7Var4 = xd7Var3;
                        cz2Var14 = cz2Var5;
                        r2 = z8;
                        s0hVar3 = s0hVarK;
                    } else {
                        uu5Var.b0();
                        t5hVar3 = t5hVar;
                        cz2Var12 = cz2Var3;
                        vbdVar3 = vbdVar;
                        vd7Var3 = vd7Var;
                        z7 = z2;
                        i30 = i;
                        i31 = i2;
                        fjeVarB = fjeVar;
                        cz2Var13 = cz2Var7;
                        cz2Var14 = cz2Var5;
                        cz2Var6 = cz2Var6;
                        z3 = z3;
                        r2 = 0;
                        xd7Var4 = xd7Var;
                        s0hVar3 = s0hVar;
                    }
                    uu5Var.s();
                    uu5Var.i0(1310000147);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = tb2.h(uu5Var);
                    }
                    c3aVar = (c3a) objT;
                    uu5Var.r(r2);
                    uu5Var.i0(1981926178);
                    jC = t5hVar3.c();
                    if (jC == 16) {
                        jC = s0hVar3.b(z3, r2, ((Boolean) zr4.z(c3aVar, uu5Var, r2).getValue()).booleanValue());
                    }
                    long j = jC;
                    uu5Var.r(r2);
                    final t5h t5hVarE = t5hVar3.e(new t5h(j, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
                    ick.c(k5h.a.a(s0hVar3.k), ul8.N(1874034984, new ut5() { // from class: zua
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var2 = (uu5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                cz2 cz2Var15 = cz2Var14;
                                boolean z9 = cz2Var15 != null;
                                sr9 sr9VarJ0 = pr9.q;
                                if (z9) {
                                    uu5Var2.i0(-2119688641);
                                    Object objT2 = uu5Var2.T();
                                    if (objT2 == a13.a) {
                                        objT2 = new f9g((byte) 20);
                                        uu5Var2.t0(objT2);
                                    }
                                    sr9VarJ0 = leg.J0(a8e.b(sr9VarJ0, true, (gt5) objT2), 0.0f, h7e.b0(uu5Var2), 0.0f, 0.0f, 13);
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2.i0(-2119398202);
                                    uu5Var2.r(false);
                                }
                                sr9 sr9VarK = sr9Var.K(sr9VarJ0);
                                bv3.A(R.string.default_error_message, uu5Var2);
                                sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                                s0h s0hVar4 = s0hVar3;
                                h1g h1gVar = new h1g(s0hVar4.i);
                                String str2 = str;
                                boolean z10 = z3;
                                boolean z11 = z7;
                                vbd vbdVar4 = vbdVar3;
                                c3a c3aVar2 = c3aVar;
                                dbg.i(str2, gt5Var, sr9VarA, z10, t5hVarE, xd7Var4, vd7Var3, z11, i30, i31, vbdVar4, null, c3aVar2, h1gVar, ul8.N(-1189274459, new s10(str2, z10, z11, vbdVar4, c3aVar2, cz2Var15, cz2Var6, cz2Var12, cz2Var13, s0hVar4, fjeVarB), uu5Var2), uu5Var2, 0, 4096);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 56);
                    t5hVar2 = t5hVar3;
                    cz2Var9 = cz2Var14;
                    z6 = z3;
                    xd7Var2 = xd7Var4;
                    vd7Var2 = vd7Var3;
                    z5 = z7;
                    i29 = i30;
                    i28 = i31;
                    vbdVar2 = vbdVar3;
                    cz2Var10 = cz2Var6;
                    cz2Var8 = cz2Var12;
                    fjeVar2 = fjeVarB;
                    s0hVar2 = s0hVar3;
                    cz2Var11 = cz2Var13;
                } else {
                    uu5Var.b0();
                    cz2Var8 = cz2Var3;
                    vbdVar2 = vbdVar;
                    xd7Var2 = xd7Var;
                    vd7Var2 = vd7Var;
                    z5 = z2;
                    i28 = i2;
                    fjeVar2 = fjeVar;
                    s0hVar2 = s0hVar;
                    cz2Var9 = cz2Var5;
                    cz2Var10 = cz2Var6;
                    z6 = z3;
                    i29 = i;
                    cz2Var11 = cz2Var7;
                    t5hVar2 = t5hVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: cva
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i3 | 1);
                            int iK2 = nal.K(i4);
                            int iK3 = nal.K(i5);
                            wj7.n(str, gt5Var, sr9Var, z6, t5hVar2, cz2Var9, cz2Var10, cz2Var8, cz2Var11, vbdVar2, xd7Var2, vd7Var2, z5, i29, i28, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i6);
                            return woi.a;
                        }
                    };
                }
            }
            i19 = i4 | 6;
            cz2Var7 = cz2Var4;
            i17 = i19;
            i20 = i17 | 28080;
            i21 = i6 & 32768;
            if (i21 != 0) {
                i20 = 224688 | i17;
            } else if ((i4 & 196608) == 0) {
                if (uu5Var.g(xd7Var)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i20 |= i22;
            }
            i23 = i6 & 65536;
            if (i23 != 0) {
                i20 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                i20 |= uu5Var.g(vd7Var) ? 1048576 : 524288;
            }
            i24 = i6 & 131072;
            if (i24 != 0) {
                i20 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                i20 |= uu5Var.h(z2) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) == 0) {
                if ((i6 & 262144) == 0) {
                    i33 = 33554432;
                } else {
                    i33 = 33554432;
                }
                i20 |= i33;
            }
            i25 = i6 & 524288;
            if (i25 != 0) {
                i20 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i20 |= uu5Var.e(i2) ? 536870912 : 268435456;
            }
            i26 = i5 | 6;
            if ((i5 & 48) == 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i26 |= i32;
            }
            if ((i6 & 4194304) == 0) {
                i27 = 128;
            } else {
                i27 = 128;
            }
            int i38 = i26 | i27;
            int i39 = i20;
            if ((i13 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (uu5Var.Y(i13 & 1, z4)) {
                uu5Var.d0();
                if ((i3 & 1) != 0) {
                    if (i35 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 32) != 0) {
                        t5hVar3 = (t5h) uu5Var.k(r4h.a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    if (i9 != 0) {
                        cz2Var5 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    }
                    if (i14 != 0) {
                        cz2Var12 = null;
                    } else {
                        cz2Var12 = cz2Var3;
                    }
                    if (i16 == 0) {
                    }
                    vbdVar3 = bgd.O;
                    if (i21 != 0) {
                        xd7Var3 = xd7.e;
                    } else {
                        xd7Var3 = xd7Var;
                    }
                    if (i23 != 0) {
                        vd7Var3 = vd7.e;
                    } else {
                        vd7Var3 = vd7Var;
                    }
                    if (i24 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if ((i6 & 262144) == 0) {
                        i30 = i;
                    } else if (z7) {
                        i30 = 1;
                    } else {
                        i30 = Integer.MAX_VALUE;
                    }
                    if (i25 == 0) {
                    }
                    if ((i6 & 2097152) != 0) {
                        fjeVarB = kje.b(4, uu5Var);
                    } else {
                        fjeVarB = fjeVar;
                    }
                    if ((i6 & 4194304) != 0) {
                        z8 = false;
                        s0hVarK = g.k(6, uu5Var);
                        t5hVar3 = t5hVar3;
                    } else {
                        z8 = false;
                        s0hVarK = s0hVar;
                    }
                    xd7Var4 = xd7Var3;
                    cz2Var14 = cz2Var5;
                    r2 = z8;
                    s0hVar3 = s0hVarK;
                } else {
                    if (i35 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 32) != 0) {
                        t5hVar3 = (t5h) uu5Var.k(r4h.a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    if (i9 != 0) {
                        cz2Var5 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    }
                    if (i14 != 0) {
                        cz2Var12 = null;
                    } else {
                        cz2Var12 = cz2Var3;
                    }
                    if (i16 == 0) {
                    }
                    vbdVar3 = bgd.O;
                    if (i21 != 0) {
                        xd7Var3 = xd7.e;
                    } else {
                        xd7Var3 = xd7Var;
                    }
                    if (i23 != 0) {
                        vd7Var3 = vd7.e;
                    } else {
                        vd7Var3 = vd7Var;
                    }
                    if (i24 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if ((i6 & 262144) == 0) {
                        i30 = i;
                    } else if (z7) {
                        i30 = 1;
                    } else {
                        i30 = Integer.MAX_VALUE;
                    }
                    if (i25 == 0) {
                    }
                    if ((i6 & 2097152) != 0) {
                        fjeVarB = kje.b(4, uu5Var);
                    } else {
                        fjeVarB = fjeVar;
                    }
                    if ((i6 & 4194304) != 0) {
                        z8 = false;
                        s0hVarK = g.k(6, uu5Var);
                        t5hVar3 = t5hVar3;
                    } else {
                        z8 = false;
                        s0hVarK = s0hVar;
                    }
                    xd7Var4 = xd7Var3;
                    cz2Var14 = cz2Var5;
                    r2 = z8;
                    s0hVar3 = s0hVarK;
                }
                uu5Var.s();
                uu5Var.i0(1310000147);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                uu5Var.r(r2);
                uu5Var.i0(1981926178);
                jC = t5hVar3.c();
                if (jC == 16) {
                    jC = s0hVar3.b(z3, r2, ((Boolean) zr4.z(c3aVar, uu5Var, r2).getValue()).booleanValue());
                }
                long j2 = jC;
                uu5Var.r(r2);
                final t5h t5hVarE2 = t5hVar3.e(new t5h(j2, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
                ick.c(k5h.a.a(s0hVar3.k), ul8.N(1874034984, new ut5() { // from class: zua
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            cz2 cz2Var15 = cz2Var14;
                            boolean z9 = cz2Var15 != null;
                            sr9 sr9VarJ0 = pr9.q;
                            if (z9) {
                                uu5Var2.i0(-2119688641);
                                Object objT2 = uu5Var2.T();
                                if (objT2 == a13.a) {
                                    objT2 = new f9g((byte) 20);
                                    uu5Var2.t0(objT2);
                                }
                                sr9VarJ0 = leg.J0(a8e.b(sr9VarJ0, true, (gt5) objT2), 0.0f, h7e.b0(uu5Var2), 0.0f, 0.0f, 13);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-2119398202);
                                uu5Var2.r(false);
                            }
                            sr9 sr9VarK = sr9Var.K(sr9VarJ0);
                            bv3.A(R.string.default_error_message, uu5Var2);
                            sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                            s0h s0hVar4 = s0hVar3;
                            h1g h1gVar = new h1g(s0hVar4.i);
                            String str2 = str;
                            boolean z10 = z3;
                            boolean z11 = z7;
                            vbd vbdVar4 = vbdVar3;
                            c3a c3aVar2 = c3aVar;
                            dbg.i(str2, gt5Var, sr9VarA, z10, t5hVarE2, xd7Var4, vd7Var3, z11, i30, i31, vbdVar4, null, c3aVar2, h1gVar, ul8.N(-1189274459, new s10(str2, z10, z11, vbdVar4, c3aVar2, cz2Var15, cz2Var6, cz2Var12, cz2Var13, s0hVar4, fjeVarB), uu5Var2), uu5Var2, 0, 4096);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 56);
                t5hVar2 = t5hVar3;
                cz2Var9 = cz2Var14;
                z6 = z3;
                xd7Var2 = xd7Var4;
                vd7Var2 = vd7Var3;
                z5 = z7;
                i29 = i30;
                i28 = i31;
                vbdVar2 = vbdVar3;
                cz2Var10 = cz2Var6;
                cz2Var8 = cz2Var12;
                fjeVar2 = fjeVarB;
                s0hVar2 = s0hVar3;
                cz2Var11 = cz2Var13;
            } else {
                uu5Var.b0();
                cz2Var8 = cz2Var3;
                vbdVar2 = vbdVar;
                xd7Var2 = xd7Var;
                vd7Var2 = vd7Var;
                z5 = z2;
                i28 = i2;
                fjeVar2 = fjeVar;
                s0hVar2 = s0hVar;
                cz2Var9 = cz2Var5;
                cz2Var10 = cz2Var6;
                z6 = z3;
                i29 = i;
                cz2Var11 = cz2Var7;
                t5hVar2 = t5hVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: cva
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i3 | 1);
                        int iK2 = nal.K(i4);
                        int iK3 = nal.K(i5);
                        wj7.n(str, gt5Var, sr9Var, z6, t5hVar2, cz2Var9, cz2Var10, cz2Var8, cz2Var11, vbdVar2, xd7Var2, vd7Var2, z5, i29, i28, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i6);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 3072;
        z3 = z;
        i8 = i7 | 24576;
        if ((i3 & 196608) == 0) {
            if ((i6 & 32) == 0) {
                i34 = 65536;
            } else {
                i34 = 65536;
            }
            i8 |= i34;
        }
        i9 = i6 & 64;
        if (i9 != 0) {
            i8 |= 1572864;
            cz2Var5 = cz2Var;
        } else {
            cz2Var5 = cz2Var;
            if ((i3 & 1572864) == 0) {
                if (uu5Var.i(cz2Var5)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i8 |= i10;
            }
        }
        i11 = i6 & 128;
        if (i11 != 0) {
            i8 |= 12582912;
            cz2Var6 = cz2Var2;
        } else {
            cz2Var6 = cz2Var2;
            if ((i3 & 12582912) == 0) {
                if (uu5Var.i(cz2Var6)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
        }
        i13 = i8 | 100663296;
        i14 = i6 & 512;
        if (i14 != 0) {
            i13 = i8 | 905969664;
        } else if ((i3 & 805306368) == 0) {
            if (uu5Var.i(cz2Var3)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i13 |= i15;
        }
        i16 = i6 & 1024;
        if (i16 != 0) {
            cz2Var7 = cz2Var4;
            if ((i4 & 6) == 0) {
                if (uu5Var.i(cz2Var7)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i19 = i4 | i18;
            } else {
                i17 = i4;
            }
            i20 = i17 | 28080;
            i21 = i6 & 32768;
            if (i21 != 0) {
                i20 = 224688 | i17;
            } else if ((i4 & 196608) == 0) {
                if (uu5Var.g(xd7Var)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i20 |= i22;
            }
            i23 = i6 & 65536;
            if (i23 != 0) {
                i20 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                i20 |= uu5Var.g(vd7Var) ? 1048576 : 524288;
            }
            i24 = i6 & 131072;
            if (i24 != 0) {
                i20 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                i20 |= uu5Var.h(z2) ? 8388608 : 4194304;
            }
            if ((i4 & 100663296) == 0) {
                if ((i6 & 262144) == 0) {
                    i33 = 33554432;
                } else {
                    i33 = 33554432;
                }
                i20 |= i33;
            }
            i25 = i6 & 524288;
            if (i25 != 0) {
                i20 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                i20 |= uu5Var.e(i2) ? 536870912 : 268435456;
            }
            i26 = i5 | 6;
            if ((i5 & 48) == 0) {
                if ((i6 & 2097152) == 0) {
                    i32 = 16;
                } else {
                    i32 = 16;
                }
                i26 |= i32;
            }
            if ((i6 & 4194304) == 0) {
                i27 = 128;
            } else {
                i27 = 128;
            }
            int i310 = i26 | i27;
            int i311 = i20;
            if ((i13 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (uu5Var.Y(i13 & 1, z4)) {
                uu5Var.d0();
                if ((i3 & 1) != 0) {
                    if (i35 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 32) != 0) {
                        t5hVar3 = (t5h) uu5Var.k(r4h.a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    if (i9 != 0) {
                        cz2Var5 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    }
                    if (i14 != 0) {
                        cz2Var12 = null;
                    } else {
                        cz2Var12 = cz2Var3;
                    }
                    if (i16 == 0) {
                    }
                    vbdVar3 = bgd.O;
                    if (i21 != 0) {
                        xd7Var3 = xd7.e;
                    } else {
                        xd7Var3 = xd7Var;
                    }
                    if (i23 != 0) {
                        vd7Var3 = vd7.e;
                    } else {
                        vd7Var3 = vd7Var;
                    }
                    if (i24 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if ((i6 & 262144) == 0) {
                        i30 = i;
                    } else if (z7) {
                        i30 = 1;
                    } else {
                        i30 = Integer.MAX_VALUE;
                    }
                    if (i25 == 0) {
                    }
                    if ((i6 & 2097152) != 0) {
                        fjeVarB = kje.b(4, uu5Var);
                    } else {
                        fjeVarB = fjeVar;
                    }
                    if ((i6 & 4194304) != 0) {
                        z8 = false;
                        s0hVarK = g.k(6, uu5Var);
                        t5hVar3 = t5hVar3;
                    } else {
                        z8 = false;
                        s0hVarK = s0hVar;
                    }
                    xd7Var4 = xd7Var3;
                    cz2Var14 = cz2Var5;
                    r2 = z8;
                    s0hVar3 = s0hVarK;
                } else {
                    if (i35 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 32) != 0) {
                        t5hVar3 = (t5h) uu5Var.k(r4h.a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    if (i9 != 0) {
                        cz2Var5 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    }
                    if (i14 != 0) {
                        cz2Var12 = null;
                    } else {
                        cz2Var12 = cz2Var3;
                    }
                    if (i16 == 0) {
                    }
                    vbdVar3 = bgd.O;
                    if (i21 != 0) {
                        xd7Var3 = xd7.e;
                    } else {
                        xd7Var3 = xd7Var;
                    }
                    if (i23 != 0) {
                        vd7Var3 = vd7.e;
                    } else {
                        vd7Var3 = vd7Var;
                    }
                    if (i24 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if ((i6 & 262144) == 0) {
                        i30 = i;
                    } else if (z7) {
                        i30 = 1;
                    } else {
                        i30 = Integer.MAX_VALUE;
                    }
                    if (i25 == 0) {
                    }
                    if ((i6 & 2097152) != 0) {
                        fjeVarB = kje.b(4, uu5Var);
                    } else {
                        fjeVarB = fjeVar;
                    }
                    if ((i6 & 4194304) != 0) {
                        z8 = false;
                        s0hVarK = g.k(6, uu5Var);
                        t5hVar3 = t5hVar3;
                    } else {
                        z8 = false;
                        s0hVarK = s0hVar;
                    }
                    xd7Var4 = xd7Var3;
                    cz2Var14 = cz2Var5;
                    r2 = z8;
                    s0hVar3 = s0hVarK;
                }
                uu5Var.s();
                uu5Var.i0(1310000147);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                uu5Var.r(r2);
                uu5Var.i0(1981926178);
                jC = t5hVar3.c();
                if (jC == 16) {
                    jC = s0hVar3.b(z3, r2, ((Boolean) zr4.z(c3aVar, uu5Var, r2).getValue()).booleanValue());
                }
                long j3 = jC;
                uu5Var.r(r2);
                final t5h t5hVarE3 = t5hVar3.e(new t5h(j3, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
                ick.c(k5h.a.a(s0hVar3.k), ul8.N(1874034984, new ut5() { // from class: zua
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            cz2 cz2Var15 = cz2Var14;
                            boolean z9 = cz2Var15 != null;
                            sr9 sr9VarJ0 = pr9.q;
                            if (z9) {
                                uu5Var2.i0(-2119688641);
                                Object objT2 = uu5Var2.T();
                                if (objT2 == a13.a) {
                                    objT2 = new f9g((byte) 20);
                                    uu5Var2.t0(objT2);
                                }
                                sr9VarJ0 = leg.J0(a8e.b(sr9VarJ0, true, (gt5) objT2), 0.0f, h7e.b0(uu5Var2), 0.0f, 0.0f, 13);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-2119398202);
                                uu5Var2.r(false);
                            }
                            sr9 sr9VarK = sr9Var.K(sr9VarJ0);
                            bv3.A(R.string.default_error_message, uu5Var2);
                            sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                            s0h s0hVar4 = s0hVar3;
                            h1g h1gVar = new h1g(s0hVar4.i);
                            String str2 = str;
                            boolean z10 = z3;
                            boolean z11 = z7;
                            vbd vbdVar4 = vbdVar3;
                            c3a c3aVar2 = c3aVar;
                            dbg.i(str2, gt5Var, sr9VarA, z10, t5hVarE3, xd7Var4, vd7Var3, z11, i30, i31, vbdVar4, null, c3aVar2, h1gVar, ul8.N(-1189274459, new s10(str2, z10, z11, vbdVar4, c3aVar2, cz2Var15, cz2Var6, cz2Var12, cz2Var13, s0hVar4, fjeVarB), uu5Var2), uu5Var2, 0, 4096);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 56);
                t5hVar2 = t5hVar3;
                cz2Var9 = cz2Var14;
                z6 = z3;
                xd7Var2 = xd7Var4;
                vd7Var2 = vd7Var3;
                z5 = z7;
                i29 = i30;
                i28 = i31;
                vbdVar2 = vbdVar3;
                cz2Var10 = cz2Var6;
                cz2Var8 = cz2Var12;
                fjeVar2 = fjeVarB;
                s0hVar2 = s0hVar3;
                cz2Var11 = cz2Var13;
            } else {
                uu5Var.b0();
                cz2Var8 = cz2Var3;
                vbdVar2 = vbdVar;
                xd7Var2 = xd7Var;
                vd7Var2 = vd7Var;
                z5 = z2;
                i28 = i2;
                fjeVar2 = fjeVar;
                s0hVar2 = s0hVar;
                cz2Var9 = cz2Var5;
                cz2Var10 = cz2Var6;
                z6 = z3;
                i29 = i;
                cz2Var11 = cz2Var7;
                t5hVar2 = t5hVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: cva
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i3 | 1);
                        int iK2 = nal.K(i4);
                        int iK3 = nal.K(i5);
                        wj7.n(str, gt5Var, sr9Var, z6, t5hVar2, cz2Var9, cz2Var10, cz2Var8, cz2Var11, vbdVar2, xd7Var2, vd7Var2, z5, i29, i28, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i6);
                        return woi.a;
                    }
                };
            }
        }
        i19 = i4 | 6;
        cz2Var7 = cz2Var4;
        i17 = i19;
        i20 = i17 | 28080;
        i21 = i6 & 32768;
        if (i21 != 0) {
            i20 = 224688 | i17;
        } else if ((i4 & 196608) == 0) {
            if (uu5Var.g(xd7Var)) {
                i22 = 131072;
            } else {
                i22 = 65536;
            }
            i20 |= i22;
        }
        i23 = i6 & 65536;
        if (i23 != 0) {
            i20 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            i20 |= uu5Var.g(vd7Var) ? 1048576 : 524288;
        }
        i24 = i6 & 131072;
        if (i24 != 0) {
            i20 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            i20 |= uu5Var.h(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            if ((i6 & 262144) == 0) {
                i33 = 33554432;
            } else {
                i33 = 33554432;
            }
            i20 |= i33;
        }
        i25 = i6 & 524288;
        if (i25 != 0) {
            i20 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i20 |= uu5Var.e(i2) ? 536870912 : 268435456;
        }
        i26 = i5 | 6;
        if ((i5 & 48) == 0) {
            if ((i6 & 2097152) == 0) {
                i32 = 16;
            } else {
                i32 = 16;
            }
            i26 |= i32;
        }
        if ((i6 & 4194304) == 0) {
            i27 = 128;
        } else {
            i27 = 128;
        }
        int i312 = i26 | i27;
        int i313 = i20;
        if ((i13 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i13 & 1, z4)) {
            uu5Var.d0();
            if ((i3 & 1) != 0) {
                if (i35 != 0) {
                    z3 = true;
                }
                if ((i6 & 32) != 0) {
                    t5hVar3 = (t5h) uu5Var.k(r4h.a);
                } else {
                    t5hVar3 = t5hVar;
                }
                if (i9 != 0) {
                    cz2Var5 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                }
                if (i14 != 0) {
                    cz2Var12 = null;
                } else {
                    cz2Var12 = cz2Var3;
                }
                if (i16 == 0) {
                }
                vbdVar3 = bgd.O;
                if (i21 != 0) {
                    xd7Var3 = xd7.e;
                } else {
                    xd7Var3 = xd7Var;
                }
                if (i23 != 0) {
                    vd7Var3 = vd7.e;
                } else {
                    vd7Var3 = vd7Var;
                }
                if (i24 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if ((i6 & 262144) == 0) {
                    i30 = i;
                } else if (z7) {
                    i30 = 1;
                } else {
                    i30 = Integer.MAX_VALUE;
                }
                if (i25 == 0) {
                }
                if ((i6 & 2097152) != 0) {
                    fjeVarB = kje.b(4, uu5Var);
                } else {
                    fjeVarB = fjeVar;
                }
                if ((i6 & 4194304) != 0) {
                    z8 = false;
                    s0hVarK = g.k(6, uu5Var);
                    t5hVar3 = t5hVar3;
                } else {
                    z8 = false;
                    s0hVarK = s0hVar;
                }
                xd7Var4 = xd7Var3;
                cz2Var14 = cz2Var5;
                r2 = z8;
                s0hVar3 = s0hVarK;
            } else {
                if (i35 != 0) {
                    z3 = true;
                }
                if ((i6 & 32) != 0) {
                    t5hVar3 = (t5h) uu5Var.k(r4h.a);
                } else {
                    t5hVar3 = t5hVar;
                }
                if (i9 != 0) {
                    cz2Var5 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                }
                if (i14 != 0) {
                    cz2Var12 = null;
                } else {
                    cz2Var12 = cz2Var3;
                }
                if (i16 == 0) {
                }
                vbdVar3 = bgd.O;
                if (i21 != 0) {
                    xd7Var3 = xd7.e;
                } else {
                    xd7Var3 = xd7Var;
                }
                if (i23 != 0) {
                    vd7Var3 = vd7.e;
                } else {
                    vd7Var3 = vd7Var;
                }
                if (i24 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if ((i6 & 262144) == 0) {
                    i30 = i;
                } else if (z7) {
                    i30 = 1;
                } else {
                    i30 = Integer.MAX_VALUE;
                }
                if (i25 == 0) {
                }
                if ((i6 & 2097152) != 0) {
                    fjeVarB = kje.b(4, uu5Var);
                } else {
                    fjeVarB = fjeVar;
                }
                if ((i6 & 4194304) != 0) {
                    z8 = false;
                    s0hVarK = g.k(6, uu5Var);
                    t5hVar3 = t5hVar3;
                } else {
                    z8 = false;
                    s0hVarK = s0hVar;
                }
                xd7Var4 = xd7Var3;
                cz2Var14 = cz2Var5;
                r2 = z8;
                s0hVar3 = s0hVarK;
            }
            uu5Var.s();
            uu5Var.i0(1310000147);
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3aVar = (c3a) objT;
            uu5Var.r(r2);
            uu5Var.i0(1981926178);
            jC = t5hVar3.c();
            if (jC == 16) {
                jC = s0hVar3.b(z3, r2, ((Boolean) zr4.z(c3aVar, uu5Var, r2).getValue()).booleanValue());
            }
            long j4 = jC;
            uu5Var.r(r2);
            final t5h t5hVarE4 = t5hVar3.e(new t5h(j4, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214));
            ick.c(k5h.a.a(s0hVar3.k), ul8.N(1874034984, new ut5() { // from class: zua
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        cz2 cz2Var15 = cz2Var14;
                        boolean z9 = cz2Var15 != null;
                        sr9 sr9VarJ0 = pr9.q;
                        if (z9) {
                            uu5Var2.i0(-2119688641);
                            Object objT2 = uu5Var2.T();
                            if (objT2 == a13.a) {
                                objT2 = new f9g((byte) 20);
                                uu5Var2.t0(objT2);
                            }
                            sr9VarJ0 = leg.J0(a8e.b(sr9VarJ0, true, (gt5) objT2), 0.0f, h7e.b0(uu5Var2), 0.0f, 0.0f, 13);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-2119398202);
                            uu5Var2.r(false);
                        }
                        sr9 sr9VarK = sr9Var.K(sr9VarJ0);
                        bv3.A(R.string.default_error_message, uu5Var2);
                        sr9 sr9VarA = ttf.a(sr9VarK, 280.0f, 56.0f);
                        s0h s0hVar4 = s0hVar3;
                        h1g h1gVar = new h1g(s0hVar4.i);
                        String str2 = str;
                        boolean z10 = z3;
                        boolean z11 = z7;
                        vbd vbdVar4 = vbdVar3;
                        c3a c3aVar2 = c3aVar;
                        dbg.i(str2, gt5Var, sr9VarA, z10, t5hVarE4, xd7Var4, vd7Var3, z11, i30, i31, vbdVar4, null, c3aVar2, h1gVar, ul8.N(-1189274459, new s10(str2, z10, z11, vbdVar4, c3aVar2, cz2Var15, cz2Var6, cz2Var12, cz2Var13, s0hVar4, fjeVarB), uu5Var2), uu5Var2, 0, 4096);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 56);
            t5hVar2 = t5hVar3;
            cz2Var9 = cz2Var14;
            z6 = z3;
            xd7Var2 = xd7Var4;
            vd7Var2 = vd7Var3;
            z5 = z7;
            i29 = i30;
            i28 = i31;
            vbdVar2 = vbdVar3;
            cz2Var10 = cz2Var6;
            cz2Var8 = cz2Var12;
            fjeVar2 = fjeVarB;
            s0hVar2 = s0hVar3;
            cz2Var11 = cz2Var13;
        } else {
            uu5Var.b0();
            cz2Var8 = cz2Var3;
            vbdVar2 = vbdVar;
            xd7Var2 = xd7Var;
            vd7Var2 = vd7Var;
            z5 = z2;
            i28 = i2;
            fjeVar2 = fjeVar;
            s0hVar2 = s0hVar;
            cz2Var9 = cz2Var5;
            cz2Var10 = cz2Var6;
            z6 = z3;
            i29 = i;
            cz2Var11 = cz2Var7;
            t5hVar2 = t5hVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: cva
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i3 | 1);
                    int iK2 = nal.K(i4);
                    int iK3 = nal.K(i5);
                    wj7.n(str, gt5Var, sr9Var, z6, t5hVar2, cz2Var9, cz2Var10, cz2Var8, cz2Var11, vbdVar2, xd7Var2, vd7Var2, z5, i29, i28, fjeVar2, s0hVar2, (uu5) obj, iK, iK2, iK3, i6);
                    return woi.a;
                }
            };
        }
    }

    public static final void o(List list, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        List listN;
        List listN2;
        float f2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        list.getClass();
        uu5Var.k0(1671427663);
        char c2 = 4;
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            boolean z = (i4 & 14) == 4 || ((i4 & 8) != 0 && uu5Var.g(list));
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = ql2.q1(list, 4);
                uu5Var.t0(objT);
            }
            List list2 = (List) objT;
            int size = list2.size();
            float f3 = 8.0f;
            if (size == 1) {
                listN = bn1.N(fValueOf);
            } else if (size != 2) {
                listN = size != 3 ? bn1.O(Float.valueOf(-8.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f), Float.valueOf(8.0f)) : bn1.O(Float.valueOf(-6.0f), fValueOf, Float.valueOf(6.0f));
            } else {
                listN = bn1.O(Float.valueOf(-4.0f), Float.valueOf(4.0f));
            }
            int size2 = list2.size();
            if (size2 == 1) {
                listN2 = bn1.N(new cf4(0.0f));
            } else if (size2 != 2) {
                listN2 = size2 != 3 ? bn1.O(new cf4(-36.0f), new cf4(-12.0f), new cf4(12.0f), new cf4(36.0f)) : bn1.O(new cf4(-24.0f), new cf4(0.0f), new cf4(24.0f));
            } else {
                listN2 = bn1.O(new cf4(-16.0f), new cf4(16.0f));
            }
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            Iterator itP = b3.p(uu5Var, sr9VarF0, akd.w, -1038563291, list2);
            int i5 = 0;
            while (itP.hasNext()) {
                Object next = itP.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                String str = (String) next;
                sr9 sr9VarG = tl8.G(pr9Var, ((cf4) ((i5 < 0 || i5 >= listN2.size()) ? new cf4(f2) : listN2.get(i5))).q, f2, i3);
                boolean zI = uu5Var.i(listN) | uu5Var.e(i5);
                Object objT2 = uu5Var.T();
                if (zI || objT2 == jy1Var) {
                    objT2 = new ra((Object) listN, i5, (byte) 6);
                    uu5Var.t0(objT2);
                }
                gjg.a(ttf.q(ick.Z(sr9VarG, (gt5) objT2), 80.0f, 120.0f), new z3g(f3, f3, f3, f3), ((pl8) uu5Var.k(sl8.a)).a.r, 0L, 2.0f, (i5 << 1) + 4, null, ul8.N(602748822, new yk(str, (byte) 26), uu5Var), uu5Var, 12607488, 72);
                listN2 = listN2;
                f3 = 8.0f;
                c2 = c2;
                i5 = i6;
                pr9Var = pr9Var;
                jy1Var = jy1Var;
                listN = listN;
                i3 = 2;
                f2 = 0.0f;
            }
            uu5Var.r(false);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pd(list, sr9Var2, i, (byte) 2);
        }
    }

    public static final void p(b3j b3jVar, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-197745784);
        int i3 = i | (uu5Var.i(b3jVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            ynh ynhVar = b3jVar.a;
            int iOrdinal = b3jVar.b.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.watch_provider_stream;
            } else if (iOrdinal == 1) {
                i2 = R.string.watch_provider_free;
            } else if (iOrdinal == 2) {
                i2 = R.string.watch_provider_free_ads;
            } else if (iOrdinal == 3) {
                i2 = R.string.watch_provider_rent;
            } else if (iOrdinal == 4) {
                i2 = R.string.watch_provider_buy;
            } else {
                if (iOrdinal != 5) {
                    qp3.c();
                    return;
                }
                i2 = R.string.watch_provider_rent_buy;
            }
            gjg.c(et5Var, null, false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), wl2.c(0.6f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, null, ul8.N(-1472771245, new kj4((Object) ynhVar, (Object) ual.d0(i2, uu5Var), (byte) 21), uu5Var), uu5Var, (i3 >> 3) & 14, 998);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(b3jVar, et5Var, i, (byte) 22);
        }
    }

    public static final void q(final boolean z, final v2 v2Var, final String str, final boolean z2, uu5 uu5Var, final int i) {
        v2 v2Var2;
        String str2;
        f0d f0dVarW;
        ut5 ut5Var;
        v2Var.getClass();
        uu5Var.k0(-978184111);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            if (z2 || !v2Var.isEmpty()) {
                v2Var2 = v2Var;
                str2 = str;
                Context context = (Context) uu5Var.k(st.b);
                sr9 sr9VarJ0 = leg.J0(leg.H0(pr9.q, 16.0f, 0.0f, 2), 0.0f, z ? 16.0f : 0.0f, 0.0f, 0.0f, 13);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
                Boolean boolValueOf = Boolean.valueOf(z2);
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new md9((byte) 3);
                    uu5Var.t0(objT);
                }
                rn3.b(boolValueOf, null, (gt5) objT, null, "watchProvidersTransition", null, ul8.N(-1080974344, new vb((Object) v2Var2, (Object) str2, (Object) context, (byte) 8), uu5Var), uu5Var, ((i2 >> 9) & 14) | 1597824, 42);
                uu5Var.r(true);
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 1;
                ut5Var = new ut5(z, v2Var, str, z2, i, b2) { // from class: ld9
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ boolean t;
                    public final /* synthetic */ v2 u;
                    public final /* synthetic */ String v;
                    public final /* synthetic */ boolean w;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                wj7.q(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                wj7.q(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        v2Var2 = v2Var;
        str2 = str;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 0;
            final v2 v2Var3 = v2Var2;
            final String str3 = str2;
            ut5Var = new ut5(z, v2Var3, str3, z2, i, b3) { // from class: ld9
                public final /* synthetic */ byte q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ v2 u;
                public final /* synthetic */ String v;
                public final /* synthetic */ boolean w;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            wj7.q(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            wj7.q(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[Catch: d97 -> 0x01ab, TryCatch #3 {d97 -> 0x01ab, blocks: (B:34:0x00d0, B:36:0x00d4, B:38:0x00da, B:40:0x00e9, B:46:0x00fb, B:48:0x0111, B:52:0x0126), top: B:97:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[Catch: d97 -> 0x01ab, TryCatch #3 {d97 -> 0x01ab, blocks: (B:34:0x00d0, B:36:0x00d4, B:38:0x00da, B:40:0x00e9, B:46:0x00fb, B:48:0x0111, B:52:0x0126), top: B:97:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:51:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0177 -> B:18:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object r(defpackage.dl7 r28, int r29, int r30, int r31, defpackage.w04 r32, defpackage.la3 r33) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj7.r(dl7, int, int, int, w04, la3):java.lang.Object");
    }

    public static final boolean s(boolean z, dl7 dl7Var, int i, int i2) {
        if (z) {
            if (dl7Var.c() <= i) {
                return dl7Var.c() == i && dl7Var.d() > i2;
            }
            return true;
        }
        if (dl7Var.c() >= i) {
            return dl7Var.c() == i && dl7Var.d() < i2;
        }
        return true;
    }

    public static final List t(boolean z) {
        c18 c18Var = c18.w;
        c18 c18Var2 = c18.v;
        c18 c18Var3 = c18.u;
        c18 c18Var4 = c18.x;
        c18 c18Var5 = c18.t;
        c18 c18Var6 = c18.q;
        if (z) {
            return bn1.O(c18Var6, c18Var5, c18Var4, c18Var3, c18Var2, c18Var);
        }
        return bn1.O(c18Var6, c18Var5, c18Var4, c18Var3, c18Var2, c18Var, c18.y, c18.z, c18.A, c18.B, c18.C);
    }

    public static final void u(sla slaVar, Object obj, yb3 yb3Var) {
        at3 at3VarV = v(slaVar, obj, null);
        if (at3VarV != null) {
            rn3.D(yb3Var, at3VarV);
        }
    }

    public static final at3 v(sla slaVar, Object obj, at3 at3Var) {
        try {
            slaVar.j(obj);
            return at3Var;
        } catch (Throwable th) {
            if (at3Var == null || at3Var.getCause() == th) {
                return new at3(bjb.o("Exception in undelivered element handler for ", obj), th, (byte) 7);
            }
            gq4.G(at3Var, th);
            return at3Var;
        }
    }

    public static final boolean x(kn3 kn3Var, int i, int i2) {
        LinkedHashMap linkedHashMap = kn3Var.a;
        if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
            return false;
        }
        Map map = (Map) linkedHashMap.get(Integer.valueOf(i));
        if (map == null) {
            map = np4.q;
        }
        return map.containsKey(Integer.valueOf(i2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public static final List y(kn3 kn3Var, int i, int i2) {
        k3b k3bVar;
        boolean z;
        LinkedHashMap linkedHashMap = kn3Var.a;
        if (i == i2) {
            return mp4.q;
        }
        boolean z2 = i2 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (z2) {
                if (i >= i2) {
                    return arrayList;
                }
                TreeMap treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                if (treeMap != null) {
                    k3bVar = new k3b(treeMap, treeMap.descendingKeySet());
                } else {
                    k3bVar = null;
                }
            } else {
                if (i <= i2) {
                    return arrayList;
                }
                TreeMap treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                if (treeMap2 == null) {
                    k3bVar = null;
                } else {
                    k3bVar = new k3b(treeMap2, treeMap2.keySet());
                }
            }
            if (k3bVar == null) {
                break;
            }
            Map map = (Map) k3bVar.q;
            Iterator it = ((Iterable) k3bVar.t).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                if (!z2) {
                    if (i2 <= iIntValue && iIntValue < i) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        obj.getClass();
                        arrayList.add(obj);
                        z = true;
                        i = iIntValue;
                        break;
                        break;
                    }
                } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    obj2.getClass();
                    arrayList.add(obj2);
                    z = true;
                    i = iIntValue;
                    break;
                }
            }
        } while (z);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x004f A[FALL_THROUGH, PHI: r0
      0x004f: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v1 java.lang.String), (r0v1 java.lang.String), (r0v3 java.lang.String) binds: [B:17:0x003a, B:21:0x0049, B:22:0x004b, B:23:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    public static String z(e eVar, kag kagVar) {
        String strQ;
        int i;
        String str;
        int i2;
        kagVar.getClass();
        int[] iArr = lla.b;
        String str2 = "Play Store";
        switch (iArr[eVar.ordinal()]) {
            case 1:
                int i3 = lla.a[kagVar.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        str2 = "Amazon Appstore";
                    } else if (i3 != 3) {
                        str2 = null;
                    } else {
                        str2 = "Galaxy Store";
                    }
                }
                if (str2 != null) {
                    i = iArr[eVar.ordinal()];
                    str = "a";
                    switch (i) {
                        case 1:
                            i2 = lla.a[kagVar.ordinal()];
                            if (i2 != 1 && i2 == 2) {
                                str = "an";
                                break;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            StringBuilder sb = new StringBuilder("You have configured the SDK with ");
                            sb.append(str);
                            sb.append(' ');
                            sb.append(str2);
                            sb.append(" API key, but there are no ");
                            strQ = tb2.q(sb, str2, " products registered in the RevenueCat dashboard for your offerings.");
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                } else {
                    strQ = "You have configured the SDK with an API key from a store that has no products registered in the RevenueCat dashboard for your offerings.";
                }
                return strQ.concat(" If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty");
            case 2:
                if (str2 != null) {
                    i = iArr[eVar.ordinal()];
                    str = "a";
                    switch (i) {
                        case 1:
                            i2 = lla.a[kagVar.ordinal()];
                            if (i2 != 1) {
                                str = "an";
                                break;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            StringBuilder sb2 = new StringBuilder("You have configured the SDK with ");
                            sb2.append(str);
                            sb2.append(' ');
                            sb2.append(str2);
                            sb2.append(" API key, but there are no ");
                            strQ = tb2.q(sb2, str2, " products registered in the RevenueCat dashboard for your offerings.");
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                } else {
                    strQ = "You have configured the SDK with an API key from a store that has no products registered in the RevenueCat dashboard for your offerings.";
                }
                return strQ.concat(" If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty");
            case 3:
                str2 = "Test Store";
                if (str2 != null) {
                    i = iArr[eVar.ordinal()];
                    str = "a";
                    switch (i) {
                        case 1:
                            i2 = lla.a[kagVar.ordinal()];
                            if (i2 != 1) {
                                str = "an";
                                break;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            StringBuilder sb3 = new StringBuilder("You have configured the SDK with ");
                            sb3.append(str);
                            sb3.append(' ');
                            sb3.append(str2);
                            sb3.append(" API key, but there are no ");
                            strQ = tb2.q(sb3, str2, " products registered in the RevenueCat dashboard for your offerings.");
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                } else {
                    strQ = "You have configured the SDK with an API key from a store that has no products registered in the RevenueCat dashboard for your offerings.";
                }
                return strQ.concat(" If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty");
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str2 = null;
                if (str2 != null) {
                    i = iArr[eVar.ordinal()];
                    str = "a";
                    switch (i) {
                        case 1:
                            i2 = lla.a[kagVar.ordinal()];
                            if (i2 != 1) {
                                str = "an";
                                break;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            StringBuilder sb4 = new StringBuilder("You have configured the SDK with ");
                            sb4.append(str);
                            sb4.append(' ');
                            sb4.append(str2);
                            sb4.append(" API key, but there are no ");
                            strQ = tb2.q(sb4, str2, " products registered in the RevenueCat dashboard for your offerings.");
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                } else {
                    strQ = "You have configured the SDK with an API key from a store that has no products registered in the RevenueCat dashboard for your offerings.";
                }
                return strQ.concat(" If you don't want to use the offerings system, you can safely ignore this message. To configure offerings and their products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty");
            default:
                qp3.c();
                return null;
        }
    }
}
