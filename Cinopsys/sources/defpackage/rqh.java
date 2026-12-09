package defpackage;

import android.content.Context;
import android.icu.text.CompactDecimalFormat;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rqh {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;

    public static final jw6 A() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.WorkspacePremium", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(9.68f, 13.69f, 12.0f, 11.93f);
        q6bVarE.i(2.31f, 1.76f);
        q6bVarE.i(-0.88f, -2.85f);
        q6bVarE.h(15.75f, 9.0f);
        q6bVarE.g(-2.84f);
        q6bVarE.h(12.0f, 6.19f);
        q6bVarE.h(11.09f, 9.0f);
        q6bVarE.f(8.25f);
        bvc.t(q6bVarE, 2.31f, 1.84f, 9.68f, 13.69f);
        q6bVarE.j(20.0f, 10.0f);
        q6bVarE.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        q6bVarE.m(-8.0f, 3.58f, -8.0f, 8.0f);
        q6bVarE.e(0.0f, 2.03f, 0.76f, 3.87f, 2.0f, 5.28f);
        q6bVarE.n(23.0f);
        q6bVarE.i(6.0f, -2.0f);
        q6bVarE.i(6.0f, 2.0f);
        q6bVarE.o(-7.72f);
        q6bVarE.d(19.24f, 13.87f, 20.0f, 12.03f, 20.0f, 10.0f);
        q6bVarE.c();
        q6bVarE.j(12.0f, 4.0f);
        q6bVarE.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        q6bVarE.m(-2.69f, 6.0f, -6.0f, 6.0f);
        q6bVarE.m(-6.0f, -2.69f, -6.0f, -6.0f);
        q6bVarE.l(8.69f, 4.0f, 12.0f, 4.0f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final Integer B(pb7 pb7Var, String str) {
        Object obj = pb7Var.get(str);
        zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
        if (zb7Var != null) {
            return xa7.f(zb7Var);
        }
        return null;
    }

    public static final Long C(pb7 pb7Var) {
        Object obj = pb7Var.get("id");
        zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
        if (zb7Var != null) {
            try {
                return Long.valueOf(xa7.i(zb7Var));
            } catch (ua7 unused) {
            }
        }
        return null;
    }

    public static long D(int i, int i2, int i3, int i4) {
        return ((long) (i & 32767)) | (((long) (i2 & 32767)) << 15) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    public static jzi F(bjd bjdVar) {
        jjd jjdVarF0 = bjdVar.f0("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = 'show_genre_concat'");
        try {
            jzi jziVar = jjdVarF0.Z() ? new jzi(jjdVarF0.L(0), jjdVarF0.L(1)) : new jzi("show_genre_concat", null);
            bv3.l(jjdVarF0, null);
            return jziVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static void G(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final String H(xni xniVar, uu5 uu5Var) {
        int i;
        int i2;
        xniVar.getClass();
        if (xniVar.equals(fni.a)) {
            i = R.string.error_failed_add_watchlist;
            i2 = -1170215152;
        } else if (xniVar.equals(qni.a)) {
            i = R.string.error_failed_remove_watchlist;
            i2 = -1170212301;
        } else if (xniVar.equals(lni.a)) {
            i = R.string.error_failed_mark_watched;
            i2 = -1170209489;
        } else if (xniVar.equals(oni.a)) {
            i = R.string.error_failed_remove_history;
            i2 = -1170206735;
        } else if (xniVar.equals(vni.a)) {
            i = R.string.error_failed_submit_rating;
            i2 = -1170203952;
        } else if (xniVar.equals(pni.a)) {
            i = R.string.error_failed_remove_rating;
            i2 = -1170201200;
        } else if (xniVar.equals(kni.a)) {
            i = R.string.error_failed_mark_rewatch;
            i2 = -1170198481;
        } else if (xniVar.equals(wni.a)) {
            i = R.string.rewatch_same_minute;
            i2 = -1170195799;
        } else if (xniVar.equals(dni.a)) {
            i = R.string.error_failed_add_collection;
            i2 = -1170193231;
        } else if (xniVar.equals(mni.a)) {
            i = R.string.error_failed_remove_collection;
            i2 = -1170190316;
        } else if (xniVar.equals(eni.a)) {
            i = R.string.error_failed_add_favourite;
            i2 = -1170187440;
        } else if (xniVar.equals(nni.a)) {
            i = R.string.error_failed_remove_favourite;
            i2 = -1170184589;
        } else if (xniVar.equals(jni.a)) {
            i = R.string.error_failed_drop_show;
            i2 = -1170181876;
        } else if (xniVar.equals(hni.a)) {
            i = R.string.error_failed_drop_movie;
            i2 = -1170179347;
        } else if (xniVar.equals(ini.a)) {
            i = R.string.error_failed_drop_season;
            i2 = -1170176754;
        } else if (xniVar.equals(tni.a)) {
            i = R.string.error_failed_restore_show;
            i2 = -1170174097;
        } else if (xniVar.equals(rni.a)) {
            i = R.string.error_failed_restore_movie;
            i2 = -1170171376;
        } else if (xniVar.equals(sni.a)) {
            i = R.string.error_failed_restore_season;
            i2 = -1170168591;
        } else if (xniVar.equals(uni.a)) {
            i = R.string.error_failed_save_note;
            i2 = -1170165940;
        } else {
            if (!xniVar.equals(gni.a)) {
                throw q8k.g(-1170215022, uu5Var, false);
            }
            i = R.string.error_failed_delete_note;
            i2 = -1170163378;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final ArrayList I(List list) {
        if (list == null) {
            list = mp4.q;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((h3i) obj).b.a))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            h3i h3iVar = (h3i) obj2;
            String strValueOf = String.valueOf(h3iVar.b.a);
            String str = h3iVar.a;
            k3i k3iVar = h3iVar.l;
            arrayList2.add(new i85(strValueOf, str, k3iVar != null ? k3iVar.b() : null));
        }
        return arrayList2;
    }

    public static final List J(wa7 wa7Var) {
        s6k s6kVar;
        Integer num;
        String strE;
        pb7 pb7Var = wa7Var instanceof pb7 ? (pb7) wa7Var : null;
        mp4 mp4Var = mp4.q;
        if (pb7Var == null) {
            return mp4Var;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : pb7Var.q.entrySet()) {
            String str = (String) entry.getKey();
            wa7 wa7Var2 = (wa7) entry.getValue();
            Iterable<wa7> iterable = wa7Var2 instanceof ja7 ? (ja7) wa7Var2 : null;
            if (iterable == null) {
                iterable = mp4Var;
            }
            ArrayList arrayList2 = new ArrayList();
            for (wa7 wa7Var3 : iterable) {
                pb7 pb7Var2 = wa7Var3 instanceof pb7 ? (pb7) wa7Var3 : null;
                if (pb7Var2 != null) {
                    pb7 pb7Var3 = pb7Var2;
                    Long lC = C(pb7Var3);
                    Object obj = pb7Var3.get("show");
                    pb7 pb7Var4 = obj instanceof pb7 ? (pb7) obj : null;
                    Long lC2 = pb7Var4 != null ? C(pb7Var4) : null;
                    Integer numB = B(pb7Var3, "season");
                    if (numB == null) {
                        numB = B(pb7Var3, "season_number");
                    }
                    Integer numB2 = B(pb7Var3, "number");
                    Object obj2 = pb7Var3.get("error");
                    zb7 zb7Var = obj2 instanceof zb7 ? (zb7) obj2 : null;
                    if (zb7Var != null) {
                        strE = xa7.e(zb7Var);
                        num = numB2;
                    } else {
                        num = numB2;
                        strE = null;
                    }
                    s6kVar = new s6k(str, lC, lC2, numB, num, strE);
                } else {
                    s6kVar = null;
                }
                if (s6kVar != null) {
                    arrayList2.add(s6kVar);
                }
            }
            vl2.x0(arrayList, arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x010d -> B:52:0x0114). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object K(java.lang.String r17, defpackage.ut5 r18, defpackage.vt5 r19, defpackage.la3 r20) throws defpackage.dhj, defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rqh.K(java.lang.String, ut5, vt5, la3):java.lang.Object");
    }

    public static int L(int i, int i2) {
        if (i2 < 0) {
            ds.i("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public static void N(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static Object P(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        ds.r(tb2.q(tb2.t("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    public static final void a(String str, euh euhVar, boolean z, boolean z2, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        boolean z3;
        uu5Var.k0(1653599496);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(euhVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            cz2 cz2VarN = ul8.N(317114303, new ag(str, z2, et5Var, euhVar, e4aVar, (e4a) objT2), uu5Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (z) {
                uu5Var.i0(279202751);
                z3 = true;
                s6e.l(true, ttf.f(pr9.q, 1.0f), str, true, cz2VarN, uu5Var, ((i2 << 6) & 896) | 27702, 0);
                uu5Var.r(false);
            } else {
                z3 = true;
                bvc.r(uu5Var, 279456734, 6, cz2VarN, uu5Var);
                uu5Var.r(false);
            }
            uu5Var.r(z3);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(str, euhVar, z, z2, et5Var, sr9Var, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0128  */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x0198  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    public static final void b(qti qtiVar, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        jw6 jw6VarG;
        eq2 eq2Var;
        String strValueOf;
        uu5Var.k0(-484696142);
        int i2 = (uu5Var.g(qtiVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(ttf.p(pr9Var, 28.0f), khd.a);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarQ = ayc.q(v76.w(sr9VarG, ((pl8) uu5Var.k(zk4Var)).a.r, qt.e), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            String str = qtiVar.j;
            if (e77.i(str, "list")) {
                uu5Var.i0(-684618733);
                rs6.a(k2a.E(), null, ttf.p(pr9Var, 18.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 48, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else if (qtiVar.n != null) {
                uu5Var.i0(251945547);
                long j = qtiVar.k;
                switch (str) {
                    case "episode":
                    case "season":
                        wh9 wh9Var = wh9.u;
                        Long l = qtiVar.p;
                        if (l != null) {
                            strValueOf = String.valueOf(l.longValue());
                        } else {
                            strValueOf = null;
                        }
                        eq2Var = new eq2(wh9Var, strValueOf);
                        break;
                    case "show":
                        eq2Var = new eq2(wh9.u, String.valueOf(j));
                        break;
                    case "movie":
                        eq2Var = new eq2(wh9.t, String.valueOf(j));
                        break;
                    default:
                        eq2Var = null;
                        break;
                }
                uu5Var2 = uu5Var;
                qgl.a(e77.R(eq2Var != null ? eq2Var.a : null, qtiVar.o, qtiVar.n, eq2Var != null ? eq2Var.b : null, uu5Var, 0), null, yn1.a.b(pr9Var), s73.a, uu5Var2, 1572912, 1976);
                uu5Var2.r(false);
            } else {
                uu5Var.i0(-684601542);
                switch (str) {
                    case "episode":
                    case "season":
                    case "show":
                        jw6VarG = z();
                        break;
                    case "movie":
                        jw6VarG = wj7.G();
                        break;
                    default:
                        jw6VarG = wj7.G();
                        break;
                }
                rs6.a(jw6VarG, null, ttf.p(pr9Var, 18.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 48, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(qtiVar, et5Var, i, (byte) 7);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    public static final void c(qti qtiVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Object obj;
        uu5Var.k0(1571937276);
        int i2 = i | (uu5Var.g(qtiVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String strM = qtiVar.l;
            if (strM == null) {
                strM = cg5.l(uu5Var, -1196760766, R.string.unknown_title, uu5Var, false);
            } else {
                uu5Var.i0(-1196761417);
                uu5Var.r(false);
            }
            String str = qtiVar.j;
            Integer num = qtiVar.r;
            String strX = null;
            switch (str) {
                case "episode":
                    uu5Var.i0(-436543417);
                    Integer num2 = qtiVar.s;
                    String str2 = qtiVar.t;
                    if (num != null && num2 != null) {
                        strX = lt4.x(num.intValue(), num2.intValue());
                    }
                    if (strX == null) {
                        uu5Var.i0(817218113);
                        uu5Var.r(false);
                        strX = str2;
                    } else if (str2 != null) {
                        uu5Var.i0(817214265);
                        String strE0 = ual.e0(R.string.episode_code_with_title, new Object[]{strX, str2}, uu5Var);
                        uu5Var.r(false);
                        strX = strE0;
                    } else {
                        uu5Var.i0(817217305);
                        uu5Var.r(false);
                    }
                    uu5Var.r(false);
                    break;
                case "season":
                    uu5Var.i0(-435975466);
                    if (num == null) {
                        uu5Var.i0(-435975467);
                    } else {
                        uu5Var.i0(-435975466);
                        strX = ez1.T(num.intValue(), uu5Var);
                    }
                    uu5Var.r(false);
                    uu5Var.r(false);
                    break;
                case "list":
                    strX = cg5.l(uu5Var, 817223160, R.string.list_short, uu5Var, false);
                    break;
                case "show":
                case "movie":
                    uu5Var.i0(-435911389);
                    uu5Var.r(false);
                    Integer num3 = qtiVar.m;
                    if (num3 != null) {
                        strX = String.valueOf(num3.intValue());
                    }
                    break;
                default:
                    uu5Var.i0(-435839160);
                    uu5Var.r(false);
                    break;
            }
            if (strX != null) {
                strM = cg5.m(strM, " · ", strX);
            }
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            po5 po5Var = po5.y;
            long j = ((pl8) uu5Var.k(zk4Var)).a.s;
            pr9 pr9Var = pr9.q;
            r4h.b(strM, ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, null, null, et5Var, 15), j, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            obj = pr9Var;
        } else {
            uu5Var.b0();
            obj = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) qtiVar, et5Var, obj, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x0221  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    public static final void d(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z, boolean z2) {
        boolean z3;
        et5 et5Var2;
        uu5 uu5Var2;
        f0d f0dVarW;
        kti ktiVar;
        boolean z4;
        long j;
        zm1 zm1VarX;
        l76 l76Var;
        String strD0;
        pr9 pr9Var;
        byte b2;
        Object obj;
        sr9 sr9VarB;
        sr9 sr9VarQ;
        boolean zI;
        Object objT;
        ?? r4;
        Object objT2;
        boolean zG;
        Object objT3;
        boolean z5;
        boolean z6;
        Object objT4;
        int i3;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-454109074);
        int i4 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var3.e(i) ? 32 : 16) | (uu5Var3.h(z2) ? 256 : 128) | (uu5Var3.i(et5Var) ? 2048 : 1024);
        if (uu5Var3.Y(i4 & 1, (i4 & 1171) != 1170)) {
            if (!z) {
                if (i <= 0) {
                    f0dVarW = uu5Var3.w();
                    if (f0dVarW == null) {
                        return;
                    } else {
                        ktiVar = new kti(z, i, z2, et5Var, i2, (byte) 0);
                    }
                } else {
                    z3 = z2;
                    et5Var2 = et5Var;
                }
                f0dVarW.d = ktiVar;
            }
            z3 = z2;
            et5Var2 = et5Var;
            if (z3) {
                z4 = true;
            }
            if (z4) {
                uu5Var3.i0(1687855037);
                j = ((hc2) uu5Var3.k(p6h.g)).i;
            } else {
                uu5Var3.i0(1687856542);
                j = ((pl8) uu5Var3.k(sl8.a)).a.s;
            }
            uu5Var3.r(false);
            zz zzVarA = lsf.a(j, ayc.o0(150, 0, null, 6), "likeTint", uu5Var, 384, 8);
            zm1VarX = qgl.X(new tm1(14, 1.05f), uu5Var, 0);
            l76Var = (l76) uu5Var.k(x13.h);
            if (z) {
                uu5Var.i0(1687868141);
                if (z3) {
                    i3 = R.string.unlike;
                } else {
                    i3 = R.string.like;
                }
                strD0 = ual.d0(i3, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(784371439);
                uu5Var.r(false);
                strD0 = null;
            }
            jhd jhdVarB = khd.b(100.0f);
            pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(pr9Var, jhdVarB);
            b2 = 5;
            obj = a13.a;
            if (z) {
                uu5Var.i0(784536608);
                boolean zI2 = uu5Var.i(zm1VarX);
                if ((i4 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zI2 | z5;
                objT4 = uu5Var.T();
                if (z6 || objT4 == obj) {
                    objT4 = new uch(zm1VarX, et5Var2, b2);
                    uu5Var.t0(objT4);
                }
                sr9VarQ = ayc.q(pr9Var, false, null, null, qgl.p0(l76Var, z3, (et5) objT4), 15);
                sr9VarB = pr9Var;
                uu5Var.r(false);
            } else {
                sr9VarB = pr9Var;
                uu5Var.i0(784809284);
                uu5Var.r(false);
                sr9VarQ = sr9VarB;
            }
            sr9 sr9VarG0 = leg.G0(sr9VarG.K(sr9VarQ), 6.0f, 4.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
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
            Boolean boolValueOf = Boolean.valueOf(z4);
            zI = uu5Var.i(zm1VarX);
            objT = uu5Var.T();
            if (zI || objT == obj) {
                objT = new pdi(zm1VarX, (byte) 5);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9VarB, (gt5) objT);
            if (strD0 != null) {
                uu5Var.i0(479150464);
                zG = uu5Var.g(strD0);
                objT3 = uu5Var.T();
                if (zG || objT3 == obj) {
                    objT3 = new i9i(strD0, (byte) 22);
                    uu5Var.t0(objT3);
                }
                r4 = 0;
                sr9VarB = a8e.b(sr9VarB, false, (gt5) objT3);
            } else {
                r4 = 0;
                uu5Var.i0(479152090);
            }
            uu5Var.r(r4);
            v76.d(boolValueOf, sr9VarZ.K(sr9VarB), ayc.o0(150, r4, null, 6), "likeIcon", ul8.N(1766050385, new c20(zzVarA, (byte) 2), uu5Var), uu5Var, 27648, 0);
            Integer numValueOf = Integer.valueOf(i);
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new w4i((byte) 19);
                uu5Var.t0(objT2);
            }
            rn3.b(numValueOf, null, (gt5) objT2, null, "likeCount", null, ul8.N(-1216504036, new jz7(zzVarA, (byte) 2), uu5Var), uu5Var, ((i4 >> 3) & 14) | 1597824, 42);
            uu5 uu5Var4 = uu5Var;
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
            z4 = false;
            if (z4) {
                uu5Var3.i0(1687855037);
                j = ((hc2) uu5Var3.k(p6h.g)).i;
            } else {
                uu5Var3.i0(1687856542);
                j = ((pl8) uu5Var3.k(sl8.a)).a.s;
            }
            uu5Var3.r(false);
            zz zzVarA2 = lsf.a(j, ayc.o0(150, 0, null, 6), "likeTint", uu5Var, 384, 8);
            zm1VarX = qgl.X(new tm1(14, 1.05f), uu5Var, 0);
            l76Var = (l76) uu5Var.k(x13.h);
            if (z) {
                uu5Var.i0(1687868141);
                if (z3) {
                    i3 = R.string.unlike;
                } else {
                    i3 = R.string.like;
                }
                strD0 = ual.d0(i3, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(784371439);
                uu5Var.r(false);
                strD0 = null;
            }
            jhd jhdVarB2 = khd.b(100.0f);
            pr9Var = pr9.q;
            sr9 sr9VarG2 = dtk.g(pr9Var, jhdVarB2);
            b2 = 5;
            obj = a13.a;
            if (z) {
                uu5Var.i0(784536608);
                boolean zI3 = uu5Var.i(zm1VarX);
                if ((i4 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zI3 | z5;
                objT4 = uu5Var.T();
                if (z6) {
                    objT4 = new uch(zm1VarX, et5Var2, b2);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new uch(zm1VarX, et5Var2, b2);
                    uu5Var.t0(objT4);
                }
                sr9VarQ = ayc.q(pr9Var, false, null, null, qgl.p0(l76Var, z3, (et5) objT4), 15);
                sr9VarB = pr9Var;
                uu5Var.r(false);
            } else {
                sr9VarB = pr9Var;
                uu5Var.i0(784809284);
                uu5Var.r(false);
                sr9VarQ = sr9VarB;
            }
            sr9 sr9VarG1 = leg.G0(sr9VarG2.K(sr9VarQ), 6.0f, 4.0f);
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG1);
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
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            zI = uu5Var.i(zm1VarX);
            objT = uu5Var.T();
            if (zI) {
                objT = new pdi(zm1VarX, (byte) 5);
                uu5Var.t0(objT);
            } else {
                objT = new pdi(zm1VarX, (byte) 5);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ2 = ick.Z(sr9VarB, (gt5) objT);
            if (strD0 != null) {
                uu5Var.i0(479150464);
                zG = uu5Var.g(strD0);
                objT3 = uu5Var.T();
                if (zG) {
                    objT3 = new i9i(strD0, (byte) 22);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new i9i(strD0, (byte) 22);
                    uu5Var.t0(objT3);
                }
                r4 = 0;
                sr9VarB = a8e.b(sr9VarB, false, (gt5) objT3);
            } else {
                r4 = 0;
                uu5Var.i0(479152090);
            }
            uu5Var.r(r4);
            v76.d(boolValueOf2, sr9VarZ2.K(sr9VarB), ayc.o0(150, r4, null, 6), "likeIcon", ul8.N(1766050385, new c20(zzVarA2, (byte) 2), uu5Var), uu5Var, 27648, 0);
            Integer numValueOf2 = Integer.valueOf(i);
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new w4i((byte) 19);
                uu5Var.t0(objT2);
            }
            rn3.b(numValueOf2, null, (gt5) objT2, null, "likeCount", null, ul8.N(-1216504036, new jz7(zzVarA2, (byte) 2), uu5Var), uu5Var, ((i4 >> 3) & 14) | 1597824, 42);
            uu5 uu5Var5 = uu5Var;
            uu5Var5.r(true);
            uu5Var2 = uu5Var5;
        } else {
            z3 = z2;
            et5Var2 = et5Var;
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            ktiVar = new kti(z, i, z3, et5Var2, i2, (byte) 1);
            f0dVarW.d = ktiVar;
        }
    }

    public static final void e(final jw6 jw6Var, final String str, final long j, final String str2, String str3, et5 et5Var, uu5 uu5Var, final int i, final int i2) {
        String str4;
        String str5;
        int i3;
        et5 et5Var2;
        int i4;
        final et5 et5Var3;
        sr9 sr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1120879272);
        int i5 = (uu5Var2.g(jw6Var) ? 4 : 2) | i | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128);
        if ((i & 3072) == 0) {
            str4 = str2;
            i5 |= uu5Var2.g(str4) ? 2048 : 1024;
        } else {
            str4 = str2;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            str5 = str3;
        } else {
            str5 = str3;
            i3 = i5 | (uu5Var2.g(str5) ? 16384 : 8192);
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i4 = i3 | 196608;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i4 = i3 | (uu5Var2.i(et5Var2) ? 131072 : 65536);
        }
        int i8 = i4;
        if (uu5Var2.Y(i8 & 1, (74899 & i8) != 74898)) {
            String str6 = i6 != 0 ? null : str5;
            et5 et5Var4 = i7 != 0 ? null : et5Var2;
            jhd jhdVarB = khd.b(100.0f);
            sr9 sr9VarQ = pr9.q;
            sr9 sr9VarG = dtk.g(sr9VarQ, jhdVarB);
            if (et5Var4 != null) {
                sr9VarQ = ayc.q(sr9VarQ, false, str6, null, et5Var4, 13);
                sr9Var = sr9VarQ;
            } else {
                sr9Var = sr9VarQ;
            }
            String str7 = str6;
            et5 et5Var5 = et5Var4;
            sr9 sr9VarG0 = leg.G0(sr9VarG.K(sr9VarQ), 6.0f, 4.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            rs6.a(jw6Var, str4, ttf.p(sr9Var, 14.0f), j, uu5Var2, (i8 & 14) | ((i8 >> 6) & 112) | ((i8 << 3) & 7168), 0);
            if (str != null) {
                uu5Var2.i0(-1460575934);
                r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, ((i8 >> 3) & 14) | (i8 & 896), 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1460492978);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            str5 = str7;
            et5Var3 = et5Var5;
        } else {
            uu5Var2.b0();
            et5Var3 = et5Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final String str8 = str5;
            f0dVarW.d = new ut5() { // from class: nti
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rqh.e(jw6Var, str, j, str2, str8, et5Var3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(final String str, final int i, final boolean z, final boolean z2, final et5 et5Var, final boolean z3, final boolean z4, final int i2, final et5 et5Var2, final boolean z5, final Integer num, final String str2, final long j, final String str3, uu5 uu5Var, final int i3) {
        boolean z6;
        boolean z7;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1285263816);
        int i4 = i3 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.h(z2) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192) | (uu5Var2.h(z3) ? 131072 : 65536) | (uu5Var2.h(z4) ? 1048576 : 524288) | (uu5Var2.e(i2) ? 8388608 : 4194304) | (uu5Var2.i(et5Var2) ? 67108864 : 33554432) | (uu5Var2.h(z5) ? 536870912 : 268435456);
        int i5 = (uu5Var2.g(num) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128) | (uu5Var2.g(str3) ? 2048 : 1024);
        if (uu5Var2.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            boolean z8 = (i4 & 14) == 4;
            Object objT = uu5Var2.T();
            if (z8 || objT == a13.a) {
                gu3 gu3Var = gu3.a;
                objT = gu3.n(str);
                uu5Var2.t0(objT);
            }
            String str4 = (String) objT;
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            if (str4 != null) {
                uu5Var2.i0(1935843461);
                zk4 zk4Var = sl8.a;
                r4h.b(str4, new xj7(1.0f, false), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var2, 0, 24960, 110584);
                ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1936321078);
                uu5Var2.r(false);
            }
            int i6 = i4 >> 3;
            d(i, (i6 & 7168) | ((i4 >> 6) & 14) | (i4 & 112) | (i6 & 896), et5Var, uu5Var2, z, z2);
            h(i2, (i4 >> 15) & 8190, et5Var2, uu5Var, z3, z4);
            if (z5) {
                uu5Var.i0(1936686258);
                jw6 jw6VarB = n7b.c;
                if (jw6VarB != null) {
                    z7 = false;
                } else {
                    iw6 iw6Var = new iw6("Filled.RateReview", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVarE = cg5.e(20.0f, 2.0f, 4.0f, 2.0f);
                    q6bVarE.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                    q6bVarE.h(2.0f, 22.0f);
                    q6bVarE.i(4.0f, -4.0f);
                    q6bVarE.g(14.0f);
                    q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarE.h(22.0f, 4.0f);
                    q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVarE.c();
                    q6bVarE.j(6.0f, 14.0f);
                    q6bVarE.o(-2.47f);
                    q6bVarE.i(6.88f, -6.88f);
                    q6bVarE.e(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0.0f);
                    q6bVarE.i(1.77f, 1.77f);
                    q6bVarE.e(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
                    cg5.x(q6bVarE, 8.47f, 14.0f, 6.0f, 14.0f);
                    q6bVarE.j(18.0f, 14.0f);
                    q6bVarE.g(-7.5f);
                    q6bVarE.i(2.0f, -2.0f);
                    ee6.o(q6bVarE, 18.0f, 12.0f, 2.0f);
                    z7 = false;
                    iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    n7b.c = jw6VarB;
                }
                z6 = true;
                e(jw6VarB, num != null ? String.valueOf(num.intValue()) : null, ((pl8) uu5Var.k(sl8.a)).a.a, ual.d0(R.string.comment_option_review, uu5Var), null, null, uu5Var, 0, 48);
                uu5Var.r(z7);
            } else {
                z6 = true;
                uu5Var.i0(1936966870);
                uu5Var.r(false);
            }
            nsh.b(str2, str3, null, Long.valueOf(j), 14.0f, 0.6f, uu5Var, ((i5 >> 3) & 14) | 196608 | ((i5 >> 6) & 112) | ((i5 << 3) & 7168), 4);
            uu5Var2 = uu5Var;
            uu5Var2.r(z6);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, i, z, z2, et5Var, z3, z4, i2, et5Var2, z5, num, str2, j, str3, i3) { // from class: mti
                public final /* synthetic */ et5 A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ Integer C;
                public final /* synthetic */ String D;
                public final /* synthetic */ long E;
                public final /* synthetic */ String F;
                public final /* synthetic */ String q;
                public final /* synthetic */ int t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ int z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    rqh.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void g(lq2 lq2Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(606370329);
        int i2 = i | (uu5Var2.i(lq2Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarW = lyb.w(ttf.f(sr9Var, 1.0f), y67.q);
            ce0 ce0Var = jn4.a;
            qg1 qg1Var = xe8.D;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            pr9 pr9Var = pr9.q;
            tn1.a(0, uu5Var2, v76.w(ttf.c(ttf.t(pr9Var, 2.0f), 1.0f), wl2.c(0.25f, ((pl8) uu5Var2.k(sl8.a)).a.A), qt.e));
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 12.0f, 0.0f, 0.0f, 0.0f, 14);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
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
            boolean z2 = lq2Var.a;
            mx6<yth> mx6Var = lq2Var.b;
            if (z2) {
                uu5Var2.i0(1601508630);
                sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 4.0f, 1);
                xhd xhdVarA2 = uhd.a(jn4.e, qg1Var, uu5Var2, 6);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                r4c.a(ttf.p(pr9Var, 16.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var2, 390, 58);
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else if (lq2Var.c) {
                uu5Var2.i0(1601885280);
                boolean z3 = (i2 & 112) == 32;
                Object objT = uu5Var2.T();
                if (z3 || objT == a13.a) {
                    objT = new c4c(et5Var, (byte) 17);
                    uu5Var2.t0(objT);
                }
                rpe.y((et5) objT, null, false, null, null, null, pyk.h0, uu5Var, 805306368, 510);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else if (mx6Var != null) {
                uu5Var2.i0(1602106186);
                for (yth ythVar : mx6Var) {
                    uu5Var2.f0(982327406, Long.valueOf(ythVar.a));
                    i(ythVar, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1602247887);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) lq2Var, et5Var, (Object) sr9Var, i, (byte) 16);
        }
    }

    public static final void h(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z, boolean z2) {
        long j;
        uu5Var.k0(-904047303);
        byte b2 = 16;
        int i3 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (!uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.b0();
        } else if (z) {
            uu5Var.i0(1266900815);
            jw6 jw6VarO = sy1.O();
            String strD = x7g.d(i);
            if (z2) {
                uu5Var.i0(1267056776);
                j = ((pl8) uu5Var.k(sl8.a)).a.a;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1267127487);
                j = ((pl8) uu5Var.k(sl8.a)).a.s;
                uu5Var.r(false);
            }
            String strD0 = ual.d0(z2 ? R.string.hide_replies : R.string.show_replies, uu5Var);
            boolean z3 = (i3 & 7168) == 2048;
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new c4c(et5Var, b2);
                uu5Var.t0(objT);
            }
            e(jw6VarO, strD, j, null, strD0, (et5) objT, uu5Var, 3072, 0);
            uu5Var.r(false);
        } else {
            uu5Var.i0(1267417833);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kti(z, z2, i, et5Var, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r47v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v10, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v5, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v7, types: [uu5] */
    public static final void i(yth ythVar, uu5 uu5Var, int i) {
        yth ythVar2;
        ?? r6;
        ?? r15;
        zk4 zk4Var;
        ?? r7;
        ?? r0;
        boolean z;
        ?? r8;
        ?? r9 = uu5Var;
        r9.k0(19920082);
        int i2 = i | (r9.i(ythVar) ? 4 : 2);
        if (r9.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, r9, 0);
            int iHashCode = Long.hashCode(r9.U);
            scb scbVarM = r9.m();
            sr9 sr9VarF0 = v7h.f0(r9, sr9VarF);
            u03.d.getClass();
            r9.m0();
            boolean z2 = r9.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                r9.l(za7Var);
            } else {
                r9.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, r9, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, r9, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, r9, numValueOf);
            tl8.K(r9);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, r9, sr9VarF0);
            oei oeiVar = ythVar.m;
            String str = ythVar.b;
            int i3 = ythVar.i;
            long j = ythVar.a;
            String strL = oeiVar != null ? oeiVar.a : null;
            if (strL == null) {
                strL = cg5.l(r9, -1249089590, R.string.anonymous, r9, false);
            } else {
                r9.i0(-1249090334);
                r9.r(false);
            }
            zk4 zk4Var2 = sl8.a;
            r4h.b(strL, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) r9.k(zk4Var2)).b.n, uu5Var, 1572864, 0, 131006);
            ayc.k(uu5Var, ttf.h(pr9Var, 2.0f));
            if (xcg.X0(str)) {
                r15 = 0;
                ythVar2 = ythVar;
                zk4Var = zk4Var2;
                uu5Var.i0(-66623302);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-66840488);
                String strC = op2.c(Long.valueOf(j), str, uu5Var);
                ythVar2 = ythVar;
                zk4Var = zk4Var2;
                r15 = 0;
                k(strC, ythVar2.c, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0);
                uu5Var.r(false);
            }
            euh euhVar = ythVar2.n;
            if (euhVar == null) {
                uu5Var.i0(-66595403);
                uu5Var.r(r15);
                r7 = uu5Var;
            } else {
                uu5Var.i0(-66595402);
                ?? r10 = uu5Var;
                hz1.i(euhVar, ythVar2.c, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 180.0f, 150.0f, r10, 28032, 0);
                r10.r(r15);
                r7 = r10;
            }
            ?? r4 = nsh.r(ythVar2.k, Long.valueOf(j), r7, r15) != null ? 1 : r15;
            if (i3 > 0 || r4 != 0) {
                bvc.p(2.0f, -66074354, r7, r7, pr9Var);
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, r7, 54);
                int iHashCode2 = Long.hashCode(r7.U);
                scb scbVarM2 = r7.m();
                sr9 sr9VarF1 = v7h.f0(r7, pr9Var);
                r7.m0();
                if (r7.T) {
                    r7.l(za7Var);
                } else {
                    r7.w0();
                }
                tl8.P(e00Var, r7, xhdVarA);
                tl8.P(e00Var2, r7, scbVarM2);
                tb2.x(iHashCode2, r7, e00Var3, r7);
                tl8.P(e00Var4, r7, sr9VarF1);
                if (i3 > 0) {
                    r7.i0(-1404973319);
                    rs6.a(lt4.B(), null, ttf.p(pr9Var, 14.0f), ((pl8) r7.k(zk4Var)).a.s, r7, 48, 0);
                    String strD = x7g.d(i3);
                    t5h t5hVar = ((pl8) r7.k(zk4Var)).b.o;
                    long j2 = ((pl8) r7.k(zk4Var)).a.s;
                    boolean z3 = r15 == true ? 1 : 0;
                    r4h.b(strD, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                    uu5Var.r(z3);
                    r0 = z3;
                } else {
                    ?? r1 = r15;
                    r7.i0(-1404409212);
                    r7.r(r1);
                    r0 = r1;
                }
                ythVar2 = ythVar;
                nsh.b(ythVar2.k, ythVar2.b, null, Long.valueOf(j), 14.0f, 0.6f, uu5Var, 196608, 4);
                ?? r11 = uu5Var;
                z = true;
                r11.r(true);
                r11.r(r0);
                r8 = r11;
            } else {
                r7.i0(-64986502);
                r7.r(r15);
                z = true;
                r8 = r7;
            }
            r8.r(z);
            r6 = r8;
        } else {
            ythVar2 = ythVar;
            r9.b0();
            r6 = r9;
        }
        f0d f0dVarW = r6.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(ythVar2, i, (byte) 13);
        }
    }

    public static final void j(int i, int i2, uu5 uu5Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(800695948);
        int i3 = (uu5Var2.e(i) ? 4 : 2) | i2;
        if (!uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            uu5Var2.b0();
        } else {
            if (i <= 0) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new tk(i, i2, (byte) 7);
                    return;
                }
                return;
            }
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var2.T();
            if (z || objT == a13.a) {
                CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(Locale.getDefault(), CompactDecimalFormat.CompactStyle.SHORT);
                compactDecimalFormat.setMaximumFractionDigits(1);
                objT = compactDecimalFormat.format(i);
                uu5Var2.t0(objT);
            }
            String str = (String) objT;
            xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            jw6 jw6VarQ = q7b.Q();
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarQ, null, ttf.p(pr9Var, 12.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 432, 0);
            str.getClass();
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new tk(i, i2, (byte) 8);
        }
    }

    public static final void k(String str, boolean z, t5h t5hVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1817242625);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(t5hVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            cz2 cz2VarN = ul8.N(-1197595714, new i26(str, t5hVar, (byte) 3), uu5Var);
            if (z) {
                uu5Var.i0(588084865);
                s6e.l(true, ttf.f(pr9.q, 1.0f), str, true, cz2VarN, uu5Var, ((i2 << 6) & 896) | 27702, 0);
                uu5Var.r(false);
            } else {
                bvc.r(uu5Var, 588308840, 6, cz2VarN, uu5Var);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0(str, z, t5hVar, i);
        }
    }

    public static final void l(int i, xhi xhiVar, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        float f;
        int i3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1198066008);
        int i4 = i2 | (uu5Var2.e(i) ? 4 : 2) | (uu5Var2.g(xhiVar) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var2) ? 2048 : 1024);
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            qh9 qh9Var = xhiVar.a;
            String str = qh9Var.f;
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            Context context = (Context) uu5Var2.k(st.b);
            boolean zG = uu5Var2.g(str);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                if (str != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str;
                    objT = hv6Var.a();
                } else {
                    objT = null;
                }
                uu5Var2.t0(objT);
            }
            kv6 kv6Var = (kv6) objT;
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var = (sr9) k3bVarD0.t;
            kpe kpeVarA = fpe.a(qh9Var.a, null, uu5Var2, 0, 2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.f(pr9Var, 1.0f).K(sr9Var));
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(l76Var) | ((i4 & 7168) == 2048);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new vg0(l76Var, et5Var2, (byte) 23);
                uu5Var2.t0(objT2);
            }
            et5 et5Var3 = (et5) objT2;
            boolean zI2 = uu5Var2.i(kpeVarA) | ((i4 & 896) == 256);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new mk4(kpeVarA, et5Var, (byte) 15);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarH0 = leg.H0(ayc.r(sr9VarH, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT3, 444), 0.0f, 8.0f, 1);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            r4h.b(String.valueOf(i), ttf.v(pr9Var, 22.0f, 0.0f, 2), akd.n(uu5Var2).s, null, 0L, null, po5.z, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, akd.o(uu5Var2).m, uu5Var, 1572912, 3072, 121784);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            sr9 sr9VarW = v76.w(dtk.g(d26.f(0.6666667f, ttf.t(pr9Var, 40.0f), false).K(kpeVarA.a), khd.b(4.0f)), akd.n(uu5Var).G, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (kv6Var != null) {
                uu5Var.i0(738682370);
                f = 1.0f;
                qgl.a(kv6Var, null, ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573296, 1976);
                i3 = 0;
                uu5Var.r(false);
            } else {
                f = 1.0f;
                i3 = 0;
                uu5Var.i0(738930308);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            xj7 xj7Var = new xj7(f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, i3);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(qh9Var.c, null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, 0, 24960, 110586);
            String strD0 = ual.d0(qh9Var.b == wh9.t ? R.string.media_type_movie : R.string.media_type_show, uu5Var);
            Integer num = qh9Var.d;
            if (num != null) {
                strD0 = num.intValue() + " · " + strD0;
            }
            r4h.b(strD0, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            j(xhiVar.b, 0, uu5Var2);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu(i, xhiVar, et5Var, et5Var2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [mx6] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Object, mx6] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Iterable] */
    public static final void m(final mx6 mx6Var, final gt5 gt5Var, final gt5 gt5Var2, sr9 sr9Var, uu5 uu5Var, final int i) {
        ?? r7;
        gt5 gt5Var3;
        sr9 sr9Var2;
        uu5 uu5Var2;
        boolean z;
        Object obj;
        uu5 uu5Var3 = uu5Var;
        mx6Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var3.k0(-1864213615);
        int i2 = (i & 6) == 0 ? (uu5Var3.g(mx6Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= uu5Var3.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var3.i(gt5Var2) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (uu5Var3.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zIsEmpty = ((k0) mx6Var).isEmpty();
            final pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                f0d f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    final byte b2 = 0;
                    f0dVarW.d = new ut5() { // from class: yhi
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iK = nal.K(s | 1);
                                    rqh.m(mx6Var, gt5Var, gt5Var2, pr9Var, (uu5) obj2, iK);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iK2 = nal.K(s | 1);
                                    rqh.m(mx6Var, gt5Var, gt5Var2, pr9Var, (uu5) obj2, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z2 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var3, 0);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            jw6 jw6VarB = nsh.a;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("AutoMirrored.Filled.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarJ = b3.j(16.0f, 6.0f, 2.29f, 2.29f);
                q6bVarJ.i(-4.88f, 4.88f);
                q6bVarJ.i(-4.0f, -4.0f);
                q6bVarJ.h(2.0f, 16.59f);
                q6bVarJ.h(3.41f, 18.0f);
                q6bVarJ.i(6.0f, -6.0f);
                q6bVarJ.i(4.0f, 4.0f);
                q6bVarJ.i(6.3f, -6.29f);
                q6bVarJ.h(22.0f, 12.0f);
                q6bVarJ.n(6.0f);
                q6bVarJ.c();
                iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                nsh.a = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 18.0f), ((hc2) uu5Var3.k(p6h.g)).i, uu5Var3, 48, 0);
            ayc.k(uu5Var3, ttf.t(pr9Var, 8.0f));
            String strD0 = ual.d0(R.string.trending_searches, uu5Var3);
            zk4 zk4Var = sl8.a;
            int i4 = i3;
            r4h.b(strD0, null, ((pl8) uu5Var3.k(zk4Var)).a.o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.h, uu5Var, 0, 0, 131066);
            uu5 uu5Var4 = uu5Var;
            pr9 pr9Var2 = pr9Var;
            final byte b3 = 1;
            b3.t(uu5Var4, true, pr9Var2, 12.0f, uu5Var4);
            uu5Var4.i0(-1563328751);
            ?? r8 = mx6Var;
            int i5 = 0;
            for (Object obj2 : ql2.q1(r8, 10)) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                final xhi xhiVar = (xhi) obj2;
                uu5Var4.f0(61644108, xhiVar.a.a);
                int i7 = i4;
                boolean zG = ((i7 & 112) == 32) | uu5Var4.g(xhiVar);
                Object objT = uu5Var4.T();
                jy1 jy1Var = a13.a;
                if (zG || objT == jy1Var) {
                    z = false;
                    final boolean z3 = false ? 1 : 0;
                    et5 et5Var = new et5() { // from class: zhi
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = z3;
                            woi woiVar = woi.a;
                            xhi xhiVar2 = xhiVar;
                            gt5 gt5Var4 = gt5Var;
                            switch (b4) {
                                case 0:
                                    gt5Var4.j(xhiVar2.a);
                                    break;
                                default:
                                    gt5Var4.j(xhiVar2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var4.t0(et5Var);
                    obj = et5Var;
                } else {
                    z = false;
                    obj = objT;
                }
                et5 et5Var2 = (et5) obj;
                boolean zG2 = ((i7 & 896) == 256 ? true : z) | uu5Var4.g(xhiVar);
                Object objT2 = uu5Var4.T();
                if (zG2 != 0 || objT2 == jy1Var) {
                    objT2 = new et5() { // from class: zhi
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            xhi xhiVar2 = xhiVar;
                            gt5 gt5Var4 = gt5Var2;
                            switch (b4) {
                                case 0:
                                    gt5Var4.j(xhiVar2.a);
                                    break;
                                default:
                                    gt5Var4.j(xhiVar2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var4.t0(objT2);
                }
                l(i6, xhiVar, et5Var2, (et5) objT2, uu5Var4, 0);
                uu5Var4.r(z);
                i5 = i6;
                i4 = i7;
            }
            gt5Var3 = gt5Var;
            uu5Var4.r(false);
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
            r7 = r8;
            sr9Var2 = pr9Var2;
        } else {
            r7 = mx6Var;
            gt5Var3 = gt5Var;
            uu5Var3.b0();
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            final byte b4 = 1;
            final ?? r1 = r7;
            final gt5 gt5Var4 = gt5Var3;
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW2.d = new ut5() { // from class: yhi
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iK = nal.K(s | 1);
                            rqh.m(r1, gt5Var4, gt5Var2, sr9Var3, (uu5) obj3, iK);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iK2 = nal.K(s | 1);
                            rqh.m(r1, gt5Var4, gt5Var2, sr9Var3, (uu5) obj3, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void n(final qti qtiVar, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, boolean z, lq2 lq2Var, et5 et5Var3, et5 et5Var4, boolean z2, boolean z3, et5 et5Var5, et5 et5Var6, et5 et5Var7, uu5 uu5Var, final int i, final int i2) {
        lq2 lq2Var2;
        int i3;
        int i4;
        et5 et5Var8;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        char c2;
        int i9;
        int i10;
        final boolean z5;
        final et5 et5Var9;
        final boolean z6;
        final et5 et5Var10;
        final et5 et5Var11;
        final lq2 lq2Var3;
        final et5 et5Var12;
        final boolean z7;
        final sr9 sr9Var2;
        final et5 et5Var13;
        qtiVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-993591796);
        int i11 = (uu5Var.g(qtiVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        int i12 = i11 | 3072;
        int i13 = i2 & 16;
        if (i13 != 0) {
            i12 = i11 | 27648;
        } else if ((i & 24576) == 0) {
            i12 |= uu5Var.h(z) ? 16384 : 8192;
        }
        int i14 = i2 & 32;
        if (i14 != 0) {
            i3 = i12 | 196608;
            lq2Var2 = lq2Var;
        } else {
            lq2Var2 = lq2Var;
            i3 = i12 | (uu5Var.i(lq2Var2) ? 131072 : 65536);
        }
        int i15 = i2 & 64;
        if (i15 != 0) {
            i4 = i3 | 1572864;
        } else {
            i4 = i3 | (uu5Var.i(et5Var3) ? 1048576 : 524288);
        }
        int i16 = i2 & 128;
        if (i16 != 0) {
            i5 = i4 | 12582912;
            et5Var8 = et5Var4;
        } else {
            et5Var8 = et5Var4;
            i5 = i4 | (uu5Var.i(et5Var8) ? 8388608 : 4194304);
        }
        int i17 = i2 & 256;
        if (i17 != 0) {
            i6 = i5 | 100663296;
            z4 = z2;
        } else {
            z4 = z2;
            i6 = i5 | (uu5Var.h(z4) ? 67108864 : 33554432);
        }
        int i18 = i2 & 512;
        if (i18 != 0) {
            i7 = i6 | 805306368;
        } else {
            i7 = i6 | (uu5Var.h(z3) ? 536870912 : 268435456);
        }
        int i19 = i2 & 1024;
        if (i19 != 0) {
            c2 = 6;
            i8 = i19;
        } else {
            i8 = i19;
            c2 = uu5Var.i(et5Var5) ? (char) 4 : (char) 2;
        }
        int i20 = i2 & 2048;
        if (i20 != 0) {
            i9 = c2 | '0';
        } else {
            i9 = c2 | (uu5Var.i(et5Var6) ? ' ' : (char) 16);
        }
        int i21 = i9;
        int i22 = i2 & 4096;
        if (i22 != 0) {
            i10 = i21 | 384;
        } else {
            i10 = i21 | (uu5Var.i(et5Var7) ? 256 : 128);
        }
        if (uu5Var.Y(i7 & 1, ((i7 & 306783379) == 306783378 && (i10 & 147) == 146) ? false : true)) {
            boolean z8 = i13 != 0 ? false : z;
            final lq2 lq2Var4 = i14 != 0 ? null : lq2Var2;
            final et5 et5Var14 = i15 != 0 ? null : et5Var3;
            final et5 et5Var15 = i16 != 0 ? null : et5Var8;
            final boolean z9 = i17 != 0 ? false : z4;
            final boolean z10 = i18 != 0 ? false : z3;
            final et5 et5Var16 = i8 != 0 ? null : et5Var5;
            final et5 et5Var17 = i20 != 0 ? null : et5Var6;
            final et5 et5Var18 = i22 != 0 ? null : et5Var7;
            final boolean z11 = lq2Var4 != null && (lq2Var4.a || lq2Var4.c || lq2Var4.b != null);
            final boolean z12 = (z8 || et5Var14 == null || (qtiVar.h <= 0 && lq2Var4 == null)) ? false : true;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = z8 ? ttf.h(ttf.t(pr9Var, 300.0f), 156.0f) : ttf.f(pr9Var, 1.0f);
            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            long j = ((pl8) uu5Var.k(sl8.a)).a.G;
            final boolean z13 = z8;
            ut5 ut5Var = new ut5() { // from class: jti
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        boolean z14 = z13;
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarF0 = leg.F0(z14 ? ttf.c(pr9Var2, 1.0f) : pr9Var2, 14.0f);
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z15 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z15) {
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
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        qti qtiVar2 = qtiVar;
                        rqh.a(op2.c(Long.valueOf(qtiVar2.a), qtiVar2.c, uu5Var2), qtiVar2.x, qtiVar2.d, z14, et5Var2, z14 ? new xj7(1.0f, true) : pr9Var2, uu5Var2, 0);
                        ayc.k(uu5Var2, ttf.h(pr9Var2, 10.0f));
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var2);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, xhdVarA);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF2);
                        et5 et5Var19 = et5Var;
                        rqh.b(qtiVar2, et5Var19, uu5Var2, 0);
                        xj7 xj7VarH = fk2.h(pr9Var2, 10.0f, uu5Var2, 1.0f, true);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7VarH);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, bo2VarA2);
                        tl8.P(e00Var2, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF3);
                        rqh.c(qtiVar2, et5Var19, null, uu5Var2, 0);
                        String str = qtiVar2.i;
                        int i23 = qtiVar2.g;
                        int i24 = qtiVar2.h;
                        boolean z16 = qtiVar2.e;
                        Integer num = qtiVar2.f;
                        String str2 = qtiVar2.w;
                        long j2 = qtiVar2.a;
                        String str3 = qtiVar2.c;
                        boolean z17 = z9;
                        boolean z18 = z10;
                        et5 et5Var20 = et5Var16;
                        boolean z19 = z12;
                        boolean z20 = z11;
                        rqh.f(str, i23, z17, z18, et5Var20, z19, z20, i24, et5Var14, z16, num, str2, j2, str3, uu5Var2, 0);
                        uu5Var2.r(true);
                        jz1.a(384, et5Var17, et5Var18, uu5Var2, true);
                        uu5Var2.r(true);
                        if (z14 || !z20) {
                            uu5Var2.i0(-1371335055);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-1371641614);
                            rqh.g(lq2Var4, et5Var15, leg.J0(pr9Var2, 0.0f, 10.0f, 0.0f, 0.0f, 13), uu5Var2, 384);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            };
            et5 et5Var19 = et5Var15;
            et5 et5Var20 = et5Var17;
            et5 et5Var21 = et5Var18;
            et5 et5Var22 = et5Var14;
            lq2 lq2Var5 = lq2Var4;
            gjg.a(sr9VarH, z3gVar, j, 0L, 0.0f, 0.0f, null, ul8.N(386872871, ut5Var, uu5Var), uu5Var, 12582912, 120);
            z5 = z13;
            lq2Var3 = lq2Var5;
            sr9Var2 = pr9Var;
            et5Var9 = et5Var22;
            et5Var12 = et5Var19;
            z7 = z9;
            z6 = z10;
            et5Var10 = et5Var16;
            et5Var13 = et5Var20;
            et5Var11 = et5Var21;
        } else {
            uu5Var.b0();
            z5 = z;
            et5Var9 = et5Var3;
            z6 = z3;
            et5Var10 = et5Var5;
            et5Var11 = et5Var7;
            lq2Var3 = lq2Var2;
            et5Var12 = et5Var8;
            z7 = z4;
            sr9Var2 = sr9Var;
            et5Var13 = et5Var6;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: lti
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    rqh.n(qtiVar, et5Var, et5Var2, sr9Var2, z5, lq2Var3, et5Var9, et5Var12, z7, z6, et5Var10, et5Var13, et5Var11, (uu5) obj, iK, i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void o(w2j w2jVar, sr9 sr9Var, uu5 uu5Var, int i) {
        w2jVar.getClass();
        uu5Var.k0(720006406);
        int i2 = (uu5Var.g(w2jVar) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            lqh lqhVarD = hqh.d(48, 5, uu5Var);
            hqh.c(a7e.a1(uu5Var), ul8.N(631793649, new old(w2jVar, (byte) 13), uu5Var), lqhVarD, sr9Var, false, ul8.N(-36841975, new ybg((Object) lqhVarD, objT, (Object) w2jVar, (byte) 19), uu5Var), uu5Var, 102236208 | ((i2 << 6) & 7168), 176);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(w2jVar, sr9Var, i, (byte) 9);
        }
    }

    public static final float p(long j) {
        int i = (int) (j >> 32);
        if (Float.intBitsToFloat(i) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long q(bmb bmbVar, boolean z) {
        List list = bmbVar.a;
        int size = list.size();
        long jI = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jmb jmbVar = (jmb) list.get(i2);
            if (jmbVar.d && jmbVar.h) {
                jI = rma.i(jI, z ? jmbVar.c : jmbVar.g);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return rma.b(i, jI);
    }

    public static final float r(bmb bmbVar, boolean z) {
        long jQ = q(bmbVar, z);
        float fD = 0.0f;
        if (rma.c(jQ, 9205357640488583168L)) {
            return 0.0f;
        }
        List list = bmbVar.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jmb jmbVar = (jmb) list.get(i2);
            if (jmbVar.d && jmbVar.h) {
                i++;
                fD = rma.d(rma.h(z ? jmbVar.c : jmbVar.g, jQ)) + fD;
            }
        }
        return fD / i;
    }

    public static final long s(bmb bmbVar) {
        long jQ = q(bmbVar, true);
        if (rma.c(jQ, 9205357640488583168L)) {
            return 0L;
        }
        return rma.h(jQ, q(bmbVar, false));
    }

    public static final float t(bmb bmbVar) {
        float fR = r(bmbVar, true);
        float fR2 = r(bmbVar, false);
        if (fR == 0.0f || fR2 == 0.0f) {
            return 1.0f;
        }
        return fR / fR2;
    }

    public static final void u(Long l, long j, qo6 qo6Var) {
        qo6Var.getClass();
        if (l == null || l.longValue() < 0 || qo6Var.equals(qo6.g) || l.longValue() == j) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l.longValue() + " bytes, but received " + j + " bytes").toString());
    }

    public static long x() {
        return D(0, 0, 0, 0);
    }

    public static final o0j y(View view) {
        o0j o0jVar;
        Object tag = view.getTag(R.id.coil3_request_manager);
        o0j o0jVar2 = tag instanceof o0j ? (o0j) tag : null;
        if (o0jVar2 != null) {
            return o0jVar2;
        }
        synchronized (view) {
            Object tag2 = view.getTag(R.id.coil3_request_manager);
            o0jVar = tag2 instanceof o0j ? (o0j) tag2 : null;
            if (o0jVar == null) {
                o0jVar = new o0j();
                view.addOnAttachStateChangeListener(o0jVar);
                view.setTag(R.id.coil3_request_manager, o0jVar);
            }
        }
        return o0jVar;
    }

    public static final jw6 z() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Tv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(21.0f, 3.0f, 3.0f, 3.0f);
        q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarE.o(12.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(5.0f);
        q6bVarE.o(2.0f);
        q6bVarE.g(8.0f);
        q6bVarE.o(-2.0f);
        q6bVarE.g(5.0f);
        q6bVarE.e(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        q6bVarE.h(23.0f, 5.0f);
        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVarE, 21.0f, 17.0f, 3.0f, 17.0f);
        tb2.C(q6bVarE, 3.0f, 5.0f, 18.0f, 12.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public abstract int E(byte[] bArr, int i, int i2);

    public void O(p9l p9lVar, p9l p9lVar2) {
        p9lVar.b = p9lVar2;
    }

    public void Q(p9l p9lVar, Thread thread) {
        p9lVar.a = thread;
    }

    public boolean R(ibl iblVar, v1l v1lVar, v1l v1lVar2) {
        synchronized (iblVar) {
            if (iblVar.t != v1lVar) {
                return false;
            }
            iblVar.t = v1lVar2;
            return true;
        }
    }

    public boolean S(ibl iblVar, Object obj, Object obj2) {
        synchronized (iblVar) {
            if (iblVar.q != obj) {
                return false;
            }
            iblVar.q = obj2;
            return true;
        }
    }

    public boolean T(ibl iblVar, p9l p9lVar, p9l p9lVar2) {
        synchronized (iblVar) {
            if (iblVar.u != p9lVar) {
                return false;
            }
            iblVar.u = p9lVar2;
            return true;
        }
    }

    public abstract String v(byte[] bArr, int i, int i2);

    public abstract int w(String str, byte[] bArr, int i, int i2);
}
