package defpackage;

import android.os.LocaleList;
import com.cinopsys.movieshows.R;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ipd {
    public static final z3g a = new z3g(16.0f, 16.0f, 16.0f, 16.0f);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(mx6 mx6Var, String str, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Long lValueOf;
        int i2;
        pd8 pd8Var;
        long j;
        mx6Var.getClass();
        str.getClass();
        uu5Var.k0(240068579);
        int i3 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                Iterator it = mx6Var.iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((hn3) it.next()).b);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((hn3) it.next()).b);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                objT = Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L);
                uu5Var.t0(objT);
            }
            long jLongValue = ((Number) objT).longValue();
            zk4 zk4Var = sl8.a;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.a;
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            sr9 sr9VarG0 = leg.G0(v76.w(sr9Var, qf2.g(((pl8) uu5Var.k(zk4Var)).a.G, uu5Var), a), 14.0f, 12.0f);
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            long j3 = jLongValue;
            boolean z2 = true;
            r4h.b(ual.d0(R.string.screen_time_daily_breakdown, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            ee0 ee0Var2 = new ee0(4.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            float f = 1.0f;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarK = sr9VarF.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            bo2 bo2VarA2 = zn2.a(ee0Var2, pg1Var, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            qg1 qg1Var = xe8.F;
            ee0 ee0Var3 = new ee0(6.0f, true, new ds());
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarK2 = sr9VarF2.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            int i4 = 54;
            xhd xhdVarA = uhd.a(ee0Var3, qg1Var, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarK2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            uu5Var2.i0(473444466);
            Iterator it2 = mx6Var.iterator();
            while (true) {
                i2 = 3;
                if (!it2.hasNext()) {
                    break;
                }
                hn3 hn3Var = (hn3) it2.next();
                float f2 = 0.06f;
                if (j3 > 0) {
                    j = j3;
                    float f3 = hn3Var.b / j;
                    if (f3 >= 0.06f) {
                        f2 = f3;
                    }
                } else {
                    j = j3;
                }
                float f4 = f2;
                pg1 pg1Var2 = xe8.H;
                be0 be0Var = jn4.d;
                pr9 pr9Var2 = pr9.q;
                sr9 sr9VarC = ttf.c(new xj7(f, z2), f);
                bo2 bo2VarA3 = zn2.a(be0Var, pg1Var2, uu5Var2, i4);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarC);
                u03.d.getClass();
                za7 za7Var2 = ci7.l0;
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA3);
                tl8.P(akd.x, uu5Var2, scbVarM4);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF4);
                String strB0 = edg.B0(nxb.b((int) hn3Var.b, z2), " ", "", false);
                zk4 zk4Var2 = sl8.a;
                j3 = j;
                r4h.b(strB0, leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 4.0f, 7), ((pl8) uu5Var2.k(zk4Var2)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var2)).b.o, 0L, qt.D(8), null, null, 0L, null, 0L, null, null, 0, 16777213), uu5Var, 48, 24960, 109560);
                uu5Var2 = uu5Var;
                tn1.a(0, uu5Var2, v76.w(ttf.c(ttf.f(pr9Var2, 1.0f), f4), d(hn3Var.b, j2), khd.c(6.0f, 6.0f)));
                z2 = true;
                uu5Var2.r(true);
                f = 1.0f;
                it2 = it2;
                i4 = 54;
            }
            float f5 = f;
            uu5Var2.r(false);
            uu5Var2.r(z2);
            ee0 ee0Var4 = new ee0(6.0f, z2, new ds());
            sr9 sr9VarF5 = ttf.f(pr9.q, f5);
            xhd xhdVarA2 = uhd.a(ee0Var4, xe8.D, uu5Var2, 6);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarF5);
            u03.d.getClass();
            za7 za7Var3 = ci7.l0;
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA2);
            tl8.P(akd.x, uu5Var2, scbVarM5);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode5));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF6);
            ai2 ai2Var = fjb.a;
            ai2Var.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((fvg) ai2Var.v)) {
                pd8Var = (pd8) ai2Var.u;
                if (pd8Var == null || localeList != ((LocaleList) ai2Var.t)) {
                    int size = localeList.size();
                    ArrayList arrayList = new ArrayList(size);
                    for (int i5 = 0; i5 < size; i5++) {
                        arrayList.add(new kd8(localeList.get(i5)));
                    }
                    pd8Var = new pd8(arrayList);
                    ai2Var.t = localeList;
                    ai2Var.u = pd8Var;
                }
            }
            Locale localeForLanguageTag = Locale.forLanguageTag(pd8Var.b(0).a.toLanguageTag());
            uu5Var2.i0(313610700);
            int i6 = 0;
            for (Object obj : mx6Var) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    bn1.b0();
                    throw null;
                }
                String displayName = i6 == ((k0) mx6Var).b() + (-1) ? str : ((hn3) obj).a.q.getDayOfWeek().getDisplayName(TextStyle.SHORT_STANDALONE, localeForLanguageTag);
                displayName.getClass();
                zk4 zk4Var3 = sl8.a;
                r4h.b(displayName, new xj7(f5, true), ((pl8) uu5Var2.k(zk4Var3)).a.q, null, 0L, null, null, 0L, null, new xyg(i2), 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var3)).b.o, 0L, qt.D(8), null, null, 0L, null, 0L, null, null, 0, 16777213), uu5Var, 0, 24960, 109560);
                uu5Var2 = uu5Var;
                i6 = i7;
                i2 = i2;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) mx6Var, (Object) str, (Object) sr9Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:104:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:107:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:110:0x045a  */
    /* JADX WARN: Code duplicated, block: B:112:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0248  */
    /* JADX WARN: Code duplicated, block: B:74:0x028b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0293  */
    /* JADX WARN: Code duplicated, block: B:79:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0305  */
    /* JADX WARN: Code duplicated, block: B:89:0x036f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0373  */
    /* JADX WARN: Code duplicated, block: B:93:0x037b  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ad  */
    public static final void b(mx6 mx6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Integer numValueOf;
        int i2;
        jy1 jy1Var;
        pr9 pr9Var;
        String str;
        boolean zG;
        Object objT;
        sab sabVar;
        String str2;
        String str3;
        za7 za7Var;
        e4a e4aVar;
        jy1 jy1Var2;
        sab sabVar2;
        int i3;
        float f;
        zz zzVarB;
        float f2;
        boolean zG2;
        Object objT2;
        Object objT3;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pg1 pg1Var = xe8.G;
        mx6Var.getClass();
        uu5Var2.k0(2082053582);
        int i4 = i | (uu5Var2.g(mx6Var) ? 4 : 2);
        if (uu5Var2.Y(i4 & 1, (i4 & 19) != 18)) {
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objT4 = uu5Var2.T();
            jy1 jy1Var3 = a13.a;
            if (z || objT4 == jy1Var3) {
                Iterator<E> it = mx6Var.iterator();
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf(((sab) it.next()).b);
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((sab) it.next()).b);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                objT4 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
                uu5Var2.t0(objT4);
            }
            int iIntValue = ((Number) objT4).intValue();
            boolean z2 = i5 == 4;
            Object objT5 = uu5Var2.T();
            if (z2 || objT5 == jy1Var3) {
                objT5 = tl8.B(null);
                uu5Var2.t0(objT5);
            }
            e4a e4aVar2 = (e4a) objT5;
            String strD0 = ual.d0(R.string.stats_list_separator, uu5Var2);
            xe8 xe8Var = jn4.g;
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(bv3.e(v76.w(sr9Var, qf2.g(((pl8) uu5Var2.k(zk4Var)).a.G, uu5Var2), a), ayc.e0(1.0f, 400.0f, null, 4), 2), 14.0f, 12.0f);
            bo2 bo2VarA = zn2.a(xe8Var, pg1Var, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            e00 e00Var5 = e00Var;
            e00 e00Var6 = e00Var4;
            e00 e00Var7 = e00Var3;
            pg1 pg1Var2 = pg1Var;
            e00 e00Var8 = e00Var2;
            String str4 = strD0;
            za7 za7Var3 = za7Var2;
            jy1 jy1Var4 = jy1Var3;
            boolean z4 = true;
            int i6 = iIntValue;
            e4a e4aVar3 = e4aVar2;
            r4h.b(ual.d0(R.string.screen_time_peak_hours, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.i0(-1025338828);
            Iterator<E> it2 = mx6Var.iterator();
            while (it2.hasNext()) {
                sab sabVar3 = (sab) it2.next();
                rab rabVar = sabVar3.a;
                int i7 = sabVar3.b;
                rabVar.getClass();
                int iOrdinal = rabVar.ordinal();
                if (iOrdinal == 0) {
                    i2 = R.string.screen_time_morning;
                } else if (iOrdinal == z4) {
                    i2 = R.string.screen_time_afternoon;
                } else if (iOrdinal == 2) {
                    i2 = R.string.screen_time_evening;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return;
                    }
                    i2 = R.string.screen_time_late_night;
                }
                String strD1 = ual.d0(i2, uu5Var2);
                int i8 = sabVar3.c;
                String strV = ual.V(R.plurals.streak_movie_count, i8, new Object[]{Integer.valueOf(i8)}, uu5Var2);
                int i9 = sabVar3.d;
                String strM = cg5.m(strV, " · ", ual.V(R.plurals.streak_episode_count, i9, new Object[]{Integer.valueOf(i9)}, uu5Var2));
                boolean zG3 = uu5Var2.g(e4aVar3) | uu5Var2.g(sabVar3);
                Object objT6 = uu5Var2.T();
                if (zG3) {
                    jy1Var = jy1Var4;
                } else {
                    jy1Var = jy1Var4;
                    if (objT6 == jy1Var) {
                    }
                    pr9Var = pr9.q;
                    sr9 sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) objT6, 15);
                    str = str4;
                    zG = uu5Var2.g(strD1) | uu5Var2.g(str) | uu5Var2.g(sabVar3) | uu5Var2.g(strM) | uu5Var2.g(e4aVar3);
                    objT = uu5Var2.T();
                    if (!zG || objT == jy1Var) {
                        sabVar = sabVar3;
                        objT = new p9(strD1, str, sabVar, strM, e4aVar3);
                        str2 = strD1;
                        str4 = str;
                        str3 = strM;
                        uu5Var2.t0(objT);
                    } else {
                        sabVar = sabVar3;
                        str2 = strD1;
                        str3 = strM;
                        str4 = str;
                    }
                    sr9 sr9VarA = a8e.a(sr9VarQ, (gt5) objT);
                    pg1 pg1Var3 = pg1Var2;
                    bo2 bo2VarA2 = zn2.a(jn4.c, pg1Var3, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        za7Var = za7Var3;
                        uu5Var2.l(za7Var);
                    } else {
                        za7Var = za7Var3;
                        uu5Var2.w0();
                    }
                    e00 e00Var9 = e00Var6;
                    tl8.P(e00Var9, uu5Var2, bo2VarA2);
                    e00 e00Var10 = e00Var7;
                    tl8.P(e00Var10, uu5Var2, scbVarM2);
                    e00 e00Var11 = e00Var8;
                    tb2.x(iHashCode2, uu5Var2, e00Var11, uu5Var2);
                    e00 e00Var12 = e00Var5;
                    tl8.P(e00Var12, uu5Var2, sr9VarF1);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    e4aVar = e4aVar3;
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var9, uu5Var2, xhdVarA);
                    tl8.P(e00Var10, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var11, uu5Var2);
                    tl8.P(e00Var12, uu5Var2, sr9VarF2);
                    t5h t5hVar = akd.o(uu5Var2).o;
                    long j = akd.n(uu5Var2).q;
                    if (3.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    jy1Var2 = jy1Var;
                    pg1Var2 = pg1Var3;
                    e00Var8 = e00Var11;
                    za7Var3 = za7Var;
                    sabVar2 = sabVar;
                    r4h.b(str2, leg.J0(new xj7(3.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 3.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
                    i3 = i6;
                    if (i3 > 0) {
                        f = i7 / i3;
                    } else {
                        f = 0.0f;
                    }
                    if (f < 0.01f) {
                        f = 0.01f;
                    }
                    zzVarB = b00.b(f, ayc.e0(1.0f, 1500.0f, null, 4), "peakProgress", null, uu5Var, 3072, 20);
                    long j2 = akd.n(uu5Var).a;
                    long jG = qf2.g(akd.n(uu5Var).H, uu5Var);
                    if (5.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    f2 = 5.0f;
                    if (5.0f > Float.MAX_VALUE) {
                        f2 = Float.MAX_VALUE;
                    }
                    xj7 xj7Var = new xj7(f2, true);
                    zG2 = uu5Var.g(zzVarB);
                    objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var2) {
                        objT2 = new e6(zzVarB, (byte) 11);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var2) {
                        objT3 = new pid((byte) 19);
                        uu5Var.t0(objT3);
                    }
                    r4c.c(et5Var, xj7Var, j2, jG, 0, 0.0f, (gt5) objT3, uu5Var, 1572864, 48);
                    i6 = i3;
                    r4h.b(String.valueOf(i7), leg.J0(ttf.t(pr9Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), akd.n(uu5Var).q, null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 48, 24576, 113656);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    if (((rab) e4aVar.getValue()) == sabVar2.a) {
                        uu5Var2.i0(599813858);
                        r4h.b(str3, leg.J0(pr9Var, 0.0f, 2.0f, 0.0f, 4.0f, 5), akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 48, 0, 131064);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(600109443);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    jy1Var4 = jy1Var2;
                    z4 = true;
                    e00Var6 = e00Var9;
                    e00Var7 = e00Var10;
                    e00Var5 = e00Var12;
                    e4aVar3 = e4aVar;
                }
                objT6 = new d8c(sabVar3, e4aVar3, (byte) 21);
                uu5Var2.t0(objT6);
                pr9Var = pr9.q;
                sr9 sr9VarQ2 = ayc.q(pr9Var, false, null, null, (et5) objT6, 15);
                str = str4;
                zG = uu5Var2.g(strD1) | uu5Var2.g(str) | uu5Var2.g(sabVar3) | uu5Var2.g(strM) | uu5Var2.g(e4aVar3);
                objT = uu5Var2.T();
                if (zG) {
                    sabVar = sabVar3;
                    objT = new p9(strD1, str, sabVar, strM, e4aVar3);
                    str2 = strD1;
                    str4 = str;
                    str3 = strM;
                    uu5Var2.t0(objT);
                } else {
                    sabVar = sabVar3;
                    objT = new p9(strD1, str, sabVar, strM, e4aVar3);
                    str2 = strD1;
                    str4 = str;
                    str3 = strM;
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarA2 = a8e.a(sr9VarQ2, (gt5) objT);
                pg1 pg1Var4 = pg1Var2;
                bo2 bo2VarA3 = zn2.a(jn4.c, pg1Var4, uu5Var2, 0);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarA2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var = za7Var3;
                    uu5Var2.l(za7Var);
                } else {
                    za7Var = za7Var3;
                    uu5Var2.w0();
                }
                e00 e00Var13 = e00Var6;
                tl8.P(e00Var13, uu5Var2, bo2VarA3);
                e00 e00Var14 = e00Var7;
                tl8.P(e00Var14, uu5Var2, scbVarM4);
                e00 e00Var15 = e00Var8;
                tb2.x(iHashCode4, uu5Var2, e00Var15, uu5Var2);
                e00 e00Var16 = e00Var5;
                tl8.P(e00Var16, uu5Var2, sr9VarF3);
                xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                e4aVar = e4aVar3;
                int iHashCode5 = Long.hashCode(uu5Var2.U);
                scb scbVarM5 = uu5Var2.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var13, uu5Var2, xhdVarA2);
                tl8.P(e00Var14, uu5Var2, scbVarM5);
                tb2.x(iHashCode5, uu5Var2, e00Var15, uu5Var2);
                tl8.P(e00Var16, uu5Var2, sr9VarF4);
                t5h t5hVar2 = akd.o(uu5Var2).o;
                long j3 = akd.n(uu5Var2).q;
                if (3.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                jy1Var2 = jy1Var;
                pg1Var2 = pg1Var4;
                e00Var8 = e00Var15;
                za7Var3 = za7Var;
                sabVar2 = sabVar;
                r4h.b(str2, leg.J0(new xj7(3.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 3.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11), j3, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar2, uu5Var, 0, 24960, 110584);
                i3 = i6;
                if (i3 > 0) {
                    f = i7 / i3;
                } else {
                    f = 0.0f;
                }
                if (f < 0.01f) {
                    f = 0.01f;
                }
                zzVarB = b00.b(f, ayc.e0(1.0f, 1500.0f, null, 4), "peakProgress", null, uu5Var, 3072, 20);
                long j4 = akd.n(uu5Var).a;
                long jG2 = qf2.g(akd.n(uu5Var).H, uu5Var);
                if (5.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                f2 = 5.0f;
                if (5.0f > Float.MAX_VALUE) {
                    f2 = Float.MAX_VALUE;
                }
                xj7 xj7Var2 = new xj7(f2, true);
                zG2 = uu5Var.g(zzVarB);
                objT2 = uu5Var.T();
                if (zG2) {
                    objT2 = new e6(zzVarB, (byte) 11);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new e6(zzVarB, (byte) 11);
                    uu5Var.t0(objT2);
                }
                et5 et5Var2 = (et5) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var2) {
                    objT3 = new pid((byte) 19);
                    uu5Var.t0(objT3);
                }
                r4c.c(et5Var2, xj7Var2, j4, jG2, 0, 0.0f, (gt5) objT3, uu5Var, 1572864, 48);
                i6 = i3;
                r4h.b(String.valueOf(i7), leg.J0(ttf.t(pr9Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), akd.n(uu5Var).q, null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 48, 24576, 113656);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                if (((rab) e4aVar.getValue()) == sabVar2.a) {
                    uu5Var2.i0(599813858);
                    r4h.b(str3, leg.J0(pr9Var, 0.0f, 2.0f, 0.0f, 4.0f, 5), akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 48, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(600109443);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                jy1Var4 = jy1Var2;
                z4 = true;
                e00Var6 = e00Var13;
                e00Var7 = e00Var14;
                e00Var5 = e00Var16;
                e4aVar3 = e4aVar;
            }
            uu5Var2.r(false);
            uu5Var2.r(z4);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(mx6Var, sr9Var, i, (byte) 25);
        }
    }

    public static final void c(String str, String str2, String str3, long j, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        str2.getClass();
        str3.getClass();
        uu5Var2.k0(-1587832830);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(str3) ? 256 : 128) | (uu5Var2.f(j) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            xe8 xe8Var = jn4.g;
            sr9 sr9VarG0 = leg.G0(v76.w(sr9Var, qf2.g(akd.n(uu5Var2).G, uu5Var2), a), 14.0f, 12.0f);
            bo2 bo2VarA = zn2.a(xe8Var, xe8.G, uu5Var2, 6);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            int i3 = i2 >> 3;
            r4h.b(str2, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var2).n, uu5Var2, i3 & 14, 24960, 110586);
            r4h.b(str, null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).f, uu5Var, i2 & 14, 24960, 110586);
            r4h.b(str3, null, j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, ((i2 >> 6) & 14) | (i3 & 896), 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y10(str, str2, str3, j, sr9Var, i);
        }
    }

    public static final long d(long j, long j2) {
        float f = (j / 960.0f) * 100.0f;
        if (f >= 30.0f) {
            return j2;
        }
        return f >= 15.0f ? wl2.c(0.62f, j2) : wl2.c(0.3f, j2);
    }
}
