package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.cinopsys.movieshows.R;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lt4 {
    public static jw6 a = null;
    public static jw6 b = null;
    public static jw6 c = null;
    public static jw6 d = null;
    public static jw6 e = null;
    public static jw6 f = null;
    public static jw6 g = null;
    public static jw6 h = null;
    public static jw6 i = null;
    public static jw6 j = null;
    public static jw6 k = null;
    public static jw6 l = null;
    public static jw6 m = null;
    public static jw6 n = null;
    public static jw6 o = null;
    public static boolean p = false;
    public static Method q = null;
    public static boolean r = false;
    public static Field s;
    public static jw6 t;

    public static final Serializable A(wa7 wa7Var) {
        LinkedHashMap linkedHashMap = null;
        Long lValueOf = null;
        if (wa7Var instanceof zb7) {
            zb7 zb7VarH = xa7.h(wa7Var);
            if (zb7VarH.f()) {
                return zb7VarH.d();
            }
            Serializable serializableD = xa7.d(zb7VarH);
            if (serializableD != null || (serializableD = xa7.f(zb7VarH)) != null) {
                return serializableD;
            }
            try {
                lValueOf = Long.valueOf(xa7.i(zb7VarH));
            } catch (ua7 unused) {
            }
            if (lValueOf != null) {
                return lValueOf;
            }
            Serializable serializableQ0 = ddg.q0(zb7VarH.d());
            return (serializableQ0 == null && (serializableQ0 = ddg.p0(zb7VarH.d())) == null) ? xa7.e(zb7VarH) : serializableQ0;
        }
        if (wa7Var instanceof ja7) {
            f17 f17Var = xa7.a;
            ja7 ja7Var = (ja7) wa7Var;
            ArrayList arrayList = new ArrayList(rl2.t0(ja7Var, 10));
            Iterator it = ja7Var.q.iterator();
            while (it.hasNext()) {
                arrayList.add(A((wa7) it.next()));
            }
            return arrayList;
        }
        if (wa7Var instanceof pb7) {
            Set<Map.Entry> setEntrySet = xa7.g(wa7Var).q.entrySet();
            int iQ = kk8.Q(rl2.t0(setEntrySet, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap = new LinkedHashMap(iQ);
            for (Map.Entry entry : setEntrySet) {
                linkedHashMap.put(entry.getKey(), A((wa7) entry.getValue()));
            }
        }
        return linkedHashMap;
    }

    public static final jw6 B() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(16.5f, 3.0f);
        q6bVarI.e(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
        q6bVarI.d(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
        q6bVarI.d(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        q6bVarI.e(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
        q6bVarI.h(12.0f, 21.35f);
        q6bVarI.i(1.45f, -1.32f);
        q6bVarI.d(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
        q6bVarI.d(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        q6bVarI.c();
        q6bVarI.j(12.1f, 18.55f);
        q6bVarI.i(-0.1f, 0.1f);
        q6bVarI.i(-0.1f, -0.1f);
        q6bVarI.d(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        q6bVarI.d(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        q6bVarI.e(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        q6bVarI.g(1.87f);
        q6bVarI.d(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        q6bVarI.e(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        q6bVarI.e(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002b  */
    /* JADX WARN: Code duplicated, block: B:24:0x002d  */
    public static int C(int i2) {
        if (i2 == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 6;
        if (i3 < 34) {
            switch (i2) {
                case 21:
                case 23:
                case 26:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i2 = 4;
                    break;
                case 25:
                    i2 = 0;
                    break;
            }
        }
        if (i3 >= 30) {
            i4 = i2;
        } else if (i2 == 12) {
            i4 = 1;
        } else if (i2 != 13) {
            if (i2 == 16) {
                i4 = 1;
            } else if (i2 == 17) {
                i4 = 0;
            } else {
                i4 = i2;
            }
        }
        if (i3 >= 27 || !(i4 == 7 || i4 == 8 || i4 == 9)) {
            return i4;
        }
        return -1;
    }

    public static final jw6 D() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.FileOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(15.0f, 22.0f);
        q6bVar.f(6.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        q6bVar.n(4.0f);
        q6bVar.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        q6bVar.g(8.0f);
        q6bVar.i(6.0f, 6.0f);
        q6bVar.o(6.0f);
        q6bVar.g(-2.0f);
        q6bVar.n(9.0f);
        q6bVar.g(-5.0f);
        q6bVar.n(4.0f);
        q6bVar.f(6.0f);
        q6bVar.o(16.0f);
        q6bVar.g(9.0f);
        q6bVar.n(22.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 21.66f);
        q6bVar.i(0.0f, -2.24f);
        q6bVar.i(2.95f, 2.95f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.h(20.41f, 18.0f);
        q6bVar.g(2.24f);
        q6bVar.o(-2.0f);
        q6bVar.f(17.0f);
        q6bVar.o(5.66f);
        q6bVar.f(19.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 E() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.GifBox", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 19.0f);
        q6bVar.f(5.0f);
        q6bVar.n(5.0f);
        q6bVar.g(14.0f);
        q6bVar.n(19.0f);
        q6bVar.c();
        q6bVar.j(5.0f, 3.0f);
        q6bVar.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        q6bVar.o(14.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(5.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.f(5.0f);
        q6bVar.c();
        q6bVar.j(11.5f, 14.0f);
        q6bVar.g(1.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(-1.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        cg5.B(q6bVar, 13.5f, 14.0f, 1.0f, -1.5f);
        q6bVar.f(16.0f);
        q6bVar.o(-1.0f);
        q6bVar.g(-1.5f);
        q6bVar.n(11.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-1.0f);
        q6bVar.g(-3.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(9.5f, 12.0f);
        q6bVar.o(1.0f);
        q6bVar.g(-1.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        q6bVar.g(-1.0f);
        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVar.o(2.0f);
        q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVar.g(1.0f);
        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVar.o(-1.0f);
        q6bVar.f(9.5f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 F() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 3.0f);
        q6bVar.o(8.0f);
        q6bVar.g(8.0f);
        cg5.x(q6bVar, 11.0f, 3.0f, 3.0f, 3.0f);
        q6bVar.j(9.0f, 9.0f);
        q6bVar.h(5.0f, 9.0f);
        tb2.C(q6bVar, 5.0f, 5.0f, 4.0f, 4.0f);
        q6bVar.j(3.0f, 13.0f);
        q6bVar.o(8.0f);
        q6bVar.g(8.0f);
        q6bVar.o(-8.0f);
        q6bVar.h(3.0f, 13.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 19.0f);
        q6bVar.h(5.0f, 19.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(4.0f);
        q6bVar.o(4.0f);
        q6bVar.c();
        q6bVar.j(13.0f, 3.0f);
        q6bVar.o(8.0f);
        q6bVar.g(8.0f);
        q6bVar.h(21.0f, 3.0f);
        q6bVar.g(-8.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 9.0f);
        q6bVar.g(-4.0f);
        q6bVar.h(15.0f, 5.0f);
        q6bVar.g(4.0f);
        q6bVar.o(4.0f);
        q6bVar.c();
        q6bVar.j(13.0f, 13.0f);
        q6bVar.o(8.0f);
        q6bVar.g(8.0f);
        q6bVar.o(-8.0f);
        q6bVar.g(-8.0f);
        q6bVar.c();
        cg5.B(q6bVar, 19.0f, 19.0f, -4.0f, -4.0f);
        q6bVar.g(4.0f);
        q6bVar.o(4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 1, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 G() {
        jw6 jw6Var = o;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 2.0f);
        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(13.0f, 17.0f);
        q6bVarI.g(-2.0f);
        q6bVarI.o(-6.0f);
        q6bVarI.g(2.0f);
        q6bVarI.o(6.0f);
        q6bVarI.c();
        q6bVarI.j(13.0f, 9.0f);
        q6bVarI.g(-2.0f);
        q6bVarI.h(11.0f, 7.0f);
        q6bVarI.g(2.0f);
        q6bVarI.o(2.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        o = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 H() {
        jw6 jw6Var = t;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(8.59f, 16.59f));
        arrayList.add(new w6b(13.17f, 12.0f));
        arrayList.add(new w6b(8.59f, 7.41f));
        arrayList.add(new w6b(10.0f, 6.0f));
        arrayList.add(new e7b(6.0f, 6.0f));
        arrayList.add(new e7b(-6.0f, 6.0f));
        arrayList.add(new e7b(-1.41f, -1.41f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        t = jw6VarB;
        return jw6VarB;
    }

    public static ck5 I() {
        return ck5.d;
    }

    public static final boolean J(tn4 tn4Var) {
        String str = null;
        y7e y7eVar = (y7e) tn4Var.a.a(av6.t, null);
        v7e v7eVar = y7eVar != null ? y7eVar.a : null;
        if (v7eVar != null) {
            Object obj = v7eVar.a.get(h8e.a);
            if (obj == null) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                str = (String) list.get(0);
            }
        }
        return str == null || str.length() == 0;
    }

    public static int K(int i2) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i2 <= 0) {
            ds.i(tb2.k(i2, "x (", ") must be > 0"));
            return 0;
        }
        switch (o47.a[roundingMode.ordinal()]) {
            case 1:
                if (!((i2 > 0) & (((i2 + (-1)) & i2) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i2 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i2))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static s25 L(w73 w73Var, s25 s25Var, s25 s25Var2) {
        s25 s25Var3;
        if (s25Var2 != null) {
            if (!w73Var.k(ty1.p0)) {
                return s25Var2;
            }
            if (w73Var.k(ty1.q0)) {
                if (s25Var == null) {
                    s25Var3 = new s25(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535);
                } else {
                    s25Var3 = s25Var;
                }
                return Q(s25Var3, s25Var2);
            }
        }
        return s25Var;
    }

    public static e97 M(Object obj) {
        return new e97(obj);
    }

    public static final k3b N(dw6 dw6Var) {
        int iOrdinal = dw6Var.ordinal();
        if (iOrdinal == 0) {
            return new k3b(new cf4(130.0f), new cf4(195.0f));
        }
        if (iOrdinal == 1) {
            return new k3b(new cf4(240.0f), new cf4(135.0f));
        }
        qp3.c();
        return null;
    }

    public static final exd O(w35 w35Var) {
        String str;
        Integer num;
        w35Var.getClass();
        wh9 wh9Var = w35Var.c;
        if ((wh9Var != wh9.v && wh9Var != wh9.w) || (str = w35Var.p) == null || (num = w35Var.q) == null) {
            return null;
        }
        return new exd(num.intValue(), w35Var.b, wh9Var == wh9.w ? w35Var.r : null, str);
    }

    public static final Throwable P(Throwable th) {
        th.getClass();
        Throwable cause = th;
        while (cause instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) cause;
            if (!cause.equals(cancellationException.getCause())) {
                cause = cancellationException.getCause();
            }
        }
        return cause == null ? th : cause;
    }

    public static s25 Q(s25 s25Var, s25 s25Var2) {
        Integer num = s25Var.b;
        if (num == null) {
            num = s25Var2.b;
        }
        Integer num2 = num;
        Double d2 = s25Var.h;
        if (d2 == null) {
            d2 = s25Var2.h;
        }
        Double d3 = d2;
        Integer num3 = s25Var.c;
        if (num3 == null) {
            num3 = s25Var2.c;
        }
        Integer num4 = num3;
        String str = s25Var.o;
        if (str == null) {
            str = s25Var2.o;
        }
        String str2 = str;
        Integer num5 = s25Var.g;
        if (num5 == null) {
            num5 = s25Var2.g;
        }
        Integer num6 = num5;
        String str3 = s25Var.p;
        if (str3 == null) {
            str3 = s25Var2.p;
        }
        String str4 = str3;
        Double d4 = s25Var.e;
        if (d4 == null) {
            d4 = s25Var2.e;
        }
        Double d5 = d4;
        Integer num7 = s25Var.m;
        if (num7 == null) {
            num7 = s25Var2.m;
        }
        return new s25(s25Var.a, num2, num4, s25Var.d, d5, s25Var.f, num6, d3, s25Var.i, s25Var.j, s25Var.k, s25Var.l, num7, s25Var.n, str2, str4);
    }

    public static final void a(int i2, uu5 uu5Var, sr9 sr9Var, String str) {
        int i3;
        byte b2;
        uu5 uu5Var2 = uu5Var;
        String str2 = str;
        uu5Var2.k0(860601287);
        if ((i2 & 6) == 0) {
            i3 = i2 | (uu5Var2.g(str2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarF0 = leg.F0(ttf.d(sr9Var, 1.0f), 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            b2 = 1;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, i3 & 14, 0, 130042);
            str2 = str;
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c24(str2, sr9Var, i2, b2);
        }
    }

    public static final void b(String str, sr9 sr9Var, boolean z, uu5 uu5Var, int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        float f2;
        float f3;
        uu5Var.k0(1939213270);
        int i5 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            z2 = z;
        } else {
            z2 = z;
            i4 = i5 | (uu5Var.h(z2) ? 256 : 128);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            boolean z4 = i6 != 0 ? false : z2;
            sr9 sr9VarG0 = leg.G0(v76.w(dtk.g(sr9Var, new ma3(26.0f)), wl2.c(0.6f, -72057594037927936L), qt.e), z4 ? 10 : 12, z4 ? 2 : 3);
            Set set = fke.a;
            t5h t5hVar = new t5h(-4294967296L, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182);
            if (z4) {
                f2 = 32.0f;
                f3 = 40.0f;
            } else {
                f2 = 36.0f;
                f3 = 45.0f;
            }
            leg.I(str, sr9VarG0, fke.o(t5hVar, f2, f3, po5.z), null, 0, false, 1, 0, null, uu5Var, (i4 & 14) | 1572864, 952);
            z3 = z4;
        } else {
            uu5Var.b0();
            z3 = z2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kx(str, sr9Var, z3, i2, i3);
        }
    }

    public static final void c(et5 et5Var, gt5 gt5Var, sr9 sr9Var, ml5 ml5Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        ml5 ml5Var2;
        ml5 ml5Var3;
        sr9 sr9Var3;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(652684009);
        int i3 = i2 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | 1408;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                ml5Var3 = (ml5) d26.R(r1d.a(ml5.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                ml5Var3 = ml5Var;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(ml5Var3.e, uu5Var);
            il5 il5Var = ((jl5) e4aVarB.getValue()).e;
            boolean zI = uu5Var.i(ml5Var3);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new cl5(ml5Var3, b2);
                uu5Var.t0(objT);
            }
            ws4 ws4Var = il5.u;
            qx3 qx3VarH = mbc.h(ws4Var, il5Var, (gt5) objT, uu5Var);
            uu5Var.i0(164125160);
            ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                arrayList.add(fo7.a(0, 3, uu5Var));
            }
            uu5Var.r(false);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var);
            cz2 cz2VarN = ul8.N(1842099304, new ob((Object) ws4Var, (Object) ml5Var3, zBooleanValue, (Object) qx3VarH, (Object) e4aVarB, (byte) 13), uu5Var);
            p7b.s(sr9Var3, ul8.N(1995795885, new ag(ea6VarQ, arrayList, qx3VarH, zBooleanValue, cz2VarN, et5Var), uu5Var), null, null, null, 0, 0L, 0L, null, ul8.N(-1644297480, new a62(ea6VarQ, zBooleanValue, cz2VarN, qx3VarH, ws4Var, ml5Var3, arrayList, gt5Var, e4aVarB), uu5Var), uu5Var, 805306422, 508);
            sr9Var2 = sr9Var3;
            ml5Var2 = ml5Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            ml5Var2 = ml5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj(et5Var, gt5Var, (Object) sr9Var2, (pzi) ml5Var2, i2, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0289  */
    /* JADX WARN: Code duplicated, block: B:79:0x0294  */
    /* JADX WARN: Code duplicated, block: B:82:0x031d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0323  */
    /* JADX WARN: Code duplicated, block: B:88:0x035d  */
    public static final void d(eg egVar, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i2) {
        et5 et5Var4;
        String strValueOf;
        gg ggVar;
        e00 e00Var;
        String str;
        uu5 uu5Var2;
        uu5 uu5Var3;
        boolean zG;
        Object objT;
        hai haiVar;
        yyh yyhVar;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(-362549751);
        int i3 = i2 | (uu5Var4.g(egVar) ? 4 : 2) | (uu5Var4.i(et5Var) ? 32 : 16) | (uu5Var4.i(et5Var2) ? 256 : 128) | (uu5Var4.i(et5Var3) ? 2048 : 1024);
        if (uu5Var4.Y(i3 & 1, (i3 & 1171) != 1170)) {
            l76 l76Var = (l76) uu5Var4.k(x13.h);
            jy1 jy1Var = a13.a;
            String strValueOf2 = null;
            if (et5Var3 == null) {
                uu5Var4.i0(1123424827);
                uu5Var4.r(false);
                et5Var4 = null;
            } else {
                uu5Var4.i0(1123424828);
                boolean zI = uu5Var4.i(l76Var) | uu5Var4.g(et5Var3);
                Object objT2 = uu5Var4.T();
                if (zI || objT2 == jy1Var) {
                    objT2 = new vg0(l76Var, et5Var3, (byte) 6);
                    uu5Var4.t0(objT2);
                }
                uu5Var4.r(false);
                et5Var4 = (et5) objT2;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarS = ayc.s(pr9Var, false, null, null, null, et5Var4, et5Var, 239);
            sr9 sr9VarT = ttf.t(pr9Var, 160.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarT);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z = uu5Var4.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var4, bo2VarA);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var4, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var4, numValueOf);
            tl8.K(uu5Var4);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var4, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, pr9Var);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var2, uu5Var4, wa9VarC);
            tl8.P(e00Var3, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var4, uu5Var4);
            tl8.P(e00Var5, uu5Var4, sr9VarF1);
            String str2 = egVar.i;
            String str3 = egVar.n;
            fg fgVar = egVar.b;
            String str4 = fgVar.b;
            gg ggVar2 = egVar.c;
            if (str2 == null) {
                str2 = egVar.h;
            }
            qgl.a(str2, egVar.f, v76.w(b3.h(10.0f, 10.0f, 10.0f, 10.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false)), akd.n(uu5Var4).G, qt.e).K(sr9VarS), s73.a, uu5Var, 1572864, 1976);
            gg ggVar3 = gg.u;
            if (ggVar2 == ggVar3) {
                mui muiVar = egVar.p;
                strValueOf = (muiVar == null || (haiVar = muiVar.g) == null || (yyhVar = haiVar.c) == null) ? null : String.valueOf(yyhVar.a);
            } else {
                strValueOf = egVar.d;
            }
            if (strValueOf == null) {
                uu5Var.i0(2005641949);
                uu5Var.r(false);
                ggVar = ggVar3;
                e00Var = e00Var4;
            } else {
                uu5Var.i0(2005641950);
                ggVar = ggVar3;
                e00Var = e00Var4;
                r9g.d(strValueOf, ggVar2 == gg.q, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            b3.t(uu5Var, true, pr9Var, 6.0f, uu5Var);
            r4h.b(egVar.f, sr9VarS, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).n, uu5Var, 0, 24960, 110584);
            Integer num = egVar.j;
            Integer num2 = egVar.k;
            if (ggVar2 != ggVar || num == null || num2 == null) {
                String str5 = egVar.m;
                if (str5 == null) {
                    Integer num3 = egVar.g;
                    if (num3 != null) {
                        strValueOf2 = String.valueOf(num3.intValue());
                    }
                } else {
                    str = str5;
                }
                if (str == null) {
                    uu5Var.i0(69162070);
                    uu5Var.r(false);
                    uu5Var2 = uu5Var;
                } else {
                    uu5Var.i0(69162071);
                    r4h.b(str, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 0, 24960, 110586);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                qg1 qg1Var = xe8.E;
                ee0 ee0Var = new ee0(6.0f, true, new ds());
                sr9 sr9VarQ = ayc.q(dtk.g(leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), khd.a(50)), false, null, null, et5Var2, 15);
                xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarQ);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var2, uu5Var2, xhdVarA);
                tl8.P(e00Var3, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var, uu5Var2);
                tl8.P(e00Var5, uu5Var2, sr9VarF2);
                uu5Var3 = uu5Var2;
                fcb.k(fgVar.d, 18.0f, null, xcg.x1(1, str4), null, uu5Var3, 48, 20);
                zG = uu5Var3.g(str3);
                objT = uu5Var3.T();
                if (zG || objT == jy1Var) {
                    objT = cz1.v0(str3);
                    uu5Var3.t0(objT);
                }
                r4h.b(ql2.R0(ze0.M0(new String[]{str4, (String) objT}), " · ", null, null, null, 62), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).o, uu5Var, 0, 24960, 110586);
                uu5Var4 = uu5Var;
                uu5Var4.r(true);
                uu5Var4.r(true);
            } else {
                String strX = x(num.intValue(), num2.intValue());
                String str6 = egVar.l;
                strValueOf2 = strX.concat(str6 != null ? " · ".concat(str6) : "");
            }
            str = strValueOf2;
            if (str == null) {
                uu5Var.i0(69162070);
                uu5Var.r(false);
                uu5Var2 = uu5Var;
            } else {
                uu5Var.i0(69162071);
                r4h.b(str, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            qg1 qg1Var2 = xe8.E;
            ee0 ee0Var2 = new ee0(6.0f, true, new ds());
            sr9 sr9VarQ2 = ayc.q(dtk.g(leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), khd.a(50)), false, null, null, et5Var2, 15);
            xhd xhdVarA2 = uhd.a(ee0Var2, qg1Var2, uu5Var2, 54);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarQ2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, xhdVarA2);
            tl8.P(e00Var3, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF3);
            uu5Var3 = uu5Var2;
            fcb.k(fgVar.d, 18.0f, null, xcg.x1(1, str4), null, uu5Var3, 48, 20);
            zG = uu5Var3.g(str3);
            objT = uu5Var3.T();
            if (zG) {
                objT = cz1.v0(str3);
                uu5Var3.t0(objT);
            } else {
                objT = cz1.v0(str3);
                uu5Var3.t0(objT);
            }
            r4h.b(ql2.R0(ze0.M0(new String[]{str4, (String) objT}), " · ", null, null, null, 62), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).o, uu5Var, 0, 24960, 110586);
            uu5Var4 = uu5Var;
            uu5Var4.r(true);
            uu5Var4.r(true);
        } else {
            uu5Var4.b0();
        }
        f0d f0dVarW = uu5Var4.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((Object) egVar, et5Var, et5Var2, (Object) et5Var3, i2, (byte) 1);
        }
    }

    public static final void e(List list, gt5 gt5Var, gt5 gt5Var2, wt5 wt5Var, gt5 gt5Var3, sr9 sr9Var, gt5 gt5Var4, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        list.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        wt5Var.getClass();
        gt5Var3.getClass();
        uu5Var.k0(-1772665720);
        int i3 = i2 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128) | (uu5Var.i(wt5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var3) ? 16384 : 8192) | 196608 | (uu5Var.i(gt5Var4) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            s1b s1bVarL = leg.L(2, 16.0f);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            boolean zI = ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | uu5Var.i(a6aVar) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                Object ru0Var = new ru0(list, gt5Var4, a6aVar, gt5Var, wt5Var, gt5Var2, gt5Var3);
                uu5Var.t0(ru0Var);
                objT = ru0Var;
            }
            gk7.d(sr9VarF, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1002);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(list, gt5Var, gt5Var2, wt5Var, gt5Var3, sr9Var2, gt5Var4, i2);
        }
    }

    public static final void f(String str, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        long j2;
        long jC;
        long j3;
        uu5Var.k0(-1353824877);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, 1.1f, uu5Var, 54, 0);
            if (z) {
                uu5Var.i0(349394051);
                j2 = ((hc2) uu5Var.k(p6h.g)).k;
            } else {
                uu5Var.i0(349395580);
                j2 = ((pl8) uu5Var.k(sl8.a)).a.q;
            }
            uu5Var.r(false);
            boolean zG = uu5Var.g(c30VarB0) | ((i3 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new ow6(c30VarB0, z2);
                uu5Var.t0(objT2);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = n86.h(uu5Var, ayc.p(dtk.g(ick.Z(pr9Var, (gt5) objT2), khd.a), c3aVar, null, z2, null, new hgd(4), et5Var, 8));
            if (z) {
                uu5Var.i0(-2052985054);
                jC = wl2.c(0.55f, ((hc2) uu5Var.k(p6h.g)).j);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2052872586);
                uu5Var.r(false);
                jC = 0;
            }
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarH, jC, qt.e), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 48);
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
            if (z) {
                uu5Var.i0(1603888341);
                jw6 jw6VarT = ez1.t();
                s1b s1bVar = lc5.a;
                long j4 = j2;
                rs6.a(jw6VarT, null, ttf.p(pr9Var, 18.0f), j4, uu5Var, 48, 0);
                j3 = j4;
                uu5Var.r(false);
            } else {
                j3 = j2;
                uu5Var.i0(1604103915);
                uu5Var.r(false);
            }
            r4h.b(str, null, j3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, i3 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yz5(str, z, z2, et5Var, i2, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:103:0x0222  */
    /* JADX WARN: Code duplicated, block: B:104:0x0227  */
    /* JADX WARN: Code duplicated, block: B:107:0x0251  */
    /* JADX WARN: Code duplicated, block: B:108:0x0253  */
    /* JADX WARN: Code duplicated, block: B:111:0x025a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x025c  */
    /* JADX WARN: Code duplicated, block: B:115:0x028c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0292  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:127:0x0331  */
    /* JADX WARN: Code duplicated, block: B:129:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x034c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0373  */
    /* JADX WARN: Code duplicated, block: B:135:0x0382  */
    /* JADX WARN: Code duplicated, block: B:138:0x038d  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0053  */
    /* JADX WARN: Code duplicated, block: B:35:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0084  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x0145  */
    /* JADX WARN: Code duplicated, block: B:79:0x0161  */
    /* JADX WARN: Code duplicated, block: B:81:0x0167  */
    /* JADX WARN: Code duplicated, block: B:87:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean, int] */
    public static final void g(final boolean z, final gt5 gt5Var, sr9 sr9Var, boolean z2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        final sr9 sr9Var3;
        final boolean z5;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        final sr9 sr9Var5;
        boolean z6;
        boolean z7;
        Object objT;
        jy1 jy1Var;
        c3a c3aVar;
        e4a e4aVarL;
        e4a e4aVarN;
        Object objT2;
        yz yzVar;
        Object objT3;
        yz yzVar2;
        boolean zI;
        Object objT4;
        ja3 ja3Var;
        boolean zI2;
        Object objT5;
        yz yzVar3;
        yz yzVar4;
        Object objT6;
        ea6 ea6Var;
        o16 o16Var;
        Object objT7;
        d5g d5gVar;
        zk4 zk4Var;
        long jC;
        ?? r2;
        yz yzVar5;
        sr9 sr9VarT0;
        boolean z8;
        Object objT8;
        jhd jhdVar;
        sr9 sr9VarB;
        boolean zI3;
        Object objT9;
        byte b2;
        boolean zI4;
        Object objT10;
        float f2;
        final boolean z9;
        f0d f0dVarW2;
        uu5Var.k0(-2039289328);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z3 = z2;
                    if (uu5Var.h(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i4;
                if ((i7 & 1171) != 1170) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i7 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i8 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    sr9Var5 = sr9Var4;
                    if (i5 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                        uu5Var.i0(-155781937);
                        hoe.s(z, gt5Var, sr9Var5, z6, null, uu5Var, (i7 & 1022) | ((i7 << 3) & 57344), 104);
                        z9 = z6;
                        uu5Var.r(false);
                        f0dVarW2 = uu5Var.w();
                        if (f0dVarW2 != null) {
                            final byte b3 = 0;
                            f0dVarW2.d = new ut5() { // from class: y16
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    byte b4 = b3;
                                    woi woiVar = woi.a;
                                    int i9 = i2;
                                    switch (b4) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iK = nal.K(i9 | 1);
                                            lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK, i3);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iK2 = nal.K(i9 | 1);
                                            lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK2, i3);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    z7 = z6;
                    uu5Var.i0(-155656046);
                    uu5Var.r(false);
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tb2.h(uu5Var);
                    }
                    c3aVar = (c3a) objT;
                    int i9 = (i7 & 14) | 48;
                    e4aVarL = d26.l(c3aVar, uu5Var, 6);
                    Boolean bool = (Boolean) e4aVarL.getValue();
                    bool.booleanValue();
                    e4aVarN = tl8.N(bool, uu5Var);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT2 = bf3.a(f2);
                        uu5Var.t0(objT2);
                    }
                    yzVar = (yz) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = bf3.a(0.0f);
                        uu5Var.t0(objT3);
                    }
                    yzVar2 = (yz) objT3;
                    Boolean bool2 = (Boolean) e4aVarL.getValue();
                    bool2.getClass();
                    zI = uu5Var.i(yzVar2) | uu5Var.g(e4aVarL);
                    objT4 = uu5Var.T();
                    ja3Var = null;
                    if (zI || objT4 == jy1Var) {
                        objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                        uu5Var.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var, bool2);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    zI2 = ((((i9 & 14) ^ 6) <= 4 && uu5Var.h(z)) || (i9 & 6) == 4) | uu5Var.i(yzVar) | uu5Var.i(yzVar2) | uu5Var.g(e4aVarN);
                    objT5 = uu5Var.T();
                    if (!zI2 || objT5 == jy1Var) {
                        tr1 tr1Var = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                        yzVar3 = yzVar;
                        yzVar4 = yzVar2;
                        uu5Var.t0(tr1Var);
                        objT5 = tr1Var;
                    } else {
                        yzVar4 = yzVar2;
                        yzVar3 = yzVar;
                    }
                    jn4.h((ut5) objT5, uu5Var, boolValueOf);
                    objT6 = uu5Var.T();
                    if (objT6 == jy1Var) {
                        objT6 = tb2.g(uu5Var);
                    }
                    ea6Var = (ea6) objT6;
                    o16Var = ((w16) uu5Var.k(x16.a)).f;
                    objT7 = uu5Var.T();
                    if (objT7 == jy1Var) {
                        objT7 = gzf.a(new r9(yzVar4, (byte) 8));
                        uu5Var.t0(objT7);
                    }
                    d5gVar = (d5g) objT7;
                    zk4Var = sl8.a;
                    jC = wl2.c(0.18f, ((pl8) uu5Var.k(zk4Var)).a.q);
                    if (z) {
                        uu5Var.i0(-1251922057);
                        jC = ((pl8) uu5Var.k(zk4Var)).a.a;
                        r2 = 0;
                    } else {
                        r2 = 0;
                        uu5Var.i0(-1251921640);
                    }
                    uu5Var.r(r2);
                    yzVar5 = yzVar4;
                    zz zzVarA = lsf.a(jC, ayc.o0(200, r2, null, r34), "glassSwitchTrack", uu5Var, 384, 8);
                    if (gt5Var == null) {
                        sr9VarT0 = sr9Var5;
                        z5 = z7;
                    } else {
                        yk6 yk6Var = x57.a;
                        z5 = z7;
                        sr9VarT0 = o7g.t0(sr9Var5.K(lm9.q), z, c3aVar, null, z5, new hgd(2), gt5Var);
                    }
                    sr9 sr9VarQ = ttf.q(sr9VarT0, 52.0f, 32.0f);
                    if ((i7 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objT8 = uu5Var.T();
                    if (z8 || objT8 == jy1Var) {
                        objT8 = new q21((byte) 4, z5);
                        uu5Var.t0(objT8);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarQ, (gt5) objT8);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
                    sr9 sr9VarB2 = yn1.a.b(pr9Var);
                    jhdVar = khd.a;
                    sr9 sr9VarG = dtk.g(sr9VarB2, jhdVar);
                    if (((Boolean) d5gVar.getValue()).booleanValue()) {
                        sr9VarB = d26.B(pr9Var, ea6Var, 0.0f, 6);
                    } else {
                        sr9VarB = pr9Var;
                    }
                    tn1.a(0, uu5Var, v76.w(sr9VarG.K(sr9VarB), ((wl2) zzVarA.getValue()).a, qt.e));
                    sr9 sr9VarJ = qt.J(pr9Var, new z16(yzVar5, yzVar3, (byte) 0));
                    zI3 = uu5Var.i(yzVar5);
                    objT9 = uu5Var.T();
                    if (zI3 || objT9 == jy1Var) {
                        objT9 = new gb0(yzVar5, (byte) 5);
                        uu5Var.t0(objT9);
                    }
                    b2 = 0;
                    tn1.a(0, uu5Var, v76.w(q6e.T(ick.Z(sr9VarJ, (gt5) objT9), 2.0f, jhdVar, 0L, 0L, 28), -4294967296L, jhdVar));
                    if (((Boolean) d5gVar.getValue()).booleanValue()) {
                        uu5Var.i0(1096485625);
                        sr9 sr9VarJ2 = qt.J(pr9Var, new z16(yzVar5, yzVar3, b2));
                        zI4 = uu5Var.i(yzVar5);
                        objT10 = uu5Var.T();
                        if (zI4 || objT10 == jy1Var) {
                            objT10 = new gb0(yzVar5, r34);
                            uu5Var.t0(objT10);
                        }
                        tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ2, (gt5) objT10), jhdVar), new j96(ea6Var, null, r34), o16Var));
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1096792184);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b4 = 1;
                    f0dVarW.d = new ut5() { // from class: y16
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            int i10 = i2;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i10 | 1);
                                    lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i10 | 1);
                                    lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK2, i3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            }
            i4 |= 3072;
            z3 = z2;
            i7 = i4;
            if ((i7 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i7 & 1, z4)) {
                pr9Var = pr9.q;
                if (i8 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                sr9Var5 = sr9Var4;
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                    uu5Var.i0(-155781937);
                    hoe.s(z, gt5Var, sr9Var5, z6, null, uu5Var, (i7 & 1022) | ((i7 << 3) & 57344), 104);
                    z9 = z6;
                    uu5Var.r(false);
                    f0dVarW2 = uu5Var.w();
                    if (f0dVarW2 != null) {
                        final byte b5 = 0;
                        f0dVarW2.d = new ut5() { // from class: y16
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b6 = b5;
                                woi woiVar = woi.a;
                                int i10 = i2;
                                switch (b6) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i10 | 1);
                                        lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK, i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(i10 | 1);
                                        lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK2, i3);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                z7 = z6;
                uu5Var.i0(-155656046);
                uu5Var.r(false);
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                int i10 = (i7 & 14) | 48;
                e4aVarL = d26.l(c3aVar, uu5Var, 6);
                Boolean bool3 = (Boolean) e4aVarL.getValue();
                bool3.booleanValue();
                e4aVarN = tl8.N(bool3, uu5Var);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT2 = bf3.a(f2);
                    uu5Var.t0(objT2);
                }
                yzVar = (yz) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = bf3.a(0.0f);
                    uu5Var.t0(objT3);
                }
                yzVar2 = (yz) objT3;
                Boolean bool4 = (Boolean) e4aVarL.getValue();
                bool4.getClass();
                zI = uu5Var.i(yzVar2) | uu5Var.g(e4aVarL);
                objT4 = uu5Var.T();
                ja3Var = null;
                if (zI) {
                    objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                    uu5Var.t0(objT4);
                }
                jn4.h((ut5) objT4, uu5Var, bool4);
                Boolean boolValueOf2 = Boolean.valueOf(z);
                zI2 = ((((i10 & 14) ^ 6) <= 4 && uu5Var.h(z)) || (i10 & 6) == 4) | uu5Var.i(yzVar) | uu5Var.i(yzVar2) | uu5Var.g(e4aVarN);
                objT5 = uu5Var.T();
                if (zI2) {
                    tr1 tr1Var2 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                    yzVar3 = yzVar;
                    yzVar4 = yzVar2;
                    uu5Var.t0(tr1Var2);
                    objT5 = tr1Var2;
                } else {
                    tr1 tr1Var3 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                    yzVar3 = yzVar;
                    yzVar4 = yzVar2;
                    uu5Var.t0(tr1Var3);
                    objT5 = tr1Var3;
                }
                jn4.h((ut5) objT5, uu5Var, boolValueOf2);
                objT6 = uu5Var.T();
                if (objT6 == jy1Var) {
                    objT6 = tb2.g(uu5Var);
                }
                ea6Var = (ea6) objT6;
                o16Var = ((w16) uu5Var.k(x16.a)).f;
                objT7 = uu5Var.T();
                if (objT7 == jy1Var) {
                    objT7 = gzf.a(new r9(yzVar4, (byte) 8));
                    uu5Var.t0(objT7);
                }
                d5gVar = (d5g) objT7;
                zk4Var = sl8.a;
                jC = wl2.c(0.18f, ((pl8) uu5Var.k(zk4Var)).a.q);
                if (z) {
                    uu5Var.i0(-1251922057);
                    jC = ((pl8) uu5Var.k(zk4Var)).a.a;
                    r2 = 0;
                } else {
                    r2 = 0;
                    uu5Var.i0(-1251921640);
                }
                uu5Var.r(r2);
                yzVar5 = yzVar4;
                zz zzVarA2 = lsf.a(jC, ayc.o0(200, r2, null, r34), "glassSwitchTrack", uu5Var, 384, 8);
                if (gt5Var == null) {
                    sr9VarT0 = sr9Var5;
                    z5 = z7;
                } else {
                    yk6 yk6Var2 = x57.a;
                    z5 = z7;
                    sr9VarT0 = o7g.t0(sr9Var5.K(lm9.q), z, c3aVar, null, z5, new hgd(2), gt5Var);
                }
                sr9 sr9VarQ2 = ttf.q(sr9VarT0, 52.0f, 32.0f);
                if ((i7 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objT8 = uu5Var.T();
                if (z8) {
                    objT8 = new q21((byte) 4, z5);
                    uu5Var.t0(objT8);
                } else {
                    objT8 = new q21((byte) 4, z5);
                    uu5Var.t0(objT8);
                }
                sr9 sr9VarZ2 = ick.Z(sr9VarQ2, (gt5) objT8);
                wa9 wa9VarC2 = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarZ2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                sr9 sr9VarB3 = yn1.a.b(pr9Var);
                jhdVar = khd.a;
                sr9 sr9VarG2 = dtk.g(sr9VarB3, jhdVar);
                if (((Boolean) d5gVar.getValue()).booleanValue()) {
                    sr9VarB = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarB = pr9Var;
                }
                tn1.a(0, uu5Var, v76.w(sr9VarG2.K(sr9VarB), ((wl2) zzVarA2.getValue()).a, qt.e));
                sr9 sr9VarJ3 = qt.J(pr9Var, new z16(yzVar5, yzVar3, (byte) 0));
                zI3 = uu5Var.i(yzVar5);
                objT9 = uu5Var.T();
                if (zI3) {
                    objT9 = new gb0(yzVar5, (byte) 5);
                    uu5Var.t0(objT9);
                } else {
                    objT9 = new gb0(yzVar5, (byte) 5);
                    uu5Var.t0(objT9);
                }
                b2 = 0;
                tn1.a(0, uu5Var, v76.w(q6e.T(ick.Z(sr9VarJ3, (gt5) objT9), 2.0f, jhdVar, 0L, 0L, 28), -4294967296L, jhdVar));
                if (((Boolean) d5gVar.getValue()).booleanValue()) {
                    uu5Var.i0(1096485625);
                    sr9 sr9VarJ4 = qt.J(pr9Var, new z16(yzVar5, yzVar3, b2));
                    zI4 = uu5Var.i(yzVar5);
                    objT10 = uu5Var.T();
                    if (zI4) {
                        objT10 = new gb0(yzVar5, r34);
                        uu5Var.t0(objT10);
                    } else {
                        objT10 = new gb0(yzVar5, r34);
                        uu5Var.t0(objT10);
                    }
                    tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ4, (gt5) objT10), jhdVar), new j96(ea6Var, null, r34), o16Var));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1096792184);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b6 = 1;
                f0dVarW.d = new ut5() { // from class: y16
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        int i11 = i2;
                        switch (b7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i11 | 1);
                                lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i11 | 1);
                                lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z3 = z2;
                if (uu5Var.h(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i4;
            if ((i7 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i7 & 1, z4)) {
                pr9Var = pr9.q;
                if (i8 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                sr9Var5 = sr9Var4;
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                    uu5Var.i0(-155781937);
                    hoe.s(z, gt5Var, sr9Var5, z6, null, uu5Var, (i7 & 1022) | ((i7 << 3) & 57344), 104);
                    z9 = z6;
                    uu5Var.r(false);
                    f0dVarW2 = uu5Var.w();
                    if (f0dVarW2 != null) {
                        final byte b7 = 0;
                        f0dVarW2.d = new ut5() { // from class: y16
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b8 = b7;
                                woi woiVar = woi.a;
                                int i11 = i2;
                                switch (b8) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i11 | 1);
                                        lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK, i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(i11 | 1);
                                        lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK2, i3);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                z7 = z6;
                uu5Var.i0(-155656046);
                uu5Var.r(false);
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                int i11 = (i7 & 14) | 48;
                e4aVarL = d26.l(c3aVar, uu5Var, 6);
                Boolean bool5 = (Boolean) e4aVarL.getValue();
                bool5.booleanValue();
                e4aVarN = tl8.N(bool5, uu5Var);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT2 = bf3.a(f2);
                    uu5Var.t0(objT2);
                }
                yzVar = (yz) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = bf3.a(0.0f);
                    uu5Var.t0(objT3);
                }
                yzVar2 = (yz) objT3;
                Boolean bool6 = (Boolean) e4aVarL.getValue();
                bool6.getClass();
                zI = uu5Var.i(yzVar2) | uu5Var.g(e4aVarL);
                objT4 = uu5Var.T();
                ja3Var = null;
                if (zI) {
                    objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                    uu5Var.t0(objT4);
                }
                jn4.h((ut5) objT4, uu5Var, bool6);
                Boolean boolValueOf3 = Boolean.valueOf(z);
                zI2 = ((((i11 & 14) ^ 6) <= 4 && uu5Var.h(z)) || (i11 & 6) == 4) | uu5Var.i(yzVar) | uu5Var.i(yzVar2) | uu5Var.g(e4aVarN);
                objT5 = uu5Var.T();
                if (zI2) {
                    tr1 tr1Var4 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                    yzVar3 = yzVar;
                    yzVar4 = yzVar2;
                    uu5Var.t0(tr1Var4);
                    objT5 = tr1Var4;
                } else {
                    tr1 tr1Var5 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                    yzVar3 = yzVar;
                    yzVar4 = yzVar2;
                    uu5Var.t0(tr1Var5);
                    objT5 = tr1Var5;
                }
                jn4.h((ut5) objT5, uu5Var, boolValueOf3);
                objT6 = uu5Var.T();
                if (objT6 == jy1Var) {
                    objT6 = tb2.g(uu5Var);
                }
                ea6Var = (ea6) objT6;
                o16Var = ((w16) uu5Var.k(x16.a)).f;
                objT7 = uu5Var.T();
                if (objT7 == jy1Var) {
                    objT7 = gzf.a(new r9(yzVar4, (byte) 8));
                    uu5Var.t0(objT7);
                }
                d5gVar = (d5g) objT7;
                zk4Var = sl8.a;
                jC = wl2.c(0.18f, ((pl8) uu5Var.k(zk4Var)).a.q);
                if (z) {
                    uu5Var.i0(-1251922057);
                    jC = ((pl8) uu5Var.k(zk4Var)).a.a;
                    r2 = 0;
                } else {
                    r2 = 0;
                    uu5Var.i0(-1251921640);
                }
                uu5Var.r(r2);
                yzVar5 = yzVar4;
                zz zzVarA3 = lsf.a(jC, ayc.o0(200, r2, null, r34), "glassSwitchTrack", uu5Var, 384, 8);
                if (gt5Var == null) {
                    sr9VarT0 = sr9Var5;
                    z5 = z7;
                } else {
                    yk6 yk6Var3 = x57.a;
                    z5 = z7;
                    sr9VarT0 = o7g.t0(sr9Var5.K(lm9.q), z, c3aVar, null, z5, new hgd(2), gt5Var);
                }
                sr9 sr9VarQ3 = ttf.q(sr9VarT0, 52.0f, 32.0f);
                if ((i7 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objT8 = uu5Var.T();
                if (z8) {
                    objT8 = new q21((byte) 4, z5);
                    uu5Var.t0(objT8);
                } else {
                    objT8 = new q21((byte) 4, z5);
                    uu5Var.t0(objT8);
                }
                sr9 sr9VarZ3 = ick.Z(sr9VarQ3, (gt5) objT8);
                wa9 wa9VarC3 = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarZ3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                sr9 sr9VarB4 = yn1.a.b(pr9Var);
                jhdVar = khd.a;
                sr9 sr9VarG3 = dtk.g(sr9VarB4, jhdVar);
                if (((Boolean) d5gVar.getValue()).booleanValue()) {
                    sr9VarB = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarB = pr9Var;
                }
                tn1.a(0, uu5Var, v76.w(sr9VarG3.K(sr9VarB), ((wl2) zzVarA3.getValue()).a, qt.e));
                sr9 sr9VarJ5 = qt.J(pr9Var, new z16(yzVar5, yzVar3, (byte) 0));
                zI3 = uu5Var.i(yzVar5);
                objT9 = uu5Var.T();
                if (zI3) {
                    objT9 = new gb0(yzVar5, (byte) 5);
                    uu5Var.t0(objT9);
                } else {
                    objT9 = new gb0(yzVar5, (byte) 5);
                    uu5Var.t0(objT9);
                }
                b2 = 0;
                tn1.a(0, uu5Var, v76.w(q6e.T(ick.Z(sr9VarJ5, (gt5) objT9), 2.0f, jhdVar, 0L, 0L, 28), -4294967296L, jhdVar));
                if (((Boolean) d5gVar.getValue()).booleanValue()) {
                    uu5Var.i0(1096485625);
                    sr9 sr9VarJ6 = qt.J(pr9Var, new z16(yzVar5, yzVar3, b2));
                    zI4 = uu5Var.i(yzVar5);
                    objT10 = uu5Var.T();
                    if (zI4) {
                        objT10 = new gb0(yzVar5, r34);
                        uu5Var.t0(objT10);
                    } else {
                        objT10 = new gb0(yzVar5, r34);
                        uu5Var.t0(objT10);
                    }
                    tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ6, (gt5) objT10), jhdVar), new j96(ea6Var, null, r34), o16Var));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1096792184);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b8 = 1;
                f0dVarW.d = new ut5() { // from class: y16
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        int i12 = i2;
                        switch (b9) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i12 | 1);
                                lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i12 | 1);
                                lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
        }
        i4 |= 3072;
        z3 = z2;
        i7 = i4;
        if ((i7 & 1171) != 1170) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i7 & 1, z4)) {
            pr9Var = pr9.q;
            if (i8 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            sr9Var5 = sr9Var4;
            if (i5 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                uu5Var.i0(-155781937);
                hoe.s(z, gt5Var, sr9Var5, z6, null, uu5Var, (i7 & 1022) | ((i7 << 3) & 57344), 104);
                z9 = z6;
                uu5Var.r(false);
                f0dVarW2 = uu5Var.w();
                if (f0dVarW2 != null) {
                    final byte b9 = 0;
                    f0dVarW2.d = new ut5() { // from class: y16
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b10 = b9;
                            woi woiVar = woi.a;
                            int i12 = i2;
                            switch (b10) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i12 | 1);
                                    lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i12 | 1);
                                    lt4.g(z, gt5Var, sr9Var5, z9, (uu5) obj, iK2, i3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            z7 = z6;
            uu5Var.i0(-155656046);
            uu5Var.r(false);
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3aVar = (c3a) objT;
            int i12 = (i7 & 14) | 48;
            e4aVarL = d26.l(c3aVar, uu5Var, 6);
            Boolean bool7 = (Boolean) e4aVarL.getValue();
            bool7.booleanValue();
            e4aVarN = tl8.N(bool7, uu5Var);
            objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                objT2 = bf3.a(f2);
                uu5Var.t0(objT2);
            }
            yzVar = (yz) objT2;
            objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = bf3.a(0.0f);
                uu5Var.t0(objT3);
            }
            yzVar2 = (yz) objT3;
            Boolean bool8 = (Boolean) e4aVarL.getValue();
            bool8.getClass();
            zI = uu5Var.i(yzVar2) | uu5Var.g(e4aVarL);
            objT4 = uu5Var.T();
            ja3Var = null;
            if (zI) {
                objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                uu5Var.t0(objT4);
            } else {
                objT4 = new n93((byte) 23, ja3Var, yzVar2, e4aVarL);
                uu5Var.t0(objT4);
            }
            jn4.h((ut5) objT4, uu5Var, bool8);
            Boolean boolValueOf4 = Boolean.valueOf(z);
            zI2 = ((((i12 & 14) ^ 6) <= 4 && uu5Var.h(z)) || (i12 & 6) == 4) | uu5Var.i(yzVar) | uu5Var.i(yzVar2) | uu5Var.g(e4aVarN);
            objT5 = uu5Var.T();
            if (zI2) {
                tr1 tr1Var6 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                yzVar3 = yzVar;
                yzVar4 = yzVar2;
                uu5Var.t0(tr1Var6);
                objT5 = tr1Var6;
            } else {
                tr1 tr1Var7 = new tr1(z, yzVar, yzVar2, e4aVarN, null);
                yzVar3 = yzVar;
                yzVar4 = yzVar2;
                uu5Var.t0(tr1Var7);
                objT5 = tr1Var7;
            }
            jn4.h((ut5) objT5, uu5Var, boolValueOf4);
            objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = tb2.g(uu5Var);
            }
            ea6Var = (ea6) objT6;
            o16Var = ((w16) uu5Var.k(x16.a)).f;
            objT7 = uu5Var.T();
            if (objT7 == jy1Var) {
                objT7 = gzf.a(new r9(yzVar4, (byte) 8));
                uu5Var.t0(objT7);
            }
            d5gVar = (d5g) objT7;
            zk4Var = sl8.a;
            jC = wl2.c(0.18f, ((pl8) uu5Var.k(zk4Var)).a.q);
            if (z) {
                uu5Var.i0(-1251922057);
                jC = ((pl8) uu5Var.k(zk4Var)).a.a;
                r2 = 0;
            } else {
                r2 = 0;
                uu5Var.i0(-1251921640);
            }
            uu5Var.r(r2);
            yzVar5 = yzVar4;
            zz zzVarA4 = lsf.a(jC, ayc.o0(200, r2, null, r34), "glassSwitchTrack", uu5Var, 384, 8);
            if (gt5Var == null) {
                sr9VarT0 = sr9Var5;
                z5 = z7;
            } else {
                yk6 yk6Var4 = x57.a;
                z5 = z7;
                sr9VarT0 = o7g.t0(sr9Var5.K(lm9.q), z, c3aVar, null, z5, new hgd(2), gt5Var);
            }
            sr9 sr9VarQ4 = ttf.q(sr9VarT0, 52.0f, 32.0f);
            if ((i7 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            objT8 = uu5Var.T();
            if (z8) {
                objT8 = new q21((byte) 4, z5);
                uu5Var.t0(objT8);
            } else {
                objT8 = new q21((byte) 4, z5);
                uu5Var.t0(objT8);
            }
            sr9 sr9VarZ4 = ick.Z(sr9VarQ4, (gt5) objT8);
            wa9 wa9VarC4 = tn1.c(xe8.u, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarZ4);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            sr9 sr9VarB5 = yn1.a.b(pr9Var);
            jhdVar = khd.a;
            sr9 sr9VarG4 = dtk.g(sr9VarB5, jhdVar);
            if (((Boolean) d5gVar.getValue()).booleanValue()) {
                sr9VarB = d26.B(pr9Var, ea6Var, 0.0f, 6);
            } else {
                sr9VarB = pr9Var;
            }
            tn1.a(0, uu5Var, v76.w(sr9VarG4.K(sr9VarB), ((wl2) zzVarA4.getValue()).a, qt.e));
            sr9 sr9VarJ7 = qt.J(pr9Var, new z16(yzVar5, yzVar3, (byte) 0));
            zI3 = uu5Var.i(yzVar5);
            objT9 = uu5Var.T();
            if (zI3) {
                objT9 = new gb0(yzVar5, (byte) 5);
                uu5Var.t0(objT9);
            } else {
                objT9 = new gb0(yzVar5, (byte) 5);
                uu5Var.t0(objT9);
            }
            b2 = 0;
            tn1.a(0, uu5Var, v76.w(q6e.T(ick.Z(sr9VarJ7, (gt5) objT9), 2.0f, jhdVar, 0L, 0L, 28), -4294967296L, jhdVar));
            if (((Boolean) d5gVar.getValue()).booleanValue()) {
                uu5Var.i0(1096485625);
                sr9 sr9VarJ8 = qt.J(pr9Var, new z16(yzVar5, yzVar3, b2));
                zI4 = uu5Var.i(yzVar5);
                objT10 = uu5Var.T();
                if (zI4) {
                    objT10 = new gb0(yzVar5, r34);
                    uu5Var.t0(objT10);
                } else {
                    objT10 = new gb0(yzVar5, r34);
                    uu5Var.t0(objT10);
                }
                tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ8, (gt5) objT10), jhdVar), new j96(ea6Var, null, r34), o16Var));
                uu5Var.r(false);
            } else {
                uu5Var.i0(1096792184);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            sr9Var3 = sr9Var5;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b10 = 1;
            f0dVarW.d = new ut5() { // from class: y16
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b11 = b10;
                    woi woiVar = woi.a;
                    int i13 = i2;
                    switch (b11) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i13 | 1);
                            lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i13 | 1);
                            lt4.g(z, gt5Var, sr9Var3, z5, (uu5) obj, iK2, i3);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void h(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-109780507);
        byte b2 = 2;
        int i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = ou.h;
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new km(sr9Var, cz2Var, i2, b2);
        }
    }

    public static final void i(final gv6 gv6Var, final String str, final vx5 vx5Var, int i2, cm2 cm2Var, uu5 uu5Var, final int i3, final int i4) {
        int i5;
        int i6;
        final int i7;
        final cm2 cm2Var2;
        uu5Var.k0(491792371);
        int i8 = i3 | (uu5Var.g(gv6Var) ? 4 : 2);
        if ((i3 & 48) == 0) {
            i8 |= uu5Var.g(str) ? 32 : 16;
        }
        int i9 = i8 | (uu5Var.g(vx5Var) ? 256 : 128);
        int i10 = i4 & 8;
        if (i10 != 0) {
            i5 = i9 | 3072;
        } else {
            i5 = i9 | (uu5Var.e(i2) ? 2048 : 1024);
        }
        int i11 = i4 & 16;
        if (i11 != 0) {
            i6 = i5 | 24576;
        } else {
            i6 = i5 | ((i3 & 32768) == 0 ? uu5Var.g(cm2Var) : uu5Var.i(cm2Var) ? 16384 : 8192);
        }
        if ((i6 & 9363) == 9362 && uu5Var.G()) {
            uu5Var.b0();
            i7 = i2;
            cm2Var2 = cm2Var;
        } else {
            int i12 = i10 != 0 ? 1 : i2;
            cm2 cm2Var3 = i11 != 0 ? null : cm2Var;
            int i13 = i12;
            j(gv6Var, str, vx5Var, i13, cm2Var3, uu5Var, (i6 & 14) | 196608 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & 57344));
            i7 = i13;
            cm2Var2 = cm2Var3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xu6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i3 | 1);
                    gv6 gv6Var2 = gv6Var;
                    String str2 = str;
                    vx5 vx5Var2 = vx5Var;
                    boolean z = i7;
                    cm2 cm2Var4 = cm2Var2;
                    lt4.i(gv6Var2, str2, vx5Var2, z ? 1 : 0, cm2Var4, (uu5) obj, iK, i4);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(gv6 gv6Var, String str, vx5 vx5Var, int i2, cm2 cm2Var, uu5 uu5Var, int i3) {
        int i4;
        vx5 vx5VarD;
        uu5Var.k0(2075067909);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? uu5Var.g(gv6Var) : uu5Var.i(gv6Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.g(vx5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.e(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= (32768 & i3) == 0 ? uu5Var.g(cm2Var) : uu5Var.i(cm2Var) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= uu5Var.g(null) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            jy1 jy1Var = a13.a;
            if (str != null) {
                uu5Var.j0(884096034);
                uu5Var.j0(5004770);
                boolean z = (i4 & 112) == 32;
                Object objT = uu5Var.T();
                if (z || objT == jy1Var) {
                    objT = new bf6(str, (byte) 5);
                    uu5Var.t0(objT);
                }
                uu5Var.r(false);
                v7e v7eVar = new v7e();
                ((gt5) objT).j(v7eVar);
                vx5VarD = vx5Var.d(new y7e(v7eVar));
                uu5Var.r(false);
            } else {
                uu5Var.j0(884190429);
                uu5Var.r(false);
                vx5VarD = vx5Var;
            }
            uu5Var.j0(1849434622);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = zu6.z;
                uu5Var.t0(objT2);
            }
            uu5Var.r(false);
            et5 et5Var = (et5) ((fu5) objT2);
            uu5Var.j0(-1115894518);
            uu5Var.j0(1886828752);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(new eg2(et5Var, (byte) 1));
            } else {
                uu5Var.w0();
            }
            tl8.P(new qj3((byte) 17), uu5Var, gv6Var);
            tl8.P(new qj3((byte) 18), uu5Var, vx5VarD);
            tl8.P(new qj3((byte) 19), uu5Var, new t73(i2));
            tl8.P(new qj3((byte) 20), uu5Var, cm2Var);
            tl8.P(new qj3((byte) 21), uu5Var, null);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w9(gv6Var, str, vx5Var, i2, cm2Var, i3);
        }
    }

    public static final void k(ejh ejhVar, dw6 dw6Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1902391037);
        int i3 = i2 | (uu5Var.i(ejhVar) ? 4 : 2) | (uu5Var.e(dw6Var.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            k3b k3bVarN = N(dw6Var);
            float f2 = ((cf4) k3bVarN.q).q;
            float f3 = ((cf4) k3bVarN.t).q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(ttf.t(pr9Var, f2), f3)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e), false, null, null, et5Var, 15);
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
            String strA = ejhVar.a("w500");
            if (strA == null) {
                uu5Var.i0(-2145623086);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2145623085);
                hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                hv6Var.c = strA;
                qgl.a(hv6Var.a(), ual.d0(R.string.cd_image_thumbnail, uu5Var), ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573248, 1976);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(ejhVar, dw6Var, et5Var, i2, (byte) 18);
        }
    }

    public static final void l(dw6 dw6Var, uu5 uu5Var, int i2) {
        uu5Var.k0(1166576076);
        int i3 = (uu5Var.e(dw6Var.ordinal()) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            k3b k3bVarN = N(dw6Var);
            tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(ttf.t(pr9.q, ((cf4) k3bVarN.q).q), ((cf4) k3bVarN.t).q)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf0(dw6Var, i2);
        }
    }

    public static final void m(String str, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i2) {
        String str2;
        f0d f0dVarW;
        yz5 yz5Var;
        uu5Var.k0(-710554989);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            if (uu5Var.k(n86.d) != null) {
                uu5Var.i0(1750263195);
                f(str, z, z2, et5Var, uu5Var, i3 & 8190);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    yz5Var = new yz5(str, z, z2, et5Var, i2, (byte) 1);
                }
            } else {
                str2 = str;
                uu5Var.i0(1750343919);
                uu5Var.r(false);
                ra2.e(z, et5Var, ul8.N(1020561344, new yk(str2, (byte) 20), uu5Var), null, z2, z ? pyk.A : null, null, null, null, null, null, null, uu5Var, ((i3 >> 3) & 14) | 384 | ((i3 >> 6) & 112) | ((i3 << 6) & 57344), 16328);
            }
            f0dVarW.d = yz5Var;
        }
        str2 = str;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            yz5Var = new yz5(str2, z, z2, et5Var, i2, (byte) 2);
            f0dVarW.d = yz5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    public static final void n(final v2 v2Var, final v2 v2Var2, final boolean z, final vt5 vt5Var, sr9 sr9Var, uu5 uu5Var, final int i2) {
        boolean z2;
        vt5 vt5Var2;
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        v2 v2Var3;
        v2Var.getClass();
        v2Var2.getClass();
        vt5Var.getClass();
        uu5Var.k0(847555006);
        int i3 = i2 | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.i(v2Var2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(vt5Var) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z3 = (v2Var.isEmpty() && v2Var2.isEmpty()) ? false : true;
            final pr9 pr9Var = pr9.q;
            if (z || z3) {
                vt5Var2 = vt5Var;
                Object[] objArr = new Object[0];
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new rm5((byte) 19);
                    uu5Var.t0(objT);
                }
                e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
                dw6 dw6Var = (dw6) e4aVar.getValue();
                dw6 dw6Var2 = dw6.u;
                if (dw6Var != dw6Var2 || v2Var.isEmpty()) {
                    dw6 dw6Var3 = (dw6) e4aVar.getValue();
                    dw6 dw6Var4 = dw6.t;
                    if (dw6Var3 == dw6Var4 && !v2Var2.isEmpty()) {
                        dw6Var2 = dw6Var4;
                    } else if (v2Var.isEmpty()) {
                        if (v2Var2.isEmpty()) {
                            dw6Var2 = (dw6) e4aVar.getValue();
                        } else {
                            dw6Var2 = dw6Var4;
                        }
                    }
                }
                int iOrdinal = dw6Var2.ordinal();
                if (iOrdinal == 0) {
                    v2Var3 = v2Var2;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return;
                    }
                    v2Var3 = v2Var;
                }
                z2 = z;
                jz1.e("images", ual.d0(R.string.images, uu5Var), pr9Var, Integer.valueOf(v2Var2.b() + v2Var.b()), ul8.N(-70977654, new j24(dw6Var2, v2Var, z, z3, e4aVar, v2Var2), uu5Var), ul8.N(172578945, new w52(z2, v2Var3, dw6Var2, vt5Var2), uu5Var), uu5Var, 221574, 0);
                sr9Var2 = pr9Var;
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(v2Var, v2Var2, z, vt5Var, pr9Var, i2, b2) { // from class: nw6
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ v2 t;
                    public final /* synthetic */ v2 u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ vt5 w;
                    public final /* synthetic */ sr9 x;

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
                                lt4.n(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                lt4.n(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        z2 = z;
        vt5Var2 = vt5Var;
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final vt5 vt5Var3 = vt5Var2;
            final boolean z4 = z2;
            ut5Var = new ut5(v2Var, v2Var2, z4, vt5Var3, sr9Var2, i2, b3) { // from class: nw6
                public final /* synthetic */ byte q;
                public final /* synthetic */ v2 t;
                public final /* synthetic */ v2 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ vt5 w;
                public final /* synthetic */ sr9 x;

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
                            lt4.n(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            lt4.n(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(mx6 mx6Var, do7 do7Var, float f2, sx6 sx6Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-127113632);
        int i3 = 12582912 | i2 | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.g(do7Var) ? 32 : 16) | (uu5Var2.d(f2) ? 256 : 128) | (uu5Var2.g(sx6Var) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.i(gt5Var2) ? 131072 : 65536) | (uu5Var2.i(gt5Var3) ? 1048576 : 524288);
        if (uu5Var2.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean zIsEmpty = ((k0) mx6Var).isEmpty();
            pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                uu5Var2.i0(1319282000);
                a(48, uu5Var2, pr9Var, ual.d0(R.string.no_incoming_requests, uu5Var2));
                uu5Var2.r(false);
                sr9Var2 = pr9Var;
            } else {
                uu5Var2.i0(1319480338);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                s1b s1bVarM = leg.M(0.0f, f2, 0.0f, 16.0f, 5);
                boolean z = ((i3 & 14) == 4) | ((57344 & i3) == 16384) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((3670016 & i3) == 1048576);
                Object objT = uu5Var2.T();
                if (z || objT == a13.a) {
                    p9 p9Var = new p9((Object) mx6Var, (Object) gt5Var, (Object) sx6Var, (Object) gt5Var2, (Object) gt5Var3, (byte) 8);
                    uu5Var2.t0(p9Var);
                    objT = p9Var;
                }
                sr9Var2 = pr9Var;
                gk7.b(sr9VarD, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT, uu5Var2, i3 & 112, 0, 1016);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q34(mx6Var, do7Var, f2, sx6Var, gt5Var, gt5Var2, gt5Var3, sr9Var2, i2);
        }
    }

    public static final void p(final lke lkeVar, final fz1 fz1Var, final ike ikeVar, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar.b;
        ikeVar.getClass();
        uu5Var2.k0(-1882190511);
        int i3 = i2 | (uu5Var2.g(lkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(ikeVar) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            final d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            final kn5 kn5Var = cki.a;
            boolean z = lkeVar.a == bz1.v;
            int iB = ((k0) ikeVar.c).b();
            int i4 = z ? 4 : 7;
            int i5 = iB > i4 ? i4 : iB;
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), g9h.n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var2, i3 & 126, 8);
            final boolean z2 = z;
            final int i6 = i5;
            g9h.e(vubVarP, null, false, ul8.N(-90219808, new wt5() { // from class: lg7
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    boolean z3;
                    e00 e00Var = akd.w;
                    e00 e00Var2 = akd.z;
                    e00 e00Var3 = akd.x;
                    e00 e00Var4 = akd.y;
                    uub uubVar = (uub) obj;
                    v3g v3gVar = (v3g) obj2;
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    qg1 qg1Var = xe8.D;
                    uubVar.getClass();
                    v3gVar.getClass();
                    int i7 = v3gVar.a;
                    int i8 = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? uu5Var3.g(uubVar) : uu5Var3.i(uubVar) ? 4 : 2) | iIntValue : iIntValue;
                    if ((iIntValue & 48) == 0) {
                        i8 |= (iIntValue & 64) == 0 ? uu5Var3.g(v3gVar) : uu5Var3.i(v3gVar) ? 32 : 16;
                    }
                    if (uu5Var3.Y(i8 & 1, (i8 & 147) != 146)) {
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z4 = uu5Var3.T;
                        za7 za7Var = ci7.l0;
                        if (z4) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var4, uu5Var3, bo2VarA);
                        tl8.P(e00Var3, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                        tl8.P(e00Var, uu5Var3, sr9VarF1);
                        uu5Var3.i0(-602034358);
                        lke lkeVar2 = lkeVar;
                        cz2 cz2VarO = g9h.o(lkeVar2);
                        fz1 fz1Var2 = fz1Var;
                        d17 d17Var = d17VarW;
                        za7 za7Var2 = za7Var;
                        g9h.k(lkeVar2, fz1Var2, d17Var, null, false, cz2VarO, uu5Var3, 0, 24);
                        ayc.k(uu5Var3, ttf.h(pr9Var, g9h.l(lkeVar2.a, v3gVar)));
                        xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), qg1Var, uu5Var3, 6);
                        int iHashCode3 = Long.hashCode(uu5Var3.U);
                        scb scbVarM3 = uu5Var3.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var4, uu5Var3, xhdVarA);
                        tl8.P(e00Var3, uu5Var3, scbVarM3);
                        tb2.x(iHashCode3, uu5Var3, e00Var2, uu5Var3);
                        tl8.P(e00Var, uu5Var3, sr9VarF2);
                        ike ikeVar2 = ikeVar;
                        String str = ikeVar2.a;
                        aid aidVar = aid.a;
                        sr9 sr9VarC = aidVar.c();
                        long j2 = d17Var.a;
                        long jR = fke.r(ikeVar2.a, -0.02d);
                        kn5 kn5Var2 = kn5Var;
                        qg1 qg1Var2 = qg1Var;
                        fz1 fz1Var3 = fz1Var2;
                        float f2 = 24.0f;
                        leg.I(str, sr9VarC, fke.o(new t5h(j2, 0L, null, null, kn5Var2, jR, 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 72.0f, po5.A), null, 0, false, 0, 0, null, uu5Var3, 0, 1016);
                        leg.I(ikeVar2.b, aidVar.b(1.0f, aidVar.c(), true), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var2, 0L, 0L, 6, 0, 0L, null, null, 0, 16744414), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var3, 0, 1016);
                        uu5 uu5Var4 = uu5Var3;
                        uu5Var4.r(true);
                        boolean z5 = z2;
                        int i9 = i6;
                        if (z5 || uubVar.d) {
                            boolean z6 = false;
                            uu5Var4.i0(-600932712);
                            uu5Var4.r(false);
                            if (i9 > 4) {
                                i9 = 4;
                            }
                            ArrayList arrayListD0 = ql2.D0(zsk.b0(0, i9), 4);
                            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, i7 + 48, 0.0f, 0.0f, 13);
                            pr9 pr9Var2 = pr9Var;
                            bo2 bo2VarA2 = zn2.a(new ee0(24.0f, true, new ds()), pg1Var, uu5Var4, 6);
                            int iHashCode4 = Long.hashCode(uu5Var4.U);
                            scb scbVarM4 = uu5Var4.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var4, sr9VarJ0);
                            uu5Var4.m0();
                            if (uu5Var4.T) {
                                uu5Var4.l(za7Var2);
                            } else {
                                uu5Var4.w0();
                            }
                            e00 e00Var5 = e00Var4;
                            tl8.P(e00Var5, uu5Var4, bo2VarA2);
                            e00 e00Var6 = e00Var3;
                            tl8.P(e00Var6, uu5Var4, scbVarM4);
                            e00 e00Var7 = e00Var2;
                            tb2.x(iHashCode4, uu5Var4, e00Var7, uu5Var4);
                            e00 e00Var8 = e00Var;
                            tl8.P(e00Var8, uu5Var4, sr9VarF3);
                            uu5Var4.i0(226325075);
                            int size = arrayListD0.size();
                            int i10 = 0;
                            while (i10 < size) {
                                int i11 = i10 + 1;
                                List list = (List) arrayListD0.get(i10);
                                int i12 = size;
                                qg1 qg1Var3 = qg1Var2;
                                xhd xhdVarA2 = uhd.a(new ee0(f2, true, new ds()), qg1Var3, uu5Var4, 6);
                                fz1 fz1Var4 = fz1Var3;
                                int iHashCode5 = Long.hashCode(uu5Var4.U);
                                scb scbVarM5 = uu5Var4.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var4, pr9Var2);
                                u03.d.getClass();
                                uu5Var4.m0();
                                if (uu5Var4.T) {
                                    uu5Var4.l(za7Var2);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(e00Var5, uu5Var4, xhdVarA2);
                                tl8.P(e00Var6, uu5Var4, scbVarM5);
                                tb2.x(iHashCode5, uu5Var4, e00Var7, uu5Var4);
                                Iterator itP = b3.p(uu5Var4, sr9VarF4, e00Var8, -1962922169, list);
                                while (itP.hasNext()) {
                                    int iIntValue2 = ((Number) itP.next()).intValue();
                                    sr9 sr9VarF = d26.f(0.6666667f, aidVar.b(1.0f, pr9Var2, true), false);
                                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                                    int iHashCode6 = Long.hashCode(uu5Var4.U);
                                    scb scbVarM6 = uu5Var4.m();
                                    sr9 sr9VarF5 = v7h.f0(uu5Var4, sr9VarF);
                                    u03.d.getClass();
                                    uu5Var4.m0();
                                    Iterator it = itP;
                                    if (uu5Var4.T) {
                                        uu5Var4.l(za7Var2);
                                    } else {
                                        uu5Var4.w0();
                                    }
                                    tl8.P(e00Var5, uu5Var4, wa9VarC2);
                                    tl8.P(e00Var6, uu5Var4, scbVarM6);
                                    tb2.x(iHashCode6, uu5Var4, e00Var7, uu5Var4);
                                    tl8.P(e00Var8, uu5Var4, sr9VarF5);
                                    fz1 fz1Var5 = fz1Var4;
                                    List list2 = list;
                                    e00 e00Var9 = e00Var5;
                                    ArrayList arrayList = arrayListD0;
                                    pr9 pr9Var3 = pr9Var2;
                                    e00 e00Var10 = e00Var6;
                                    e00 e00Var11 = e00Var8;
                                    e00 e00Var12 = e00Var7;
                                    uu5 uu5Var5 = uu5Var4;
                                    za7 za7Var3 = za7Var2;
                                    ch2.g((rt6) ql2.N0(iIntValue2, fz1Var5.f), ttf.d(pr9Var2, 1.0f), 18.0f, 0L, 0.0f, true, uu5Var5, 221616, 8);
                                    uu5Var4 = uu5Var5;
                                    String str2 = (String) ql2.N0(iIntValue2, ikeVar2.d);
                                    String str3 = null;
                                    if (str2 != null && str2.length() > 0) {
                                        str3 = str2;
                                    }
                                    if (str3 == null) {
                                        uu5Var4.i0(-1684569043);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(-1684569042);
                                        lt4.b(str3, leg.F0(yn1.a.a(pr9Var3, xe8.A), 12.0f), false, uu5Var4, 0, 4);
                                        uu5Var4.r(false);
                                    }
                                    uu5Var4.r(true);
                                    list = list2;
                                    pr9Var2 = pr9Var3;
                                    fz1Var4 = fz1Var5;
                                    arrayListD0 = arrayList;
                                    itP = it;
                                    za7Var2 = za7Var3;
                                    e00Var8 = e00Var11;
                                    e00Var7 = e00Var12;
                                    e00Var6 = e00Var10;
                                    e00Var5 = e00Var9;
                                }
                                za7 za7Var4 = za7Var2;
                                ArrayList arrayList2 = arrayListD0;
                                pr9 pr9Var4 = pr9Var2;
                                e00 e00Var13 = e00Var6;
                                e00 e00Var14 = e00Var8;
                                e00 e00Var15 = e00Var7;
                                e00 e00Var16 = e00Var5;
                                fz1Var3 = fz1Var4;
                                uu5Var4.r(false);
                                uu5Var4.i0(-1962896609);
                                int size2 = 4 - list.size();
                                for (int i13 = 0; i13 < size2; i13++) {
                                    tn1.a(0, uu5Var4, aidVar.b(1.0f, pr9Var4, true));
                                }
                                uu5Var4.r(false);
                                uu5Var4.r(true);
                                pr9Var2 = pr9Var4;
                                z6 = false;
                                arrayListD0 = arrayList2;
                                i10 = i11;
                                za7Var2 = za7Var4;
                                e00Var8 = e00Var14;
                                e00Var7 = e00Var15;
                                e00Var6 = e00Var13;
                                e00Var5 = e00Var16;
                                size = i12;
                                qg1Var2 = qg1Var3;
                                f2 = 24.0f;
                            }
                            boolean z7 = z6;
                            z3 = true;
                            lra.x(uu5Var4, z7, true, z7);
                        } else {
                            uu5Var4.i0(-601195065);
                            lt4.h(leg.J0(pr9Var, 0.0f, i7 + 48, 0.0f, 0.0f, 13), ul8.N(-794644287, new d40(i9, (Object) fz1Var3, (Object) ikeVar2, (byte) 11), uu5Var4), uu5Var4, 48);
                            uu5Var4.r(false);
                            uu5Var4.r(false);
                            z3 = true;
                        }
                        uu5Var4.r(z3);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, 3072, 6);
            uu5Var2 = uu5Var;
            fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var2, i3 & 14, 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(lkeVar, fz1Var, ikeVar, i2, (byte) 20);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(mx6 mx6Var, do7 do7Var, float f2, sx6 sx6Var, gt5 gt5Var, ut5 ut5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2025098313);
        int i3 = 1572864 | i2 | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.g(do7Var) ? 32 : 16) | (uu5Var2.d(f2) ? 256 : 128) | (uu5Var2.g(sx6Var) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.i(ut5Var) ? 131072 : 65536);
        if (uu5Var2.Y(i3 & 1, (599187 & i3) != 599186)) {
            boolean zIsEmpty = ((k0) mx6Var).isEmpty();
            pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                uu5Var2.i0(1702101146);
                a(48, uu5Var2, pr9Var, ual.d0(R.string.no_pending_requests, uu5Var2));
                uu5Var2.r(false);
                sr9Var2 = pr9Var;
            } else {
                uu5Var2.i0(1702292850);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                s1b s1bVarM = leg.M(0.0f, f2, 0.0f, 16.0f, 5);
                boolean z = ((i3 & 14) == 4) | ((57344 & i3) == 16384) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072);
                Object objT = uu5Var2.T();
                if (z || objT == a13.a) {
                    mf mfVar = new mf((byte) 15, gt5Var, (Object) mx6Var, (Object) sx6Var, (Object) ut5Var);
                    uu5Var2.t0(mfVar);
                    objT = mfVar;
                }
                sr9Var2 = pr9Var;
                gk7.b(sr9VarD, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT, uu5Var2, i3 & 112, 0, 1016);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra1(mx6Var, do7Var, f2, sx6Var, gt5Var, ut5Var, sr9Var2, i2);
        }
    }

    public static final void r(rt6 rt6Var, String str, boolean z, uu5 uu5Var, int i2) {
        uu5Var.k0(329695642);
        int i3 = i2 | (uu5Var.g(rt6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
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
            tl8.P(akd.w, uu5Var, sr9VarF0);
            ch2.g(rt6Var, ttf.d(pr9Var, 1.0f), 18.0f, 0L, 0.0f, true, uu5Var, (i3 & 14) | 221616, 8);
            String str2 = (str == null || str.length() <= 0) ? null : str;
            if (str2 == null) {
                uu5Var.i0(-734951801);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-734951800);
                b(str2, leg.F0(yn1.a.a(pr9Var, xe8.A), z ? 12 : 8), !z, uu5Var, 0, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) rt6Var, (Object) str, z, i2, (byte) 5);
        }
    }

    public static final LinkedHashMap s(wa7 wa7Var) {
        wa7Var.getClass();
        if (!(wa7Var instanceof pb7)) {
            return null;
        }
        Set<Map.Entry> setEntrySet = xa7.g(wa7Var).q.entrySet();
        int iQ = kk8.Q(rl2.t0(setEntrySet, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(entry.getKey(), A((wa7) entry.getValue()));
        }
        return linkedHashMap;
    }

    public static boolean t(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = dzi.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        czi cziVarA = czi.a(view);
        WeakReference weakReference2 = cziVarA.c;
        if (weakReference2 == null || weakReference2.get() != keyEvent) {
            cziVarA.c = new WeakReference(keyEvent);
            SparseArray sparseArray = cziVarA.b;
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                cziVarA.b = sparseArray;
            }
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                sparseArray.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
            }
            if (weakReference != null) {
                View view2 = (View) weakReference.get();
                if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                    return true;
                }
                arrayList.get(size).getClass();
                w46.o();
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    public static boolean u(pd7 pd7Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue;
        if (pd7Var != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                return pd7Var.g(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!p) {
                            try {
                                q = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            p = true;
                        }
                        Method method = q;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                WeakHashMap weakHashMap = dzi.a;
                if (Build.VERSION.SDK_INT < 28 ? czi.a(decorView).b(decorView, keyEvent) : false) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (!(callback instanceof Dialog)) {
                if (view != null) {
                    WeakHashMap weakHashMap2 = dzi.a;
                    if (!(i2 >= 28 ? false : czi.a(view).b(view, keyEvent))) {
                        if (pd7Var.g(keyEvent)) {
                        }
                    }
                } else if (pd7Var.g(keyEvent)) {
                }
                return true;
            }
            Dialog dialog = (Dialog) callback;
            if (!r) {
                try {
                    Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                    s = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused3) {
                }
                r = true;
            }
            Field field = s;
            if (field != null) {
                try {
                    onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                } catch (IllegalAccessException unused4) {
                    onKeyListener = null;
                }
            } else {
                onKeyListener = null;
            }
            if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            Window window2 = dialog.getWindow();
            if (window2.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView2 = window2.getDecorView();
            WeakHashMap weakHashMap3 = dzi.a;
            if (Build.VERSION.SDK_INT < 28 ? czi.a(decorView2).b(decorView2, keyEvent) : false) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r0 > 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r4 > 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r4 < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int v(int r4, int r5) {
        /*
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            if (r5 == 0) goto L4b
            int r1 = r4 / r5
            int r2 = r5 * r1
            int r2 = r4 - r2
            if (r2 == 0) goto L42
            r4 = r4 ^ r5
            int r4 = r4 >> 31
            r4 = r4 | 1
            int[] r3 = defpackage.o47.a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            switch(r0) {
                case 1: goto L40;
                case 2: goto L42;
                case 3: goto L3c;
                case 4: goto L3e;
                case 5: goto L39;
                case 6: goto L25;
                case 7: goto L25;
                case 8: goto L25;
                default: goto L1f;
            }
        L1f:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L25:
            int r0 = java.lang.Math.abs(r2)
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 - r0
            int r0 = r0 - r5
            if (r0 != 0) goto L36
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_UP
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_EVEN
            goto L42
        L36:
            if (r0 <= 0) goto L42
            goto L3e
        L39:
            if (r4 <= 0) goto L42
            goto L3e
        L3c:
            if (r4 >= 0) goto L42
        L3e:
            int r1 = r1 + r4
            return r1
        L40:
            if (r2 != 0) goto L43
        L42:
            return r1
        L43:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "mode was UNNECESSARY, but rounding was necessary"
            r4.<init>(r5)
            throw r4
        L4b:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "/ by zero"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt4.v(int, int):int");
    }

    public static boolean w(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !k2a.z(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static final String x(int i2, int i3) {
        return cg5.n("S", xcg.d1(2, String.valueOf(i2)), "E", xcg.d1(2, String.valueOf(i3)));
    }

    public static ck5 y() {
        return ck5.c;
    }

    public static ck5 z() {
        return ck5.b;
    }
}
