package defpackage;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import com.cinopsys.movieshows.R;
import j$.time.LocalDate;
import java.text.Collator;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dbb {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static PendingIntent A(Context context, Intent intent) {
        return PendingIntent.getActivity(context, 0, intent, 201326592);
    }

    public static final Integer B(teb tebVar) {
        ea8 ea8VarF;
        ea8 ea8VarN;
        Object acdVar;
        tebVar.getClass();
        gu3 gu3Var = gu3.a;
        String str = tebVar.e;
        if (str == null || (ea8VarF = gu3.F(str)) == null) {
            return null;
        }
        String str2 = tebVar.f;
        if (str2 == null || (ea8VarN = gu3.F(str2)) == null) {
            ea8VarN = gu3.N();
        }
        try {
            LocalDate localDate = ea8VarN.q;
            int year = localDate.getYear();
            LocalDate localDate2 = ea8VarF.q;
            int year2 = year - localDate2.getYear();
            if (ck7.D(ea8VarN.c()) < ck7.D(ea8VarF.c()) || (ck7.D(ea8VarN.c()) == ck7.D(ea8VarF.c()) && localDate.getDayOfMonth() < localDate2.getDayOfMonth())) {
                year2--;
            }
            acdVar = Integer.valueOf(year2);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (Integer) (acdVar instanceof acd ? null : acdVar);
    }

    public static final Integer C(teb tebVar) {
        tebVar.getClass();
        Integer numP = P(tebVar);
        if (numP != null) {
            return numP;
        }
        String str = (String) tebVar.l.get(zs6.A);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final String D(teb tebVar) {
        Object acdVar;
        tebVar.getClass();
        String str = tebVar.e;
        if (str == null) {
            return null;
        }
        gu3 gu3Var = gu3.a;
        ea8 ea8VarF = gu3.F(str);
        if (ea8VarF == null) {
            return str;
        }
        try {
            acdVar = gu3.h(ea8VarF, gu3.v());
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = str;
        if (!(acdVar instanceof acd)) {
            obj = acdVar;
        }
        return (String) obj;
    }

    public static final String E(teb tebVar) {
        tebVar.getClass();
        String str = tebVar.i;
        if (str == null) {
            return null;
        }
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

    public static final String F(teb tebVar) {
        tebVar.getClass();
        return (String) tebVar.l.get(zs6.u);
    }

    public static final String G(teb tebVar) {
        tebVar.getClass();
        String str = tebVar.j;
        if (str == null) {
            return null;
        }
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

    public static final jw6 H() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.PlaylistAddCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(3.0f, 10.0f));
        arrayList.add(new d7b(11.0f));
        arrayList.add(new j7b(2.0f));
        arrayList.add(new d7b(-11.0f));
        t6b t6bVar = t6b.c;
        arrayList.add(t6bVar);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new x6b(3.0f, 6.0f));
        arrayList2.add(new d7b(11.0f));
        arrayList2.add(new j7b(2.0f));
        arrayList2.add(new d7b(-11.0f));
        arrayList2.add(t6bVar);
        iw6.a(iw6Var, arrayList2, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new x6b(3.0f, 14.0f));
        arrayList3.add(new d7b(7.0f));
        arrayList3.add(new j7b(2.0f));
        arrayList3.add(new d7b(-7.0f));
        arrayList3.add(t6bVar);
        iw6.a(iw6Var, arrayList3, 0, h1gVar3);
        h1g h1gVar4 = new h1g(-72057594037927936L);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new x6b(20.59f, 11.93f));
        arrayList4.add(new e7b(-4.25f, 4.24f));
        arrayList4.add(new e7b(-2.12f, -2.12f));
        arrayList4.add(new e7b(-1.41f, 1.41f));
        arrayList4.add(new e7b(3.53f, 3.54f));
        arrayList4.add(new e7b(5.66f, -5.66f));
        arrayList4.add(t6bVar);
        iw6.a(iw6Var, arrayList4, 0, h1gVar4);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 I() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(11.99f, 2.0f);
        q6bVarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        q6bVarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        q6bVarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 20.0f);
        q6bVarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        q6bVarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        q6bVarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        q6bVarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(12.5f, 7.0f));
        arrayList.add(new v6b(11.0f));
        arrayList.add(new j7b(6.0f));
        arrayList.add(new e7b(5.25f, 3.15f));
        arrayList.add(new e7b(0.75f, -1.23f));
        arrayList.add(new e7b(-4.5f, -2.67f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar2);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final String J(rvb rvbVar) {
        rvbVar.getClass();
        return d0(rvbVar.a, rvbVar.l);
    }

    public static final String K(c1e c1eVar) {
        c1eVar.getClass();
        if (S(c1eVar)) {
            return "watched";
        }
        if (T(c1eVar)) {
            return "watchlist";
        }
        return c1eVar == c1e.y ? "lists" : "collection";
    }

    public static final boolean L(lcc lccVar) {
        lccVar.getClass();
        mx6 mx6Var = lccVar.e;
        return (mx6Var == null || !(mx6Var.isEmpty() ^ true) || lccVar.M0.d) ? false : true;
    }

    public static final String M(teb tebVar) {
        tebVar.getClass();
        return (String) tebVar.l.get(zs6.z);
    }

    public static final boolean N(wv0 wv0Var) {
        wv0Var.getClass();
        return wv0Var == wv0.v;
    }

    public static final Integer O(teb tebVar) {
        tebVar.getClass();
        String str = (String) tebVar.l.get(zs6.v);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final Integer P(teb tebVar) {
        tebVar.getClass();
        String str = (String) tebVar.l.get(zs6.t);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final boolean Q(String str) {
        if (str.length() > 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '.' || cCharAt == '_' || cCharAt == '-'))) {
                }
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (str.charAt(i2) != '.') {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean R(c1e c1eVar) {
        c1eVar.getClass();
        return (c1eVar == c1e.y || c1eVar == c1e.z) ? false : true;
    }

    public static final boolean S(c1e c1eVar) {
        c1eVar.getClass();
        return c1eVar == c1e.A || c1eVar == c1e.u || c1eVar == c1e.t || c1eVar == c1e.C;
    }

    public static final boolean T(c1e c1eVar) {
        c1eVar.getClass();
        return c1eVar == c1e.B || c1eVar == c1e.v || c1eVar == c1e.w || c1eVar == c1e.D;
    }

    public static final String U(String str, String str2) {
        Object acdVar;
        str.getClass();
        str2.getClass();
        try {
            String displayCountry = new Locale.Builder().setRegion(str).build().getDisplayCountry(Locale.getDefault());
            boolean zX0 = xcg.X0(displayCountry);
            acdVar = displayCountry;
            if (zX0) {
                acdVar = str2;
            }
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = str2;
        if (!(acdVar instanceof acd)) {
            obj = acdVar;
        }
        return (String) obj;
    }

    public static final String V(qh9 qh9Var) {
        wh9 wh9Var = qh9Var.b;
        String str = qh9Var.a;
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? bjb.p("media_", str) : bjb.p("show_", str);
        }
        return bjb.p("movie_", str);
    }

    public static final v2 W(AbstractList abstractList) {
        abstractList.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            gc5 gc5VarA = (gc5) it.next();
            String str = gc5VarA.a + "-" + gc5VarA.j;
            gc5 gc5Var = (gc5) linkedHashMap.get(str);
            if (gc5Var != null) {
                String str2 = gc5Var.f;
                if (str2 == null) {
                    str2 = gc5VarA.f;
                }
                String str3 = str2;
                boolean z = gc5Var.t || gc5VarA.t;
                List list = gc5Var.g;
                List list2 = mp4.q;
                if (list == null) {
                    list = list2;
                }
                List list3 = gc5VarA.g;
                if (list3 != null) {
                    list2 = list3;
                }
                List listY1 = ql2.y1(ql2.C1(ql2.f1(list, list2)));
                if (listY1.isEmpty()) {
                    listY1 = null;
                }
                gc5VarA = gc5.a(gc5Var, null, str3, listY1, false, z, 524191);
            }
            linkedHashMap.put(str, gc5VarA);
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        return ayc.k0(ql2.n1(collectionValues, new c49((byte) 14)));
    }

    public static final boolean X(Double d2, Double d3) {
        List list = zwf.a;
        List list2 = zwf.c;
        if (list2 != null && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (zwf.a(d2, d3, (jvf) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final ArrayList Y(ArrayList arrayList) {
        List listN1 = ql2.n1(arrayList, new s7(new jt((byte) 1), (byte) 20));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
        Iterator it = listN1.iterator();
        while (it.hasNext()) {
            arrayList2.add((rvb) ((k3b) it.next()).q);
        }
        return arrayList2;
    }

    public static final List Z(List list, pl2 pl2Var, boolean z) {
        list.getClass();
        pl2Var.getClass();
        int iOrdinal = pl2Var.ordinal();
        if (iOrdinal == 0) {
            return list;
        }
        if (iOrdinal == 1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                rvb rvbVar = (rvb) obj;
                if (!rvbVar.l && (!z || !rvbVar.m)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                qp3.c();
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((rvb) obj2).m) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            rvb rvbVar2 = (rvb) obj3;
            if (rvbVar2.l && (!z || !rvbVar2.m)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public static final void a(final int i, final int i2, final long j, uu5 uu5Var) {
        uu5Var.k0(-908909013);
        int i3 = (uu5Var.f(j) ? 4 : 2) | i2 | (uu5Var.e(i) ? 32 : 16);
        byte b2 = 18;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarH = ttf.h(ttf.f(leg.G0(pr9.q, 48.0f, i), 1.0f), 4.5f);
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xa(j, b2);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i, i2, j) { // from class: uzc
                public final /* synthetic */ long q;
                public final /* synthetic */ byte t;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = j;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    dbb.a(this.t, iK, this.q, (uu5) obj);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    public static final List a0(Map map) {
        vyb vybVar;
        Object next;
        String strConcat;
        String str;
        if (map == null) {
            return mp4.q;
        }
        ws4 ws4Var = wyb.v;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            wyb wybVar = (wyb) g2Var.next();
            Iterator it = map.entrySet().iterator();
            do {
                vybVar = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!edg.x0((String) ((Map.Entry) next).getKey(), wybVar.t, true));
            Map.Entry entry = (Map.Entry) next;
            String string = (entry == null || (str = (String) entry.getValue()) == null) ? null : xcg.y1(str).toString();
            if (string == null) {
                string = "";
            }
            if (string.length() != 0 && string.length() <= 100) {
                int iOrdinal = wybVar.ordinal();
                if (iOrdinal == 0) {
                    String strF1 = xcg.f1(string, "@");
                    if (!Q(strF1)) {
                        strF1 = null;
                    }
                    if (strF1 != null) {
                        strConcat = "https://www.facebook.com/".concat(strF1);
                    } else {
                        strConcat = null;
                    }
                } else if (iOrdinal == 1) {
                    String strF2 = xcg.f1(string, "@");
                    if (!Q(strF2)) {
                        strF2 = null;
                    }
                    if (strF2 != null) {
                        strConcat = "https://www.instagram.com/".concat(strF2);
                    } else {
                        strConcat = null;
                    }
                } else if (iOrdinal == 2) {
                    String strF3 = xcg.f1(string, "@");
                    if (!Q(strF3)) {
                        strF3 = null;
                    }
                    if (strF3 != null) {
                        strConcat = "https://www.tiktok.com/@".concat(strF3);
                    } else {
                        strConcat = null;
                    }
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    List listL1 = xcg.l1(string, new char[]{'/'}, 6);
                    if (!listL1.isEmpty()) {
                        Iterator it2 = listL1.iterator();
                        while (it2.hasNext()) {
                            if (!Q(xcg.f1((String) it2.next(), "@"))) {
                                string = null;
                                break;
                            }
                        }
                    }
                    if (string != null) {
                        strConcat = "https://www.youtube.com/".concat(string);
                    } else {
                        strConcat = null;
                    }
                }
                if (strConcat != null) {
                    vybVar = new vyb(wybVar, strConcat);
                }
            }
            if (vybVar != null) {
                arrayListU.add(vybVar);
            }
        }
        return arrayListU;
    }

    public static final void b(lke lkeVar, fz1 fz1Var, d17 d17Var, boolean z, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1804603187);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(lkeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(fz1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(d17Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.h(z) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            oke okeVar = lkeVar.x;
            Set set = fke.a;
            t5h t5hVar = new t5h(d17Var.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182);
            t5h t5hVarO = fke.o(t5h.a(t5hVar, d17Var.b, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), 32.0f, 40.0f, po5.y);
            c5h c5hVarS = zsk.S(0, 1, uu5Var2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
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
            int i3 = i2;
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            leg.I("CINOPSYS", null, fke.o(t5h.a(t5hVar, 0L, 0L, null, null, qt.z(0.14d), null, 0L, null, null, 0, 16777087), 54.0f, 60.0f, po5.A), null, 0, false, 1, 0, null, uu5Var2, 1572870, 954);
            cz2 cz2VarN = ul8.N(1123538429, new qa0((Object) okeVar, (Object) c5hVarS, (Object) t5hVarO, (byte) 23), uu5Var2);
            uu5Var2 = uu5Var2;
            qt.a(null, null, cz2VarN, uu5Var2, 3072, 7);
            if (xcg.X0(lkeVar.g) && fz1Var.d == null && lkeVar.h == null) {
                uu5Var2.i0(-1585291781);
                uu5Var2.r(false);
                z2 = false;
                z3 = true;
            } else {
                uu5Var2.i0(-1585397491);
                sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarJ0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                z2 = false;
                g9h.k(lkeVar, fz1Var, d17Var, null, false, null, uu5Var2, (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896), 48);
                z3 = true;
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            uu5Var2.r(z3);
            if (z) {
                uu5Var2.i0(-265548897);
                g9h.g(lkeVar, uu5Var2, i3 & 14);
            } else {
                uu5Var2.i0(357932241);
            }
            uu5Var2.r(z2);
            uu5Var2.r(z3);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(lkeVar, fz1Var, d17Var, z, i);
        }
    }

    public static final List b0(v2 v2Var, String str, gt5 gt5Var) {
        String string = xcg.y1(str).toString();
        if (string.length() == 0) {
            return v2Var;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = v2Var.iterator();
        while (it.hasNext()) {
            xw1 xw1Var = (xw1) it.next();
            mx6 mx6Var = xw1Var.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : mx6Var) {
                if (xcg.K0((CharSequence) gt5Var.j(obj), string, true)) {
                    arrayList2.add(obj);
                }
            }
            xw1 xw1VarA = arrayList2.isEmpty() ? null : xw1.a(xw1Var, ayc.k0(arrayList2));
            if (xw1VarA != null) {
                arrayList.add(xw1VarA);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:64:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void c(final pke pkeVar, final d17 d17Var, final long j, final float f, boolean z, uu5 uu5Var, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        final boolean z4;
        f0d f0dVarW;
        boolean z5;
        t5h t5hVarO;
        Object objT;
        jy1 jy1Var;
        t5h t5hVarA;
        boolean z6;
        Object objT2;
        uu5Var.k0(1704027048);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(pkeVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.d(f) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= uu5Var.h(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                Set set = fke.a;
                t5hVarO = fke.o(new t5h(d17Var.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, f, po5.y);
                pr9 pr9Var = pr9.q;
                sr9 sr9VarH0 = leg.H0(pr9Var, 48.0f, 0.0f, 2);
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = ou.i;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var = (wa9) objT;
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
                int i5 = i3;
                String str = pkeVar.b;
                if (z5) {
                    t5hVarA = t5h.a(t5hVarO, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
                } else {
                    t5hVarA = t5hVarO;
                }
                leg.I(str, null, t5hVarA, null, 2, false, 1, 0, null, uu5Var, 1597440, 938);
                sr9 sr9VarH = ttf.h(pr9Var, 4.5f);
                z6 = (i5 & 896) == 256;
                objT2 = uu5Var.T();
                if (z6 || objT2 == jy1Var) {
                    objT2 = new xa(j, (byte) 19);
                    uu5Var.t0(objT2);
                }
                bn1.a(sr9VarH, (gt5) objT2, uu5Var, 6);
                leg.I(pkeVar.a, null, t5h.a(t5hVarO, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), null, 0, false, 1, 0, null, uu5Var, 1572864, 954);
                uu5Var.r(true);
                z4 = z5;
            } else {
                uu5Var.b0();
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: vzc
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dbb.c(pkeVar, d17Var, j, f, z4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z2 = z;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            Set set2 = fke.a;
            t5hVarO = fke.o(new t5h(d17Var.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, f, po5.y);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH1 = leg.H0(pr9Var2, 48.0f, 0.0f, 2);
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = ou.i;
                uu5Var.t0(objT);
            }
            wa9 wa9Var2 = (wa9) objT;
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH1);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            int i6 = i3;
            String str2 = pkeVar.b;
            if (z5) {
                t5hVarA = t5h.a(t5hVarO, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211);
            } else {
                t5hVarA = t5hVarO;
            }
            leg.I(str2, null, t5hVarA, null, 2, false, 1, 0, null, uu5Var, 1597440, 938);
            sr9 sr9VarH2 = ttf.h(pr9Var2, 4.5f);
            if ((i6 & 896) == 256) {
            }
            objT2 = uu5Var.T();
            if (z6) {
                objT2 = new xa(j, (byte) 19);
                uu5Var.t0(objT2);
            } else {
                objT2 = new xa(j, (byte) 19);
                uu5Var.t0(objT2);
            }
            bn1.a(sr9VarH2, (gt5) objT2, uu5Var, 6);
            leg.I(pkeVar.a, null, t5h.a(t5hVarO, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), null, 0, false, 1, 0, null, uu5Var, 1572864, 954);
            uu5Var.r(true);
            z4 = z5;
        } else {
            uu5Var.b0();
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: vzc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dbb.c(pkeVar, d17Var, j, f, z4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void c0(RemoteViews remoteViews, xgi xgiVar, t27 t27Var, ArrayList arrayList) {
        int i = 0;
        for (Object obj : ql2.q1(arrayList, 10)) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            m0(remoteViews, xgiVar.b(t27Var, i), (on4) obj);
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029b  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:115:0x0301  */
    /* JADX WARN: Code duplicated, block: B:117:0x030a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0373  */
    /* JADX WARN: Code duplicated, block: B:121:0x0388  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:127:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0128  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x014e  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x0196  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x01de  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:94:0x025a  */
    /* JADX WARN: Code duplicated, block: B:96:0x025f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0269  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(lke lkeVar, fz1 fz1Var, d17 d17Var, long j, uub uubVar, uu5 uu5Var, int i) {
        long j2;
        long j3;
        oke okeVar;
        Locale locale;
        pr9 pr9Var;
        boolean z;
        float f;
        boolean z2;
        za7 za7Var;
        k0 k0Var;
        boolean z3;
        uu5 uu5Var2;
        int i2;
        e00 e00Var;
        int i3;
        int i4;
        long j4;
        boolean z4;
        float f2;
        long j5;
        float f3;
        e00 e00Var2;
        k0 k0Var2;
        pr9 pr9Var2;
        oke okeVar2;
        boolean z5;
        e00 e00Var3;
        e00 e00Var4;
        pr9 pr9Var3;
        e00 e00Var5;
        int i5;
        boolean z6;
        int i6;
        float f4;
        float f5;
        boolean z7;
        String str;
        int i7;
        float f6;
        d17 d17Var2 = d17Var;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var6 = akd.w;
        e00 e00Var7 = akd.z;
        e00 e00Var8 = akd.x;
        e00 e00Var9 = akd.y;
        uu5Var3.k0(-375910752);
        int i8 = (i & 6) == 0 ? (uu5Var3.g(lkeVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i8 |= uu5Var3.g(fz1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i8 |= uu5Var3.g(d17Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i8 |= uu5Var3.f(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i8 |= (32768 & i) == 0 ? uu5Var3.g(uubVar) : uu5Var3.i(uubVar) ? 16384 : 8192;
        }
        if (uu5Var3.Y(i8 & 1, (i8 & 9363) != 9362)) {
            nz1 nz1Var = lkeVar.b;
            mx6 mx6Var = lkeVar.s;
            String str2 = lkeVar.c;
            if (nz1Var == nz1.q) {
                j2 = 3314649325744685056L;
                j3 = 7349874591868649472L;
            } else {
                j2 = 4107282855866925056L;
                j3 = 7421932181611610112L;
            }
            long j6 = j2;
            oke okeVar3 = lkeVar.x;
            mx6<pke> mx6Var2 = okeVar3.i;
            boolean zG = uu5Var3.g(str2);
            Object objT = uu5Var3.T();
            if (zG) {
                okeVar = okeVar3;
            } else {
                okeVar = okeVar3;
                if (objT == a13.a) {
                }
                locale = (Locale) objT;
                pr9Var = pr9.q;
                sr9 sr9VarW = v76.w(ttf.f(pr9Var, 1.0f), j, qt.e);
                z = uubVar.d;
                if (z) {
                    f = 24.0f;
                } else {
                    f = 48.0f;
                }
                sr9 sr9VarH0 = leg.H0(sr9VarW, 0.0f, f, 1);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                int iHashCode = Long.hashCode(uu5Var3.U);
                scb scbVarM = uu5Var3.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH0);
                u03.d.getClass();
                uu5Var3.m0();
                z2 = uu5Var3.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var9, uu5Var3, bo2VarA);
                tl8.P(e00Var8, uu5Var3, scbVarM);
                tb2.x(iHashCode, uu5Var3, e00Var7, uu5Var3);
                tl8.P(e00Var6, uu5Var3, sr9VarF0);
                k0Var = (k0) mx6Var;
                if (k0Var.b() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                uu5Var2 = uu5Var3;
                i2 = i8 & 14;
                e00Var = e00Var8;
                i3 = i8;
                b(lkeVar, fz1Var, d17Var, z3, uu5Var2, i8 & 1022);
                if (z) {
                    i4 = 12;
                } else {
                    i4 = 24;
                }
                j4 = j6;
                z4 = false;
                a(i4, 0, j4, uu5Var2);
                f2 = 44.0f;
                if (mx6Var2.isEmpty()) {
                    e00Var6 = e00Var6;
                    j5 = j4;
                    d17Var2 = d17Var;
                    uu5Var3 = uu5Var2;
                    f3 = 44.0f;
                    e00Var2 = e00Var9;
                    k0Var2 = k0Var;
                    e00Var7 = e00Var7;
                    pr9Var2 = pr9Var;
                    okeVar2 = okeVar;
                    e00Var = e00Var;
                    z5 = false;
                    uu5Var3.i0(149462700);
                    uu5Var3.r(false);
                } else {
                    uu5Var2.i0(148937033);
                    uu5Var2.i0(697544588);
                    for (pke pkeVar : mx6Var2) {
                        String str3 = pkeVar.b;
                        locale.getClass();
                        String upperCase = str3.toUpperCase(locale);
                        upperCase.getClass();
                        String str4 = pkeVar.a;
                        String str5 = pkeVar.c;
                        str4.getClass();
                        long j7 = j4;
                        pke pkeVar2 = new pke(str4, upperCase, str5);
                        if (z) {
                            f6 = f2;
                        } else {
                            f6 = 54.0f;
                        }
                        c(pkeVar2, d17Var, j3, f6, true, uu5Var, ((i3 >> 3) & 112) | 24576, 0);
                        uu5Var2 = uu5Var;
                        z4 = false;
                        locale = locale;
                        k0Var = k0Var;
                        e00Var9 = e00Var9;
                        j4 = j7;
                        f2 = 44.0f;
                    }
                    long j8 = j4;
                    z7 = z4;
                    uu5Var3 = uu5Var2;
                    e00Var2 = e00Var9;
                    k0Var2 = k0Var;
                    okeVar2 = okeVar;
                    d17Var2 = d17Var;
                    uu5Var3.r(z7);
                    str = okeVar2.j;
                    if (str != null || z) {
                        str = null;
                    }
                    if (str == null) {
                        uu5Var3.i0(149213645);
                        uu5Var3.r(z7);
                        z5 = z7;
                        pr9Var2 = pr9Var;
                        f3 = 44.0f;
                    } else {
                        uu5Var3.i0(149213646);
                        sr9 sr9VarH1 = leg.H0(pr9Var, 48.0f, 0.0f, 2);
                        Set set = fke.a;
                        f3 = 44.0f;
                        pr9Var2 = pr9Var;
                        z5 = z7;
                        leg.I(str, sr9VarH1, fke.o(new t5h(d17Var2.b, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 32.0f, 44.0f, po5.y), null, 0, false, 0, 0, null, uu5Var3, 48, 1016);
                        uu5Var3.r(z5);
                    }
                    if (z) {
                        i7 = 12;
                    } else {
                        i7 = 24;
                    }
                    j5 = j8;
                    a(i7, z5 ? 1 : 0, j5, uu5Var3);
                    uu5Var3.r(z5);
                }
                uu5Var3.i0(697558806);
                for (pke pkeVar3 : okeVar2.b) {
                    e00 e00Var10 = e00Var7;
                    if (z) {
                        f5 = f3;
                    } else {
                        f5 = 54.0f;
                    }
                    c(pkeVar3, d17Var2, j3, f5, false, uu5Var3, (i3 >> 3) & 112, 16);
                    z5 = z5 ? 1 : 0;
                    pr9Var2 = pr9Var2;
                    e00Var6 = e00Var6;
                    i2 = i2;
                    e00Var7 = e00Var10;
                    e00Var = e00Var;
                }
                e00Var3 = e00Var6;
                e00Var4 = e00Var7;
                pr9Var3 = pr9Var2;
                e00Var5 = e00Var;
                i5 = i2;
                z6 = z5;
                uu5Var3.r(z6);
                if (z) {
                    i6 = 12;
                } else {
                    i6 = 24;
                }
                a(i6, z6 ? 1 : 0, j5, uu5Var3);
                if (okeVar2.d.length() > 0) {
                    uu5Var3.i0(697563817);
                    q(okeVar2, d17Var2, uu5Var3, (i3 >> 3) & 112);
                } else {
                    uu5Var3.i0(149660108);
                }
                uu5Var3.r(z6);
                if (z) {
                    f4 = 1.0f;
                    uu5Var3.i0(149993420);
                    uu5Var3.r(z6);
                } else {
                    uu5Var3.i0(697565486);
                    String str6 = okeVar2.e;
                    f4 = 1.0f;
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var3, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                    Set set2 = fke.a;
                    leg.I(str6, sr9VarJ0, fke.o(new t5h(d17Var2.b, 0L, null, null, cki.a, 0L, 0L, 3, 0, 0L, null, null, 0, 16744414), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var3, 48, 1016);
                    uu5Var3.r(z6);
                }
                if (k0Var2.b() > 1) {
                    bvc.p(24.0f, 150034836, uu5Var3, uu5Var3, pr9Var3);
                    sr9 sr9VarF = ttf.f(pr9Var3, f4);
                    wa9 wa9VarC = tn1.c(xe8.y, z6);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var2, uu5Var3, wa9VarC);
                    tl8.P(e00Var5, uu5Var3, scbVarM2);
                    tb2.x(iHashCode2, uu5Var3, e00Var4, uu5Var3);
                    tl8.P(e00Var3, uu5Var3, sr9VarF1);
                    g9h.g(lkeVar, uu5Var3, i5);
                    uu5Var3.r(true);
                    uu5Var3.r(z6);
                } else {
                    uu5Var3.i0(150180908);
                    uu5Var3.r(z6);
                }
                uu5Var3.r(true);
            }
            objT = Locale.forLanguageTag(str2);
            uu5Var3.t0(objT);
            locale = (Locale) objT;
            pr9Var = pr9.q;
            sr9 sr9VarW2 = v76.w(ttf.f(pr9Var, 1.0f), j, qt.e);
            z = uubVar.d;
            if (z) {
                f = 24.0f;
            } else {
                f = 48.0f;
            }
            sr9 sr9VarH2 = leg.H0(sr9VarW2, 0.0f, f, 1);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarH2);
            u03.d.getClass();
            uu5Var3.m0();
            z2 = uu5Var3.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var9, uu5Var3, bo2VarA2);
            tl8.P(e00Var8, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var7, uu5Var3);
            tl8.P(e00Var6, uu5Var3, sr9VarF2);
            k0Var = (k0) mx6Var;
            if (k0Var.b() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            uu5Var2 = uu5Var3;
            i2 = i8 & 14;
            e00Var = e00Var8;
            i3 = i8;
            b(lkeVar, fz1Var, d17Var, z3, uu5Var2, i8 & 1022);
            if (z) {
                i4 = 12;
            } else {
                i4 = 24;
            }
            j4 = j6;
            z4 = false;
            a(i4, 0, j4, uu5Var2);
            f2 = 44.0f;
            if (mx6Var2.isEmpty()) {
                uu5Var2.i0(148937033);
                uu5Var2.i0(697544588);
                while (r18.hasNext()) {
                    String str7 = pkeVar.b;
                    locale.getClass();
                    String upperCase2 = str7.toUpperCase(locale);
                    upperCase2.getClass();
                    String str8 = pkeVar.a;
                    String str9 = pkeVar.c;
                    str8.getClass();
                    long j9 = j4;
                    pke pkeVar4 = new pke(str8, upperCase2, str9);
                    if (z) {
                        f6 = f2;
                    } else {
                        f6 = 54.0f;
                    }
                    c(pkeVar4, d17Var, j3, f6, true, uu5Var, ((i3 >> 3) & 112) | 24576, 0);
                    uu5Var2 = uu5Var;
                    z4 = false;
                    locale = locale;
                    k0Var = k0Var;
                    e00Var9 = e00Var9;
                    j4 = j9;
                    f2 = 44.0f;
                }
                long j10 = j4;
                z7 = z4;
                uu5Var3 = uu5Var2;
                e00Var2 = e00Var9;
                k0Var2 = k0Var;
                okeVar2 = okeVar;
                d17Var2 = d17Var;
                uu5Var3.r(z7);
                str = okeVar2.j;
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                if (str == null) {
                    uu5Var3.i0(149213645);
                    uu5Var3.r(z7);
                    z5 = z7;
                    pr9Var2 = pr9Var;
                    f3 = 44.0f;
                } else {
                    uu5Var3.i0(149213646);
                    sr9 sr9VarH3 = leg.H0(pr9Var, 48.0f, 0.0f, 2);
                    Set set3 = fke.a;
                    f3 = 44.0f;
                    pr9Var2 = pr9Var;
                    z5 = z7;
                    leg.I(str, sr9VarH3, fke.o(new t5h(d17Var2.b, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 32.0f, 44.0f, po5.y), null, 0, false, 0, 0, null, uu5Var3, 48, 1016);
                    uu5Var3.r(z5);
                }
                if (z) {
                    i7 = 12;
                } else {
                    i7 = 24;
                }
                j5 = j10;
                a(i7, z5 ? 1 : 0, j5, uu5Var3);
                uu5Var3.r(z5);
            } else {
                e00Var6 = e00Var6;
                j5 = j4;
                d17Var2 = d17Var;
                uu5Var3 = uu5Var2;
                f3 = 44.0f;
                e00Var2 = e00Var9;
                k0Var2 = k0Var;
                e00Var7 = e00Var7;
                pr9Var2 = pr9Var;
                okeVar2 = okeVar;
                e00Var = e00Var;
                z5 = false;
                uu5Var3.i0(149462700);
                uu5Var3.r(false);
            }
            uu5Var3.i0(697558806);
            while (r14.hasNext()) {
                e00 e00Var11 = e00Var7;
                if (z) {
                    f5 = f3;
                } else {
                    f5 = 54.0f;
                }
                c(pkeVar3, d17Var2, j3, f5, false, uu5Var3, (i3 >> 3) & 112, 16);
                z5 = z5 ? 1 : 0;
                pr9Var2 = pr9Var2;
                e00Var6 = e00Var6;
                i2 = i2;
                e00Var7 = e00Var11;
                e00Var = e00Var;
            }
            e00Var3 = e00Var6;
            e00Var4 = e00Var7;
            pr9Var3 = pr9Var2;
            e00Var5 = e00Var;
            i5 = i2;
            z6 = z5;
            uu5Var3.r(z6);
            if (z) {
                i6 = 12;
            } else {
                i6 = 24;
            }
            a(i6, z6 ? 1 : 0, j5, uu5Var3);
            if (okeVar2.d.length() > 0) {
                uu5Var3.i0(697563817);
                q(okeVar2, d17Var2, uu5Var3, (i3 >> 3) & 112);
            } else {
                uu5Var3.i0(149660108);
            }
            uu5Var3.r(z6);
            if (z) {
                uu5Var3.i0(697565486);
                String str10 = okeVar2.e;
                f4 = 1.0f;
                sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var3, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                Set set4 = fke.a;
                leg.I(str10, sr9VarJ1, fke.o(new t5h(d17Var2.b, 0L, null, null, cki.a, 0L, 0L, 3, 0, 0L, null, null, 0, 16744414), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var3, 48, 1016);
                uu5Var3.r(z6);
            } else {
                f4 = 1.0f;
                uu5Var3.i0(149993420);
                uu5Var3.r(z6);
            }
            if (k0Var2.b() > 1) {
                bvc.p(24.0f, 150034836, uu5Var3, uu5Var3, pr9Var3);
                sr9 sr9VarF3 = ttf.f(pr9Var3, f4);
                wa9 wa9VarC2 = tn1.c(xe8.y, z6);
                int iHashCode4 = Long.hashCode(uu5Var3.U);
                scb scbVarM4 = uu5Var3.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarF3);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var2, uu5Var3, wa9VarC2);
                tl8.P(e00Var5, uu5Var3, scbVarM4);
                tb2.x(iHashCode4, uu5Var3, e00Var4, uu5Var3);
                tl8.P(e00Var3, uu5Var3, sr9VarF4);
                g9h.g(lkeVar, uu5Var3, i5);
                uu5Var3.r(true);
                uu5Var3.r(z6);
            } else {
                uu5Var3.i0(150180908);
                uu5Var3.r(z6);
            }
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jk0((Object) lkeVar, (Object) fz1Var, (Object) d17Var2, j, (Object) uubVar, i, (byte) 2);
        }
    }

    public static final String d0(String str, boolean z) {
        str.getClass();
        return (z ? "show:" : "movie:").concat(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final void e(if9 if9Var, et5 et5Var, sr9 sr9Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        et5 et5Var3;
        e00 e00Var;
        pr9 pr9Var;
        ?? r6;
        uu5 uu5Var3;
        String str;
        String lowerCase;
        Integer numValueOf;
        if9 if9Var2 = if9Var;
        uu5 uu5Var4 = uu5Var;
        if9Var2.getClass();
        String str2 = if9Var2.c;
        et5Var.getClass();
        uu5Var4.k0(-40310824);
        int i2 = i | (uu5Var4.i(if9Var2) ? 4 : 2) | (uu5Var4.i(et5Var) ? 32 : 16) | (uu5Var4.g(sr9Var) ? 256 : 128) | (uu5Var4.i(et5Var2) ? 2048 : 1024);
        if (uu5Var4.Y(i2 & 1, (i2 & 1171) != 1170)) {
            l76 l76Var = (l76) uu5Var4.k(x13.h);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            String strD0 = null;
            if (et5Var2 == null) {
                uu5Var4.i0(1691451765);
                uu5Var4.r(false);
                et5Var3 = null;
            } else {
                uu5Var4.i0(1691451766);
                boolean zI = uu5Var4.i(l76Var) | uu5Var4.g(et5Var2);
                Object objT = uu5Var4.T();
                if (zI || objT == a13.a) {
                    objT = new vg0(l76Var, et5Var2, (byte) 12);
                    uu5Var4.t0(objT);
                }
                uu5Var4.r(false);
                et5Var3 = (et5) objT;
            }
            sr9 sr9VarG0 = leg.G0(ayc.s(sr9VarF, false, null, null, null, et5Var3, et5Var, 239), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var4, 48);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarG0);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z = uu5Var4.T;
            et5 et5Var4 = ci7.l0;
            if (z) {
                uu5Var4.l(et5Var4);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var4, xhdVarA);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var4, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var4, numValueOf2);
            tl8.K(uu5Var4);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var4, sr9VarF0);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var2, 72.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarP);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(et5Var4);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var2, uu5Var4, wa9VarC);
            tl8.P(e00Var3, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var4, uu5Var4);
            tl8.P(e00Var5, uu5Var4, sr9VarF1);
            sr9 sr9VarG = dtk.g(ttf.d(pr9Var2, 1.0f), khd.a);
            egc egcVar = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarG, ((pl8) uu5Var4.k(egcVar)).a.G, qt.e);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var4.U);
            scb scbVarM3 = uu5Var4.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarW);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(et5Var4);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var2, uu5Var4, wa9VarC2);
            tl8.P(e00Var3, uu5Var4, scbVarM3);
            tb2.x(iHashCode3, uu5Var4, e00Var4, uu5Var4);
            tl8.P(e00Var5, uu5Var4, sr9VarF2);
            if9Var2 = if9Var;
            String str3 = if9Var2.d;
            if (str3 != null) {
                uu5Var4.i0(1987154783);
                pr9Var = pr9Var2;
                r6 = 0;
                e00Var = e00Var3;
                qgl.a(str3, null, ttf.d(pr9Var2, 1.0f), s73.a, uu5Var, 1573296, 1976);
                uu5 uu5Var5 = uu5Var;
                uu5Var5.r(false);
                uu5Var3 = uu5Var5;
            } else {
                e00Var = e00Var3;
                pr9Var = pr9Var2;
                r6 = 0;
                uu5Var4.i0(1987426746);
                uu5Var4.r(false);
                uu5Var3 = uu5Var4;
            }
            uu5Var3.r(true);
            String str4 = if9Var2.a;
            Integer num = if9Var2.f;
            r9g.b(yn1.a.a(pr9Var, xe8.w), num == null ? str4 : null, num, uu5Var3, 0, 0);
            uu5Var3.r(true);
            ayc.k(uu5Var3, ttf.t(pr9Var, 12.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, r6);
            int iHashCode4 = Long.hashCode(uu5Var3.U);
            scb scbVarM4 = uu5Var3.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var3, xj7Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var4);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var2, uu5Var3, bo2VarA);
            tl8.P(e00Var, uu5Var3, scbVarM4);
            tb2.x(iHashCode4, uu5Var3, e00Var4, uu5Var3);
            tl8.P(e00Var5, uu5Var3, sr9VarF3);
            uu5 uu5Var6 = uu5Var3;
            r4h.b(if9Var2.b, null, ((pl8) uu5Var3.k(egcVar)).a.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var3.k(egcVar)).b.k, uu5Var6, 0, 24960, 110586);
            String strL = if9Var2.e;
            if (strL == null) {
                uu5Var6.i0(-1850832470);
                if (str2 != 0) {
                    str = str2;
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    str = str2;
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase) {
                        case "editing":
                            numValueOf = Integer.valueOf(R.string.person_department_editing);
                            break;
                        case "acting":
                            numValueOf = Integer.valueOf(R.string.person_department_acting);
                            break;
                        case "camera":
                            numValueOf = Integer.valueOf(R.string.person_department_camera);
                            break;
                        case "directing":
                            numValueOf = Integer.valueOf(R.string.person_department_directing);
                            break;
                        case "art":
                            numValueOf = Integer.valueOf(R.string.person_department_art);
                            break;
                        case "crew":
                            numValueOf = Integer.valueOf(R.string.person_department_crew);
                            break;
                        case "sound":
                            numValueOf = Integer.valueOf(R.string.person_department_sound);
                            break;
                        case "writing":
                            numValueOf = Integer.valueOf(R.string.person_department_writing);
                            break;
                        case "production":
                            numValueOf = Integer.valueOf(R.string.person_department_production);
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    uu5Var6.i0(-1850832471);
                } else {
                    uu5Var6.i0(-1850832470);
                    strD0 = ual.d0(numValueOf.intValue(), uu5Var6);
                }
                uu5Var6.r(r6);
                uu5Var6.r(r6);
                strL = strD0;
            } else {
                str = str2;
                uu5Var6.i0(1325766847);
                uu5Var6.r(r6);
            }
            if (strL == null) {
                strL = str;
            }
            if (strL == null) {
                strL = cg5.l(uu5Var6, 1325771696, R.string.search_result_type_person, uu5Var6, r6);
            } else {
                uu5Var6.i0(1325766953);
                uu5Var6.r(r6);
            }
            r4h.b(strL, null, ((pl8) uu5Var6.k(egcVar)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var6.k(egcVar)).b.l, uu5Var6, 0, 24960, 110586);
            uu5 uu5Var7 = uu5Var6;
            uu5Var7.r(true);
            uu5Var7.r(true);
            uu5Var2 = uu5Var7;
        } else {
            uu5Var4.b0();
            uu5Var2 = uu5Var4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 18, i, if9Var2, et5Var, sr9Var, et5Var2, false);
        }
    }

    public static final pw7 e0(boolean z, boolean z2) {
        pw7 pw7VarW = bn1.w();
        if (!z2) {
            pw7VarW.add(pl2.q);
        }
        pw7VarW.add(pl2.t);
        pw7VarW.add(pl2.u);
        if (z && !z2) {
            pw7VarW.add(pl2.v);
        }
        return bn1.n(pw7VarW);
    }

    public static final int f(boolean z, boolean z2, boolean z3) {
        return (z ? 1 : 0) | ((z2 ? 1 : 0) << 1) | ((z3 ? 1 : 0) << 2);
    }

    public static final List f0(th9 th9Var, a1a a1aVar, i1f i1fVar) {
        Collection collectionO = bn1.O(m9c.q, m9c.t, m9c.u, m9c.v);
        int iOrdinal = th9Var.ordinal();
        m9c m9cVar = m9c.B;
        m9c m9cVar2 = m9c.x;
        m9c m9cVar3 = m9c.A;
        m9c m9cVar4 = m9c.w;
        if (iOrdinal == 0) {
            ArrayList arrayListG1 = ql2.g1(collectionO, m9c.y);
            if (a1aVar == a1a.t) {
                arrayListG1 = ql2.g1(ql2.g1(arrayListG1, m9cVar4), m9cVar3);
            }
            if (a1aVar == a1a.q) {
                arrayListG1 = ql2.g1(arrayListG1, m9cVar2);
            }
            return ql2.g1(arrayListG1, m9cVar);
        }
        if (iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                return mp4.q;
            }
            qp3.c();
            return null;
        }
        i1f i1fVar2 = i1f.q;
        if (i1fVar == i1fVar2 || i1fVar == i1f.u) {
            collectionO = ql2.g1(ql2.g1(collectionO, m9cVar4), m9cVar3);
        }
        i1f i1fVar3 = i1f.t;
        if (i1fVar == i1fVar2 || i1fVar == i1fVar3) {
            collectionO = ql2.g1(collectionO, m9c.z);
        }
        if (i1fVar == i1fVar3) {
            collectionO = ql2.g1(collectionO, m9cVar2);
        }
        return ql2.g1(collectionO, m9cVar);
    }

    public static final void g(cyb cybVar, int i, boolean z, gt5 gt5Var, sr9 sr9Var, sr9 sr9Var2, uu5 uu5Var, int i2) {
        sr9 sr9Var3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(167020608);
        int i3 = i2 | (uu5Var2.e(cybVar.ordinal()) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192) | 196608;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            float f = z ? 1.0f : 0.45f;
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
            rs6.a(cz1.h0(), ual.d0(R.string.cd_reorder, uu5Var2), null, akd.n(uu5Var2).s, uu5Var2, 0, 4);
            uu5Var2.r(true);
            gjg.a(h8e.k(ttf.p(pr9Var, 40.0f), f), khd.a, akd.n(uu5Var2).r, 0L, 0.0f, 0.0f, null, ul8.N(1418036641, new om5(cybVar, (byte) 25), uu5Var2), uu5Var, 12582912, 120);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            String strD0 = ual.d0(q7b.M(cybVar), uu5Var);
            t5h t5hVar = akd.o(uu5Var).j;
            r4h.b(strD0, h8e.k(new xj7(1.0f, true), f), akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            r4h.b(bjb.C(i, "#"), leg.J0(pr9Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).n, uu5Var, 48, 0, 131064);
            lt4.g(z, gt5Var, null, false, uu5Var, (i3 >> 6) & 126, 12);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var3 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(cybVar, i, z, gt5Var, sr9Var, sr9Var3, i2);
        }
    }

    public static final List g0(List list, ik4 ik4Var, gt5 gt5Var, gt5 gt5Var2) {
        afc afcVar;
        int iOrdinal = ik4Var.a.ordinal();
        if (iOrdinal != 0) {
            byte b2 = 1;
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            afcVar = new afc(gt5Var2, b2);
        } else {
            afcVar = new afc(gt5Var, (byte) 0);
        }
        if (ik4Var.b == i1g.q) {
            return ql2.n1(list, afcVar);
        }
        Comparator comparatorReversed = afcVar.reversed();
        comparatorReversed.getClass();
        return ql2.n1(list, comparatorReversed);
    }

    public static final void h(final cd5 cd5Var, final v2 v2Var, final deb debVar, final gt5 gt5Var, final v2 v2Var2, final tdb tdbVar, final deb debVar2, final gt5 gt5Var2, final v2 v2Var3, final deb debVar3, final gt5 gt5Var3, final boolean z, final et5 et5Var, final et5 et5Var2, final boolean z2, final et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i) {
        v2Var.getClass();
        debVar.getClass();
        gt5Var.getClass();
        v2Var2.getClass();
        tdbVar.getClass();
        debVar2.getClass();
        gt5Var2.getClass();
        v2Var3.getClass();
        debVar3.getClass();
        gt5Var3.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        uu5Var.k0(-267454118);
        int i2 = i | (uu5Var.g(cd5Var) ? 4 : 2) | (uu5Var.g(v2Var) ? 32 : 16) | (uu5Var.g(debVar) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.g(v2Var2) ? 16384 : 8192) | (uu5Var.g(tdbVar) ? 131072 : 65536) | (uu5Var.g(debVar2) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(v2Var3) ? 67108864 : 33554432) | (uu5Var.g(debVar3) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (((((((0 | (uu5Var.i(gt5Var3) ? (char) 4 : (char) 2)) | (uu5Var.h(z) ? 32 : 16)) | (uu5Var.i(et5Var) ? 256 : 128)) | (uu5Var.i(et5Var2) ? 2048 : 1024)) | (uu5Var.h(z2) ? (char) 16384 : (char) 8192)) | (uu5Var.i(et5Var3) ? (char) 0 : (char) 0)) & 599187) == 599186) ? false : true)) {
            qf2.a(et5Var4, null, null, 0L, null, null, null, ul8.N(1811735155, new vt5() { // from class: v3c
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                        tl8.P(akd.y, uu5Var2, bo2VarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        qf2.d(0, 2, et5Var3, uu5Var2, null, ual.d0(R.string.calendar_filters, uu5Var2), ual.d0(R.string.clear_all, uu5Var2), z2);
                        sr9 sr9VarI = b3.i(1.0f, ttf.f(pr9Var, 1.0f), false);
                        final cd5 cd5Var2 = cd5Var;
                        boolean zG = uu5Var2.g(cd5Var2);
                        final v2 v2Var4 = v2Var;
                        boolean zG2 = zG | uu5Var2.g(v2Var4);
                        final deb debVar4 = debVar;
                        boolean zG3 = zG2 | uu5Var2.g(debVar4);
                        final gt5 gt5Var4 = gt5Var;
                        boolean zG4 = zG3 | uu5Var2.g(gt5Var4);
                        final v2 v2Var5 = v2Var2;
                        boolean zG5 = zG4 | uu5Var2.g(v2Var5);
                        final tdb tdbVar2 = tdbVar;
                        boolean zG6 = zG5 | uu5Var2.g(tdbVar2);
                        final deb debVar5 = debVar2;
                        boolean zG7 = zG6 | uu5Var2.g(debVar5);
                        final gt5 gt5Var5 = gt5Var2;
                        boolean zG8 = zG7 | uu5Var2.g(gt5Var5);
                        final v2 v2Var6 = v2Var3;
                        boolean zI = zG8 | uu5Var2.i(v2Var6);
                        final boolean z3 = z;
                        boolean zH = zI | uu5Var2.h(z3);
                        final et5 et5Var5 = et5Var;
                        boolean zG9 = zH | uu5Var2.g(et5Var5);
                        final et5 et5Var6 = et5Var2;
                        boolean zG10 = zG9 | uu5Var2.g(et5Var6);
                        final deb debVar6 = debVar3;
                        boolean zG11 = zG10 | uu5Var2.g(debVar6);
                        final gt5 gt5Var6 = gt5Var3;
                        boolean zG12 = zG11 | uu5Var2.g(gt5Var6);
                        Object objT = uu5Var2.T();
                        if (zG12 || objT == a13.a) {
                            gt5 gt5Var7 = new gt5() { // from class: x3c
                                @Override // defpackage.gt5
                                public final Object j(Object obj4) {
                                    mn7 mn7Var = (mn7) obj4;
                                    mn7Var.getClass();
                                    byte b2 = 2;
                                    cd5 cd5Var3 = cd5Var2;
                                    byte b3 = 1;
                                    if (cd5Var3 != null) {
                                        mn7.t0(mn7Var, "toggle", new cz2(372377471, true, new w3c(cd5Var3, b3)), 2);
                                    }
                                    v2 v2Var7 = v2Var4;
                                    if (!v2Var7.isEmpty()) {
                                        mn7.t0(mn7Var, "status", new cz2(1403403743, true, new y3c(v2Var7, debVar4, gt5Var4, (byte) 0)), 2);
                                    }
                                    v2 v2Var8 = v2Var5;
                                    if (!v2Var8.isEmpty()) {
                                        mn7.t0(mn7Var, "genres", new cz2(1845309334, true, new z3c(v2Var8, tdbVar2, debVar5, gt5Var5, (byte) 0)), 2);
                                    }
                                    v2 v2Var9 = v2Var6;
                                    if (!v2Var9.isEmpty()) {
                                        mn7.t0(mn7Var, "providers", new cz2(1585481815, true, new ua2(z3, et5Var5, et5Var6, b2)), 2);
                                        ArrayList arrayListD0 = ql2.D0(v2Var9, 4);
                                        mn7Var.u0(arrayListD0.size(), new uib(new nwb((byte) 21), arrayListD0, (byte) 10), new vw(arrayListD0, (byte) 4), new cz2(802480018, true, new zt0(arrayListD0, debVar6, gt5Var6, (byte) 10)));
                                    }
                                    return woi.a;
                                }
                            };
                            uu5Var2.t0(gt5Var7);
                            objT = gt5Var7;
                        }
                        gk7.b(sr9VarI, null, null, null, null, null, false, null, null, (gt5) objT, uu5Var2, 0, 0, 1022);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ava(cd5Var, v2Var, debVar, gt5Var, v2Var2, tdbVar, debVar2, gt5Var2, v2Var3, debVar3, gt5Var3, z, et5Var, et5Var2, z2, et5Var3, et5Var4, i);
        }
    }

    public static final String h0(ntb ntbVar) {
        ntbVar.getClass();
        int i = otb.a[ntbVar.ordinal()];
        if (i == 1) {
            return "inapp";
        }
        if (i != 2) {
            return null;
        }
        return "subs";
    }

    public static final void i(lrc lrcVar, gt5 gt5Var, sr9 sr9Var, int i, float f, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        gt5Var.getClass();
        uu5Var.k0(678225064);
        int i3 = i2 | (uu5Var.e(lrcVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.d(f) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            sr9Var2 = sr9Var;
            int i4 = i3 << 9;
            mbc.d(lrc.z, lrcVar, gt5Var, new np6((byte) 17), leg.J0(ttf.f(sr9Var2, 1.0f), 0.0f, 0.0f, 0.0f, 4.0f, 7), i, f, 0.0f, 0.0f, uu5Var, ((i3 << 3) & 1008) | (3670016 & i4) | (i4 & 29360128), 800);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rp5(lrcVar, gt5Var, sr9Var2, i, f, i2, (byte) 2);
        }
    }

    public static final int i0(tm tmVar) {
        byte b2 = tmVar.a;
        int i = 8388611;
        if (b2 != 0) {
            if (b2 == 2) {
                i = 8388613;
            } else if (b2 == 1) {
                i = 1;
            } else {
                Log.w("GlanceAppWidget", "Unknown horizontal alignment: " + ((Object) qm.b(b2)));
            }
        }
        int i2 = tmVar.b;
        int i3 = 48;
        if (i2 != 0) {
            if (i2 == 2) {
                i3 = 80;
            } else if (i2 == 1) {
                i3 = 16;
            } else {
                Log.w("GlanceAppWidget", "Unknown vertical alignment: " + ((Object) sm.b(i2)));
            }
        }
        return i | i3;
    }

    public static final void j(final lke lkeVar, final fz1 fz1Var, uu5 uu5Var, int i) {
        fz1 fz1Var2;
        byte b2;
        long j;
        lke lkeVar2 = lkeVar;
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar2.b;
        uu5Var2.k0(1574941910);
        int i2 = (uu5Var2.g(lkeVar2) ? 4 : 2) | i | (uu5Var2.g(fz1Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            final d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            boolean z = nz1Var == nz1.q;
            int iOrdinal = nz1Var.ordinal();
            if (iOrdinal == 0) {
                j = -4294967296L;
            } else if (iOrdinal == 1) {
                j = -60754425525829632L;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                j = -63015055792275456L;
            }
            long jN = z ? -6784128477298688L : g9h.n(nz1Var);
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), jN, qt.e);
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
            fke.f(lkeVar2, fz1Var, vubVarP, jN, uu5Var2, i2 & 126, 0);
            final long j2 = j;
            wt5 wt5Var = new wt5() { // from class: szc
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    uub uubVar = (uub) obj;
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    uubVar.getClass();
                    ((v3g) obj2).getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? uu5Var3.g(uubVar) : uu5Var3.i(uubVar) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 131) != 130)) {
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9.q);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(ci7.l0);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(akd.y, uu5Var3, bo2VarA);
                        tl8.P(akd.x, uu5Var3, scbVarM2);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode2));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF1);
                        long j3 = j2;
                        dbb.p(j3, true, uu5Var3, 48, 0);
                        dbb.d(lkeVar, fz1Var, d17VarW, j3, uubVar, uu5Var3, (iIntValue << 12) & 57344);
                        dbb.p(j3, false, uu5Var3, 0, 2);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            };
            fz1Var2 = fz1Var;
            g9h.e(vubVarP, jq.q, false, ul8.N(946596327, wt5Var, uu5Var2), uu5Var, 3504, 0);
            lkeVar2 = lkeVar;
            uu5Var2 = uu5Var;
            fke.d(lkeVar2, vubVarP.c, d17VarW.b, null, uu5Var2, i2 & 14, 8);
            b2 = 1;
            uu5Var2.r(true);
        } else {
            fz1Var2 = fz1Var;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tg1(lkeVar2, fz1Var2, i, b2);
        }
    }

    public static final jgb j0(teb tebVar) {
        Integer numC = C(tebVar);
        return new jgb(numC != null ? String.valueOf(numC.intValue()) : null, O(tebVar), F(tebVar), M(tebVar), tebVar.b, tebVar.k, tebVar.j, tebVar.e, 1);
    }

    public static final void k(int i, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        long j;
        po5 po5Var;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(1867302922);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 20.0f, 14.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.j;
            if (z) {
                uu5Var2.i0(27956621);
                j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                uu5Var2.r(false);
                po5Var = po5.y;
            } else {
                uu5Var2.i0(27957871);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
                po5Var = po5.x;
            }
            r4h.b(str, new xj7(1.0f, true), j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i2 & 14, 0, 131000);
            uu5Var2 = uu5Var;
            if (z) {
                uu5Var2.i0(866885490);
                rs6.a(ez1.t(), null, ttf.p(pr9Var, 20.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 48, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(867120284);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1((byte) 5, i, et5Var, str, z);
        }
    }

    public static final void k0(hqb hqbVar) {
        String str = hqbVar.q;
        gqb gqbVar = hqbVar.u;
        if (gqbVar != null) {
            gqbVar.t.getClass();
        }
        str.getClass();
    }

    public static final void l(List list, String str, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        list.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-1855988655);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Locale locale = ((Configuration) uu5Var.k(st.a)).getLocales().get(0);
            boolean zG = ((i2 & 14) == 4) | uu5Var.g(locale);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                Collator collator = Collator.getInstance(locale);
                collator.getClass();
                objT = ql2.n1(list, new s7(collator, (byte) 24));
                uu5Var.t0(objT);
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1318319320, new qa0((List) objT, str, gt5Var, false, (byte) 24), uu5Var), uu5Var, ((i2 >> 9) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5(list, str, gt5Var, et5Var, i);
        }
    }

    public static final ntb l0(String str) {
        if (e77.i(str, "inapp")) {
            return ntb.INAPP;
        }
        return e77.i(str, "subs") ? ntb.SUBS : ntb.UNKNOWN;
    }

    public static final void m(et5 et5Var, i7d i7dVar, uu5 uu5Var, int i) {
        i7d i7dVar2;
        et5Var.getClass();
        uu5Var.k0(1154917605);
        byte b2 = 2;
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | 16;
        byte b3 = 18;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                i7dVar2 = (i7d) d26.R(r1d.a(i7d.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                i7dVar2 = i7dVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(i7dVar2.g, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            m26.b(n86.q(uu5Var), do7VarA, ul8.N(-1257831593, new e24(zBooleanValue, zBooleanValue ? leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14) : pr9Var, et5Var, b2), uu5Var), v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e), ul8.N(-112190095, new vb((byte) 12, e4aVarB, (Object) do7VarA, (Object) i7dVar2), uu5Var), uu5Var, 24960);
        } else {
            uu5Var.b0();
            i7dVar2 = i7dVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(et5Var, i7dVar2, i, b3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x057f  */
    public static final void m0(RemoteViews remoteViews, xgi xgiVar, on4 on4Var) {
        vj7 vj7Var;
        boolean z;
        String string;
        int i;
        int i2 = 0;
        if (on4Var instanceof pn4) {
            pn4 pn4Var = (pn4) on4Var;
            ArrayList arrayList = pn4Var.c;
            vj7 vj7Var2 = vj7.u;
            int size = arrayList.size();
            vx5 vx5Var = pn4Var.d;
            tm tmVar = pn4Var.e;
            t27 t27VarB = rj7.b(remoteViews, xgiVar, vj7Var2, size, vx5Var, new qm(tmVar.a), new sm(tmVar.b));
            h8e.l(xgiVar, remoteViews, pn4Var.d, t27VarB);
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                on4 on4Var2 = (on4) obj;
                on4Var2.c(on4Var2.b().d(new bn(pn4Var.e)));
            }
            c0(remoteViews, xgiVar, t27VarB, arrayList);
            return;
        }
        if (on4Var instanceof xn4) {
            xn4 xn4Var = (xn4) on4Var;
            vj7 vj7Var3 = (Build.VERSION.SDK_INT < 31 || !q7b.V(xn4Var.d)) ? vj7.q : vj7.T;
            ArrayList arrayList2 = xn4Var.c;
            t27 t27VarB2 = rj7.b(remoteViews, xgiVar, vj7Var3, arrayList2.size(), xn4Var.d, null, new sm(xn4Var.f));
            remoteViews.setInt(t27VarB2.a, "setGravity", i0(new tm(xn4Var.e, xn4Var.f)));
            h8e.l(xgi.a(xgiVar, 0, null, null, null, 0L, 0, null, 61439), remoteViews, xn4Var.d, t27VarB2);
            c0(remoteViews, xgiVar, t27VarB2, arrayList2);
            if (!q7b.V(xn4Var.d) || arrayList2.isEmpty()) {
                return;
            }
            int size3 = arrayList2.size();
            while (i2 < size3) {
                Object obj2 = arrayList2.get(i2);
                i2++;
            }
            return;
        }
        if (on4Var instanceof rn4) {
            rn4 rn4Var = (rn4) on4Var;
            vj7 vj7Var4 = (Build.VERSION.SDK_INT < 31 || !q7b.V(rn4Var.d)) ? vj7.t : vj7.U;
            ArrayList arrayList3 = rn4Var.c;
            t27 t27VarB3 = rj7.b(remoteViews, xgiVar, vj7Var4, arrayList3.size(), rn4Var.d, new qm(rn4Var.f), null);
            remoteViews.setInt(t27VarB3.a, "setGravity", i0(new tm(rn4Var.f, rn4Var.e)));
            h8e.l(xgi.a(xgiVar, 0, null, null, null, 0L, 0, null, 61439), remoteViews, rn4Var.d, t27VarB3);
            c0(remoteViews, xgiVar, t27VarB3, arrayList3);
            if (!q7b.V(rn4Var.d) || arrayList3.isEmpty()) {
                return;
            }
            int size4 = arrayList3.size();
            while (i2 < size4) {
                Object obj3 = arrayList3.get(i2);
                i2++;
            }
            return;
        }
        if (on4Var instanceof ao4) {
            ao4 ao4Var = (ao4) on4Var;
            t27 t27VarC = rj7.c(remoteViews, xgiVar, vj7.v, ao4Var.d);
            int i3 = t27VarC.a;
            CharSequence charSequence = ao4Var.a;
            s5h s5hVar = ao4Var.b;
            int i4 = ao4Var.c;
            Context context = xgiVar.a;
            if (i4 != Integer.MAX_VALUE) {
                remoteViews.setInt(i3, "setMaxLines", i4);
            }
            if (s5hVar == null) {
                remoteViews.setTextViewText(i3, charSequence);
            } else {
                SpannableString spannableString = new SpannableString(charSequence);
                int length = spannableString.length();
                e6h e6hVar = s5hVar.b;
                if (e6hVar != null) {
                    long j = e6hVar.a;
                    if ((1095216660480L & j) != 4294967296L) {
                        ds.i("Only Sp is currently supported for font sizes");
                        return;
                    }
                    remoteViews.setTextViewTextSize(i3, 2, e6h.c(j));
                }
                ArrayList arrayList4 = new ArrayList();
                no5 no5Var = s5hVar.c;
                if (no5Var != null) {
                    short s = no5Var.a;
                    if (s == 700) {
                        i = R.style.Glance_AppWidget_TextAppearance_Bold;
                    } else {
                        i = s == 500 ? R.style.Glance_AppWidget_TextAppearance_Medium : R.style.Glance_AppWidget_TextAppearance_Normal;
                    }
                    arrayList4.add(new TextAppearanceSpan(context, i));
                }
                int size5 = arrayList4.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj4 = arrayList4.get(i5);
                    i5++;
                    spannableString.setSpan((ParcelableSpan) obj4, 0, length, 17);
                }
                remoteViews.setTextViewText(i3, spannableString);
                ym2 ym2Var = s5hVar.a;
                if (ym2Var instanceof mf5) {
                    remoteViews.setTextColor(i3, rn3.Y(((mf5) ym2Var).a));
                } else if (ym2Var instanceof cbd) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        y4d.g(remoteViews, i3, "setTextColor", ((cbd) ym2Var).a);
                    } else {
                        remoteViews.setTextColor(i3, rn3.Y(((cbd) ym2Var).a(context)));
                    }
                } else if (!(ym2Var instanceof nu3)) {
                    Log.w("GlanceAppWidget", "Unexpected text color: " + ym2Var);
                } else if (Build.VERSION.SDK_INT >= 31) {
                    nu3 nu3Var = (nu3) ym2Var;
                    y4d.f(remoteViews, i3, "setTextColor", rn3.Y(nu3Var.a), rn3.Y(nu3Var.b));
                } else {
                    remoteViews.setTextColor(i3, rn3.Y(((nu3) ym2Var).a(context)));
                }
            }
            h8e.l(xgiVar, remoteViews, ao4Var.d, t27VarC);
            return;
        }
        if (on4Var instanceof vn4) {
            vn4 vn4Var = (vn4) on4Var;
            ArrayList arrayList5 = vn4Var.c;
            if (arrayList5.size() == 1 && e77.i(vn4Var.d, tm.d)) {
                m0(remoteViews, xgiVar, (on4) ql2.K0(arrayList5));
                return;
            } else {
                ds.i("Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed.");
                return;
            }
        }
        if (on4Var instanceof un4) {
            un4 un4Var = (un4) on4Var;
            t27 t27VarC2 = rj7.c(remoteViews, xgiVar, vj7.w, un4Var.d);
            if (xgiVar.f) {
                ds.r("Glance does not support nested list views.");
                return;
            }
            int i6 = t27VarC2.a;
            remoteViews.setPendingIntentTemplate(i6, PendingIntent.getActivity(xgiVar.a, 0, new Intent(), 184549384, null));
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            xgi xgiVarA = xgi.a(xgiVar, 0, null, null, null, 0L, i6, null, 64479);
            ArrayList arrayList8 = un4Var.c;
            int size6 = arrayList8.size();
            boolean z2 = false;
            int i7 = 0;
            int i8 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList8.get(i7);
                i7++;
                int i9 = i8 + 1;
                if (i8 < 0) {
                    bn1.b0();
                    throw null;
                }
                on4 on4Var3 = (on4) obj5;
                on4Var3.getClass();
                long j2 = ((vn4) on4Var3).f;
                ArrayList arrayList9 = arrayList8;
                int i10 = size6;
                RemoteViews remoteViewsN0 = n0(xgi.a(xgiVarA, 0, new AtomicInteger(1048576), null, null, 0L, i8, null, 64447), bn1.N(on4Var3), xgiVar.d.a(on4Var3));
                arrayList6.add(Long.valueOf(j2));
                arrayList7.add(remoteViewsN0);
                z2 = z2 || j2 > -4611686018427387904L;
                arrayList8 = arrayList9;
                i8 = i9;
                size6 = i10;
            }
            int size7 = rj7.c;
            if (size7 < 1) {
                ArrayList arrayList10 = new ArrayList(rl2.t0(arrayList7, 10));
                int size8 = arrayList7.size();
                int i11 = 0;
                while (i11 < size8) {
                    Object obj6 = arrayList7.get(i11);
                    i11++;
                    arrayList10.add(Integer.valueOf(((RemoteViews) obj6).getLayoutId()));
                }
                size7 = ql2.y1(ql2.C1(arrayList10)).size();
            }
            d3d d3dVar = new d3d(ql2.z1(arrayList6), (RemoteViews[]) arrayList7.toArray(new RemoteViews[0]), z2, Math.max(size7, 1));
            long j3 = xgiVar.j;
            if (j3 != 9205357640488583168L) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) cf4.d(ff4.b(j3)));
                sb.append('x');
                sb.append((Object) cf4.d(ff4.a(j3)));
                string = sb.toString();
            } else {
                string = "Unspecified";
            }
            if (Build.VERSION.SDK_INT > 31) {
                zt.z(remoteViews, i6, d3dVar);
            } else {
                Context context2 = xgiVar.a;
                int i12 = xgiVar.b;
                Intent intentPutExtra = new Intent().setComponent((ComponentName) xgiVar.o.v).putExtra("appWidgetId", i12).putExtra("androidx.glance.widget.extra.view_id", i6).putExtra("androidx.glance.widget.extra.size_info", string);
                intentPutExtra.setData(Uri.parse(intentPutExtra.toUri(1)));
                if (context2.getPackageManager().resolveService(intentPutExtra, 0) == null) {
                    throw new IllegalStateException((intentPutExtra.getComponent() + " could not be resolved, check the app manifest.").toString());
                }
                remoteViews.setRemoteAdapter(i6, intentPutExtra);
                qb7 qb7Var = GlanceRemoteViewsService.q;
                synchronized (qb7Var) {
                    qb7Var.a.put(qb7.b(i12, i6, string), d3dVar);
                }
                AppWidgetManager.getInstance(context2).notifyAppWidgetViewDataChanged(i12, i6);
            }
            h8e.l(xgiVar, remoteViews, un4Var.d, t27VarC2);
            return;
        }
        if (on4Var instanceof zn4) {
            zn4 zn4Var = (zn4) on4Var;
            h8e.l(xgiVar, remoteViews, zn4Var.a, rj7.c(remoteViews, xgiVar, vj7.A, zn4Var.a));
            return;
        }
        if (on4Var instanceof tn4) {
            tn4 tn4Var = (tn4) on4Var;
            boolean zJ = lt4.J(tn4Var);
            int i13 = tn4Var.e;
            if (i13 == 0) {
                vj7Var = zJ ? vj7.O : vj7.L;
            } else if (i13 == 1) {
                vj7Var = zJ ? vj7.P : vj7.M;
            } else if (i13 == 2) {
                vj7Var = zJ ? vj7.Q : vj7.N;
            } else {
                Log.w("GlanceAppWidget", "Unsupported ContentScale user: " + ((Object) t73.a(tn4Var.e)));
                vj7Var = vj7.M;
            }
            t27 t27VarC3 = rj7.c(remoteViews, xgiVar, vj7Var, tn4Var.a);
            Context context3 = xgiVar.a;
            int i14 = t27VarC3.a;
            gv6 gv6Var = tn4Var.b;
            if (gv6Var instanceof cx) {
                remoteViews.setImageViewResource(i14, ((cx) gv6Var).a);
            } else {
                if (!(gv6Var instanceof ui1)) {
                    ds.i("An unsupported ImageProvider type was used.");
                    return;
                }
                remoteViews.setImageViewBitmap(i14, ((ui1) gv6Var).a);
            }
            vmb vmbVar = tn4Var.c;
            if (vmbVar != null) {
                ym2 ym2Var2 = (ym2) vmbVar.t;
                if (Build.VERSION.SDK_INT < 31) {
                    remoteViews.setInt(i14, "setColorFilter", rn3.Y(ym2Var2.a(context3)));
                } else if (ym2Var2 instanceof nu3) {
                    nu3 nu3Var2 = (nu3) ym2Var2;
                    y4d.f(remoteViews, i14, "setColorFilter", rn3.Y(nu3Var2.a), rn3.Y(nu3Var2.b));
                } else if (ym2Var2 instanceof cbd) {
                    y4d.d(remoteViews, i14, "setColorFilter", ((cbd) ym2Var2).a);
                } else {
                    remoteViews.setInt(i14, "setColorFilter", rn3.Y(ym2Var2.a(context3)));
                }
            }
            Float f = tn4Var.d;
            if (f != null) {
                remoteViews.setInt(i14, "setImageAlpha", zsk.u((int) Math.rint(zsk.t(f.floatValue(), 0.0f, 1.0f) * 255.0f), 0, 255));
            }
            h8e.l(xgiVar, remoteViews, tn4Var.a, t27VarC3);
            if (tn4Var.e != 1) {
                z = false;
            } else {
                u8k u8kVar = (u8k) tn4Var.a.a(av6.u, null);
                u74 u74Var = u8kVar != null ? u8kVar.a : null;
                o74 o74Var = o74.a;
                if (!e77.i(u74Var, o74Var)) {
                    nb6 nb6Var = (nb6) tn4Var.a.a(av6.v, null);
                    if (!e77.i(nb6Var != null ? nb6Var.a : null, o74Var)) {
                        z = false;
                    }
                }
                z = true;
            }
            remoteViews.setBoolean(i14, "setAdjustViewBounds", z);
            return;
        }
        if (on4Var instanceof wn4) {
            wn4 wn4Var = (wn4) on4Var;
            t27 t27VarC4 = rj7.c(remoteViews, xgiVar, vj7.B, wn4Var.a);
            int i15 = t27VarC4.a;
            remoteViews.setProgressBar(i15, 100, (int) (wn4Var.b * 100.0f), false);
            if (Build.VERSION.SDK_INT >= 31) {
                ym2 ym2Var3 = wn4Var.c;
                if (ym2Var3 instanceof mf5) {
                    y4d.h(remoteViews, i15, "setProgressTintList", ColorStateList.valueOf(rn3.Y(((mf5) ym2Var3).a)));
                } else if (ym2Var3 instanceof cbd) {
                    y4d.g(remoteViews, i15, "setProgressTintList", ((cbd) ym2Var3).a);
                } else if (ym2Var3 instanceof nu3) {
                    nu3 nu3Var3 = (nu3) ym2Var3;
                    y4d.i(remoteViews, i15, "setProgressTintList", ColorStateList.valueOf(rn3.Y(nu3Var3.a)), ColorStateList.valueOf(rn3.Y(nu3Var3.b)));
                } else {
                    Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + ym2Var3);
                }
                ym2 ym2Var4 = wn4Var.d;
                if (ym2Var4 instanceof mf5) {
                    y4d.h(remoteViews, i15, "setProgressBackgroundTintList", ColorStateList.valueOf(rn3.Y(((mf5) ym2Var4).a)));
                } else if (ym2Var4 instanceof cbd) {
                    y4d.g(remoteViews, i15, "setProgressBackgroundTintList", ((cbd) ym2Var4).a);
                } else if (ym2Var4 instanceof nu3) {
                    nu3 nu3Var4 = (nu3) ym2Var4;
                    y4d.i(remoteViews, i15, "setProgressBackgroundTintList", ColorStateList.valueOf(rn3.Y(nu3Var4.a)), ColorStateList.valueOf(rn3.Y(nu3Var4.b)));
                } else {
                    Log.w("GlanceAppWidget", "Unexpected progress indicator background color: " + ym2Var4);
                }
            }
            h8e.l(xgiVar, remoteViews, wn4Var.a, t27VarC4);
            return;
        }
        if (!(on4Var instanceof qn4)) {
            if (!(on4Var instanceof yn4)) {
                fn2.f("Unknown element type ", on4Var.getClass().getCanonicalName());
                return;
            }
            ArrayList arrayList11 = ((yn4) on4Var).c;
            if (arrayList11.size() <= 1) {
                on4 on4Var4 = (on4) ql2.M0(arrayList11);
                if (on4Var4 != null) {
                    m0(remoteViews, xgiVar, on4Var4);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException(("Size boxes can only have at most one child " + arrayList11.size() + ". The normalization of the composition tree failed.").toString());
        }
        qn4 qn4Var = (qn4) on4Var;
        t27 t27VarC5 = rj7.c(remoteViews, xgiVar, vj7.C, qn4Var.a);
        int i16 = t27VarC5.a;
        remoteViews.setProgressBar(i16, 0, 0, true);
        if (Build.VERSION.SDK_INT >= 31) {
            ym2 ym2Var5 = qn4Var.b;
            if (ym2Var5 instanceof mf5) {
                y4d.h(remoteViews, i16, "setIndeterminateTintList", ColorStateList.valueOf(rn3.Y(((mf5) ym2Var5).a)));
            } else if (ym2Var5 instanceof cbd) {
                y4d.g(remoteViews, i16, "setIndeterminateTintList", ((cbd) ym2Var5).a);
            } else if (ym2Var5 instanceof nu3) {
                nu3 nu3Var5 = (nu3) ym2Var5;
                y4d.i(remoteViews, i16, "setIndeterminateTintList", ColorStateList.valueOf(rn3.Y(nu3Var5.a)), ColorStateList.valueOf(rn3.Y(nu3Var5.b)));
            } else {
                Log.w("GlanceAppWidget", "Unexpected progress indicator color: " + ym2Var5);
            }
        }
        h8e.l(xgiVar, remoteViews, qn4Var.a, t27VarC5);
    }

    public static final void n(final qh9 qh9Var, final List list, final List list2, final List list3, final boolean z, final boolean z2, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final et5 et5Var, sr9 sr9Var, final s1b s1bVar, final do7 do7Var, final wv0 wv0Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final sr9 sr9Var2;
        sr9 sr9Var3;
        uu5 uu5Var2;
        list.getClass();
        list2.getClass();
        list3.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        gt5Var4.getClass();
        gt5Var5.getClass();
        et5Var.getClass();
        uu5Var.k0(1805166842);
        int i4 = i | (uu5Var.i(qh9Var) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.g(list2) ? 256 : 128) | (uu5Var.g(list3) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.h(z2) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(gt5Var3) ? 67108864 : 33554432);
        if ((i2 & 6) == 0) {
            i3 = i2 | (uu5Var.i(gt5Var5) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        int i5 = i3 | 384 | (uu5Var.g(s1bVar) ? 2048 : 1024) | (uu5Var.g(do7Var) ? 16384 : 8192) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 131072 : 65536);
        byte b2 = 1;
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 74899) == 74898) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            Object[] objArr = new Object[0];
            boolean z3 = (i4 & 458752) == 131072;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z3 || objT == jy1Var) {
                objT = new n31(b2, z2);
                uu5Var.t0(objT);
            }
            sr9 sr9Var4 = sr9Var3;
            v76.g(do7Var, 5, objArr, (et5) objT, et5Var, uu5Var, ((i5 >> 12) & 14) | 48 | ((i5 << 9) & 57344), 0);
            sr9 sr9VarF = ttf.f(sr9Var4, 1.0f);
            boolean zI = uu5Var.i(qh9Var) | ((3670016 & i4) == 1048576) | ((29360128 & i4) == 8388608) | ((i5 & 458752) == 131072) | ((i4 & 112) == 32) | ((i4 & 896) == 256) | ((234881024 & i4) == 67108864) | ((i4 & 7168) == 2048) | ((i5 & 14) == 4) | ((i4 & 57344) == 16384);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                uu5Var2 = uu5Var;
                objT2 = new gt5() { // from class: tsd
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        List list4;
                        mn7 mn7Var = (mn7) obj;
                        mn7Var.getClass();
                        qh9 qh9Var2 = qh9Var;
                        String strV = qh9Var2 != null ? dbb.V(qh9Var2) : null;
                        byte b3 = 2;
                        gt5 gt5Var6 = gt5Var;
                        gt5 gt5Var7 = gt5Var2;
                        wv0 wv0Var2 = wv0Var;
                        if (qh9Var2 != null && strV != null) {
                            mn7.t0(mn7Var, strV, new cz2(42588316, true, new vsd((Object) qh9Var2, (Object) gt5Var6, (Object) gt5Var7, (Object) wv0Var2, (byte) 0)), 2);
                        }
                        List list5 = list;
                        if (strV != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : list5) {
                                if (!dbb.V((qh9) obj2).equals(strV)) {
                                    arrayList.add(obj2);
                                }
                            }
                            list4 = arrayList;
                        } else {
                            list4 = list5;
                        }
                        mn7Var.u0(list4.size(), new dbc(new pid((byte) 22), list4, (byte) 28), new sac(list4, (byte) 23), new cz2(802480018, true, new ov1(list4, gt5Var6, (Object) gt5Var7, (Object) wv0Var2, (byte) 22)));
                        pid pidVar = new pid((byte) 23);
                        List list6 = list2;
                        mn7Var.u0(list6.size(), new dbc(pidVar, list6, (byte) 29), new sac(list6, (byte) 24), new cz2(802480018, true, new lr7(list6, gt5Var3, gt5Var4, b3)));
                        pid pidVar2 = new pid((byte) 24);
                        List list7 = list3;
                        mn7Var.u0(list7.size(), new dbc(pidVar2, list7, (byte) 27), new sac(list7, (byte) 22), new cz2(802480018, true, new u21(list7, gt5Var5, (byte) 7)));
                        if (z) {
                            mn7.t0(mn7Var, null, wpa.R, 3);
                        }
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT2);
            } else {
                uu5Var2 = uu5Var;
            }
            gk7.b(sr9VarF, do7Var, s1bVar, null, null, null, false, null, null, (gt5) objT2, uu5Var2, ((i5 >> 9) & 112) | ((i5 >> 3) & 896), 0, 1016);
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, list2, list3, z, z2, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, et5Var, sr9Var2, s1bVar, do7Var, wv0Var, i, i2) { // from class: usd
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ sr9 E;
                public final /* synthetic */ s1b F;
                public final /* synthetic */ do7 G;
                public final /* synthetic */ wv0 H;
                public final /* synthetic */ byte I;
                public final /* synthetic */ List t;
                public final /* synthetic */ List u;
                public final /* synthetic */ List v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ gt5 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.I = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(805306369);
                    int iK2 = nal.K(this.I);
                    dbb.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final RemoteViews n0(xgi xgiVar, List list, int i) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((on4) it.next()) instanceof yn4)) {
                    on4 on4Var = (on4) ql2.k1(list);
                    b5d b5dVarA = rj7.a(xgiVar, on4Var.b(), i);
                    RemoteViews remoteViews = b5dVarA.a;
                    m0(remoteViews, xgi.a(xgiVar.b(b5dVarA.b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), 0L, 0, null, 65215), on4Var);
                    return remoteViews;
                }
            }
        }
        Object objK0 = ql2.K0(list);
        objK0.getClass();
        wtf wtfVar = ((yn4) objK0).e;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            on4 on4Var2 = (on4) it2.next();
            on4Var2.getClass();
            yn4 yn4Var = (yn4) on4Var2;
            long j = yn4Var.d;
            b5d b5dVarA2 = rj7.a(xgiVar, yn4Var.b(), i);
            RemoteViews remoteViews2 = b5dVarA2.a;
            m0(remoteViews2, xgi.a(xgiVar.b(b5dVarA2.b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), j, 0, null, 64703), on4Var2);
            arrayList.add(new k3b(new SizeF(ff4.b(j), ff4.a(j)), remoteViews2));
        }
        if (wtfVar instanceof vtf) {
            return (RemoteViews) ((k3b) ql2.k1(arrayList)).t;
        }
        if (!e77.i(wtfVar, utf.a)) {
            qp3.c();
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return zt.f(jk8.b0(arrayList));
        }
        if (arrayList.size() != 1 && arrayList.size() != 2) {
            ds.i("unsupported views size");
            return null;
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add((RemoteViews) ((k3b) obj).t);
        }
        int size2 = arrayList2.size();
        if (size2 == 1) {
            return (RemoteViews) arrayList2.get(0);
        }
        if (size2 == 2) {
            return new RemoteViews((RemoteViews) arrayList2.get(0), (RemoteViews) arrayList2.get(1));
        }
        ds.i("There must be between 1 and 2 views.");
        return null;
    }

    public static final void o(int i, uu5 uu5Var, String str) {
        uu5Var.k0(287515420);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            r4h.b(str, leg.J0(pr9.q, 0.0f, 20.0f, 0.0f, 8.0f, 5), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.i, uu5Var, (i2 & 14) | 1572912, 0, 131004);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 12);
        }
    }

    public static final RemoteViews o0(Context context, int i, c5d c5dVar, ch7 ch7Var, int i2, ComponentName componentName, w1 w1Var) {
        return n0(new xgi(context, i, context.getResources().getConfiguration().getLayoutDirection() == 1, ch7Var, -1, false, new AtomicInteger(-1), new t27(0, 0, 7, null), new AtomicBoolean(false), 9205357640488583168L, -1, false, null, componentName, w1Var), c5dVar.c, i2);
    }

    public static final void p(final long j, boolean z, uu5 uu5Var, final int i, final int i2) {
        uu5Var.k0(-95859029);
        byte b2 = 4;
        int i3 = (uu5Var.f(j) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                z = false;
            }
            sr9 sr9VarH = ttf.h(ttf.f(pr9.q, 1.0f), 24.0f);
            boolean z2 = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new c86(b2, j, z);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        final boolean z3 = z;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: tzc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dbb.p(j, z3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void p0(d8e d8eVar, int i, tpd tpdVar) {
        h4a h4aVar = new h4a(0, new d8e[16]);
        List listI = d8eVar.i(false, false);
        while (true) {
            h4aVar.e(h4aVar.u, listI);
            while (true) {
                int i2 = h4aVar.u;
                if (i2 == 0) {
                    return;
                }
                d8e d8eVar2 = (d8e) h4aVar.m(i2 - 1);
                boolean zN = jn4.N(d8eVar2);
                w7e w7eVar = d8eVar2.d;
                y3a y3aVar = w7eVar.q;
                if (!zN && !y3aVar.c(i8e.j)) {
                    gca gcaVarD = d8eVar2.d();
                    if (gcaVarD == null) {
                        throw lra.g("Expected semantics node to have a coordinator.");
                    }
                    w47 w47VarB0 = jn4.b0(i53.e(gcaVarD, true));
                    if (w47VarB0.a < w47VarB0.c && w47VarB0.b < w47VarB0.d) {
                        Object objG = w7eVar.q.g(u7e.e);
                        if (objG == null) {
                            objG = null;
                        }
                        ut5 ut5Var = (ut5) objG;
                        Object objG2 = y3aVar.g(i8e.x);
                        spd spdVar = (spd) (objG2 != null ? objG2 : null);
                        if (ut5Var == null || spdVar == null || ((Number) spdVar.b.b()).floatValue() <= 0.0f) {
                            listI = d8eVar2.i(false, false);
                        } else {
                            int i3 = 1 + i;
                            tpdVar.j(new vpd(d8eVar2, i3, w47VarB0, gcaVarD));
                            p0(d8eVar2, i3, tpdVar);
                        }
                    }
                }
            }
        }
    }

    public static final void q(oke okeVar, d17 d17Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1686775762);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(okeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(d17Var) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            Set set = fke.a;
            kn5 kn5Var = cki.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            leg.I(okeVar.c, new xj7(1.0f, false), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 54.0f, po5.z), null, 0, false, 0, 0, null, uu5Var2, 0, 1016);
            uu5Var2 = uu5Var;
            leg.I(okeVar.d, leg.J0(pr9Var, 18.0f, 0.0f, 0.0f, 0.0f, 14), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 60.0f, 64.0f, po5.A), null, 0, false, 1, 0, null, uu5Var2, 1572912, 952);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) okeVar, (Object) d17Var, i, (byte) 19);
        }
    }

    public static final List r(List list, t3c t3cVar, boolean z) {
        Comparator qc5Var;
        String str = t3cVar.c;
        if (!xcg.X0(str)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (xcg.K0(((q0a) obj).c, str, true)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        m9c m9cVar = t3cVar.a;
        i1g i1gVar = t3cVar.b;
        if (m9cVar == m9c.B) {
            list.getClass();
            List listB1 = ql2.B1(list);
            Collections.shuffle(listB1);
            return listB1;
        }
        switch (m9cVar.ordinal()) {
            case 0:
                qc5Var = new qc5((byte) 2, z);
                break;
            case 1:
                qc5Var = new mcc((byte) 20);
                break;
            case 2:
                qc5Var = new mcc((byte) 21);
                break;
            case 3:
                qc5Var = new mcc((byte) 22);
                break;
            case 4:
                qc5Var = new mcc((byte) 23);
                break;
            case 5:
                qc5Var = new mcc((byte) 24);
                break;
            case 6:
                qc5Var = new mcc((byte) 25);
                break;
            case 7:
                return list;
            case 8:
                qc5Var = new mcc((byte) 26);
                break;
            case 9:
                list.getClass();
                List listB2 = ql2.B1(list);
                Collections.shuffle(listB2);
                return listB2;
            default:
                qp3.c();
                return null;
        }
        if (i1gVar != i1g.q) {
            return ql2.n1(list, qc5Var);
        }
        Comparator comparatorReversed = qc5Var.reversed();
        comparatorReversed.getClass();
        return ql2.n1(list, comparatorReversed);
    }

    public static final List s(List list, t3c t3cVar, boolean z) {
        Comparator qc5Var;
        String str = t3cVar.c;
        if (!xcg.X0(str)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (xcg.K0(((m0f) obj).c, str, true)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        m9c m9cVar = t3cVar.a;
        i1g i1gVar = t3cVar.b;
        if (m9cVar == m9c.B) {
            list.getClass();
            List listB1 = ql2.B1(list);
            Collections.shuffle(listB1);
            return listB1;
        }
        switch (m9cVar.ordinal()) {
            case 0:
                qc5Var = new qc5((byte) 3, z);
                break;
            case 1:
                qc5Var = new mcc((byte) 12);
                break;
            case 2:
                qc5Var = new mcc((byte) 13);
                break;
            case 3:
                qc5Var = new mcc((byte) 14);
                break;
            case 4:
                qc5Var = new mcc((byte) 15);
                break;
            case 5:
                qc5Var = new mcc((byte) 16);
                break;
            case 6:
                qc5Var = new mcc((byte) 17);
                break;
            case 7:
                qc5Var = new mcc((byte) 18);
                break;
            case 8:
                qc5Var = new mcc((byte) 19);
                break;
            case 9:
                list.getClass();
                List listB2 = ql2.B1(list);
                Collections.shuffle(listB2);
                return listB2;
            default:
                qp3.c();
                return null;
        }
        if (i1gVar != i1g.q) {
            return ql2.n1(list, qc5Var);
        }
        Comparator comparatorReversed = qc5Var.reversed();
        comparatorReversed.getClass();
        return ql2.n1(list, comparatorReversed);
    }

    public static String t(xt1 xt1Var, xt1[] xt1VarArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int iD = xt1Var.d();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = (i5 + iD) / 2;
            while (i6 > -1 && xt1Var.i(i6) != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (xt1Var.i(i2) == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte bI = xt1VarArr[i10].i(i11);
                    byte[] bArr = mhk.a;
                    int i13 = bI & 255;
                    z = z2;
                    i3 = i13;
                }
                byte bI2 = xt1Var.i(i7 + i12);
                byte[] bArr2 = mhk.a;
                i4 = i3 - (bI2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (xt1VarArr[i10].d() != i11) {
                    z2 = z;
                } else {
                    if (i10 == xt1VarArr.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int iD2 = xt1VarArr[i10].d() - i11;
                    int length = xt1VarArr.length;
                    for (int i15 = i10 + 1; i15 < length; i15++) {
                        iD2 += xt1VarArr[i15].d();
                    }
                    if (iD2 >= i14) {
                        if (iD2 <= i14) {
                            return xt1Var.o(i7, i9 + i7).n(g52.a);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            iD = i6;
        }
        return null;
    }

    public static final mob u(v66 v66Var) {
        v66Var.getClass();
        pl3 pl3VarD = pp6.d(v66Var);
        JSONObject jSONObjectOptJSONObject = v66Var.a().optJSONObject("purchased_products");
        LinkedHashMap linkedHashMap = null;
        if (jSONObjectOptJSONObject != null) {
            Map mapQ0 = v7h.q0(jSONObjectOptJSONObject, false);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(mapQ0.size()));
            for (Map.Entry entry : mapQ0.entrySet()) {
                Object key = entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                if (!jSONObject.has("should_consume")) {
                    jSONObject = null;
                }
                linkedHashMap2.put(key, new lob(jSONObject != null ? Boolean.valueOf(jSONObject.optBoolean("should_consume")) : null));
            }
            linkedHashMap = linkedHashMap2;
        }
        return new mob(pl3VarD, linkedHashMap, v66Var.a());
    }

    public static final long v(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return kg5.a(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    public static g76 w(Handler handler) {
        return new g76(handler, (byte) 1);
    }

    public static xjd x(Intent intent, String str, Parcelable.Creator creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        ual.p(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
        parcelObtain.setDataPosition(0);
        xjd xjdVar = (xjd) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return xjdVar;
    }

    public static final Long y(String str) {
        o37 o37VarE;
        gu3 gu3Var = gu3.a;
        if (gu3.s(str) || (o37VarE = gu3.E(str)) == null) {
            return null;
        }
        return Long.valueOf(o37VarE.e());
    }

    public static final boolean z(int i, int i2) {
        return i == i2;
    }
}
