package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.inputmethod.ExtractedText;
import com.cinopsys.movieshows.R;
import java.io.EOFException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Currency;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fcb {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static Field e;
    public static boolean f;
    public static Class g;
    public static boolean h;
    public static Field i;
    public static boolean j;
    public static Field k;
    public static boolean l;

    public static sqb A(long j2, String str, Locale locale) {
        str.getClass();
        Currency currency = Currency.getInstance(str);
        int defaultFractionDigits = currency.getDefaultFractionDigits();
        if (defaultFractionDigits < 0) {
            defaultFractionDigits = 0;
        }
        double dDoubleValue = BigDecimal.valueOf(j2 / 1000000.0d).setScale(defaultFractionDigits, RoundingMode.FLOOR).doubleValue();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(currency);
        currencyInstance.setMaximumFractionDigits(defaultFractionDigits);
        currencyInstance.setMinimumFractionDigits(defaultFractionDigits);
        String str2 = currencyInstance.format(dDoubleValue);
        str2.getClass();
        return new sqb(j2, str2, str);
    }

    public static final int B(int i2) {
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static void C(Resources resources) {
        Object obj;
        Object obj2;
        if (Build.VERSION.SDK_INT < 28) {
            if (!l) {
                try {
                    Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                    k = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
                }
                l = true;
            }
            Field field = k;
            if (field != null) {
                LongSparseArray longSparseArray = null;
                try {
                    obj = field.get(resources);
                } catch (IllegalAccessException e3) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
                    obj = null;
                }
                if (obj != null) {
                    if (!f) {
                        try {
                            Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                            e = declaredField2;
                            declaredField2.setAccessible(true);
                        } catch (NoSuchFieldException e4) {
                            Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
                        }
                        f = true;
                    }
                    Field field2 = e;
                    if (field2 != null) {
                        try {
                            obj2 = field2.get(obj);
                        } catch (IllegalAccessException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                            obj2 = null;
                        }
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        if (!h) {
                            try {
                                g = Class.forName("android.content.res.ThemedResourceCache");
                            } catch (ClassNotFoundException e6) {
                                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
                            }
                            h = true;
                        }
                        Class cls = g;
                        if (cls != null) {
                            if (!j) {
                                try {
                                    Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                    i = declaredField3;
                                    declaredField3.setAccessible(true);
                                } catch (NoSuchFieldException e7) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                                }
                                j = true;
                            }
                            Field field3 = i;
                            if (field3 != null) {
                                try {
                                    longSparseArray = (LongSparseArray) field3.get(obj2);
                                } catch (IllegalAccessException e8) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
                                }
                                if (longSparseArray != null) {
                                    longSparseArray.clear();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static final int D(pl2 pl2Var) {
        int iOrdinal = pl2Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.filter_all;
        }
        if (iOrdinal == 1) {
            return R.string.filter_movies;
        }
        if (iOrdinal == 2) {
            return R.string.filter_shows;
        }
        if (iOrdinal == 3) {
            return R.string.anime;
        }
        qp3.c();
        return 0;
    }

    public static final jw6 E() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 6.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        q6bVarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        q6bVarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        q6bVarI.k(0.0f, 10.0f);
        q6bVarI.e(2.7f, 0.0f, 5.8f, 1.29f, 6.0f, 2.0f);
        q6bVarI.h(6.0f, 18.0f);
        q6bVarI.e(0.23f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        q6bVarI.k(0.0f, -12.0f);
        q6bVarI.d(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        q6bVarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        q6bVarI.m(4.0f, -1.79f, 4.0f, -4.0f);
        q6bVarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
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
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 F() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(14.0f, 10.0f);
        q6bVar.f(3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(11.0f);
        q6bVar.n(10.0f);
        q6bVar.c();
        q6bVar.j(14.0f, 6.0f);
        q6bVar.f(3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(11.0f);
        q6bVar.n(6.0f);
        q6bVar.c();
        q6bVar.j(18.0f, 14.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(4.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(4.0f);
        q6bVar.o(4.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(18.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 16.0f);
        q6bVar.g(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(3.0f);
        q6bVar.n(16.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 G() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Remove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(19.0f, 13.0f));
        arrayList.add(new v6b(5.0f));
        arrayList.add(new j7b(-2.0f));
        arrayList.add(new d7b(14.0f));
        arrayList.add(new j7b(2.0f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static String H(String str) {
        return ql2.R0(xcg.l1(str, new char[]{'-', '_', ' '}, 6), " ", null, null, new pid((byte) 13), 30);
    }

    public static final boolean I(snc sncVar) {
        return sncVar.I() && Y(sncVar) != ipc.u;
    }

    public static final snc J(snc sncVar, boolean z, boolean z2) {
        if (!sncVar.C() || sncVar.B) {
            return sncVar;
        }
        Integer num = sncVar.u;
        Integer num2 = sncVar.v;
        return snc.a(sncVar, (!z || num == null || num2 == null) ? sncVar.c : lt4.x(num.intValue(), num2.intValue()), null, null, null, null, z2 ? null : sncVar.j, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -517, -1, 63);
    }

    public static Object[] K(int i2, Object[] objArr) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i2);
    }

    public static final long L(gg8 gg8Var) {
        dqc dqcVar = eqc.q;
        if (gg8Var.isEmpty()) {
            w46.s("Cannot get random in empty range: ", gg8Var);
            return 0L;
        }
        long j2 = gg8Var.t;
        long j3 = gg8Var.q;
        if (j2 < Long.MAX_VALUE) {
            return eqc.t.f(j3, j2 + 1);
        }
        if (j3 <= Long.MIN_VALUE) {
            return eqc.t.e();
        }
        return eqc.t.f(j3 - 1, j2) + 1;
    }

    public static final qh9 M(List list, String str, itd itdVar) {
        Object obj;
        String lowerCase;
        list.getClass();
        str.getClass();
        itdVar.getClass();
        Object obj2 = null;
        if (list.isEmpty() || itdVar == itd.y || itdVar == itd.z) {
            return null;
        }
        String lowerCase2 = xcg.y1(str).toString().toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            wh9 wh9Var = ((qh9) obj3).b;
            if (wh9Var == wh9.t || wh9Var == wh9.u) {
                arrayList.add(obj3);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            lowerCase = xcg.y1(((qh9) obj).c).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } while (!lowerCase.equals(lowerCase2));
        qh9 qh9Var = (qh9) obj;
        if (qh9Var != null) {
            return qh9Var;
        }
        List listL1 = xcg.l1(lowerCase2, new char[]{' '}, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : listL1) {
            if (((String) obj4).length() >= 2) {
                arrayList2.add(obj4);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        loop3: while (i3 < size2) {
            Object obj5 = arrayList.get(i3);
            i3++;
            String lowerCase3 = ((qh9) obj5).c.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            if (!arrayList2.isEmpty()) {
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj6 = arrayList2.get(i4);
                    i4++;
                    if (xcg.K0(lowerCase3, (String) obj6, false)) {
                        obj2 = obj5;
                        break loop3;
                    }
                }
            }
        }
        return (qh9) obj2;
    }

    public static String N(Integer num, Integer num2) {
        if (num == null) {
            if (num2 == null) {
                return null;
            }
            return "≤" + num2;
        }
        if (num2 == null) {
            return num + "+";
        }
        return num + "–" + num2;
    }

    public static final List O(jjd jjdVar) {
        int iD = qgl.D(jjdVar, "id");
        int iD2 = qgl.D(jjdVar, "seq");
        int iD3 = qgl.D(jjdVar, "from");
        int iD4 = qgl.D(jjdVar, "to");
        pw7 pw7VarW = bn1.w();
        while (jjdVar.Z()) {
            pw7VarW.add(new mp5((int) jjdVar.getLong(iD), (int) jjdVar.getLong(iD2), jjdVar.L(iD3), jjdVar.L(iD4)));
        }
        return ql2.m1(bn1.n(pw7VarW));
    }

    public static final qwg P(bjd bjdVar, String str, boolean z) {
        jjd jjdVarF0 = bjdVar.f0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iD = qgl.D(jjdVarF0, "seqno");
            int iD2 = qgl.D(jjdVarF0, "cid");
            int iD3 = qgl.D(jjdVarF0, "name");
            int iD4 = qgl.D(jjdVarF0, "desc");
            if (iD == -1 || iD2 == -1 || iD3 == -1 || iD4 == -1) {
                bv3.l(jjdVarF0, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (jjdVarF0.Z()) {
                if (((int) jjdVarF0.getLong(iD2)) >= 0) {
                    int i2 = (int) jjdVarF0.getLong(iD);
                    String strL = jjdVarF0.L(iD3);
                    String str2 = jjdVarF0.getLong(iD4) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(Integer.valueOf(i2), strL);
                    linkedHashMap2.put(Integer.valueOf(i2), str2);
                }
            }
            List listN1 = ql2.n1(linkedHashMap.entrySet(), new fvc((byte) 10));
            ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
            Iterator it = listN1.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List listY1 = ql2.y1(arrayList);
            List listN2 = ql2.n1(linkedHashMap2.entrySet(), new fvc((byte) 11));
            ArrayList arrayList2 = new ArrayList(rl2.t0(listN2, 10));
            Iterator it2 = listN2.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            qwg qwgVar = new qwg(str, z, listY1, ql2.y1(arrayList2));
            bv3.l(jjdVarF0, null);
            return qwgVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static final grd Q(yqd yqdVar, et5 et5Var, uu5 uu5Var) {
        et5Var.getClass();
        uu5Var.i0(996643712);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            Object y13Var = new y13(jn4.B(uu5Var));
            uu5Var.t0(y13Var);
            objT = y13Var;
        }
        hc3 hc3Var = ((y13) objT).q;
        e4a e4aVarN = tl8.N(et5Var, uu5Var);
        e4a e4aVarN2 = tl8.N(100L, uu5Var);
        uu5Var.i0(1852585201);
        boolean zG = uu5Var.g(yqdVar) | uu5Var.g(hc3Var) | uu5Var.f(100L);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new grd(yqdVar, hc3Var, new i8d(e4aVarN, e4aVarN2, (byte) 2));
            uu5Var.t0(objT2);
        }
        grd grdVar = (grd) objT2;
        uu5Var.r(false);
        uu5Var.r(false);
        return grdVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R(ln6 ln6Var, la3 la3Var) throws EOFException {
        lkd lkdVar;
        if (la3Var instanceof lkd) {
            lkdVar = (lkd) la3Var;
            int i2 = lkdVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lkdVar.x = i2 - Integer.MIN_VALUE;
            } else {
                lkdVar = new lkd(la3Var);
            }
        } else {
            lkdVar = new lkd(la3Var);
        }
        Object objT = lkdVar.w;
        int i3 = lkdVar.x;
        if (i3 == 0) {
            d26.N(objT);
            if (ln6Var instanceof pmd) {
                return ln6Var;
            }
            zs1 zs1VarB = ln6Var.d().b();
            lkdVar.v = ln6Var;
            lkdVar.x = 1;
            objT = v76.T(zs1VarB, lkdVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ln6Var = lkdVar.v;
            d26.N(objT);
        }
        m1g m1gVar = (m1g) objT;
        m1gVar.getClass();
        return new pmd(ln6Var.q, ln6Var.c(), ln6Var.d(), ul8.M(m1gVar, -1));
    }

    public static final int S(int i2, int i3) {
        return (i2 >>> (32 - i3)) & ((-i3) >> 31);
    }

    public static final nj3 T(snc sncVar) {
        int iIntValue;
        sncVar.getClass();
        Integer num = sncVar.e;
        String str = sncVar.y;
        String str2 = sncVar.w;
        Integer num2 = sncVar.u;
        String strC = sncVar.c;
        String str3 = sncVar.a;
        int iOrdinal = sncVar.b.ordinal();
        if (iOrdinal == 0) {
            String str4 = sncVar.k;
            String str5 = sncVar.j;
            Double d2 = sncVar.f;
            String str6 = sncVar.I;
            String str7 = sncVar.r;
            Integer num3 = sncVar.q;
            String str8 = sncVar.s;
            str3.getClass();
            strC.getClass();
            return new nj3(r48.q, str3, strC, num != null ? String.valueOf(num.intValue()) : null, str4, str5, d2, str6, str7, num3, str8, null, null, null, null, null, null, null, 260096);
        }
        if (iOrdinal == 1) {
            String str9 = sncVar.k;
            String str10 = sncVar.j;
            Double d3 = sncVar.f;
            String str11 = sncVar.I;
            String str12 = sncVar.r;
            Integer num4 = sncVar.q;
            String str13 = sncVar.s;
            Integer num5 = sncVar.t;
            str3.getClass();
            strC.getClass();
            return new nj3(r48.t, str3, strC, num != null ? String.valueOf(num.intValue()) : null, str9, str10, d3, str11, str12, num4, str13, num5, null, null, null, null, null, null, 258048);
        }
        if (iOrdinal == 2) {
            iIntValue = num2 != null ? num2.intValue() : 0;
            String str14 = str2 == null ? str3 : str2;
            String str15 = str == null ? strC : str;
            Integer num6 = sncVar.x;
            String str16 = sncVar.k;
            String str17 = sncVar.j;
            Double d4 = sncVar.f;
            Integer num7 = sncVar.e;
            str3.getClass();
            str14.getClass();
            str15.getClass();
            if (strC == null) {
                strC = bjb.C(iIntValue, "Season ");
            }
            return new nj3(r48.u, str3, strC, str15, str16, str17, d4, null, null, num6, null, null, Integer.valueOf(iIntValue), null, str14, num6, str15, num7, 11648);
        }
        if (iOrdinal != 3) {
            return null;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Integer num8 = sncVar.v;
        iIntValue = num8 != null ? num8.intValue() : 0;
        String str18 = str2 == null ? str3 : str2;
        String str19 = str == null ? strC : str;
        Integer num9 = sncVar.x;
        String str20 = sncVar.k;
        String str21 = sncVar.j;
        Double d5 = sncVar.f;
        Integer num10 = sncVar.e;
        str3.getClass();
        str18.getClass();
        str19.getClass();
        if (strC == null) {
            strC = bjb.C(iIntValue, "Episode ");
        }
        return new nj3(r48.v, str3, strC, str19, str20, str21, d5, null, null, num9, null, null, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue), str18, num9, str19, num10, 3456);
    }

    public static final ExtractedText U(c4h c4hVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = c4hVar.a.t;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j2 = c4hVar.b;
        extractedText.selectionStart = h5h.g(j2);
        extractedText.selectionEnd = h5h.f(j2);
        extractedText.flags = !xcg.L0(c4hVar.a.t, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void V(bmb bmbVar, long j2, gt5 gt5Var, boolean z) {
        MotionEvent motionEventA = bmbVar.a();
        if (motionEventA == null) {
            ds.i("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
        gt5Var.j(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        motionEventA.setAction(action);
    }

    public static final snc W(ev1 ev1Var) {
        return new snc(ev1Var.a, wh9.u, ev1Var.c, null, ev1Var.d, ev1Var.o, ev1Var.r, ev1Var.s, ev1Var.t, ev1Var.h, ev1Var.f, null, null, ev1Var.u, ev1Var.v, false, ev1Var.b, ev1Var.e, null, null, null, null, null, null, null, jsh.q, null, d3j.q, ev1Var.m, false, de6.t, false, null, false, false, null, false, false, false, -1610842104, -4362, 63);
    }

    public static final hjc X(int i2) {
        if (i2 == 0) {
            return hjc.UNSPECIFIED_STATE;
        }
        if (i2 != 1) {
            return i2 != 2 ? hjc.UNSPECIFIED_STATE : hjc.PENDING;
        }
        return hjc.PURCHASED;
    }

    public static final ipc Y(snc sncVar) {
        if (sncVar.J) {
            return ipc.q;
        }
        boolean zI = sncVar.I();
        ipc ipcVar = ipc.t;
        if (zI && sncVar.l0) {
            return ipcVar;
        }
        if (sncVar.J()) {
            return ipc.u;
        }
        if (sncVar.I() && sncVar.K()) {
            return ipcVar;
        }
        return sncVar.F == d3j.t ? ipc.v : ipc.w;
    }

    public static final long Z(uu5 uu5Var) {
        return rn3.I(((pl8) uu5Var.k(sl8.a)).a.n) > 0.5f ? -33097499019313152L : -2879517873930240L;
    }

    public static final void a(wtc wtcVar, uu5 uu5Var, int i2) {
        wtcVar.getClass();
        uu5Var.k0(-187565495);
        int i3 = i2 | (uu5Var.g(wtcVar) ? 4 : 2);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean zI = ((i3 & 14) == 4) | uu5Var.i(context);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new ptc(wtcVar, context, b2);
                uu5Var.t0(objT);
            }
            gjg.c((et5) objT, null, wtcVar.g != null, new z3g(24.0f, 24.0f, 24.0f, 24.0f), wl2.c(0.6f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, null, ul8.N(-1292265452, new qtc(wtcVar, b2), uu5Var), uu5Var, 0, 994);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qtc(wtcVar, i2, (byte) 1);
        }
    }

    public static final ecb a0(ecb ecbVar, boolean z) {
        mx6 mx6Var;
        mx6 mx6Var2;
        if (z) {
            mx6Var = ecbVar.u;
            mx6Var2 = ecbVar.v;
        } else {
            mx6Var = ecbVar.w;
            mx6Var2 = ecbVar.x;
        }
        mx6 mx6Var3 = mx6Var;
        mx6 mx6Var4 = mx6Var2;
        gf5 gf5Var = ecbVar.A;
        gf5 gf5Var2 = (gf5Var == null || gf5Var.f != z) ? null : gf5Var;
        gf5 gf5Var3 = ecbVar.B;
        gf5 gf5Var4 = (gf5Var3 == null || gf5Var3.f != z) ? null : gf5Var3;
        dvf dvfVar = dvf.t;
        return ecb.a(ecbVar, null, null, null, null, null, null, null, null, null, null, null, null, dvfVar, dvfVar, dvfVar, dvfVar, mx6Var3, mx6Var4, dvfVar, null, gf5Var2, gf5Var4, null, -219136001, 30);
    }

    public static final void b(final od3 od3Var, uu5 uu5Var, final int i2) {
        final byte b2;
        sr9 sr9VarH0;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1927426201);
        int i3 = (uu5Var2.i(od3Var) ? 4 : 2) | i2;
        final byte b3 = 0;
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            boolean z = od3Var.d;
            ArrayList arrayList = od3Var.e;
            if (arrayList.isEmpty()) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(od3Var, i2, b3) { // from class: r2d
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ od3 t;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            od3 od3Var2 = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    fcb.b(od3Var2, uu5Var3, nal.K(1));
                                    break;
                                default:
                                    fcb.b(od3Var2, uu5Var3, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            if (z) {
                uu5Var2.i0(536528936);
                sr9VarH0 = leg.F0(v76.w(pr9Var, wl2.c(0.3f, ((pl8) uu5Var2.k(sl8.a)).a.c), new z3g(12.0f, 12.0f, 12.0f, 12.0f)), 12.0f);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(536845632);
                uu5Var2.r(false);
                sr9VarH0 = leg.H0(pr9Var, 0.0f, 8.0f, 1);
            }
            sr9 sr9VarK = sr9VarF.K(sr9VarH0);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            String str = od3Var.c;
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, 0, 0, 131070);
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            r4h.b(od3Var.b, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            b2 = 1;
            b3.t(uu5Var2, true, pr9Var, 8.0f, uu5Var2);
            uu5Var2.i0(1362172681);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                p((q2d) obj, uu5Var2, 0);
                ayc.k(uu5Var2, ttf.h(pr9Var, 4.0f));
            }
            uu5Var2.r(false);
            if (z) {
                uu5Var2.i0(-721969857);
                uu5Var2.r(false);
            } else {
                bvc.p(4.0f, -722155330, uu5Var2, uu5Var2, pr9Var);
                jz1.l(null, 0.0f, wl2.c(0.3f, ((pl8) uu5Var2.k(sl8.a)).a.B), uu5Var2, 0, 3);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(od3Var, i2, b2) { // from class: r2d
                public final /* synthetic */ byte q;
                public final /* synthetic */ od3 t;

                {
                    this.q = b2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    od3 od3Var2 = this.t;
                    uu5 uu5Var3 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b4) {
                        case 0:
                            fcb.b(od3Var2, uu5Var3, nal.K(1));
                            break;
                        default:
                            fcb.b(od3Var2, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void c(final jw6 jw6Var, final String str, boolean z, final long j2, final float f2, uu5 uu5Var, final int i2, final int i3) {
        final boolean z2;
        int i4;
        boolean z3;
        pr9 pr9Var;
        uu5Var.k0(667722491);
        int i5 = i2 | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            z2 = z;
        } else {
            z2 = z;
            i4 = i5 | (uu5Var.h(z2) ? 256 : 128);
        }
        int i7 = i4 | (uu5Var.f(j2) ? 2048 : 1024) | (uu5Var.d(f2) ? 16384 : 8192);
        if (uu5Var.Y(i7 & 1, (i7 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            } else if (i6 != 0) {
                z2 = false;
            }
            uu5Var.s();
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var2);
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
            if (((Boolean) uu5Var.k(n86.a)).booleanValue() || f2 <= 0.0f) {
                z3 = false;
                pr9Var = pr9Var2;
                uu5Var.i0(1983477517);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1983207476);
                z3 = false;
                pr9Var = pr9Var2;
                rs6.a(jw6Var, null, h8e.k(tl8.G(pr9Var2, 0.0f, 1.0f, 1), 0.3f * f2), -72057594037927936L, uu5Var, (i7 & 14) | 3120, 0);
                uu5Var.r(false);
            }
            rs6.a(jw6Var, str, null, j2, uu5Var, i7 & 7294, 4);
            if (z2) {
                uu5Var.i0(1983645103);
                waa.a(6, uu5Var, tl8.F(yn1.a.a(pr9Var, xe8.w), 3.0f, -3.0f));
                uu5Var.r(z3);
            } else {
                uu5Var.i0(1983766189);
                uu5Var.r(z3);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z2, j2, f2, i2, i3) { // from class: avb
                public final /* synthetic */ String t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ long v;
                public final /* synthetic */ float w;
                public final /* synthetic */ byte x;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.x = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    fcb.c(this.q, this.t, this.u, this.v, this.w, (uu5) obj, iK, this.x);
                    return woi.a;
                }
            };
        }
    }

    public static final void d(int i2, cz2 cz2Var, uu5 uu5Var, boolean z) {
        uu5Var.k0(1404803618);
        int i3 = (uu5Var.h(z) ? 4 : 2) | i2;
        if (!uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.b0();
        } else if (z) {
            uu5Var.i0(343356365);
            sr9 sr9VarW = v76.w(pr9.q, wl2.c(0.42f, -72057594037927936L), khd.a);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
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
            cz2Var.g(aid.a, uu5Var, 54);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            uu5Var.i0(343566669);
            m26.f(null, cz2Var, uu5Var, 48, 1);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh(z, (qt5) cz2Var, i2, (byte) 5);
        }
    }

    public static final void e(int i2, uu5 uu5Var, sr9 sr9Var, String str) {
        int i3;
        uu5 uu5Var2;
        str.getClass();
        uu5Var.k0(-1929175816);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var2 = uu5Var;
            qt.a(v76.w(dtk.g(sr9Var, khd.a), ((pl8) uu5Var.k(sl8.a)).a.c, qt.e), xe8.y, ul8.N(417387874, new df2(str, (byte) 11), uu5Var), uu5Var2, 3120, 4);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c24(str, sr9Var, i2, b2);
        }
    }

    public static final void f(final String str, final String str2, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, final rl5 rl5Var, final et5 et5Var3, final et5 et5Var4, final boolean z, final long j2, float f2, final et5 et5Var5, final boolean z2, final et5 et5Var6, uu5 uu5Var, final int i2) {
        float f3;
        sr9 sr9Var2;
        sr9 sr9Var3;
        boolean z3;
        long j3;
        boolean z4;
        sr9 sr9VarA;
        za7 za7Var;
        pr9 pr9Var;
        boolean z5;
        boolean z6;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1067190074);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | 24576 | (uu5Var.g(rl5Var) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288) | (uu5Var.i(et5Var4) ? 8388608 : 4194304) | (uu5Var.h(z) ? 67108864 : 33554432) | (uu5Var.f(j2) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (((('0' | (uu5Var.d(f2) ? (char) 4 : (char) 2)) | (uu5Var.h(z2) ? (char) 256 : (char) 128)) | (uu5Var.i(et5Var6) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            int i4 = i2 & 1;
            pr9 pr9Var2 = pr9.q;
            if (i4 == 0 || uu5Var.D()) {
                sr9Var3 = pr9Var2;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            zk4 zk4Var = sl8.a;
            long j4 = ((pl8) uu5Var.k(zk4Var)).a.A;
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            boolean z7 = f2 < 0.5f && !zBooleanValue;
            if (z7) {
                uu5Var.i0(927550091);
                z3 = false;
                uu5Var.r(false);
                j3 = -4294967296L;
            } else {
                uu5Var.i0(927551282);
                long j5 = ((pl8) uu5Var.k(zk4Var)).a.o;
                z3 = false;
                uu5Var.r(false);
                j3 = j5;
            }
            sr9 sr9VarX = hoe.X(v76.w(ttf.f(sr9Var3, 1.0f), j2, qt.e));
            rg1 rg1Var = xe8.u;
            sr9 sr9Var4 = sr9Var3;
            wa9 wa9VarC = tn1.c(rg1Var, z3);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarX);
            u03.d.getClass();
            uu5Var.m0();
            boolean z8 = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z8) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(pr9Var2, 1.0f), 56.0f), 8.0f, 0.0f, 2);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            final long j6 = j3;
            final boolean z9 = z7;
            d(48, ul8.N(-398907943, new wub(et5Var, j6, z9, (byte) 2), uu5Var), uu5Var, z9);
            if (zBooleanValue) {
                b3.r(12.0f, -1302539123, uu5Var, uu5Var, pr9Var2);
                z4 = false;
            } else {
                z4 = false;
                uu5Var.i0(-1723979278);
            }
            uu5Var.r(z4);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            sr9 sr9VarK = h8e.k(new xj7(1.0f, true), f2);
            jy1 jy1Var = a13.a;
            if (f2 < 0.01f) {
                uu5Var.i0(-1302528152);
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new wva((byte) 28);
                    uu5Var.t0(objT);
                }
                sr9VarA = a8e.a(pr9Var2, (gt5) objT);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1302527208);
                uu5Var.r(false);
                sr9VarA = pr9Var2;
            }
            sr9 sr9VarK2 = sr9VarK.K(sr9VarA);
            xhd xhdVarA2 = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarK2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            sr9 sr9VarF3 = leg.F0(ual.d(ttf.p(pr9Var2, 40.0f), 2.0f, j4, khd.a), 2.0f);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            sr9Var2 = sr9Var4;
            k(str2, 36.0f, null, null, null, uu5Var, ((i3 >> 3) & 14) | 48, 28);
            uu5Var.r(true);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var.k(zk4Var)).b.h, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023), uu5Var, (i3 & 14) | 1572864, 24960, 110522);
            uu5Var.r(true);
            xhd xhdVarA3 = uhd.a(jn4.a, qg1Var, uu5Var, 48);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, pr9Var2);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA3);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            if (!z || f2 <= 0.01f) {
                f3 = f2;
                pr9Var = pr9Var2;
                z5 = true;
                z6 = false;
                uu5Var.i0(-620909673);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-621342123);
                f3 = f2;
                sr9 sr9VarK3 = h8e.k(pr9Var2, f3);
                z6 = false;
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                za7 za7Var3 = za7Var;
                int iHashCode6 = Long.hashCode(uu5Var.U);
                scb scbVarM6 = uu5Var.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarK3);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var3);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC3);
                tl8.P(e00Var2, uu5Var, scbVarM6);
                tb2.x(iHashCode6, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF6);
                pr9Var = pr9Var2;
                z5 = true;
                as4.h(rl5Var, et5Var3, et5Var4, null, f3 > 0.5f, uu5Var, (i3 >> 15) & 1022, 8);
                uu5Var.r(true);
                ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
                uu5Var.r(false);
            }
            boolean z10 = z6;
            d(48, ul8.N(-475047052, new wub(et5Var2, j6, z9, (byte) 0), uu5Var), uu5Var, z9);
            if (et5Var5 != null) {
                uu5Var.i0(-620533178);
                ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                final e4a e4aVar = (e4a) objT2;
                d(48, ul8.N(-774814778, new vt5() { // from class: xub
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        uu5 uu5Var2 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((yhd) obj).getClass();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            wa9 wa9VarC4 = tn1.c(xe8.u, false);
                            int iHashCode7 = Long.hashCode(uu5Var2.U);
                            scb scbVarM7 = uu5Var2.m();
                            sr9 sr9VarF7 = v7h.f0(uu5Var2, pr9.q);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(ci7.l0);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(akd.y, uu5Var2, wa9VarC4);
                            tl8.P(akd.x, uu5Var2, scbVarM7);
                            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode7));
                            tl8.K(uu5Var2);
                            tl8.P(akd.w, uu5Var2, sr9VarF7);
                            Object objT3 = uu5Var2.T();
                            e4a e4aVar2 = e4aVar;
                            jy1 jy1Var2 = a13.a;
                            if (objT3 == jy1Var2) {
                                objT3 = new my9(e4aVar2, (byte) 28);
                                uu5Var2.t0(objT3);
                            }
                            ick.g((et5) objT3, null, false, null, null, null, ul8.N(539868266, new gb6((byte) 4, j6, z9), uu5Var2), uu5Var2, 1572870, 62);
                            boolean zBooleanValue2 = ((Boolean) e4aVar2.getValue()).booleanValue();
                            Object objT4 = uu5Var2.T();
                            if (objT4 == jy1Var2) {
                                objT4 = new my9(e4aVar2, (byte) 29);
                                uu5Var2.t0(objT4);
                            }
                            cz1.e(zBooleanValue2, (et5) objT4, null, 0L, ul8.N(2144520353, new bvb(et5Var6, z2, et5Var5, e4aVar2), uu5Var2), uu5Var2, 24624);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, z9);
                uu5Var.r(z10);
            } else {
                uu5Var.i0(-618825481);
                uu5Var.r(z10);
            }
            lra.x(uu5Var, z5, z5, z5);
        } else {
            f3 = f2;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final float f4 = f3;
            final sr9 sr9Var5 = sr9Var2;
            f0dVarW.d = new ut5(str, str2, et5Var, et5Var2, sr9Var5, rl5Var, et5Var3, et5Var4, z, j2, f4, et5Var5, z2, et5Var6, i2) { // from class: yub
                public final /* synthetic */ boolean A;
                public final /* synthetic */ long B;
                public final /* synthetic */ float C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ String q;
                public final /* synthetic */ String t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ sr9 w;
                public final /* synthetic */ rl5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    fcb.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void g(final boolean z, final String str, final String str2, final String str3, final ev6 ev6Var, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, sr9 sr9Var, final long j2, final boolean z2, final float f2, uu5 uu5Var, final int i2) {
        final sr9 sr9Var2;
        sr9 sr9Var3;
        long j3;
        boolean z3;
        sr9 sr9VarA;
        boolean z4;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(-1430858536);
        int i3 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(str3) ? 2048 : 1024) | (uu5Var.i(ev6Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536) | (uu5Var.i(et5Var2) ? 1048576 : 524288) | (uu5Var.i(et5Var3) ? 8388608 : 4194304) | 100663296 | (uu5Var.f(j2) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && (((uu5Var.h(z2) ? (char) 4 : (char) 2) | (uu5Var.d(f2) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            uu5Var.d0();
            int i4 = i2 & 1;
            pr9 pr9Var = pr9.q;
            if (i4 == 0 || uu5Var.D()) {
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            boolean z5 = f2 < 0.5f && !zBooleanValue;
            if (z5) {
                uu5Var.i0(-665491427);
                uu5Var.r(false);
                j3 = -4294967296L;
            } else {
                uu5Var.i0(-665490236);
                long j4 = ((pl8) uu5Var.k(sl8.a)).a.o;
                uu5Var.r(false);
                j3 = j4;
            }
            sr9 sr9VarX = hoe.X(v76.w(ttf.f(sr9Var3, 1.0f), j2, qt.e));
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarX);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            sr9 sr9Var4 = sr9Var3;
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(pr9Var, 1.0f), 56.0f), 8.0f, 0.0f, 2);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (z) {
                uu5Var.i0(909197427);
                z3 = z5;
                d(48, ul8.N(766666758, new wub(et5Var2, j3, z5, (byte) 1), uu5Var), uu5Var, z3);
                if (zBooleanValue) {
                    b3.r(12.0f, 1969001567, uu5Var, uu5Var, pr9Var);
                    z4 = false;
                } else {
                    z4 = false;
                    uu5Var.i0(909534304);
                }
                uu5Var.r(z4);
                uu5Var.r(z4);
            } else {
                z3 = z5;
                b3.r(8.0f, 909556004, uu5Var, uu5Var, pr9Var);
                uu5Var.r(false);
            }
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            sr9 sr9VarK = h8e.k(new xj7(1.0f, true), f2);
            if (f2 < 0.01f) {
                uu5Var.i0(1969018458);
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new wva((byte) 29);
                    uu5Var.t0(objT);
                }
                sr9VarA = a8e.a(pr9Var, (gt5) objT);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1969019402);
                uu5Var.r(false);
                sr9VarA = pr9Var;
            }
            sr9 sr9VarK2 = sr9VarK.K(sr9VarA);
            xhd xhdVarA2 = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarK2);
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
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            k(str2, 40.0f, null, str3, ev6Var, uu5Var, ((i3 >> 6) & 14) | 48 | (i3 & 7168) | (57344 & i3), 4);
            uu5Var.r(true);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var.k(zk4Var)).b.h, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023), uu5Var, ((i3 >> 3) & 14) | 1572864, 24960, 110522);
            uu5Var.r(true);
            final boolean z7 = z3;
            final long j5 = j3;
            d(48, ul8.N(1775831403, new vt5() { // from class: dvb
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yhd) obj).getClass();
                    byte b2 = 1;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        final long j6 = j5;
                        final boolean z8 = z7;
                        ick.g(et5Var3, null, false, null, null, null, ul8.N(1793195401, new gb6(b2, j6, z8), uu5Var2), uu5Var2, 1572864, 62);
                        String strD0 = ual.d0(R.string.new_feature_badge, uu5Var2);
                        sr9 sr9VarB = pr9.q;
                        final boolean z9 = z2;
                        if (z9) {
                            uu5Var2.i0(1471975220);
                            boolean zG = uu5Var2.g(strD0);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == a13.a) {
                                objT2 = new bj9(strD0, (byte) 7);
                                uu5Var2.t0(objT2);
                            }
                            sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        } else {
                            uu5Var2.i0(1471976691);
                        }
                        uu5Var2.r(false);
                        ick.g(et5Var, sr9VarB, false, null, null, null, ul8.N(-1971138368, new ut5() { // from class: zub
                            @Override // defpackage.ut5
                            public final Object p(Object obj4, Object obj5) {
                                uu5 uu5Var3 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    jw6 jw6VarB = z6e.b;
                                    if (jw6VarB == null) {
                                        iw6 iw6Var = new iw6("Filled.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                        h1g h1gVar = new h1g(-72057594037927936L);
                                        q6b q6bVarI = tb2.i(19.14f, 12.94f);
                                        q6bVarI.e(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
                                        q6bVarI.e(0.0f, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
                                        q6bVarI.i(2.03f, -1.58f);
                                        q6bVarI.e(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
                                        q6bVarI.i(-1.92f, -3.32f);
                                        q6bVarI.e(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
                                        q6bVarI.i(-2.39f, 0.96f);
                                        q6bVarI.e(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
                                        q6bVarI.h(14.4f, 2.81f);
                                        q6bVarI.e(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
                                        q6bVarI.g(-3.84f);
                                        q6bVarI.e(-0.24f, 0.0f, -0.43f, 0.17f, -0.47f, 0.41f);
                                        q6bVarI.h(9.25f, 5.35f);
                                        q6bVarI.d(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
                                        q6bVarI.h(5.24f, 5.33f);
                                        q6bVarI.e(-0.22f, -0.08f, -0.47f, 0.0f, -0.59f, 0.22f);
                                        q6bVarI.h(2.74f, 8.87f);
                                        q6bVarI.d(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
                                        q6bVarI.i(2.03f, 1.58f);
                                        q6bVarI.d(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
                                        q6bVarI.m(0.02f, 0.64f, 0.07f, 0.94f);
                                        q6bVarI.i(-2.03f, 1.58f);
                                        q6bVarI.e(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
                                        q6bVarI.i(1.92f, 3.32f);
                                        q6bVarI.e(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
                                        q6bVarI.i(2.39f, -0.96f);
                                        q6bVarI.e(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
                                        q6bVarI.i(0.36f, 2.54f);
                                        q6bVarI.e(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
                                        q6bVarI.g(3.84f);
                                        q6bVarI.e(0.24f, 0.0f, 0.44f, -0.17f, 0.47f, -0.41f);
                                        q6bVarI.i(0.36f, -2.54f);
                                        q6bVarI.e(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
                                        q6bVarI.i(2.39f, 0.96f);
                                        q6bVarI.e(0.22f, 0.08f, 0.47f, 0.0f, 0.59f, -0.22f);
                                        q6bVarI.i(1.92f, -3.32f);
                                        q6bVarI.e(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
                                        tb2.y(q6bVarI, 19.14f, 12.94f, 12.0f, 15.6f);
                                        q6bVarI.e(-1.98f, 0.0f, -3.6f, -1.62f, -3.6f, -3.6f);
                                        q6bVarI.m(1.62f, -3.6f, 3.6f, -3.6f);
                                        q6bVarI.m(3.6f, 1.62f, 3.6f, 3.6f);
                                        q6bVarI.l(13.98f, 15.6f, 12.0f, 15.6f);
                                        q6bVarI.c();
                                        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                                        jw6VarB = iw6Var.b();
                                        z6e.b = jw6VarB;
                                    }
                                    fcb.c(jw6VarB, ual.d0(R.string.settings, uu5Var3), z9, j6, z8 ? 0.0f : 1.0f, uu5Var3, 0, 0);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 1572864, 60);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, z3);
            uu5Var.r(true);
            uu5Var.r(true);
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, str, str2, str3, ev6Var, et5Var, et5Var2, et5Var3, sr9Var2, j2, z2, f2, i2) { // from class: evb
                public final /* synthetic */ sr9 A;
                public final /* synthetic */ long B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ float D;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ String t;
                public final /* synthetic */ String u;
                public final /* synthetic */ String v;
                public final /* synthetic */ ev6 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    fcb.g(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    public static final void h(int i2, Double d2, uu5 uu5Var, int i3) {
        String strValueOf;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1449675803);
        int i4 = i3 | (uu5Var2.e(i2) ? 4 : 2) | (uu5Var2.g(d2) ? 32 : 16);
        if (uu5Var2.Y(i4 & 1, (i4 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(v76.w(dtk.g(leg.F0(pr9Var, 4.0f), khd.b(10.0f)), wl2.c(0.6f, -72057594037927936L), qt.e), 5.0f, 2.0f);
            xhd xhdVarA = uhd.a(new ee0(2.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            jw6 jw6VarT0 = a7e.T0();
            sr9 sr9VarP = ttf.p(pr9Var, 10.0f);
            float f2 = r9g.a;
            rs6.a(jw6VarT0, null, sr9VarP, -93458488360960L, uu5Var2, 432, 0);
            if (i2 <= 0) {
                strValueOf = "–";
            } else if (d2 == null) {
                strValueOf = String.valueOf(i2);
            } else {
                Double d3 = ul8.Q(d2.doubleValue()) == i2 ? d2 : null;
                if (d3 != null) {
                    double dDoubleValue = d3.doubleValue();
                    strValueOf = dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue);
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(i2);
                    }
                } else {
                    strValueOf = String.valueOf(i2);
                }
            }
            r4h.b(strValueOf, null, -4294967296L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, 1573248, 24576, 114618);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new owb(i2, d2, i3, (byte) 0);
        }
    }

    public static final void i(final String str, final String str2, sr9 sr9Var, final float f2, float f3, long j2, long j3, String str3, wh9 wh9Var, Integer num, String str4, uu5 uu5Var, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        int i5;
        int i6;
        String str5;
        int i7;
        final float f4;
        final long j4;
        final wh9 wh9Var2;
        final String str6;
        final sr9 sr9Var3;
        final String str7;
        final Integer num2;
        final long j5;
        long jC;
        int i8;
        wh9 wh9Var3;
        float f5;
        String str8;
        long j6;
        String str9;
        uu5 uu5Var2 = uu5Var;
        str2.getClass();
        uu5Var2.k0(-820770326);
        String str10 = str2;
        int i9 = (uu5Var2.g(str) ? 4 : 2) | i2 | (uu5Var2.g(str10) ? 32 : 16);
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 = i9 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i9 | (uu5Var2.g(sr9Var2) ? 256 : 128);
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var2.d(f2) ? 2048 : 1024;
        }
        int i11 = i4 | 24576 | (uu5Var2.d(8.0f) ? 131072 : 65536);
        int i12 = 38273024 | i11;
        int i13 = i3 & 512;
        if (i13 != 0) {
            i5 = i11 | 843579392;
        } else {
            i5 = (uu5Var2.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 536870912 : 268435456) | i12;
        }
        int i14 = i3 & 1024;
        Integer num3 = num;
        if (i14 != 0) {
            i6 = 6;
        } else {
            i6 = uu5Var2.g(num3) ? 4 : 2;
        }
        int i15 = i3 & 2048;
        if (i15 != 0) {
            i7 = i6 | 48;
            str5 = str4;
        } else {
            str5 = str4;
            i7 = i6 | (uu5Var2.g(str5) ? 32 : 16);
        }
        if (uu5Var2.Y(i5 & 1, ((306783379 & i5) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            uu5Var2.d0();
            int i16 = i2 & 1;
            pr9 pr9Var = pr9.q;
            kv6 kv6VarA = null;
            if (i16 == 0 || uu5Var2.D()) {
                if (i10 != 0) {
                    sr9Var2 = pr9Var;
                }
                zk4 zk4Var = sl8.a;
                long j7 = ((pl8) uu5Var2.k(zk4Var)).a.I;
                jC = wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q);
                i8 = i5 & (-267911169);
                wh9Var3 = i13 != 0 ? null : wh9Var;
                if (i14 != 0) {
                    num3 = null;
                }
                f5 = 0.6666667f;
                str8 = i15 != 0 ? null : str5;
                j6 = j7;
            } else {
                uu5Var2.b0();
                f5 = f3;
                jC = j3;
                str10 = str3;
                wh9Var3 = wh9Var;
                str8 = str5;
                sr9Var2 = sr9Var2;
                i8 = i5 & (-267911169);
                num3 = num3;
                j6 = j2;
            }
            uu5Var2.s();
            Context context = (Context) uu5Var2.k(st.b);
            jhd jhdVarB = khd.b(8.0f);
            wh9 wh9Var4 = wh9Var3;
            Integer num4 = num3;
            String str11 = str8;
            String strR = e77.R(wh9Var4, num4, str, str11, uu5Var, ((i8 >> 27) & 14) | ((i7 << 3) & 112) | ((i8 << 6) & 896) | ((i7 << 6) & 7168));
            boolean zG = uu5Var.g(strR);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                if (strR != null) {
                    if (strR.length() <= 0) {
                        strR = null;
                    }
                    if (strR != null) {
                        hv6 hv6Var = new hv6(context);
                        hv6Var.c = strR;
                        kv6VarA = hv6Var.a();
                    }
                }
                kv6 kv6Var = kv6VarA;
                uu5Var.t0(kv6Var);
                objT = kv6Var;
            }
            kv6 kv6Var2 = (kv6) objT;
            sr9 sr9VarW = v76.w(dtk.g(d26.f(f5, ttf.t(sr9Var2, f2), false), jhdVarB), j6, qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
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
            long j8 = j6;
            sr9 sr9Var4 = sr9Var2;
            r4h.b(str2, leg.F0(pr9Var, 4.0f), jC, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, ((i8 >> 3) & 14) | 48, 24960, 109560);
            if (kv6Var2 != null) {
                uu5Var.i0(1950417520);
                String str12 = str10;
                qgl.a(kv6Var2, str12, dtk.g(yn1.a.b(pr9Var), jhdVarB), s73.a, uu5Var, 1572864, 1976);
                str9 = str12;
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                str9 = str10;
                uu5Var2.i0(1950707742);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            f4 = f5;
            str7 = str9;
            j4 = jC;
            wh9Var2 = wh9Var4;
            num2 = num4;
            str6 = str11;
            sr9Var3 = sr9Var4;
            j5 = j8;
        } else {
            uu5Var2.b0();
            f4 = f3;
            j4 = j3;
            wh9Var2 = wh9Var;
            str6 = str5;
            sr9Var3 = sr9Var2;
            str7 = str3;
            num2 = num3;
            j5 = j2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xob
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    fcb.i(str, str2, sr9Var3, f2, f4, j5, j4, str7, wh9Var2, num2, str6, (uu5) obj, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(int i2, uu5 uu5Var, String str) {
        uu5Var.k0(721078842);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            r4h.b(str, leg.H0(v76.w(ttf.f(pr9.q, 1.0f), wl2.c(0.55f, -72057594037927936L), qt.e), 0.0f, 3.0f, 1), -4294967296L, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, (i3 & 14) | 432, 24576, 113656);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i2, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0152  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01be  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void k(final String str, final float f2, sr9 sr9Var, String str2, ev6 ev6Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        String str3;
        ev6 ev6Var2;
        boolean z;
        final String str4;
        final ev6 ev6Var3;
        final sr9 sr9Var2;
        f0d f0dVarW;
        int i5;
        pr9 pr9Var;
        ev6 ev6Var4;
        Context context;
        boolean z2;
        Object objT;
        bu0 bu0Var;
        String str5;
        ev6 ev6Var5;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1142905192);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.d(f2) ? 32 : 16;
        }
        int i6 = i4 | 384;
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                str3 = str2;
                i6 |= uu5Var2.g(str3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    ev6Var2 = ev6Var;
                    int i8 = uu5Var2.i(ev6Var2) ? 16384 : 8192;
                    i6 |= i8;
                } else {
                    ev6Var2 = ev6Var;
                }
                i6 |= i8;
            } else {
                ev6Var2 = ev6Var;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i6 & 1, z)) {
                uu5Var2.d0();
                i5 = i2 & 1;
                pr9Var = pr9.q;
                if (i5 != 0 || uu5Var2.D()) {
                    if (i7 != 0) {
                        str3 = null;
                    }
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                        ev6Var4 = ev6.d;
                    } else {
                        ev6Var4 = ev6Var2;
                    }
                    sr9Var = pr9Var;
                } else {
                    uu5Var2.b0();
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                    }
                    sr9Var = sr9Var;
                    str3 = str3;
                    ev6Var4 = ev6Var2;
                }
                uu5Var2.s();
                context = (Context) uu5Var2.k(st.b);
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT = uu5Var2.T();
                if (z2 || objT == a13.a) {
                    List list = bu0.h;
                    objT = ae0.h(str);
                    uu5Var2.t0(objT);
                }
                bu0Var = (bu0) objT;
                if (bu0Var != null) {
                    uu5Var2.i0(2083248801);
                    d77.a(bu0Var, dtk.g(ttf.p(sr9Var, f2), khd.a), null, uu5Var, 0, 4);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    if (str == null || str3 == null) {
                        uu5Var2.i0(2083627683);
                        sr9 sr9VarW = v76.w(dtk.g(ttf.p(sr9Var, f2), khd.a), ((pl8) uu5Var2.k(sl8.a)).a.p, qt.e);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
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
                        hv6 hv6Var = new hv6(context);
                        if (str == null) {
                            str5 = "https://i2.wp.com/walter-r2.trakt.tv/hotlink-ok/placeholders/medium/zoidberg.png";
                        } else {
                            str5 = str;
                        }
                        hv6Var.c = str5;
                        ev6Var5 = ev6Var4;
                        dr4.l(hv6Var.a(), ev6Var5, ual.d0(R.string.profile_picture, uu5Var2), ttf.d(pr9Var, 1.0f), null, uu5Var2, ((i6 >> 9) & 112) | 3072, 16);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(2083485920);
                        e((i6 >> 9) & 14, uu5Var2, ttf.p(sr9Var, f2), str3);
                        uu5Var2.r(false);
                    }
                    ev6Var3 = ev6Var5;
                    str4 = str3;
                }
                ev6Var5 = ev6Var4;
                ev6Var3 = ev6Var5;
                str4 = str3;
            } else {
                uu5Var2.b0();
                str4 = str3;
                ev6Var3 = ev6Var2;
            }
            sr9Var2 = sr9Var;
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: cvb
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fcb.k(str, f2, sr9Var2, str4, ev6Var3, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i6 = i4 | 3456;
        str3 = str2;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                ev6Var2 = ev6Var;
                if (uu5Var2.i(ev6Var2)) {
                }
                i6 |= i8;
            } else {
                ev6Var2 = ev6Var;
            }
            i6 |= i8;
        } else {
            ev6Var2 = ev6Var;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i6 & 1, z)) {
            uu5Var2.d0();
            i5 = i2 & 1;
            pr9Var = pr9.q;
            if (i5 != 0) {
                if (i7 != 0) {
                    str3 = null;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    ev6Var4 = ev6.d;
                } else {
                    ev6Var4 = ev6Var2;
                }
                sr9Var = pr9Var;
            } else {
                if (i7 != 0) {
                    str3 = null;
                }
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    ev6Var4 = ev6.d;
                } else {
                    ev6Var4 = ev6Var2;
                }
                sr9Var = pr9Var;
            }
            uu5Var2.s();
            context = (Context) uu5Var2.k(st.b);
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objT = uu5Var2.T();
            if (z2) {
                List list2 = bu0.h;
                objT = ae0.h(str);
                uu5Var2.t0(objT);
            } else {
                List list3 = bu0.h;
                objT = ae0.h(str);
                uu5Var2.t0(objT);
            }
            bu0Var = (bu0) objT;
            if (bu0Var != null) {
                uu5Var2.i0(2083248801);
                d77.a(bu0Var, dtk.g(ttf.p(sr9Var, f2), khd.a), null, uu5Var, 0, 4);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                if (str == null) {
                }
                uu5Var2.i0(2083627683);
                sr9 sr9VarW2 = v76.w(dtk.g(ttf.p(sr9Var, f2), khd.a), ((pl8) uu5Var2.k(sl8.a)).a.p, qt.e);
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC2);
                tl8.P(akd.x, uu5Var2, scbVarM2);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF1);
                hv6 hv6Var2 = new hv6(context);
                if (str == null) {
                    str5 = "https://i2.wp.com/walter-r2.trakt.tv/hotlink-ok/placeholders/medium/zoidberg.png";
                } else {
                    str5 = str;
                }
                hv6Var2.c = str5;
                ev6Var5 = ev6Var4;
                dr4.l(hv6Var2.a(), ev6Var5, ual.d0(R.string.profile_picture, uu5Var2), ttf.d(pr9Var, 1.0f), null, uu5Var2, ((i6 >> 9) & 112) | 3072, 16);
                uu5Var2.r(true);
                uu5Var2.r(false);
                ev6Var3 = ev6Var5;
                str4 = str3;
            }
            ev6Var5 = ev6Var4;
            ev6Var3 = ev6Var5;
            str4 = str3;
        } else {
            uu5Var2.b0();
            str4 = str3;
            ev6Var3 = ev6Var2;
        }
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: cvb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fcb.k(str, f2, sr9Var2, str4, ev6Var3, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(sr9 sr9Var, nbg nbgVar, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        nbg nbgVar2;
        uu5Var.k0(1586114478);
        int i3 = i2 | 22;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                nbgVar2 = (nbg) d26.R(r1d.a(nbg.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
                sr9Var2 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                nbgVar2 = nbgVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(nbgVar2.f, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new ngb((byte) 26);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            ls9 ls9Var = ((jbg) e4aVarB.getValue()).a;
            boolean zG = uu5Var.g(e4aVar);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new zxb(e4aVar, (byte) 3);
                uu5Var.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            Integer num = ((jbg) e4aVarB.getValue()).b;
            boolean zI = uu5Var.i(nbgVar2);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                Object ogbVar = new ogb(0, nbgVar2, nbg.class, "onMilestoneShown", "onMilestoneShown()V", 0, (byte) 12);
                uu5Var.t0(ogbVar);
                objT3 = ogbVar;
            }
            bbg.a(ls9Var, et5Var, sr9Var2, num, (et5) ((fu5) objT3), uu5Var, 384);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var.i0(-1293295682);
                ls9 ls9Var2 = ((jbg) e4aVarB.getValue()).a;
                boolean zG2 = uu5Var.g(e4aVar);
                Object objT4 = uu5Var.T();
                if (zG2 || objT4 == obj) {
                    objT4 = new zxb(e4aVar, (byte) 4);
                    uu5Var.t0(objT4);
                }
                s6e.n(ls9Var2, (et5) objT4, uu5Var, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1293182284);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            nbgVar2 = nbgVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(sr9Var2, nbgVar2, i2, (byte) 10);
        }
    }

    public static final void m(long j2, t5h t5hVar, ut5 ut5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(-684938728);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(t5hVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zk4 zk4Var = r4h.a;
            ick.d(new ggc[]{lra.j(j2, a73.a), zk4Var.a(((t5h) uu5Var.k(zk4Var)).e(t5hVar))}, ut5Var, uu5Var, (i3 >> 3) & 112);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dr3(j2, t5hVar, ut5Var, i2);
        }
    }

    public static final void n(List list, ut5 ut5Var, ut5 ut5Var2, vt5 vt5Var, wt5 wt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        Object t9Var;
        ee0 ee0Var;
        ut5Var.getClass();
        ut5Var2.getClass();
        vt5Var.getClass();
        wt5Var.getClass();
        uu5Var.k0(-700720792);
        int i3 = i2 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(ut5Var2) ? 256 : 128) | (uu5Var.i(vt5Var) ? 2048 : 1024) | (uu5Var.i(wt5Var) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zI = ((i3 & 14) == 4) | uu5Var.i(a6aVar) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((i3 & 57344) == 16384);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                ee0Var = ee0Var2;
                t9Var = new t9((Object) list, (Object) a6aVar, (Object) ut5Var, (Object) ut5Var2, (Object) vt5Var, (Object) wt5Var, (byte) 13);
                uu5Var.t0(t9Var);
            } else {
                t9Var = objT;
                ee0Var = ee0Var2;
            }
            gk7.d(sr9VarF, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) t9Var, uu5Var, 24960, 0, 1002);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) list, (Object) ut5Var, (Object) ut5Var2, (Object) vt5Var, (Object) wt5Var, (Object) sr9Var2, i2, (byte) 12);
        }
    }

    public static final void o(xtc xtcVar, wv0 wv0Var, int i2, boolean z, gt5 gt5Var, sr9 sr9Var, sr9 sr9Var2, uu5 uu5Var, int i3) {
        sr9 sr9Var3;
        iji ijiVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1600608500);
        int i4 = i3 | (uu5Var2.e(xtcVar.ordinal()) ? 4 : 2) | (uu5Var2.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var2.e(i2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.g(sr9Var) ? 131072 : 65536) | 1572864;
        if (uu5Var2.Y(i4 & 1, (599187 & i4) != 599186)) {
            switch (xtcVar.ordinal()) {
                case 0:
                    uu5Var2.i0(-1611596984);
                    fw0 fw0VarO = e77.O(wv0Var);
                    iji ijiVar2 = new iji(Integer.valueOf(fw0VarO.a), ual.d0(fw0VarO.c, uu5Var2), Boolean.valueOf(fw0VarO.f));
                    uu5Var2.r(false);
                    ijiVar = ijiVar2;
                    break;
                case 1:
                    uu5Var2.i0(1610585926);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_imdb), "IMDb", Boolean.FALSE);
                    break;
                case 2:
                    uu5Var2.i0(1610588265);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_mal), ual.d0(R.string.rating_source_mal, uu5Var2), Boolean.FALSE);
                    uu5Var2.r(false);
                    break;
                case 3:
                    uu5Var2.i0(1610591892);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_metacritic_m), "Metacritic", Boolean.FALSE);
                    break;
                case 4:
                    uu5Var2.i0(1610595036);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_rotten_tomatoes), "Rotten Tomatoes", Boolean.FALSE);
                    break;
                case 5:
                    uu5Var2.i0(1610599104);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_rt_popcorn), "Rotten Tomatoes Audience", Boolean.FALSE);
                    break;
                case 6:
                    uu5Var2.i0(1610602246);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_tmdb), "TMDB", Boolean.FALSE);
                    break;
                case 7:
                    uu5Var2.i0(1610604786);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_letterboxd), "Letterboxd", Boolean.FALSE);
                    break;
                case 8:
                    uu5Var2.i0(1610607537);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_trakt_icon_red), "Trakt", Boolean.FALSE);
                    break;
                case 9:
                    uu5Var2.i0(1610610452);
                    uu5Var2.r(false);
                    ijiVar = new iji(Integer.valueOf(R.drawable.ic_roger_ebert), "Roger Ebert", Boolean.FALSE);
                    break;
                default:
                    throw q8k.g(1610580357, uu5Var2, false);
            }
            int iIntValue = ((Number) ijiVar.q).intValue();
            String str = (String) ijiVar.t;
            boolean zBooleanValue = ((Boolean) ijiVar.u).booleanValue();
            float f2 = z ? 1.0f : 0.45f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarP = ttf.p(sr9Var, 48.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarP);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            float f3 = f2;
            rs6.a(cz1.h0(), ual.d0(R.string.cd_reorder, uu5Var2), null, akd.n(uu5Var2).s, uu5Var2, 0, 4);
            uu5Var2.r(true);
            gjg.a(h8e.k(ttf.p(pr9Var, 40.0f), f3), khd.a, akd.n(uu5Var2).r, 0L, 0.0f, 0.0f, null, ul8.N(364514285, new kz7((byte) 2, iIntValue, zBooleanValue), uu5Var2), uu5Var, 12582912, 120);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            t5h t5hVar = akd.o(uu5Var).j;
            r4h.b(str, h8e.k(new xj7(1.0f, true), f3), akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            r4h.b(bjb.C(i2, "#"), leg.J0(pr9Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).n, uu5Var, 48, 0, 131064);
            uu5Var2 = uu5Var;
            lt4.g(z, gt5Var, null, false, uu5Var2, (i4 >> 9) & 126, 12);
            uu5Var2.r(true);
            sr9Var3 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(xtcVar, wv0Var, i2, z, gt5Var, sr9Var, sr9Var3, i3);
        }
    }

    public static final void p(q2d q2dVar, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-400727854);
        int i3 = i2 | (uu5Var2.i(q2dVar) ? 4 : 2);
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            String str = q2dVar.c;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 32.0f, 0.0f, 0.0f, 0.0f, 14);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            String str2 = q2dVar.a;
            zk4 zk4Var = sl8.a;
            r4h.b(str2, new xj7(1.0f, true), wl2.c(0.7f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131064);
            r4h.b(q2dVar.b, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            if (str != null) {
                b3.r(12.0f, -1907354891, uu5Var2, uu5Var2, pr9Var);
                gjg.a(null, khd.b(4.0f), ((pl8) uu5Var2.k(zk4Var)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1516619400, new bda(str, (byte) 14), uu5Var2), uu5Var2, 12582912, 121);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1906863820);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(q2dVar, i2, (byte) 23);
        }
    }

    public static final void q(v2 v2Var, boolean z, String str, et5 et5Var, uu5 uu5Var, int i2) {
        Object upperCase;
        Object next;
        int i3;
        int i4;
        String string;
        Iterator it;
        Object obj;
        v2Var.getClass();
        et5Var.getClass();
        uu5Var.k0(487623384);
        int i5 = 2;
        int i6 = (i2 & 6) == 0 ? (uu5Var.i(v2Var) ? 4 : 2) | i2 : i2;
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i6 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= uu5Var.g(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i6 & 1, (i6 & 1171) != 1170)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean z2 = (i6 & 896) == 256;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z2 || objT == obj2) {
                if (str != null) {
                    upperCase = str.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                } else {
                    upperCase = pp6.o(context).toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                }
                objT = upperCase;
                uu5Var.t0(objT);
            }
            Object obj3 = (String) objT;
            boolean zG = uu5Var.g(v2Var) | uu5Var.g(obj3);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj2) {
                ysc yscVar = new ysc(b2);
                obj3.getClass();
                Iterator<E> it2 = v2Var.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!e77.i(((tfh) next).a, obj3));
                tfh tfhVar = (tfh) next;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : v2Var) {
                    if (!e77.i(((tfh) obj4).a, obj3)) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayListF1 = ql2.f1(bn1.P(tfhVar), ql2.n1(arrayList, new s7(yscVar, (byte) 25)));
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayListF1, 10));
                int size = arrayListF1.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj5 = arrayListF1.get(i7);
                    i7++;
                    tfh tfhVar2 = (tfh) obj5;
                    String str2 = tfhVar2.a;
                    String str3 = (String) yscVar.j(str2);
                    if (str2.length() != i5) {
                        i4 = i6;
                        string = "";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        int i8 = 0;
                        while (i8 < str2.length()) {
                            int iCharAt = str2.charAt(i8) - 3675;
                            int i9 = (iCharAt >> 10) + 55296;
                            int i10 = i6;
                            if (i9 >= 0) {
                                int i11 = i8;
                                if (i9 <= 65535) {
                                    sb.append((char) i9);
                                    int i12 = (iCharAt & 1023) + 56320;
                                    if (i12 < 0 || i12 > 65535) {
                                        ds.i(bjb.C(i12, "Invalid Char code: "));
                                        return;
                                    } else {
                                        sb.append((char) i12);
                                        i8 = i11 + 1;
                                        i6 = i10;
                                    }
                                }
                            }
                            ds.i(bjb.C(i9, "Invalid Char code: "));
                            return;
                        }
                        i4 = i6;
                        string = sb.toString();
                    }
                    boolean zEquals = str2.equals(obj3);
                    Iterable iterable = tfhVar2.b;
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj6 : iterable) {
                        String str4 = ((xlh) obj6).b;
                        if (str4 != null && str4.length() != 0) {
                            arrayList3.add(obj6);
                        }
                    }
                    List listN1 = ql2.n1(arrayList3, new fvc((byte) 5));
                    ArrayList arrayList4 = new ArrayList(rl2.t0(listN1, 10));
                    Iterator it3 = listN1.iterator();
                    while (it3.hasNext()) {
                        xlh xlhVar = (xlh) it3.next();
                        Integer num = xlhVar.c;
                        String str5 = "Release";
                        if (num != null) {
                            switch (num.intValue()) {
                                case 1:
                                    str5 = "Premiere";
                                    break;
                                case 2:
                                    str5 = "Theatrical (Limited)";
                                    break;
                                case 3:
                                    str5 = "Theatrical";
                                    break;
                                case 4:
                                    str5 = "Digital";
                                    break;
                                case 5:
                                    str5 = "Physical";
                                    break;
                                case 6:
                                    str5 = "TV";
                                    break;
                            }
                        }
                        String strH = xlhVar.b;
                        if (strH != null) {
                            try {
                                gu3 gu3Var = gu3.a;
                                ea8 ea8VarF = gu3.F(strH);
                                if (ea8VarF != null) {
                                    it = it3;
                                    try {
                                        strH = gu3.h(ea8VarF, gu3.v());
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    it = it3;
                                }
                            } catch (Exception unused2) {
                            }
                        } else {
                            it = it3;
                            strH = null;
                        }
                        if (strH == null) {
                            strH = "";
                        }
                        String str6 = xlhVar.a;
                        if (str6 == null || xcg.X0(str6)) {
                            str6 = null;
                        }
                        arrayList4.add(new q2d(str5, strH, str6));
                        it3 = it;
                    }
                    arrayList2.add(new od3(str2, str3, string, zEquals, arrayList4));
                    i6 = i4;
                    i5 = 2;
                }
                i3 = i6;
                uu5Var.t0(arrayList2);
                obj = arrayList2;
            } else {
                i3 = i6;
                obj = objT2;
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-496968527, new x65(z, obj, (byte) 1), uu5Var), uu5Var, ((i3 >> 9) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(v2Var, z, str, et5Var, i2);
        }
    }

    public static final void r(et5 et5Var, e8d e8dVar, uu5 uu5Var, int i2) {
        e8d e8dVar2;
        et5Var.getClass();
        uu5Var.k0(-168279596);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | 16;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                e8dVar2 = (e8d) d26.R(r1d.a(e8d.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                e8dVar2 = e8dVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(e8dVar2.d, uu5Var);
            byte b2 = 3;
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            m26.b(n86.q(uu5Var), do7VarA, ul8.N(-274407994, new e24(zBooleanValue, zBooleanValue ? leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14) : pr9Var, et5Var, b2), uu5Var), v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e), ul8.N(-18214048, new vb((byte) 13, e4aVarB, (Object) do7VarA, (Object) e8dVar2), uu5Var), uu5Var, 24960);
        } else {
            uu5Var.b0();
            e8dVar2 = e8dVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(et5Var, e8dVar2, i2, (byte) 20);
        }
    }

    public static final void s(ut5 ut5Var, ut5 ut5Var2, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-2090131479);
        int i3 = (uu5Var.i(ut5Var) ? 4 : 2) | i2 | 48 | (uu5Var.i(ut5Var2) ? 256 : 128) | 3072;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            zk4 zk4Var = jfd.a;
            ut5 ut5Var3 = ut5Var == null ? ifd.e.a : ut5Var;
            ifd ifdVar = ifd.e;
            ick.c(zk4Var.a(new ifd(ut5Var3, ifdVar.b, ut5Var2 == null ? ifdVar.c : ut5Var2, ifdVar.d)), ul8.N(-1030900567, new gm(cz2Var, (byte) 22), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gk9(ut5Var, ut5Var2, cz2Var, i2);
        }
    }

    public static final void t(final double d2, final wv0 wv0Var, sr9 sr9Var, float f2, float f3, uu5 uu5Var, final int i2) {
        int i3;
        final sr9 sr9Var2;
        final float f4;
        final float f5;
        float f6;
        sr9 sr9Var3;
        float f7;
        uu5Var.k0(1787276682);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.c(d2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 = i3 | 1408;
        }
        int i5 = i4 | 24576;
        if (uu5Var.Y(i5 & 1, (i5 & 9363) != 9362)) {
            uu5Var.d0();
            int i6 = i2 & 1;
            pr9 pr9Var = pr9.q;
            if (i6 == 0 || uu5Var.D()) {
                f6 = 14.0f;
                sr9Var3 = pr9Var;
                f7 = 2.0f;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                f6 = f2;
                f7 = f3;
            }
            uu5Var.s();
            fw0 fw0VarO = e77.O(wv0Var);
            xhd xhdVarA = uhd.a(new ee0(f7, true, new ds()), xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var3);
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
            rs6.b(ck7.O(fw0VarO.a, 0, uu5Var), null, ttf.p(pr9Var, f6), e77.G(fw0VarO, uu5Var), uu5Var, 56);
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 1572864, 0, 131002);
            uu5Var.r(true);
            f4 = f6;
            sr9Var2 = sr9Var3;
            f5 = f7;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f4 = f2;
            f5 = f3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: otc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fcb.t(d2, wv0Var, sr9Var2, f4, f5, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static final float u(kib kibVar, boolean z, bl6[] bl6VarArr, float f2) {
        float f3 = Float.NaN;
        for (bl6 bl6Var : bl6VarArr) {
            float fA = kibVar.a(bl6Var, Float.NaN);
            if (Float.isNaN(f3)) {
                f3 = fA;
            } else if (z == (fA > f3)) {
                f3 = fA;
            }
        }
        return Float.isNaN(f3) ? f2 : f3;
    }

    public static final String v(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final void w(int i2) {
        if (i2 > 0) {
            return;
        }
        ds.g(v(0, Integer.valueOf(i2)));
    }

    public static final void x(long j2, long j3) {
        if (j3 > j2) {
            return;
        }
        ds.g(v(Long.valueOf(j2), Long.valueOf(j3)));
    }

    public static AbstractList y(String str, String str2, String str3) {
        bjb.z(str, str2, str3);
        omd omdVarH = gmd.h(str, str2, str3);
        int i2 = 0;
        if (omdVarH == null) {
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(new pkd(str2));
            List listL1 = xcg.l1(str3, new char[]{'&'}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                pw7VarW.add(new pkd((String) obj2));
            }
            return bn1.n(pw7VarW);
        }
        List list = omdVarH.p;
        Integer num = omdVarH.j;
        nkd nkdVar = omdVarH.b;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new pkd(H(nkdVar.q).concat(nkdVar.t ? " · ".concat(H(omdVarH.c.q)) : "")));
        if (!omdVarH.d.isEmpty()) {
            arrayList2.add(new pkd(ql2.R0(omdVarH.d, ", ", null, null, new pid((byte) 8), 30)));
        }
        String strN = N(omdVarH.e, omdVarH.f);
        if (strN != null) {
            arrayList2.add(new pkd(strN));
        }
        String strN2 = N(omdVarH.g, omdVarH.h);
        if (strN2 != null) {
            arrayList2.add(new qkd(strN2));
        }
        Integer num2 = omdVarH.i;
        if (num2 != null || num != null) {
            arrayList2.add(new pkd(bjb.i(num2 != null ? num2.intValue() : 0, num != null ? num.intValue() : 100, "Trakt ", "–")));
        }
        Double d2 = omdVarH.k;
        if (d2 != null) {
            arrayList2.add(new pkd("IMDB " + d2 + "+"));
        }
        Double d3 = omdVarH.m;
        if (d3 != null) {
            arrayList2.add(new pkd("TMDB " + d3 + "+"));
        }
        if (!omdVarH.o.isEmpty()) {
            arrayList2.add(new pkd(ql2.R0(omdVarH.o, ", ", null, null, new pid((byte) 9), 30)));
        }
        if (!list.isEmpty()) {
            arrayList2.add(new okd(list.size()));
        }
        if (!omdVarH.q.isEmpty()) {
            arrayList2.add(new pkd(ql2.R0(omdVarH.q, ", ", null, null, new pid((byte) 10), 30)));
        }
        if (!omdVarH.r.isEmpty()) {
            arrayList2.add(new pkd(ql2.R0(omdVarH.r, ", ", null, null, new pid((byte) 11), 30)));
        }
        if (!omdVarH.s.isEmpty()) {
            arrayList2.add(new pkd(ql2.R0(omdVarH.s, ", ", null, null, new pid((byte) 12), 30)));
        }
        for (k3b k3bVar : omdVarH.t) {
            arrayList2.add(new pkd(cg5.m((String) k3bVar.q, "=", (String) k3bVar.t)));
        }
        return arrayList2;
    }

    public static Object[] z(int i2, int i3, Object[] objArr, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i2, i3, objArr2.getClass());
    }
}
