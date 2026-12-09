package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PathMeasure;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.RemoteViews;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h8e {
    public static final okb a = new okb(11);
    public static final StackTraceElement[] b = new StackTraceElement[0];
    public static final mw c = new mw(1022);
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;
    public static jw6 j;

    public static final sr9 A0(sr9 sr9Var, e9k e9kVar) {
        return sr9Var.K(new z27(e9kVar));
    }

    public static mx6 B0(ArrayList arrayList, ea8 ea8Var, ea8 ea8Var2) {
        int iIntValue;
        ea8Var.getClass();
        if (ea8Var2 == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                ea8 ea8Var3 = ((wu3) it.next()).a;
                while (it.hasNext()) {
                    ea8 ea8Var4 = ((wu3) it.next()).a;
                    if (ea8Var3.compareTo(ea8Var4) > 0) {
                        ea8Var3 = ea8Var4;
                    }
                }
                ea8Var2 = ea8Var3;
            } else {
                ea8Var2 = null;
            }
            if (ea8Var2 == null) {
                return dvf.t;
            }
        }
        dgk dgkVarL = nsh.l(ea8Var2);
        dgk dgkVarL2 = nsh.l(ea8Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wu3 wu3Var = (wu3) obj;
            dgk dgkVarL3 = nsh.l(wu3Var.a);
            Object obj2 = linkedHashMap.get(dgkVarL3);
            if (obj2 == null && !linkedHashMap.containsKey(dgkVarL3)) {
                obj2 = 0;
            }
            linkedHashMap.put(dgkVarL3, Integer.valueOf(wu3Var.b() + ((Number) obj2).intValue()));
        }
        s47 s47VarE = zsk.E(ea8Var.q.getYear(), dgkVarL.q.getYear());
        ArrayList arrayList2 = new ArrayList(rl2.t0(s47VarE, 10));
        Iterator it2 = s47VarE.iterator();
        while (true) {
            t47 t47Var = (t47) it2;
            if (!t47Var.u) {
                return ayc.h0(arrayList2);
            }
            int iNextInt = t47Var.nextInt();
            u47 u47Var = new u47(1, 12, 1);
            ArrayList arrayList3 = new ArrayList(rl2.t0(u47Var, 10));
            Iterator it3 = u47Var.iterator();
            while (true) {
                t47 t47Var2 = (t47) it3;
                if (t47Var2.u) {
                    dgk dgkVar = new dgk(iNextInt, t47Var2.nextInt());
                    if (dgkVar.compareTo(dgkVarL) < 0 || dgkVar.compareTo(dgkVarL2) > 0) {
                        iIntValue = -1;
                    } else {
                        Integer num = (Integer) linkedHashMap.get(dgkVar);
                        iIntValue = num != null ? num.intValue() : 0;
                    }
                    arrayList3.add(Integer.valueOf(iIntValue));
                }
            }
            arrayList2.add(ayc.h0(arrayList3));
        }
    }

    public static final jw6 C() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 13.0f);
        q6bVar.g(-6.0f);
        q6bVar.o(6.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-6.0f);
        q6bVar.f(5.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(6.0f);
        q6bVar.n(5.0f);
        q6bVar.g(2.0f);
        q6bVar.o(6.0f);
        q6bVar.g(6.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 D() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 11.0f);
        q6bVar.f(7.83f);
        q6bVar.i(4.88f, -4.88f);
        q6bVar.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        q6bVar.i(-6.59f, 6.59f);
        q6bVar.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        q6bVar.i(6.59f, 6.59f);
        q6bVar.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        q6bVar.h(7.83f, 13.0f);
        q6bVar.f(19.0f);
        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVar.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 E() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Block", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 2.0f);
        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(4.0f, 12.0f);
        q6bVarI.e(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        q6bVarI.e(1.85f, 0.0f, 3.55f, 0.63f, 4.9f, 1.69f);
        q6bVarI.h(5.69f, 16.9f);
        q6bVarI.d(4.63f, 15.55f, 4.0f, 13.85f, 4.0f, 12.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 20.0f);
        q6bVarI.e(-1.85f, 0.0f, -3.55f, -0.63f, -4.9f, -1.69f);
        q6bVarI.h(18.31f, 7.1f);
        q6bVarI.d(19.37f, 8.45f, 20.0f, 10.15f, 20.0f, 12.0f);
        q6bVarI.e(0.0f, 4.42f, -3.58f, 8.0f, -8.0f, 8.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 F() {
        jw6 jw6Var = i;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.BugReport", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(20.0f, 8.0f);
        q6bVar.g(-2.81f);
        q6bVar.e(-0.45f, -0.78f, -1.07f, -1.45f, -1.82f, -1.96f);
        q6bVar.h(17.0f, 4.41f);
        q6bVar.h(15.59f, 3.0f);
        q6bVar.i(-2.17f, 2.17f);
        q6bVar.d(12.96f, 5.06f, 12.49f, 5.0f, 12.0f, 5.0f);
        q6bVar.m(-0.96f, 0.06f, -1.41f, 0.17f);
        q6bVar.h(8.41f, 3.0f);
        q6bVar.h(7.0f, 4.41f);
        q6bVar.i(1.62f, 1.63f);
        q6bVar.d(7.88f, 6.55f, 7.26f, 7.22f, 6.81f, 8.0f);
        q6bVar.h(4.0f, 8.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.09f);
        q6bVar.e(-0.05f, 0.33f, -0.09f, 0.66f, -0.09f, 1.0f);
        q6bVar.o(1.0f);
        q6bVar.h(4.0f, 12.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.0f);
        q6bVar.o(1.0f);
        q6bVar.e(0.0f, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        q6bVar.h(4.0f, 16.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.81f);
        q6bVar.e(1.04f, 1.79f, 2.97f, 3.0f, 5.19f, 3.0f);
        q6bVar.m(4.15f, -1.21f, 5.19f, -3.0f);
        q6bVar.h(20.0f, 18.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-2.09f);
        q6bVar.e(0.05f, -0.33f, 0.09f, -0.66f, 0.09f, -1.0f);
        q6bVar.o(-1.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-1.0f);
        q6bVar.e(0.0f, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        cg5.x(q6bVar, 20.0f, 10.0f, 20.0f, 8.0f);
        q6bVar.j(16.0f, 12.0f);
        q6bVar.o(3.0f);
        q6bVar.e(0.0f, 0.22f, -0.03f, 0.47f, -0.07f, 0.7f);
        q6bVar.i(-0.1f, 0.65f);
        q6bVar.i(-0.37f, 0.65f);
        q6bVar.e(-0.72f, 1.24f, -2.04f, 2.0f, -3.46f, 2.0f);
        q6bVar.m(-2.74f, -0.77f, -3.46f, -2.0f);
        q6bVar.i(-0.37f, -0.64f);
        q6bVar.i(-0.1f, -0.65f);
        q6bVar.d(8.03f, 15.48f, 8.0f, 15.23f, 8.0f, 15.0f);
        q6bVar.o(-4.0f);
        q6bVar.e(0.0f, -0.23f, 0.03f, -0.48f, 0.07f, -0.7f);
        q6bVar.i(0.1f, -0.65f);
        q6bVar.i(0.37f, -0.65f);
        q6bVar.e(0.3f, -0.52f, 0.72f, -0.97f, 1.21f, -1.31f);
        q6bVar.i(0.57f, -0.39f);
        q6bVar.i(0.74f, -0.18f);
        q6bVar.e(0.31f, -0.08f, 0.63f, -0.12f, 0.94f, -0.12f);
        q6bVar.e(0.32f, 0.0f, 0.63f, 0.04f, 0.95f, 0.12f);
        q6bVar.i(0.68f, 0.16f);
        q6bVar.i(0.61f, 0.42f);
        q6bVar.e(0.5f, 0.34f, 0.91f, 0.78f, 1.21f, 1.31f);
        q6bVar.i(0.38f, 0.65f);
        q6bVar.i(0.1f, 0.65f);
        q6bVar.e(0.04f, 0.22f, 0.07f, 0.47f, 0.07f, 0.69f);
        q6bVar.o(1.0f);
        q6bVar.c();
        q6bVar.j(10.0f, 14.0f);
        q6bVar.g(4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(-4.0f);
        q6bVar.c();
        q6bVar.j(10.0f, 10.0f);
        q6bVar.g(4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(-4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        i = jw6VarB;
        return jw6VarB;
    }

    public static s4 G() {
        s4 s4Var = s4.c;
        if (s4Var != null) {
            return s4Var;
        }
        s4 s4Var2 = new s4((byte) 0);
        s4.c = s4Var2;
        return s4Var2;
    }

    public static final String H(Map map, Locale locale) {
        String strM = cg5.m(locale.getLanguage(), "-", locale.getCountry());
        Locale locale2 = Locale.ROOT;
        String lowerCase = strM.toLowerCase(locale2);
        lowerCase.getClass();
        String str = (String) map.get(lowerCase);
        if (str != null) {
            return str;
        }
        String language = locale.getLanguage();
        language.getClass();
        String lowerCase2 = language.toLowerCase(locale2);
        lowerCase2.getClass();
        String str2 = (String) map.get(lowerCase2);
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) map.get("en");
        return str3 != null ? str3 : "";
    }

    public static v2a I(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("ActionCallbackBroadcastReceiver:parameters");
        if (bundle2 == null) {
            ds.i("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
            return null;
        }
        v2a v2aVarH0 = dbg.h0(new oe[0]);
        LinkedHashMap linkedHashMap = v2aVarH0.a;
        for (String str : bundle2.keySet()) {
            ne neVar = new ne(str);
            Object obj = bundle2.get(str);
            linkedHashMap.get(neVar);
            if (obj == null) {
                linkedHashMap.remove(neVar);
            } else {
                linkedHashMap.put(neVar, obj);
            }
        }
        if (bundle.containsKey("android.widget.extra.CHECKED")) {
            ne neVar2 = k2g.b;
            Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("android.widget.extra.CHECKED"));
            linkedHashMap.get(neVar2);
            linkedHashMap.put(neVar2, boolValueOf);
        }
        return v2aVarH0;
    }

    public static int[] J(int[] iArr) {
        int i2;
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            if (i3 > 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        List listM1 = ql2.m1(arrayList);
        List listY1 = ql2.y1(ql2.C1(listM1));
        Collection collectionO = listY1.size() < 4 ? mp4.q : bn1.O(Integer.valueOf(K(listM1, 0.25d)), Integer.valueOf(K(listM1, 0.5d)), Integer.valueOf(K(listM1, 0.75d)));
        int iK = listM1.isEmpty() ? 0 : K(listM1, 0.95d);
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 < 0) {
                size = -1;
            } else if (i5 == 0) {
                size = 0;
            } else if (listY1.size() < 4) {
                size = ((listY1.size() + ((listY1.indexOf(Integer.valueOf(i5)) + 1) << 2)) - 1) / listY1.size();
            } else if (i5 >= iK) {
                size = 4;
            } else {
                if (collectionO.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = collectionO.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (i5 > ((Number) it.next()).intValue() && (i2 = i2 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                }
                size = 1 + i2;
            }
            iArr2[i4] = size;
        }
        return iArr2;
    }

    public static final int K(List list, double d2) {
        int iCeil = ((int) Math.ceil(d2 * ((double) list.size()))) - 1;
        if (iCeil < 0) {
            iCeil = 0;
        }
        return ((Number) list.get(iCeil)).intValue();
    }

    public static final boolean L(u74 u74Var) {
        if (u74Var instanceof d74) {
            return true;
        }
        if (!e77.i(u74Var, e74.a) && !e77.i(u74Var, f74.a) && !e77.i(u74Var, o74.a) && u74Var != null) {
            qp3.c();
        }
        return false;
    }

    public static final boolean M(String str) {
        return str != null && edg.E0(str, "simkl_at_", false);
    }

    public static final String N(tv1 tv1Var, uu5 uu5Var) {
        int i2;
        int i3;
        tv1Var.getClass();
        int iOrdinal = tv1Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.shows;
            i3 = 511346362;
        } else if (iOrdinal == 1) {
            i2 = R.string.anime;
            i3 = 511348346;
        } else {
            if (iOrdinal != 2) {
                throw q8k.g(511345095, uu5Var, false);
            }
            i2 = R.string.movies;
            i3 = 511350363;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final String O(ew1 ew1Var, uu5 uu5Var) {
        int i2;
        int i3;
        ew1Var.getClass();
        int iOrdinal = ew1Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.calendar_all_releases;
            i3 = 677316086;
        } else if (iOrdinal == 1) {
            i2 = R.string.calendar_streaming;
            i3 = 677318707;
        } else if (iOrdinal == 2) {
            i2 = R.string.calendar_dvd;
            i3 = 677321037;
        } else {
            if (iOrdinal != 3) {
                throw q8k.g(677314689, uu5Var, false);
            }
            i2 = R.string.calendar_hot;
            i3 = 677323181;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final String P(bx1 bx1Var, uu5 uu5Var) {
        int i2;
        int i3;
        bx1Var.getClass();
        int iOrdinal = bx1Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.calendar_all_shows;
            i3 = 479411704;
        } else if (iOrdinal == 1) {
            i2 = R.string.calendar_new_shows;
            i3 = 479414200;
        } else if (iOrdinal == 2) {
            i2 = R.string.calendar_premieres;
            i3 = 479416696;
        } else if (iOrdinal == 3) {
            i2 = R.string.calendar_finales;
            i3 = 479419126;
        } else {
            if (iOrdinal != 4) {
                throw q8k.g(479410514, uu5Var, false);
            }
            i2 = R.string.calendar_hot;
            i3 = 479421362;
        }
        return cg5.l(uu5Var, i3, i2, uu5Var, false);
    }

    public static final sr9 Q(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new p63(gt5Var));
    }

    public static final xlb R(float f2, float f3, kwi kwiVar, c5h c5hVar, t5h t5hVar) {
        kwiVar.getClass();
        Iterator it = ql2.y1(zsk.Y(new u47(0, kwiVar.a, 1), kwiVar.b)).iterator();
        if (!it.hasNext()) {
            w46.b();
            return null;
        }
        int i2 = (int) (c5h.a(c5hVar, String.valueOf(((Number) it.next()).intValue()), t5hVar, false, 1, 0L, null, null, 2028).c >> 32);
        while (it.hasNext()) {
            int i3 = (int) (c5h.a(c5hVar, String.valueOf(((Number) it.next()).intValue()), t5hVar, false, 1, 0L, null, null, 2028).c >> 32);
            if (i2 < i3) {
                i2 = i3;
            }
        }
        int i4 = (int) (c5h.a(c5hVar, "0", t5hVar, false, 1, 0L, null, null, 2028).c & 4294967295L);
        float f4 = i2 + 9.0f;
        float f5 = i4;
        float f6 = f2 - f4;
        float f7 = (f3 - f5) - (2.2f * f5);
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        return new xlb(f4, f5, f6, f7);
    }

    public static final ew U(List list) {
        ew ewVarA = hw.a();
        ewVarA.j(Float.intBitsToFloat((int) (((rma) ql2.K0(list)).a >> 32)), Float.intBitsToFloat((int) (((rma) ql2.K0(list)).a & 4294967295L)));
        int size = list.size();
        for (int i2 = 1; i2 < size; i2++) {
            long j2 = ((rma) list.get(i2 - 1)).a;
            long j3 = ((rma) list.get(i2)).a;
            int i3 = (int) (j3 >> 32);
            float fIntBitsToFloat = (Float.intBitsToFloat(i3) + Float.intBitsToFloat((int) (j2 >> 32))) / 2.0f;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            int i4 = (int) (j3 & 4294967295L);
            ewVarA.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        }
        return ewVarA;
    }

    public static final fy0 V(h01 h01Var) {
        h01Var.getClass();
        if (h01Var instanceof d01) {
            return ((d01) h01Var).b;
        }
        if (h01Var instanceof a01) {
            return ((a01) h01Var).b;
        }
        if (h01Var instanceof qz0) {
            return ((qz0) h01Var).b;
        }
        if (h01Var instanceof xz0) {
            return ((xz0) h01Var).b;
        }
        if (h01Var instanceof tz0) {
            return ((tz0) h01Var).b;
        }
        if (h01Var instanceof g01) {
            return ((g01) h01Var).b;
        }
        qp3.c();
        return null;
    }

    public static final ik2 W(pk2 pk2Var) {
        pk2Var.getClass();
        return new ik2(pk2Var.a, pk2Var.b, pk2Var.c, pk2Var.d, pk2Var.e, pk2Var.f, pk2Var.g);
    }

    public static final yi3 X(za8 za8Var) {
        za8Var.getClass();
        return new yi3(za8Var.b, za8Var.c, za8Var.d, za8Var.e, za8Var.f, za8Var.g, za8Var.h, za8Var.i, za8Var.j, za8Var.k, za8Var.l, za8Var.m, za8Var.n, za8Var.o);
    }

    public static final mj3 Y(pb8 pb8Var) {
        pb8Var.getClass();
        return new mj3(pb8Var.b, pb8Var.c, pb8Var.d, pb8Var.r, pb8Var.q, pb8Var.t, pb8Var.s, pb8Var.e, pb8Var.f, pb8Var.g, pb8Var.h, pb8Var.i, pb8Var.j, pb8Var.l, pb8Var.m, pb8Var.n, pb8Var.o, pb8Var.p, pb8Var.u);
    }

    public static final bk3 Z(rk3 rk3Var) {
        rk3Var.getClass();
        wh9 wh9Var = rk3Var.b;
        return new bk3(rk3Var.c, rk3Var.g, wh9Var, rk3Var.e, rk3Var.f, rk3Var.d);
    }

    public static final void a(final ArrayList arrayList, final Map map, final long j2, final t8g t8gVar, final String str, sr9 sr9Var, float f2, uu5 uu5Var, final int i2) {
        final sr9 sr9Var2;
        final float f3;
        Object obj;
        boolean z;
        map.getClass();
        t8gVar.getClass();
        uu5Var.k0(-1397887479);
        int i3 = i2 | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.g(map) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | 1769472;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            final c5h c5hVarS = zsk.S(0, 1, uu5Var);
            egc egcVar = sl8.a;
            final t5h t5hVarA = t5h.a(((pl8) uu5Var.k(egcVar)).b.o, ((pl8) uu5Var.k(egcVar)).a.s, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z2 || objT == obj2) {
                List list = kwi.c;
                Integer num = (Integer) ql2.U0(arrayList);
                objT = nsh.q(num != null ? num.intValue() : 0);
                uu5Var.t0(objT);
            }
            final kwi kwiVar = (kwi) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            float fR0 = ((w04) uu5Var.k(x13.e)).r0();
            if (fR0 < 1.0f) {
                fR0 = 1.0f;
            }
            sr9 sr9VarH = ttf.h(sr9VarF, (fR0 * 168.0f) + 0.0f);
            boolean z3 = (57344 & i3) == 16384;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == obj2) {
                objT2 = new u6(str, (byte) 9);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarH, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarA);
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
            sr9 sr9VarB = yn1.a.b(pr9Var);
            boolean zG = uu5Var.g(kwiVar) | uu5Var.g(c5hVarS) | uu5Var.g(t5hVarA) | ((i3 & 7168) == 2048) | (i4 == 4) | ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj2) {
                z = true;
                obj = new gt5() { // from class: nu0
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        float f4;
                        ph4 ph4Var = (ph4) obj3;
                        ph4Var.getClass();
                        char c2 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                        long j3 = 4294967295L;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        kwi kwiVar2 = kwiVar;
                        c5h c5hVar = c5hVarS;
                        t5h t5hVar = t5hVarA;
                        xlb xlbVarR = h8e.R(fIntBitsToFloat, fIntBitsToFloat2, kwiVar2, c5hVar, t5hVar);
                        float f5 = xlbVarR.a;
                        kwi kwiVar3 = kwiVar2;
                        h8e.x(ph4Var, kwiVar3, xlbVarR, c5hVar, t5hVar, wl2.c(0.55f, t8gVar.c));
                        xlb xlbVar = xlbVarR;
                        c5h c5hVar2 = c5hVar;
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2.size() >= 2) {
                            float size = xlbVar.c / (arrayList2.size() - 1);
                            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                int i7 = i5 + 1;
                                if (i5 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                char c3 = c2;
                                long j4 = j3;
                                arrayList3.add(new rma((((long) Float.floatToRawIntBits((i5 * size) + f5)) << c3) | (((long) Float.floatToRawIntBits(xlbVar.a() - ((xlbVar.d * ((Number) obj4).intValue()) / kwiVar3.a))) & j4)));
                                ph4Var = ph4Var;
                                kwiVar3 = kwiVar3;
                                i5 = i7;
                                j3 = j4;
                                c2 = c3;
                            }
                            char c4 = c2;
                            long j5 = j3;
                            ew ewVarU = h8e.U(arrayList3);
                            ew ewVarA = hw.a();
                            ew.b(ewVarA, ewVarU);
                            ewVarA.i(Float.intBitsToFloat((int) (((rma) ql2.S0(arrayList3)).a >> c4)), xlbVar.a());
                            ewVarA.i(Float.intBitsToFloat((int) (((rma) ql2.K0(arrayList3)).a >> c4)), xlbVar.a());
                            ewVarA.f();
                            long j6 = j2;
                            ph4 ph4Var2 = ph4Var;
                            ph4.z0(ph4Var2, ewVarA, new fv7(bn1.O(new wl2(wl2.c(0.35f, j6)), new wl2(wl2.c(0.0f, j6))), null, ((long) Float.floatToRawIntBits(xlbVar.b)) & j5, ((long) Float.floatToRawIntBits(xlbVar.a())) & j5), 0.0f, null, 0, 60);
                            ph4.d1(ph4Var2, ewVarU, j6, 0.0f, new gdg(ph4Var2.y0(2.0f), 0.0f, 0, 0, null, 30), 52);
                            Map map2 = map;
                            map2.getClass();
                            float f6 = Float.NEGATIVE_INFINITY;
                            for (Map.Entry entry : new TreeMap(map2).entrySet()) {
                                Integer num2 = (Integer) entry.getKey();
                                String str2 = (String) entry.getValue();
                                str2.getClass();
                                xlb xlbVar2 = xlbVar;
                                c5h c5hVar3 = c5hVar2;
                                u4h u4hVarA = c5h.a(c5hVar3, str2, t5hVar, false, 1, 0L, null, null, 2028);
                                long j7 = u4hVarA.c;
                                num2.getClass();
                                float f7 = (int) (j7 >> c4);
                                float f8 = f7 / 2.0f;
                                float fT = zsk.t(((num2.intValue() * size) + f5) - f8, f5 - f8, Float.intBitsToFloat((int) (ph4Var2.i() >> c4)) - f7);
                                if (fT >= ph4Var2.y0(4.0f) + f6) {
                                    ph4 ph4Var3 = ph4Var2;
                                    f4 = f5;
                                    nal.k(ph4Var3, u4hVarA, 0L, (((long) Float.floatToRawIntBits(fT)) << c4) | (((long) Float.floatToRawIntBits(ph4Var2.y0(6.0f) + xlbVar2.a())) & j5), 0.0f, null, 250);
                                    ph4Var2 = ph4Var3;
                                    f6 = fT + f7;
                                } else {
                                    f4 = f5;
                                }
                                c5hVar2 = c5hVar3;
                                f5 = f4;
                                xlbVar = xlbVar2;
                            }
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(obj);
            } else {
                obj = objT3;
                z = true;
            }
            bn1.a(sr9VarB, (gt5) obj, uu5Var, 0);
            uu5Var.r(z);
            sr9Var2 = pr9Var;
            f3 = 168.0f;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f3 = f2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(arrayList, map, j2, t8gVar, str, sr9Var2, f3, i2) { // from class: ou0
                public final /* synthetic */ ArrayList q;
                public final /* synthetic */ Map t;
                public final /* synthetic */ long u;
                public final /* synthetic */ t8g v;
                public final /* synthetic */ String w;
                public final /* synthetic */ sr9 x;
                public final /* synthetic */ float y;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1);
                    h8e.a(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final ft4 a0(lv4 lv4Var) {
        lv4Var.getClass();
        return new ft4(lv4Var.b, lv4Var.c, lv4Var.d, lv4Var.e, lv4Var.f, lv4Var.g, lv4Var.j, lv4Var.k, lv4Var.l, lv4Var.m, lv4Var.n, lv4Var.u, lv4Var.q, lv4Var.i, lv4Var.h, lv4Var.o, lv4Var.p, lv4Var.r);
    }

    public static final void b(final List list, final List list2, final long j2, final t8g t8gVar, final String str, sr9 sr9Var, final Integer num, final gt5 gt5Var, float f2, final Integer num2, final long j3, uu5 uu5Var, final int i2) {
        final sr9 sr9Var2;
        final float f3;
        float f4;
        sr9 sr9Var3;
        t5h t5hVar;
        Object su0Var;
        final List list3;
        gt5 gt5Var2;
        kwi kwiVar;
        final c5h c5hVar;
        list2.getClass();
        t8gVar.getClass();
        uu5Var.k0(1346791733);
        int i3 = i2 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(list2) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | 196608 | (uu5Var.g(num) ? 1048576 : 524288) | (uu5Var.i(gt5Var) ? 8388608 : 4194304) | 100663296 | (uu5Var.g(num2) ? 536870912 : 268435456);
        char c2 = uu5Var.f(j3) ? (char) 4 : (char) 2;
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            uu5Var.d0();
            int i4 = i2 & 1;
            pr9 pr9Var = pr9.q;
            if (i4 == 0 || uu5Var.D()) {
                f4 = 168.0f;
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                f4 = f2;
            }
            uu5Var.s();
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            egc egcVar = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(egcVar)).b.o, ((pl8) uu5Var.k(egcVar)).a.s, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            final t5h t5hVarA2 = t5h.a(((pl8) uu5Var.k(egcVar)).b.o, ((pl8) uu5Var.k(egcVar)).a.q, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            int i5 = i3 & 14;
            boolean z = i5 == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                List list4 = kwi.c;
                Integer num3 = (Integer) ql2.U0(list);
                objT = nsh.q(num3 != null ? num3.intValue() : 0);
                uu5Var.t0(objT);
            }
            kwi kwiVar2 = (kwi) objT;
            sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
            float fR0 = ((w04) uu5Var.k(x13.e)).r0();
            if (fR0 < 1.0f) {
                fR0 = 1.0f;
            }
            sr9 sr9VarH = ttf.h(sr9VarF, (fR0 * f4) + 0.0f);
            boolean z2 = (i3 & 57344) == 16384;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == obj) {
                objT2 = new u6(str, (byte) 10);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarH, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            sr9 sr9Var4 = sr9Var3;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarA);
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
            sr9 sr9VarB = yn1.a.b(pr9Var);
            int i6 = i3 & 3670016;
            boolean zG = ((i3 & 29360128) == 8388608) | uu5Var.g(kwiVar2) | uu5Var.g(c5hVarS) | uu5Var.g(t5hVarA) | (i5 == 4) | (i6 == 1048576);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj) {
                t5hVar = t5hVarA;
                list3 = list;
                gt5Var2 = gt5Var;
                su0Var = new su0(gt5Var2, kwiVar2, c5hVarS, t5hVar, list3, num);
                kwiVar = kwiVar2;
                c5hVar = c5hVarS;
                uu5Var.t0(su0Var);
            } else {
                t5hVar = t5hVarA;
                c5hVar = c5hVarS;
                su0Var = objT3;
                list3 = list;
                kwiVar = kwiVar2;
                gt5Var2 = gt5Var;
            }
            sr9 sr9VarC = rjg.c(sr9VarB, list3, gt5Var2, (PointerInputEventHandler) su0Var);
            boolean zG2 = uu5Var.g(kwiVar) | uu5Var.g(c5hVar) | uu5Var.g(t5hVar) | ((r22 & 7168) == 2048) | (i5 == 4) | (i6 == 1048576) | ((1879048192 & r22) == 536870912) | ((((c2 & 14) ^ 6) > 4 && uu5Var.f(j3)) || (c2 & 6) == 4) | ((r22 & 896) == 256) | ((i3 & 112) == 32) | uu5Var.g(r49);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == obj) {
                final kwi kwiVar3 = kwiVar;
                final t5h t5hVar2 = t5hVar;
                objT4 = new gt5() { // from class: pu0
                    /* JADX WARN: Code duplicated, block: B:46:0x01e1  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) throws Throwable {
                        xlb xlbVar;
                        kwi kwiVar4;
                        char c3;
                        long j4;
                        t5h t5hVar3;
                        float f5;
                        ai2 ai2Var;
                        ph4 ph4Var = (ph4) obj2;
                        ph4Var.getClass();
                        char c4 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                        long j5 = 4294967295L;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        kwi kwiVar5 = kwiVar3;
                        c5h c5hVar2 = c5hVar;
                        t5h t5hVar4 = t5hVar2;
                        xlb xlbVarR = h8e.R(fIntBitsToFloat, fIntBitsToFloat2, kwiVar5, c5hVar2, t5hVar4);
                        h8e.x(ph4Var, kwiVar5, xlbVarR, c5hVar2, t5hVar4, wl2.c(0.55f, t8gVar.c));
                        kwi kwiVar6 = kwiVar5;
                        xlb xlbVar2 = xlbVarR;
                        t5h t5hVar5 = t5hVar4;
                        float f6 = xlbVar2.c;
                        List list5 = list3;
                        float size = f6 / list5.size();
                        float f7 = size * 0.62f;
                        float f8 = Float.NEGATIVE_INFINITY;
                        int i7 = 0;
                        for (Object obj3 : list5) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            int iIntValue = ((Number) obj3).intValue();
                            float f9 = (xlbVar2.d * iIntValue) / kwiVar6.a;
                            float f10 = ((size - f7) / 2.0f) + (i7 * size) + xlbVar2.a;
                            Integer num4 = num;
                            boolean z3 = (num4 == null || num4.intValue() == i7) ? false : true;
                            if (f9 > 0.0f) {
                                float fMin = Math.min(f7 / 2.0f, ph4Var.y0(5.0f));
                                Integer num5 = num2;
                                long j6 = (num5 == null || i7 != num5.intValue()) ? j2 : j3;
                                float fA = xlbVar2.a();
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var.i() >> c4));
                                ai2 ai2VarE0 = ph4Var.E0();
                                c3 = c4;
                                j4 = j5;
                                long jO = ai2VarE0.O();
                                ai2VarE0.H().j();
                                try {
                                    ((p26) ai2VarE0.t).h(0.0f, 0.0f, fIntBitsToFloat3, fA, 1);
                                    ai2Var = ai2VarE0;
                                    ph4Var = ph4Var;
                                    kwiVar4 = kwiVar6;
                                    xlbVar = xlbVar2;
                                    try {
                                        ph4.H(ph4Var, wl2.c(z3 ? 0.35f : 1.0f, j6), (((long) Float.floatToRawIntBits(f10)) << c3) | (((long) Float.floatToRawIntBits(xlbVar2.a() - f9)) & j4), (((long) Float.floatToRawIntBits(f7)) << c3) | (((long) Float.floatToRawIntBits(f9 + fMin)) & j4), (((long) Float.floatToRawIntBits(fMin)) << c3) | (((long) Float.floatToRawIntBits(fMin)) & j4), null, 0.0f, 240);
                                        lra.v(ai2Var, jO);
                                    } catch (Throwable th) {
                                        th = th;
                                        lra.v(ai2Var, jO);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    ai2Var = ai2VarE0;
                                }
                            } else {
                                xlbVar = xlbVar2;
                                kwiVar4 = kwiVar6;
                                c3 = c4;
                                j4 = j5;
                            }
                            int i9 = i7;
                            String str2 = (String) ql2.N0(i9, list2);
                            if (str2 == null) {
                                t5hVar3 = t5hVar5;
                                f5 = 2.0f;
                            } else {
                                String str3 = str2.length() > 0 ? str2 : null;
                                if (str3 != null) {
                                    u4h u4hVarA = c5h.a(c5hVar2, str3, t5hVar5, false, 1, 0L, null, null, 2028);
                                    t5hVar3 = t5hVar5;
                                    f5 = 2.0f;
                                    float f11 = (int) (u4hVarA.c >> c3);
                                    float f12 = ((f7 / 2.0f) + f10) - (f11 / 2.0f);
                                    if (f12 >= ph4Var.y0(4.0f) + f8) {
                                        nal.k(ph4Var, u4hVarA, 0L, (((long) Float.floatToRawIntBits(f12)) << c3) | (((long) Float.floatToRawIntBits(ph4Var.y0(6.0f) + xlbVar.a())) & j4), 0.0f, null, 250);
                                        f8 = f12 + f11;
                                    }
                                } else {
                                    t5hVar3 = t5hVar5;
                                    f5 = 2.0f;
                                }
                            }
                            if (num4 != 0 && num4.intValue() == i9) {
                                u4h u4hVarA2 = c5h.a(c5hVar2, String.valueOf(iIntValue), t5hVarA2, false, 1, 0L, null, null, 2028);
                                long j7 = u4hVarA2.c;
                                nal.k(ph4Var, u4hVarA2, 0L, (((long) Float.floatToRawIntBits(((xlbVar.a() - f9) - ((int) (j7 & j4))) - ph4Var.y0(f5))) & j4) | (((long) Float.floatToRawIntBits(((f7 / f5) + f10) - (((int) (j7 >> c3)) / f5))) << c3), 0.0f, null, 250);
                            }
                            xlbVar2 = xlbVar;
                            t5hVar5 = t5hVar3;
                            i7 = i8;
                            c4 = c3;
                            j5 = j4;
                            kwiVar6 = kwiVar4;
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(objT4);
            }
            bn1.a(sr9VarC, (gt5) objT4, uu5Var, 0);
            uu5Var.r(true);
            sr9Var2 = sr9Var4;
            f3 = f4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f3 = f2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, list2, j2, t8gVar, str, sr9Var2, num, gt5Var, f3, num2, j3, i2) { // from class: qu0
                public final /* synthetic */ float A;
                public final /* synthetic */ Integer B;
                public final /* synthetic */ long C;
                public final /* synthetic */ List q;
                public final /* synthetic */ List t;
                public final /* synthetic */ long u;
                public final /* synthetic */ t8g v;
                public final /* synthetic */ String w;
                public final /* synthetic */ sr9 x;
                public final /* synthetic */ Integer y;
                public final /* synthetic */ gt5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    h8e.b(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final c45 b0(n45 n45Var) {
        n45Var.getClass();
        return new c45(n45Var.a, n45Var.b, n45Var.c, n45Var.d, n45Var.e, n45Var.f, n45Var.g);
    }

    public static final ll1 c(float f2, long j2) {
        return new ll1(f2, new h1g(j2));
    }

    public static final ic6 c0(tc6 tc6Var) {
        tc6Var.getClass();
        return new ic6(tc6Var.a, tc6Var.b, tc6Var.c, tc6Var.d, tc6Var.e, tc6Var.g, tc6Var.h);
    }

    public static final void d(mx6 mx6Var, tv1 tv1Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        tv1Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1690269376);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(tv1Var.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1484393817, new vh((Object) mx6Var, (Object) tv1Var, (Object) gt5Var, (Object) et5Var, (byte) 8), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 9, i2, (Object) mx6Var, (Object) tv1Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final gt7 d0(lt7 lt7Var) {
        lt7Var.getClass();
        return new gt7(lt7Var.a, lt7Var.b, lt7Var.c, lt7Var.d, lt7Var.e, lt7Var.f, lt7Var.g, lt7Var.h, lt7Var.i, lt7Var.j, lt7Var.k);
    }

    public static final void e(mx6 mx6Var, ew1 ew1Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        ew1Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(2086072920);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(ew1Var.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1880197361, new vh((Object) mx6Var, (Object) ew1Var, (Object) gt5Var, (Object) et5Var, (byte) 9), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 10, i2, (Object) mx6Var, (Object) ew1Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final yt9 e0(n0a n0aVar) {
        n0aVar.getClass();
        return new yt9(n0aVar.b, n0aVar.c, n0aVar.d, n0aVar.e, n0aVar.f, n0aVar.g, n0aVar.h, n0aVar.i, n0aVar.j, n0aVar.k, n0aVar.l, n0aVar.m, n0aVar.t, n0aVar.u, n0aVar.s, n0aVar.o, n0aVar.p, n0aVar.q, Long.valueOf(n0aVar.n), n0aVar.r);
    }

    public static final void f(mx6 mx6Var, bx1 bx1Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        mx6Var.getClass();
        bx1Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(77956948);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(bx1Var.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-820580307, new vh((Object) mx6Var, (Object) bx1Var, (Object) gt5Var, (Object) et5Var, (byte) 10), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 11, i2, (Object) mx6Var, (Object) bx1Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final lda f0(cea ceaVar) {
        ceaVar.getClass();
        String str = ceaVar.b;
        wh9 wh9Var = ceaVar.c;
        String str2 = ceaVar.d;
        int i2 = ceaVar.e;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 == -1) {
            numValueOf = null;
        }
        int i3 = ceaVar.f;
        return new lda(str, wh9Var, str2, numValueOf, i3 != -1 ? Integer.valueOf(i3) : null, ceaVar.g, ceaVar.h, ceaVar.i);
    }

    public static final void g(int i2, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        uu5Var.k0(-212271753);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            p7e.b(str, z, et5Var, null, false, null, null, null, uu5Var, i3 & 1022, 248);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1((byte) 0, i2, et5Var, str, z);
        }
    }

    public static final dud g0(xzd xzdVar) {
        xzdVar.getClass();
        return new dud(xzdVar.b, xzdVar.c, xzdVar.d, xzdVar.e, xzdVar.g, xzdVar.h, xzdVar.i, xzdVar.j, xzdVar.k, xzdVar.l, xzdVar.m, xzdVar.o, xzdVar.f);
    }

    public static final void h(et5 et5Var, v64 v64Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        boolean z;
        uu5Var.k0(826668973);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(v64Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        int i4 = i3;
        byte b2 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            View view = (View) uu5Var.k(st.f);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            eh7 eh7Var = (eh7) uu5Var.k(x13.j);
            su5 su5VarB0 = ayc.b0(uu5Var);
            e4a e4aVarN = tl8.N(cz2Var, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new y5((byte) 23);
                uu5Var.t0(objT);
            }
            UUID uuid = (UUID) bf3.W(objArr, (et5) objT, uu5Var, 48);
            boolean zG = uu5Var.g(view) | uu5Var.g(w04Var) | uu5Var.e(v64Var.g) | uu5Var.g(null);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                y64 y64Var = new y64(et5Var, v64Var, view, eh7Var, w04Var, uuid);
                z = true;
                cz2 cz2Var2 = new cz2(-1338939603, true, new iu(e4aVarN, b2));
                u64 u64Var = y64Var.z;
                u64Var.setParentCompositionContext(su5VarB0);
                u64Var.D.setValue(cz2Var2);
                u64Var.H = true;
                u64Var.d();
                uu5Var.t0(y64Var);
                objT2 = y64Var;
            } else {
                z = true;
            }
            y64 y64Var2 = (y64) objT2;
            boolean zI = uu5Var.i(y64Var2);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new ju(y64Var2, b2);
                uu5Var.t0(objT3);
            }
            jn4.c(y64Var2, (gt5) objT3, uu5Var);
            boolean zI2 = uu5Var.i(y64Var2) | ((i4 & 14) == 4 ? z : false) | ((i4 & 112) == 32 ? z : false) | uu5Var.e(eh7Var.ordinal()) | uu5Var.g(w04Var);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                Object kuVar = new ku(y64Var2, et5Var, v64Var, eh7Var, w04Var, (byte) 0);
                uu5Var.t0(kuVar);
                objT4 = kuVar;
            }
            jn4.p((et5) objT4, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) et5Var, (Object) v64Var, (Object) cz2Var, i2, (byte) 0);
        }
    }

    public static final rre h0(cze czeVar) {
        czeVar.getClass();
        return new rre(czeVar.b, czeVar.c, czeVar.d, czeVar.e, czeVar.f, czeVar.g, czeVar.i, czeVar.n, czeVar.p, czeVar.q, czeVar.s, czeVar.t, czeVar.u, czeVar.v, czeVar.w, czeVar.G, czeVar.H, czeVar.C, czeVar.j, czeVar.r, czeVar.A, czeVar.B, Long.valueOf(czeVar.y), czeVar.z, czeVar.x, czeVar.o, czeVar.E);
    }

    public static final void i(sr9 sr9Var, ut5 ut5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(1090521195);
        int i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2 | (uu5Var.i(ut5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = ou.b;
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int i4 = ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            int i5 = (i4 << 6) & 896;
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
            ut5Var.p(uu5Var, Integer.valueOf((i5 >> 6) & 14));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) sr9Var, (Object) ut5Var, i2, (byte) 5);
        }
    }

    public static final itg i0(vtg vtgVar) {
        vtgVar.getClass();
        return new itg(vtgVar.b.name(), vtgVar.c.name(), vtgVar.d, vtgVar.e, vtgVar.f, vtgVar.g, vtgVar.k, vtgVar.l, vtgVar.m);
    }

    public static final gw j() {
        return new gw(new PathMeasure());
    }

    public static final iti j0(rti rtiVar) {
        rtiVar.getClass();
        return new iti(rtiVar.a, rtiVar.b, rtiVar.c, rtiVar.d, rtiVar.e, rtiVar.f, rtiVar.g, rtiVar.h, rtiVar.i, rtiVar.j, rtiVar.k, rtiVar.l, rtiVar.m, rtiVar.n, rtiVar.o, rtiVar.p, rtiVar.q, rtiVar.r, rtiVar.s, rtiVar.t, rtiVar.u, rtiVar.v, rtiVar.w, rtiVar.x);
    }

    public static final sr9 k(sr9 sr9Var, float f2) {
        return f2 == 1.0f ? sr9Var : ick.a0(sr9Var, 0.0f, 0.0f, f2, 0.0f, 0.0f, null, true, 1044475);
    }

    public static final k1j k0(x1j x1jVar) {
        x1jVar.getClass();
        return new k1j(x1jVar.b, x1jVar.c, x1jVar.d, x1jVar.e, x1jVar.f, x1jVar.g, x1jVar.h, x1jVar.i, x1jVar.j, x1jVar.p, x1jVar.k, x1jVar.l, x1jVar.m, x1jVar.n, x1jVar.q, x1jVar.r, x1jVar.o, x1jVar.t.name(), x1jVar.u.name());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0239  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0258  */
    /* JADX WARN: Code duplicated, block: B:108:0x025b  */
    /* JADX WARN: Code duplicated, block: B:110:0x025e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0263  */
    /* JADX WARN: Code duplicated, block: B:114:0x0267  */
    /* JADX WARN: Code duplicated, block: B:117:0x026e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:70:0x0155, B:72:0x015a, B:73:0x0167), top: B:122:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0167 A[Catch: all -> 0x0174, TRY_LEAVE, TryCatch #0 {all -> 0x0174, blocks: (B:70:0x0155, B:72:0x015a, B:73:0x0167), top: B:122:0x0155 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x022b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0237  */
    public static final void l(xgi xgiVar, RemoteViews remoteViews, vx5 vx5Var, t27 t27Var) {
        int i2;
        o1d o1dVar;
        Context context;
        o1d o1dVar2;
        o1d o1dVar3;
        le leVar;
        u74 u74Var;
        o1b o1bVar;
        y7e y7eVar;
        int iOrdinal;
        Object obj;
        Object obj2;
        List list;
        float fI0;
        float fI1;
        boolean z;
        float f2;
        mc mcVar;
        Integer num;
        int iIntValue;
        byte b2;
        Context context2 = xgiVar.a;
        o1d o1dVar4 = new o1d();
        o1d o1dVar5 = new o1d();
        o1d o1dVar6 = new o1d();
        o1d o1dVar7 = new o1d();
        o1d o1dVar8 = new o1d();
        o1dVar8.q = t0j.q;
        o1d o1dVar9 = new o1d();
        o1d o1dVar10 = new o1d();
        o1d o1dVar11 = new o1d();
        o1d o1dVar12 = new o1d();
        vx5Var.a(new gd0(o1dVar9, o1dVar4, o1dVar5, context2, remoteViews, t27Var, o1dVar6, o1dVar8, o1dVar7, xgiVar, o1dVar11, o1dVar10, o1dVar12), woi.a);
        u8k u8kVar = (u8k) o1dVar4.q;
        nb6 nb6Var = (nb6) o1dVar5.q;
        Map map = rj7.a;
        int i3 = t27Var.b;
        int i4 = t27Var.a;
        int i5 = 0;
        if (i3 != -1) {
            if (Build.VERSION.SDK_INT >= 31) {
                ds.r("There is currently no valid use case where a complex view is used on Android S");
                return;
            }
            u74 u74Var2 = u8kVar != null ? u8kVar.a : null;
            u74 u74Var3 = nb6Var != null ? nb6Var.a : null;
            if (L(u74Var2) || L(u74Var3)) {
                boolean z2 = (u74Var2 instanceof f74) || (u74Var2 instanceof e74);
                boolean z3 = (u74Var3 instanceof f74) || (u74Var3 instanceof e74);
                if (z2) {
                    i2 = z3 ? R.layout.size_match_match : R.layout.size_match_wrap;
                } else {
                    i2 = z3 ? R.layout.size_wrap_match : R.layout.size_wrap_wrap;
                }
                o1dVar = o1dVar8;
                int iH = qqh.h(remoteViews, xgiVar, R.id.sizeViewStub, i2, null);
                boolean z4 = u74Var2 instanceof d74;
                o74 o74Var = o74.a;
                context = context2;
                f74 f74Var = f74.a;
                e74 e74Var = e74.a;
                if (z4) {
                    o1dVar3 = o1dVar12;
                    o1dVar2 = o1dVar10;
                    remoteViews.setInt(iH, "setWidth", (int) TypedValue.applyDimension(1, ((d74) u74Var2).a, context.getResources().getDisplayMetrics()));
                } else {
                    o1dVar2 = o1dVar10;
                    o1dVar3 = o1dVar12;
                    if (!e77.i(u74Var2, e74Var) && !e77.i(u74Var2, f74Var) && !e77.i(u74Var2, o74Var) && u74Var2 != null) {
                        qp3.c();
                        return;
                    }
                }
                if (u74Var3 instanceof d74) {
                    remoteViews.setInt(iH, "setHeight", (int) TypedValue.applyDimension(1, ((d74) u74Var3).a, context.getResources().getDisplayMetrics()));
                } else if (!e77.i(u74Var3, e74Var) && !e77.i(u74Var3, f74Var) && !e77.i(u74Var3, o74Var) && u74Var3 != null) {
                    qp3.c();
                    return;
                }
            }
            leVar = (le) o1dVar9.q;
            if (leVar != null) {
                mcVar = leVar.a;
                num = xgiVar.m;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i4;
                }
                try {
                    b2 = 3;
                    if (xgiVar.f) {
                        remoteViews.setOnClickFillInIntent(iIntValue, u6e.N(mcVar, xgiVar, iIntValue, new p60(b2)));
                    } else {
                        remoteViews.setOnClickPendingIntent(iIntValue, u6e.Q(mcVar, xgiVar, iIntValue, new p60(b2)));
                    }
                } catch (Throwable th) {
                    Log.e("GlanceAppWidget", "Unrecognized Action: " + mcVar, th);
                }
            }
            u74Var = (u74) o1dVar7.q;
            if (u74Var != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    fd0.a(remoteViews, i4, u74Var);
                } else {
                    Log.w("GlanceAppWidget", "Cannot set the rounded corner of views before Api 31.");
                }
            }
            o1bVar = (o1b) o1dVar6.q;
            if (o1bVar != null) {
                Resources resources = context.getResources();
                m1b m1bVar = o1bVar.a;
                float fI2 = wj7.i0(m1bVar.b, resources) + m1bVar.a;
                m1b m1bVar2 = o1bVar.b;
                fI0 = wj7.i0(m1bVar2.b, resources) + m1bVar2.a;
                m1b m1bVar3 = o1bVar.c;
                float fI3 = wj7.i0(m1bVar3.b, resources) + m1bVar3.a;
                m1b m1bVar4 = o1bVar.d;
                float fI4 = wj7.i0(m1bVar4.b, resources) + m1bVar4.a;
                m1b m1bVar5 = o1bVar.e;
                fI1 = wj7.i0(m1bVar5.b, resources) + m1bVar5.a;
                m1b m1bVar6 = o1bVar.f;
                float fI5 = wj7.i0(m1bVar6.b, resources) + m1bVar6.a;
                z = xgiVar.c;
                if (z) {
                    f2 = fI1;
                } else {
                    f2 = fI0;
                }
                float f3 = fI2 + f2;
                if (!z) {
                    fI0 = fI1;
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                remoteViews.setViewPadding(t27Var.a, (int) TypedValue.applyDimension(1, f3, displayMetrics), (int) TypedValue.applyDimension(1, fI3, displayMetrics), (int) TypedValue.applyDimension(1, fI4 + fI0, displayMetrics), (int) TypedValue.applyDimension(1, fI5, displayMetrics));
            }
            if (o1dVar11.q == null) {
                w46.o();
                return;
            }
            y7eVar = (y7e) o1dVar3.q;
            if (y7eVar != null) {
                obj = y7eVar.a.a.get(a);
                if (obj == null) {
                    obj2 = null;
                } else {
                    obj2 = obj;
                }
                list = (List) obj2;
                if (list != null) {
                    remoteViews.setContentDescription(i4, ql2.R0(list, null, null, null, null, 63));
                }
            }
            iOrdinal = ((t0j) o1dVar.q).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    i5 = 4;
                } else {
                    if (iOrdinal == 2) {
                        qp3.c();
                        return;
                    }
                    i5 = 8;
                }
            }
            remoteViews.setViewVisibility(i4, i5);
        }
        if (u8kVar != null) {
            n(remoteViews, u8kVar, i4);
        }
        if (nb6Var != null) {
            m(remoteViews, nb6Var, i4);
        }
        context = context2;
        o1dVar = o1dVar8;
        o1dVar2 = o1dVar10;
        o1dVar3 = o1dVar12;
        leVar = (le) o1dVar9.q;
        if (leVar != null) {
            mcVar = leVar.a;
            num = xgiVar.m;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i4;
            }
            b2 = 3;
            if (xgiVar.f) {
                remoteViews.setOnClickFillInIntent(iIntValue, u6e.N(mcVar, xgiVar, iIntValue, new p60(b2)));
            } else {
                remoteViews.setOnClickPendingIntent(iIntValue, u6e.Q(mcVar, xgiVar, iIntValue, new p60(b2)));
            }
        }
        u74Var = (u74) o1dVar7.q;
        if (u74Var != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                fd0.a(remoteViews, i4, u74Var);
            } else {
                Log.w("GlanceAppWidget", "Cannot set the rounded corner of views before Api 31.");
            }
        }
        o1bVar = (o1b) o1dVar6.q;
        if (o1bVar != null) {
            Resources resources2 = context.getResources();
            m1b m1bVar7 = o1bVar.a;
            float fI6 = wj7.i0(m1bVar7.b, resources2) + m1bVar7.a;
            m1b m1bVar8 = o1bVar.b;
            fI0 = wj7.i0(m1bVar8.b, resources2) + m1bVar8.a;
            m1b m1bVar9 = o1bVar.c;
            float fI7 = wj7.i0(m1bVar9.b, resources2) + m1bVar9.a;
            m1b m1bVar10 = o1bVar.d;
            float fI8 = wj7.i0(m1bVar10.b, resources2) + m1bVar10.a;
            m1b m1bVar11 = o1bVar.e;
            fI1 = wj7.i0(m1bVar11.b, resources2) + m1bVar11.a;
            m1b m1bVar12 = o1bVar.f;
            float fI9 = wj7.i0(m1bVar12.b, resources2) + m1bVar12.a;
            z = xgiVar.c;
            if (z) {
                f2 = fI1;
            } else {
                f2 = fI0;
            }
            float f4 = fI6 + f2;
            if (!z) {
                fI0 = fI1;
            }
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            remoteViews.setViewPadding(t27Var.a, (int) TypedValue.applyDimension(1, f4, displayMetrics2), (int) TypedValue.applyDimension(1, fI7, displayMetrics2), (int) TypedValue.applyDimension(1, fI8 + fI0, displayMetrics2), (int) TypedValue.applyDimension(1, fI9, displayMetrics2));
        }
        if (o1dVar11.q == null) {
            w46.o();
            return;
        }
        y7eVar = (y7e) o1dVar3.q;
        if (y7eVar != null) {
            obj = y7eVar.a.a.get(a);
            if (obj == null) {
                obj2 = null;
            } else {
                obj2 = obj;
            }
            list = (List) obj2;
            if (list != null) {
                remoteViews.setContentDescription(i4, ql2.R0(list, null, null, null, null, 63));
            }
        }
        iOrdinal = ((t0j) o1dVar.q).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i5 = 4;
            } else {
                if (iOrdinal == 2) {
                    qp3.c();
                    return;
                }
                i5 = 8;
            }
        }
        remoteViews.setViewVisibility(i4, i5);
    }

    public static final pk2 l0(ik2 ik2Var) {
        ik2Var.getClass();
        String strValueOf = ik2Var.a;
        if (strValueOf == null) {
            Integer num = ik2Var.b;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("CollectedItemBackup has neither backendId nor traktId");
                return null;
            }
        }
        return new pk2(strValueOf, ik2Var.c, ik2Var.d, ik2Var.e, ik2Var.f, ik2Var.g, false);
    }

    public static final void m(RemoteViews remoteViews, nb6 nb6Var, int i2) {
        u74 u74Var = nb6Var.a;
        int i3 = Build.VERSION.SDK_INT;
        e74 e74Var = e74.a;
        o74 o74Var = o74.a;
        if (i3 >= 31) {
            if (i3 >= 33 || !bn1.O(o74Var, e74Var).contains(u74Var)) {
                fd0.b(remoteViews, i2, u74Var);
                return;
            }
            return;
        }
        List listO = bn1.O(o74Var, f74.a, e74Var);
        Map map = rj7.a;
        if (listO.contains(u74Var)) {
            return;
        }
        ds.h(u74Var, " requires a complex layout before API 31", "Using a height of ");
    }

    public static final rk3 m0(bk3 bk3Var) {
        bk3Var.getClass();
        wh9 wh9Var = bk3Var.a;
        return new rk3(bk3Var.b, bk3Var.e, wh9Var, bk3Var.f, bk3Var.c, bk3Var.d);
    }

    public static final void n(RemoteViews remoteViews, u8k u8kVar, int i2) {
        u74 u74Var = u8kVar.a;
        int i3 = Build.VERSION.SDK_INT;
        e74 e74Var = e74.a;
        o74 o74Var = o74.a;
        if (i3 >= 31) {
            if (i3 >= 33 || !bn1.O(o74Var, e74Var).contains(u74Var)) {
                fd0.c(remoteViews, i2, u74Var);
                return;
            }
            return;
        }
        List listO = bn1.O(o74Var, f74.a, e74Var);
        Map map = rj7.a;
        if (listO.contains(u74Var)) {
            return;
        }
        ds.h(u74Var, " requires a complex layout before API 31", "Using a width of ");
    }

    public static final lv4 n0(ft4 ft4Var) {
        ft4Var.getClass();
        String strD = ft4Var.d();
        int i2 = ft4Var.c;
        int i3 = ft4Var.d;
        String strValueOf = ft4Var.e;
        if (strValueOf == null) {
            Integer num = ft4Var.f;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
        }
        return new lv4(strD, i2, i3, strValueOf, ft4Var.g, ft4Var.h, ft4Var.q, ft4Var.p, ft4Var.i, ft4Var.j, ft4Var.k, ft4Var.l, ft4Var.m, ft4Var.r, ft4Var.s, ft4Var.o, ft4Var.t, null, null, 2883585);
    }

    public static ae0 o(List list, gt5 gt5Var, ut5 ut5Var) {
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) gt5Var.j(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) gt5Var.j(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        if (next == null) {
            vbd.m("Unable to build char tree from an empty list");
            return null;
        }
        ((Number) gt5Var.j(next)).intValue();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Number) gt5Var.j(it2.next())).intValue() == 0) {
                    ds.i("There should be no empty entries");
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        p(arrayList, list, 0, gt5Var, ut5Var);
        arrayList.trimToSize();
        new eh0((char) 0, mp4.q, arrayList);
        return new ae0((byte) 2);
    }

    public static final n45 o0(c45 c45Var) {
        c45Var.getClass();
        String strValueOf = c45Var.a;
        if (strValueOf == null) {
            Integer num = c45Var.b;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("FavouriteItemBackup has neither backendId nor traktId");
                return null;
            }
        }
        return new n45(strValueOf, c45Var.c, c45Var.d, c45Var.e, c45Var.f, c45Var.g, false);
    }

    public static void p(ArrayList arrayList, List list, int i2, gt5 gt5Var, ut5 ut5Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch = (Character) ut5Var.p(obj, Integer.valueOf(i2));
            ch.getClass();
            Object arrayList2 = linkedHashMap.get(ch);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ch, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char cCharValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i3 = i2 + 1;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (((Number) gt5Var.j(obj2)).intValue() > i3) {
                    arrayList4.add(obj2);
                }
            }
            p(arrayList3, arrayList4, i3, gt5Var, ut5Var);
            arrayList3.trimToSize();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list2) {
                if (((Number) gt5Var.j(obj3)).intValue() == i3) {
                    arrayList5.add(obj3);
                }
            }
            arrayList.add(new eh0(cCharValue, arrayList5, arrayList3));
        }
    }

    public static final tc6 p0(ic6 ic6Var) {
        ic6Var.getClass();
        de6 de6Var = ic6Var.a;
        wh9 wh9Var = ic6Var.b;
        String strValueOf = ic6Var.c;
        if (strValueOf == null) {
            Integer num = ic6Var.d;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("HiddenItemBackup has neither backendId nor traktId");
                return null;
            }
        }
        return new tc6(de6Var, wh9Var, strValueOf, ic6Var.e, ic6Var.f, ic6Var.g, false, 32);
    }

    public static final j14 q(View view) {
        xak xakVar;
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            a14 a14VarH = rn3.h(context);
            long jG = ayc.g(configuration.screenWidthDp, configuration.screenHeightDp);
            return new j14(d26.O(a14VarH.T0(jG)), jG);
        }
        vak.a.getClass();
        uak uakVar = uak.a;
        wak wakVar = uak.b;
        wakVar.getClass();
        ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            xakVar = y04.t;
        } else {
            xakVar = i2 >= 30 ? ln1.t : bgd.S;
        }
        tak takVarB = xakVar.b(contextWrapper2, wakVar.b);
        long jWidth = (((long) takVarB.a().width()) << 32) | (((long) takVarB.a().height()) & 4294967295L);
        return new j14(jWidth, rn3.h(baseContext).z(d26.P(jWidth)));
    }

    public static final lt7 q0(gt7 gt7Var) {
        gt7Var.getClass();
        String strValueOf = gt7Var.a;
        if (strValueOf == null) {
            Integer num = gt7Var.b;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("LikedListBackup has neither listBackendId nor listTraktId");
                return null;
            }
        }
        return new lt7(strValueOf, gt7Var.c, gt7Var.d, gt7Var.e, gt7Var.f, gt7Var.g, gt7Var.h, gt7Var.i, gt7Var.j, gt7Var.k, gt7Var.l);
    }

    public static final za8 r0(yi3 yi3Var, String str) {
        str.getClass();
        return new za8(str, yi3Var.b(), yi3Var.d, yi3Var.e, yi3Var.f, yi3Var.g, yi3Var.h, yi3Var.i, yi3Var.j, yi3Var.k, yi3Var.l, yi3Var.m, yi3Var.n, yi3Var.o, false, null, null, 1015809);
    }

    public static final pb8 s0(mj3 mj3Var, String str) {
        wh9 wh9Var = mj3Var.b;
        String strValueOf = mj3Var.c;
        if (strValueOf == null) {
            Integer num = mj3Var.d;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("CustomListItemBackup has neither backendId nor traktId");
                return null;
            }
        }
        String str2 = strValueOf;
        Integer num2 = mj3Var.e;
        return new pb8(str, wh9Var, str2, mj3Var.i, mj3Var.j, mj3Var.k, mj3Var.l, mj3Var.m, mj3Var.n, (Integer) null, mj3Var.o, mj3Var.p, mj3Var.q, mj3Var.r, mj3Var.s, mj3Var.f, num2, mj3Var.h, mj3Var.g, mj3Var.t, (String) null, (Integer) null, (String) null, 14681089);
    }

    public static final sr9 t(sr9 sr9Var, e9k e9kVar) {
        return sr9Var.K(new uoi(e9kVar));
    }

    public static final n0a t0(yt9 yt9Var) {
        long jA;
        yt9Var.getClass();
        String strC = yt9Var.c();
        Integer num = yt9Var.c;
        String str = yt9Var.d;
        String str2 = yt9Var.e;
        String str3 = yt9Var.f;
        Integer num2 = yt9Var.g;
        d3j d3jVar = yt9Var.h;
        Integer num3 = yt9Var.i;
        Double d2 = yt9Var.j;
        String str4 = yt9Var.k;
        String str5 = yt9Var.l;
        String str6 = yt9Var.m;
        int i2 = yt9Var.p;
        Integer num4 = yt9Var.q;
        Double d3 = yt9Var.r;
        String str7 = yt9Var.s;
        Long l = yt9Var.t;
        if (l != null) {
            jA = l.longValue();
        } else {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
        }
        return new n0a(strC, num, str, str2, str3, num2, d3jVar, num3, d2, str4, str5, str6, jA, num4, d3, str7, yt9Var.u, i2, false, false, 1);
    }

    public static Intent u(xgi xgiVar, Class cls, v2a v2aVar) {
        Intent intentPutExtra = new Intent().setComponent((ComponentName) xgiVar.o.u).putExtra("ActionCallbackBroadcastReceiver:callbackClass", cls.getCanonicalName()).putExtra("ActionCallbackBroadcastReceiver:appWidgetId", xgiVar.b);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(v2aVar.a);
        ArrayList arrayList = new ArrayList(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            ne neVar = (ne) entry.getKey();
            arrayList.add(new k3b(neVar.a, entry.getValue()));
        }
        k3b[] k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
        intentPutExtra.putExtra("ActionCallbackBroadcastReceiver:parameters", jn4.v((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length)));
        return intentPutExtra;
    }

    public static final cea u0(lda ldaVar) {
        String str;
        ldaVar.getClass();
        String strValueOf = ldaVar.a;
        if (strValueOf != null) {
            str = strValueOf;
        } else {
            Integer num = ldaVar.b;
            if (num != null) {
                strValueOf = String.valueOf(num.intValue());
                str = strValueOf;
            } else {
                str = null;
            }
        }
        wh9 wh9Var = ldaVar.c;
        String strValueOf2 = ldaVar.d;
        if (strValueOf2 == null) {
            Integer num2 = ldaVar.e;
            strValueOf2 = num2 != null ? String.valueOf(num2.intValue()) : null;
            if (strValueOf2 == null) {
                ds.r("NoteBackup has neither backendId nor traktId");
                return null;
            }
        }
        String str2 = strValueOf2;
        Integer num3 = ldaVar.f;
        int iIntValue = num3 != null ? num3.intValue() : -1;
        Integer num4 = ldaVar.g;
        return new cea(0L, str, wh9Var, str2, iIntValue, num4 != null ? num4.intValue() : -1, ldaVar.h, ldaVar.i, ldaVar.j, 0L, 513);
    }

    public static int[] v(ArrayList arrayList, ka8 ka8Var, ea8 ea8Var, ea8 ea8Var2) {
        int iIntValue;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (ka8Var.contains(((wu3) obj).a)) {
                arrayList2.add(obj);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            wu3 wu3Var = (wu3) obj2;
            linkedHashMap.put(wu3Var.a, Integer.valueOf(wu3Var.b()));
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(ka8Var, 10));
        Iterator it = ka8Var.iterator();
        while (true) {
            ja8 ja8Var = (ja8) it;
            if (!ja8Var.t.t) {
                return ql2.x1(arrayList3);
            }
            ea8 ea8Var3 = (ea8) ja8Var.next();
            if (ea8Var3.compareTo(ea8Var) > 0 || (ea8Var2 != null && ea8Var3.compareTo(ea8Var2) < 0)) {
                iIntValue = -1;
            } else {
                Integer num = (Integer) linkedHashMap.get(ea8Var3);
                iIntValue = num != null ? num.intValue() : 0;
            }
            arrayList3.add(Integer.valueOf(iIntValue));
        }
    }

    public static final xzd v0(dud dudVar) {
        dudVar.getClass();
        String strB = dudVar.b();
        int i2 = dudVar.c;
        String strValueOf = dudVar.d;
        if (strValueOf == null) {
            Integer num = dudVar.e;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
        }
        return new xzd(0L, strB, i2, strValueOf, dudVar.f, dudVar.o, dudVar.g, dudVar.h, dudVar.i, dudVar.j, dudVar.k, dudVar.l, dudVar.m, 8193);
    }

    public static boolean w(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = w(file2) && z;
        }
        return z;
    }

    public static final cze w0(rre rreVar) {
        long jA;
        rreVar.getClass();
        String strD = rreVar.d();
        Integer num = rreVar.c;
        String str = rreVar.d;
        Integer num2 = rreVar.e;
        String str2 = rreVar.f;
        String str3 = rreVar.g;
        Integer num3 = rreVar.h;
        boolean z = rreVar.i;
        Integer num4 = rreVar.j;
        Double d2 = rreVar.k;
        Integer num5 = rreVar.l;
        int i2 = rreVar.m;
        String str4 = rreVar.n;
        String str5 = rreVar.o;
        String str6 = rreVar.p;
        int i3 = rreVar.s;
        String str7 = rreVar.t;
        Integer num6 = rreVar.u;
        Integer num7 = rreVar.v;
        Double d3 = rreVar.w;
        Long l = rreVar.x;
        if (l != null) {
            jA = l.longValue();
        } else {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
        }
        long j2 = jA;
        Long l2 = rreVar.y;
        String str8 = rreVar.z;
        if (str8 == null) {
            str8 = rreVar.A;
        }
        return new cze(strD, num, str, num2, str2, str3, num3, str7, z, rreVar.B, num4, d2, num6, num5, i2, str4, str5, str6, str8, j2, l2, num7, d3, i3, null, rreVar.C, null, false, -1610605439, 0);
    }

    public static final void x(ph4 ph4Var, kwi kwiVar, xlb xlbVar, c5h c5hVar, t5h t5hVar, long j2) {
        float f2;
        float f3;
        int i2 = (int) (c5h.a(c5hVar, "0", t5hVar, false, 1, 0L, null, null, 2028).c & 4294967295L);
        float f4 = xlbVar.d;
        float f5 = xlbVar.a;
        int i3 = kwiVar.b;
        int i4 = kwiVar.b;
        int i5 = kwiVar.a;
        float f6 = i5;
        int iCeil = (int) Math.ceil((i2 * 1.3f) / ((i3 * f4) / f6));
        if (iCeil < 1) {
            iCeil = 1;
        }
        Iterator it = ql2.y1(zsk.Y(new u47(0, i5, 1), i4)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            float fA = xlbVar.a() - ((iIntValue * f4) / f6);
            ph4.x(ph4Var, j2, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L), (((long) Float.floatToRawIntBits(xlbVar.c + f5)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L), ph4Var.y0(1.0f), 0, null, 0.0f, 496);
            if ((iIntValue / i4) % iCeil == 0) {
                f3 = f6;
                f2 = f5;
                u4h u4hVarA = c5h.a(c5hVar, String.valueOf(iIntValue), t5hVar, false, 1, 0L, null, null, 2028);
                long j3 = u4hVarA.c;
                nal.k(ph4Var, u4hVarA, 0L, (((long) Float.floatToRawIntBits((f2 - 6.0f) - ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fA - (((int) (j3 & 4294967295L)) / 2.0f))) & 4294967295L), 0.0f, null, 250);
            } else {
                f2 = f5;
                f3 = f6;
            }
            f5 = f2;
            i4 = i4;
            f6 = f3;
        }
    }

    public static final rti x0(iti itiVar) {
        itiVar.getClass();
        return new rti(itiVar.a, itiVar.b, itiVar.c, itiVar.d, itiVar.e, itiVar.f, itiVar.g, itiVar.h, itiVar.i, itiVar.j, itiVar.k, itiVar.l, itiVar.m, itiVar.n, itiVar.o, itiVar.p, itiVar.q, itiVar.r, itiVar.s, itiVar.t, itiVar.u, itiVar.v, itiVar.w, itiVar.x, null, null, null, 117440512);
    }

    public static void y(Context context, ehd ehdVar) {
        if (w(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
            ehdVar.a(14, null);
        } else {
            ehdVar.a(15, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final x1j y0(k1j k1jVar) {
        String str;
        Object acdVar;
        se6 se6Var;
        String str2;
        String str3;
        Object acdVar2;
        re6 re6Var;
        k1jVar.getClass();
        String strA = k1jVar.a();
        String str4 = k1jVar.c;
        String str5 = k1jVar.d;
        String str6 = k1jVar.e;
        String strValueOf = k1jVar.f;
        if (strValueOf == null) {
            Integer num = k1jVar.g;
            strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf == null) {
                ds.r("WatchHistoryBackup has neither mediaBackendId nor mediaTraktId");
                return null;
            }
        }
        String str7 = strValueOf;
        Integer num2 = k1jVar.h;
        String str8 = k1jVar.i;
        Integer num3 = k1jVar.j;
        String strValueOf2 = k1jVar.k;
        if (strValueOf2 != null) {
            str = strValueOf2;
        } else {
            Integer num4 = k1jVar.l;
            if (num4 != null) {
                strValueOf2 = String.valueOf(num4.intValue());
                str = strValueOf2;
            } else {
                str = null;
            }
        }
        Integer num5 = k1jVar.m;
        String str9 = k1jVar.n;
        String str10 = str;
        Integer num6 = k1jVar.o;
        Integer num7 = k1jVar.p;
        Integer num8 = k1jVar.q;
        String str11 = k1jVar.t;
        Integer num9 = k1jVar.r;
        Integer num10 = k1jVar.s;
        String str12 = k1jVar.u;
        if (str12 != null) {
            try {
                acdVar = se6.valueOf(str12);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            se6Var = (se6) acdVar;
            if (se6Var != null) {
                str2 = str7;
            }
            se6 se6Var2 = se6Var;
            str3 = k1jVar.v;
            if (str3 != null) {
                try {
                    acdVar2 = re6.valueOf(str3);
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (acdVar2 instanceof acd) {
                    acdVar2 = null;
                }
                re6Var = (re6) acdVar2;
                if (re6Var == null) {
                    if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
                        re6Var = re6.t;
                    } else {
                        re6Var = re6.q;
                    }
                }
            } else if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
                re6Var = re6.t;
            } else {
                re6Var = re6.q;
            }
            return new x1j(strA, str4, str5, str6, str2, num2, str8, num3, str10, str9, num6, num7, num8, str11, num5, num9, num10, 0L, se6Var2, re6Var, 14942208);
        }
        str6 = str6;
        String strA2 = k1jVar.a();
        if (strA2.length() == 0) {
            se6Var = se6.w;
        } else {
            if (!edg.E0(strA2, "local_u_", false)) {
                if (edg.E0(strA2, "local_r_", false)) {
                    se6Var = se6.v;
                } else {
                    str2 = str7;
                    se6Var = edg.E0(strA2, "local_", false) ? se6.t : se6.q;
                }
                se6 se6Var3 = se6Var;
                str3 = k1jVar.v;
                if (str3 != null) {
                    acdVar2 = re6.valueOf(str3);
                    if (acdVar2 instanceof acd) {
                        acdVar2 = null;
                    }
                    re6Var = (re6) acdVar2;
                    if (re6Var == null) {
                        if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
                            re6Var = re6.t;
                        } else {
                            re6Var = re6.q;
                        }
                    }
                } else if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
                    re6Var = re6.t;
                } else {
                    re6Var = re6.q;
                }
                return new x1j(strA, str4, str5, str6, str2, num2, str8, num3, str10, str9, num6, num7, num8, str11, num5, num9, num10, 0L, se6Var3, re6Var, 14942208);
            }
            se6Var = se6.u;
        }
        str2 = str7;
        se6 se6Var4 = se6Var;
        str3 = k1jVar.v;
        if (str3 != null) {
            acdVar2 = re6.valueOf(str3);
            if (acdVar2 instanceof acd) {
                acdVar2 = null;
            }
            re6Var = (re6) acdVar2;
            if (re6Var == null) {
                if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
                    re6Var = re6.t;
                } else {
                    re6Var = re6.q;
                }
            }
        } else if (edg.E0(xcg.f1(xcg.f1(k1jVar.a(), "local_u_"), "local_r_"), "simkl_rw", false)) {
            re6Var = re6.t;
        } else {
            re6Var = re6.q;
        }
        return new x1j(strA, str4, str5, str6, str2, num2, str8, num3, str10, str9, num6, num7, num8, str11, num5, num9, num10, 0L, se6Var4, re6Var, 14942208);
    }

    public static ea8 z(List list, ea8 ea8Var) {
        Object next;
        list.getClass();
        ea8Var.getClass();
        ea8 ea8Var2 = new ea8(ea8Var.q.getYear() - 9, 1, 1);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((wu3) next).a.compareTo(ea8Var2) < 0);
        wu3 wu3Var = (wu3) next;
        if (wu3Var == null) {
            wu3Var = (wu3) ql2.M0(list);
        }
        if (wu3Var != null) {
            return wu3Var.a;
        }
        return null;
    }

    public static final CharSequence z0(CharSequence charSequence) {
        if (charSequence.length() <= 5000) {
            return charSequence;
        }
        return (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? xcg.w1(charSequence, 4999) : xcg.w1(charSequence, 5000);
    }

    public c1 A(s1 s1Var) {
        return (c1) j1.n.getAndSet(s1Var, c1.b);
    }

    public q1 B(s1 s1Var) {
        return (q1) j1.m.getAndSet(s1Var, q1.c);
    }

    public void S(q1 q1Var, q1 q1Var2) {
        j1.l.lazySet(q1Var, q1Var2);
    }

    public void T(q1 q1Var, Thread thread) {
        j1.k.lazySet(q1Var, thread);
    }

    public boolean r(s1 s1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j1.o;
        while (!atomicReferenceFieldUpdater.compareAndSet(s1Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(s1Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public boolean s(s1 s1Var, q1 q1Var, q1 q1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j1.m;
        while (!atomicReferenceFieldUpdater.compareAndSet(s1Var, q1Var, q1Var2)) {
            if (atomicReferenceFieldUpdater.get(s1Var) != q1Var) {
                return false;
            }
        }
        return true;
    }
}
