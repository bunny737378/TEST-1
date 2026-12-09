package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tg0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ tg0(tj2 tj2Var, fta ftaVar, gt5 gt5Var, String str, e4a e4aVar) {
        this.q = (byte) 9;
        this.v = tj2Var;
        this.w = ftaVar;
        this.x = gt5Var;
        this.u = str;
        this.t = e4aVar;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        boolean z;
        ll8 ll8Var = (ll8) this.v;
        String str = (String) this.u;
        e4a e4aVar = (e4a) this.t;
        gt5 gt5Var = (gt5) this.w;
        gt5 gt5Var2 = (gt5) this.x;
        uu5 uu5Var2 = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarN = hoe.N(ttf.j(ttf.f(pr9Var, 1.0f), 360.0f, 0.0f, 2));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarN);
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
            xg7.h(ll8Var.a, uu5Var2, 0);
            xg7.G(ual.e0(ll8Var.a.c ? R.string.needs_attention_movie_on : R.string.needs_attention_show_on, new Object[]{str}, uu5Var2), ual.e0(R.string.needs_attention_show_on_sub, new Object[]{str}, uu5Var2), null, null, uu5Var2, 0, 12);
            ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
            String str2 = (String) e4aVar.getValue();
            String strD0 = ual.d0(R.string.search, uu5Var2);
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
            boolean zG = uu5Var2.g(e4aVar);
            Object objT = uu5Var2.T();
            byte b = 22;
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new vj3(e4aVar, b);
                uu5Var2.t0(objT);
            }
            gt5 gt5Var3 = (gt5) objT;
            boolean zG2 = uu5Var2.g(e4aVar);
            Object objT2 = uu5Var2.T();
            byte b2 = 4;
            if (zG2 || objT2 == jy1Var) {
                objT2 = new my9(e4aVar, b2);
                uu5Var2.t0(objT2);
            }
            as4.d(str2, gt5Var3, strD0, sr9VarH0, (et5) objT2, uu5Var2, 3072);
            sr9 sr9VarH1 = leg.H0(b3.i(1.0f, cg5.d(pr9Var, 16.0f, uu5Var2, pr9Var, 1.0f), false), 20.0f, 0.0f, 2);
            wa9 wa9VarC = tn1.c(xe8.v, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH1);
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
            if (ll8Var.d) {
                uu5Var2.i0(1220105896);
                uu5Var = uu5Var2;
                z = true;
                r4c.a(leg.J0(pr9Var, 0.0f, 24.0f, 0.0f, 0.0f, 13), 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 62);
                uu5Var.r(false);
            } else {
                uu5Var = uu5Var2;
                z = true;
                if (ll8Var.e) {
                    uu5Var.i0(1220109371);
                    String strD1 = ual.d0(R.string.search_failed, uu5Var);
                    boolean zG3 = uu5Var.g(gt5Var) | uu5Var.g(e4aVar);
                    Object objT3 = uu5Var.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new fl3(gt5Var, e4aVar, (byte) 4);
                        uu5Var.t0(objT3);
                    }
                    uh7.z(strD1, (et5) objT3, uu5Var, 0, 0);
                    uu5Var.r(false);
                } else if (((k0) ll8Var.c).isEmpty()) {
                    uu5Var.i0(1220113770);
                    uh7.z(ual.d0(R.string.needs_attention_match_empty, uu5Var), null, uu5Var, 0, 2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1220117312);
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    boolean zI = uu5Var.i(ll8Var) | uu5Var.g(gt5Var2);
                    Object objT4 = uu5Var.T();
                    if (zI || objT4 == jy1Var) {
                        objT4 = new fu6((Object) ll8Var, (Object) gt5Var2, (byte) 22);
                        uu5Var.t0(objT4);
                    }
                    gk7.b(sr9VarJ0, null, null, null, null, null, false, null, null, (gt5) objT4, uu5Var, 0, 0, 1022);
                    uu5Var = uu5Var;
                    uu5Var.r(false);
                }
            }
            uu5Var.r(z);
            uu5Var.r(z);
        } else {
            uu5Var2.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        tj2 tj2Var = (tj2) this.u;
        et5 et5Var = (et5) this.v;
        e4a e4aVar = (e4a) this.t;
        gt5 gt5Var = (gt5) this.w;
        fta ftaVar = (fta) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strD0 = ual.d0(R.string.comments, uu5Var);
            jw6 jw6VarE0 = yy1.e0();
            boolean zQ = k2a.q(e4aVar, "profile_comments");
            boolean zI = uu5Var.i(tj2Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new wsa(tj2Var, (byte) 8);
                uu5Var.t0(objT);
            }
            et5 et5Var2 = (et5) objT;
            boolean zG = uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new ga(et5Var, (byte) 23);
                uu5Var.t0(objT2);
            }
            vbb.c(strD0, jw6VarE0, zQ, et5Var2, (et5) objT2, null, ul8.N(-1562491282, new bta(gt5Var, ftaVar), uu5Var), uu5Var, 1572864, 32);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        qza qzaVar = (qza) this.u;
        tj2 tj2Var = (tj2) this.v;
        gt5 gt5Var = (gt5) this.w;
        nb1 nb1Var = (nb1) this.x;
        e4a e4aVar = (e4a) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        byte b = 16;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            cqc cqcVar = (cqc) zsk.B(qzaVar.N, uu5Var).getValue();
            boolean z = !((Set) e4aVar.getValue()).contains("profile_achievements");
            boolean zI = uu5Var.i(tj2Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new wsa(tj2Var, (byte) 19);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(gt5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new py9(gt5Var, b);
                uu5Var.t0(objT2);
            }
            u6e.b(cqcVar, z, et5Var, (et5) objT2, nb1Var, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        gt5 gt5Var = (gt5) this.u;
        tj2 tj2Var = (tj2) this.v;
        e4a e4aVar = (e4a) this.t;
        e4a e4aVar2 = (e4a) this.w;
        e4a e4aVar3 = (e4a) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strD0 = ual.d0(R.string.followed_people_title, uu5Var);
            jw6 jw6VarB = uh7.f;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.NotificationsActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarI = tb2.i(12.0f, 22.0f);
                q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVarI.g(-4.0f);
                q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVarI.c();
                q6bVarI.j(18.0f, 16.0f);
                q6bVarI.o(-5.0f);
                q6bVarI.e(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
                q6bVarI.h(13.5f, 4.0f);
                q6bVarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                q6bVarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
                q6bVarI.o(0.68f);
                q6bVarI.d(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                q6bVarI.o(5.0f);
                q6bVarI.i(-2.0f, 2.0f);
                q6bVarI.o(1.0f);
                q6bVarI.g(16.0f);
                q6bVarI.o(-1.0f);
                q6bVarI.i(-2.0f, -2.0f);
                q6bVarI.c();
                q6bVarI.j(16.0f, 17.0f);
                q6bVarI.h(8.0f, 17.0f);
                q6bVarI.o(-6.0f);
                q6bVarI.e(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
                q6bVarI.m(4.0f, 2.02f, 4.0f, 4.5f);
                q6bVarI.o(6.0f);
                q6bVarI.c();
                q6bVarI.j(7.58f, 4.08f);
                q6bVarI.h(6.15f, 2.65f);
                q6bVarI.d(3.75f, 4.48f, 2.17f, 7.3f, 2.03f, 10.5f);
                q6bVarI.g(2.0f);
                q6bVarI.e(0.15f, -2.65f, 1.51f, -4.97f, 3.55f, -6.42f);
                q6bVarI.c();
                q6bVarI.j(19.97f, 10.5f);
                q6bVarI.g(2.0f);
                q6bVarI.e(-0.15f, -3.2f, -1.73f, -6.02f, -4.12f, -7.85f);
                q6bVarI.i(-1.42f, 1.43f);
                q6bVarI.e(2.02f, 1.45f, 3.39f, 3.77f, 3.54f, 6.42f);
                q6bVarI.c();
                iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                uh7.f = jw6VarB;
            }
            jw6 jw6Var = jw6VarB;
            boolean zG = uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new py9(gt5Var, (byte) 15);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            Boolean boolValueOf = Boolean.valueOf(!((Set) e4aVar.getValue()).contains("profile_people"));
            boolean zI = uu5Var.i(tj2Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new wsa(tj2Var, (byte) 17);
                uu5Var.t0(objT2);
            }
            x0e.b(strD0, null, jw6Var, null, et5Var, null, null, boolValueOf, (et5) objT2, 0.0f, uu5Var, 0, 0, 1258);
            hz1.h(!((Set) e4aVar.getValue()).contains("profile_people"), null, ul8.N(-170704986, new qa0((Object) gt5Var, (Object) e4aVar2, (Object) e4aVar3, (byte) 20), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        pxa pxaVar = (pxa) this.u;
        e4a e4aVar = (e4a) this.t;
        e4a e4aVar2 = (e4a) this.v;
        e4a e4aVar3 = (e4a) this.w;
        e4a e4aVar4 = (e4a) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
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
            List listQ1 = ql2.q1(pxaVar.C, 6);
            ut5 ut5Var = (ut5) e4aVar.getValue();
            ut5 ut5Var2 = (ut5) e4aVar2.getValue();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new j15(e4aVar3, e4aVar4, (byte) 12);
                uu5Var.t0(objT);
            }
            lyb.b(listQ1, ut5Var, ut5Var2, null, (gt5) objT, true, uu5Var, 221184);
            bvc.s(pr9Var, 20.0f, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        String str;
        Double d = (Double) this.u;
        Integer num = (Integer) this.v;
        tdb tdbVar = (tdb) this.w;
        Integer num2 = (Integer) this.t;
        Double d2 = (Double) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((qk7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            Integer numValueOf = Integer.valueOf(R.drawable.ic_trakt_icon_red);
            Integer numValueOf2 = Integer.valueOf(R.string.backend_name_trakt);
            if (d != null) {
                str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d.doubleValue())}, 1));
            } else {
                str = null;
            }
            avc.a(numValueOf, false, numValueOf2, str, "/10", num, tdbVar, null, num2, d2, uu5Var, 24624);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        gt5 gt5Var = (gt5) this.u;
        gt5 gt5Var2 = (gt5) this.v;
        vt5 vt5Var = (vt5) this.w;
        e4a e4aVar = (e4a) this.t;
        e4a e4aVar2 = (e4a) this.x;
        cmd cmdVar = (cmd) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        cmdVar.getClass();
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new ixa(e4aVar, (byte) 15);
            uu5Var.t0(objT);
        }
        gt5 gt5Var3 = (gt5) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = new ixa(e4aVar2, (byte) 14);
            uu5Var.t0(objT2);
        }
        q7b.u(cmdVar, gt5Var, gt5Var2, vt5Var, gt5Var3, (gt5) objT2, uu5Var, (iIntValue & 14) | 221184);
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        m00 m00Var = (m00) this.u;
        wr4 wr4Var = (wr4) this.v;
        h15 h15Var = (h15) this.w;
        final bqe bqeVar = (bqe) this.t;
        znd zndVar = (znd) this.x;
        uu5 uu5Var = (uu5) obj2;
        ((Integer) obj3).getClass();
        uu5Var.i0(-233734437);
        u20 u20Var = m00Var.a;
        qgi qgiVarA = u20Var.a();
        w1 w1VarR = qr4.r(u20Var.a(), wr4Var, h15Var, null, uu5Var, 0, 8);
        boolean zI = uu5Var.i(bqeVar);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        final byte b = 0;
        if (zI || objT == jy1Var) {
            objT = new et5() { // from class: cqe
                @Override // defpackage.et5
                public final Object b() {
                    loe loeVarH;
                    loe loeVarH2;
                    byte b2 = b;
                    boolean zA = false;
                    bqe bqeVar2 = bqeVar;
                    switch (b2) {
                        case 0:
                            moe moeVar = (moe) bqeVar2.c.getValue();
                            if (moeVar != null && (loeVarH = moeVar.h()) != null) {
                                zA = loeVarH.a();
                            }
                            break;
                        default:
                            moe moeVar2 = (moe) bqeVar2.c.getValue();
                            if (moeVar2 != null && (loeVarH2 = moeVar2.h()) != null) {
                                zA = loeVarH2.a();
                            }
                            break;
                    }
                    return Boolean.valueOf(zA);
                }
            };
            uu5Var.t0(objT);
        }
        sr9 sr9VarA = qr4.a(qgiVarA, w1VarR, (et5) objT, bjb.o("enter/exit for ", bqeVar.a), uu5Var, 64, 0);
        uu5Var.i0(-1039646931);
        boolean zI2 = uu5Var.i(bqeVar);
        Object objT2 = uu5Var.T();
        if (zI2 || objT2 == jy1Var) {
            final byte b2 = 1;
            objT2 = new et5() { // from class: cqe
                @Override // defpackage.et5
                public final Object b() {
                    loe loeVarH;
                    loe loeVarH2;
                    byte b3 = b2;
                    boolean zA = false;
                    bqe bqeVar2 = bqeVar;
                    switch (b3) {
                        case 0:
                            moe moeVar = (moe) bqeVar2.c.getValue();
                            if (moeVar != null && (loeVarH = moeVar.h()) != null) {
                                zA = loeVarH.a();
                            }
                            break;
                        default:
                            moe moeVar2 = (moe) bqeVar2.c.getValue();
                            if (moeVar2 != null && (loeVarH2 = moeVar2.h()) != null) {
                                zA = loeVarH2.a();
                            }
                            break;
                    }
                    return Boolean.valueOf(zA);
                }
            };
            uu5Var.t0(objT2);
        }
        et5 et5Var = (et5) objT2;
        boolean zEquals = zndVar.a.equals(s73.a);
        sr9 sr9VarZ = pr9.q;
        if (zEquals) {
            sr9VarZ = ick.Z(sr9VarZ, new i4c(et5Var, (byte) 9));
        }
        sr9 sr9VarK = sr9VarZ.K(new cuf(zndVar, et5Var));
        uu5Var.r(false);
        sr9 sr9VarK2 = sr9VarA.K(sr9VarK);
        uu5Var.r(false);
        return sr9VarK2;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        t0e t0eVar = (t0e) this.u;
        cte cteVar = (cte) this.v;
        gt5 gt5Var = (gt5) this.w;
        gt5 gt5Var2 = (gt5) this.t;
        gt5 gt5Var3 = (gt5) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            h6e.T(t0eVar.g, null, 0.0f, null, uu5Var, 0, 14);
            v2 v2Var = t0eVar.a;
            boolean z = t0eVar.b;
            Integer num = cteVar.j;
            String str = cteVar.e;
            String str2 = cteVar.f;
            tdb tdbVar = t0eVar.c;
            Integer num2 = t0eVar.d;
            boolean z2 = t0eVar.e;
            boolean z3 = t0eVar.f;
            boolean zG = uu5Var.g(gt5Var3);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new gyd(gt5Var3, (byte) 15);
                uu5Var.t0(objT);
            }
            c6e.o(v2Var, z, num, str, str2, tdbVar, num2, z2, z3, gt5Var, gt5Var2, (et5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        t8g t8gVar = (t8g) this.u;
        zd9 zd9Var = (zd9) this.v;
        ea8 ea8Var = (ea8) this.w;
        ArrayList arrayList = (ArrayList) this.t;
        List list = (List) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            s1b s1bVar = new s1b(16.0f, 12.0f, 16.0f, 12.0f);
            ee0 ee0Var = new ee0(20.0f, true, new ds());
            boolean zG = uu5Var.g(t8gVar) | uu5Var.e(zd9Var.ordinal()) | uu5Var.i(ea8Var) | uu5Var.i(arrayList) | uu5Var.i(list);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new p9((Object) arrayList, (Object) t8gVar, (Object) zd9Var, (Object) ea8Var, (Object) list, (byte) 20);
                uu5Var.t0(objT);
            }
            gk7.b(null, null, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 0, 0, 1003);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        k9g k9gVar = (k9g) this.w;
        cn2 cn2Var = (cn2) this.t;
        String str = (String) this.u;
        String str2 = (String) this.v;
        ut5 ut5Var = (ut5) this.x;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            t5h t5hVar = k9gVar.e;
            long j = cn2Var.q;
            boolean zG = uu5Var.g(str);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new b5f(str, (byte) 13);
                uu5Var.t0(objT);
            }
            r4h.b(str2, a8e.a(pr9.q, (gt5) objT), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
            if (ut5Var == null) {
                uu5Var.i0(70351486);
            } else {
                uu5Var.i0(279364067);
                ut5Var.p(uu5Var, 0);
            }
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        Object rz4Var;
        et5 et5Var;
        qx3 qx3Var;
        ws4 ws4Var = (ws4) this.u;
        qx3 qx3Var2 = (qx3) this.v;
        et5 et5Var2 = (et5) this.w;
        hc3 hc3Var = (hc3) this.t;
        wv0 wv0Var = (wv0) this.x;
        do2 do2Var = (do2) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        do2Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(do2Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new c4b(0);
                uu5Var.t0(objT);
            }
            pr9 pr9Var = pr9.q;
            e77.d(qx3Var2, do2Var.b(1.0f, pr9Var, false), null, null, ws4Var.b(), 0.0f, xe8.D, null, false, null, null, null, null, null, ul8.N(718709458, new og0((c4b) objT, ws4Var, wv0Var, qx3Var2, (byte) 7), uu5Var), uu5Var, 1572864, 199680, 24492);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            lri.f(ws4Var.b(), ((c4b) qx3Var2.e.u).h(), uu5Var, 0);
            int iH = ((c4b) qx3Var2.e.u).h();
            String strD0 = ual.d0(iH == 0 ? R.string.close : R.string.back, uu5Var);
            boolean zE = uu5Var.e(iH) | uu5Var.g(et5Var2) | uu5Var.i(hc3Var) | uu5Var.g(qx3Var2);
            Object objT2 = uu5Var.T();
            if (zE || objT2 == jy1Var) {
                et5Var = et5Var2;
                rz4Var = new rz4((byte) 6, iH, (qt5) et5Var, (Object) hc3Var, (Object) qx3Var2);
                qx3Var = qx3Var2;
                uu5Var.t0(rz4Var);
            } else {
                qx3Var = qx3Var2;
                rz4Var = objT2;
                et5Var = et5Var2;
            }
            et5 et5Var3 = (et5) rz4Var;
            String strD1 = ual.d0(iH == ws4Var.b() + (-1) ? R.string.whats_new_got_it : R.string.intro_continue, uu5Var);
            boolean zE2 = uu5Var.e(iH) | uu5Var.i(ws4Var) | uu5Var.g(et5Var) | uu5Var.i(hc3Var) | uu5Var.g(qx3Var);
            Object objT3 = uu5Var.T();
            if (zE2 || objT3 == jy1Var) {
                koc kocVar = new koc(iH, ws4Var, et5Var, hc3Var, qx3Var);
                uu5Var.t0(kocVar);
                objT3 = kocVar;
            }
            u6e.o(strD0, et5Var3, strD1, (et5) objT3, true, leg.J0(pr9Var, 24.0f, 0.0f, 24.0f, 24.0f, 2), 0, uu5Var, 24576, 64);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        boolean z;
        boolean z2;
        e4a e4aVar;
        et5 et5Var;
        int i;
        et5 et5Var2;
        uu5 uu5Var2;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        byte b2 = 13;
        byte b3 = 6;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj4 = this.x;
        Object obj5 = this.t;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        int i2 = 0;
        switch (b) {
            case 0:
                String str = (String) obj8;
                kf0 kf0Var = (kf0) obj6;
                String str2 = (String) obj7;
                e4a e4aVar2 = (e4a) obj5;
                tme tmeVar = (tme) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    hf0 hf0Var = new hf0(str, str, null);
                    String strD0 = ual.d0(R.string.settings_accent_default, uu5Var3);
                    float f = kf0Var == kf0.q ? 0.6666667f : 1.7777778f;
                    boolean z3 = kf0Var == kf0.t;
                    boolean z4 = str2 == null;
                    boolean zG = uu5Var3.g(e4aVar2) | uu5Var3.i(tmeVar);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        objT = new qg0(tmeVar, e4aVar2, (byte) 1);
                        uu5Var3.t0(objT);
                    }
                    o7g.w(hf0Var, strD0, f, z3, z4, (et5) objT, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 1:
                et5 et5Var3 = (et5) obj8;
                et5 et5Var4 = (et5) obj7;
                e4a e4aVar3 = (e4a) obj5;
                x01 x01Var = (x01) obj6;
                e4a e4aVar4 = (e4a) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 28.0f, 7);
                    bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var4, 6);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    uu5Var4.i0(1954814186);
                    for (hw0 hw0Var : ((rkg) e4aVar3.getValue()).b) {
                        wv0 wv0Var = hw0Var.a;
                        boolean z5 = wv0Var == ((rkg) e4aVar3.getValue()).a;
                        boolean z6 = ((rkg) e4aVar3.getValue()).b(wv0Var) && wv0Var != ((rkg) e4aVar3.getValue()).a;
                        boolean zContains = ((rkg) e4aVar3.getValue()).d.contains(wv0Var);
                        boolean z7 = ((rkg) e4aVar3.getValue()).c;
                        boolean zG2 = uu5Var4.g(e4aVar3) | uu5Var4.g(et5Var3) | uu5Var4.g(et5Var4) | uu5Var4.i(x01Var) | uu5Var4.i(hw0Var);
                        Object objT2 = uu5Var4.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new pw(hw0Var, et5Var3, et5Var4, x01Var, e4aVar3, e4aVar4, (byte) 1);
                            uu5Var4.t0(objT2);
                        }
                        et5 et5Var5 = (et5) objT2;
                        boolean zG3 = uu5Var4.g(e4aVar3) | uu5Var4.i(x01Var) | uu5Var4.i(hw0Var);
                        Object objT3 = uu5Var4.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new u01((Object) hw0Var, (Object) x01Var, (Object) e4aVar3, (byte) 0);
                            uu5Var4.t0(objT3);
                        }
                        hoe.v(hw0Var, z5, z6, zContains, z7, et5Var5, (et5) objT3, uu5Var4, 0);
                    }
                    b3.t(uu5Var4, false, pr9Var, 4.0f, uu5Var4);
                    boolean zG4 = uu5Var4.g(et5Var3) | uu5Var4.g(et5Var4);
                    Object objT4 = uu5Var4.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new jf(et5Var3, et5Var4, (byte) 2);
                        uu5Var4.t0(objT4);
                    }
                    sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 50.0f);
                    z3g z3gVar = new z3g(13.0f, 13.0f, 13.0f, 13.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j((et5) objT4, sr9VarH, false, z3gVar, qr1.b(dbg.l0(uu5Var4), ((pl8) uu5Var4.k(sl8.a)).a.q, 0L, 0L, uu5Var4, 12), null, null, null, null, dok.v, uu5Var4, 805306416, 484);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 2:
                pq2 pq2Var = (pq2) obj7;
                yth ythVar = (yth) obj6;
                String str3 = (String) obj8;
                e4a e4aVar5 = (e4a) obj5;
                e4a e4aVar6 = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    cz2 cz2Var = pyk.o;
                    boolean zG5 = uu5Var5.g(pq2Var) | uu5Var5.i(ythVar);
                    Object objT5 = uu5Var5.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new qq2(pq2Var, ythVar, e4aVar5, (byte) 0);
                        uu5Var5.t0(objT5);
                    }
                    o7g.o(cz2Var, (et5) objT5, null, pyk.p, null, false, null, null, uu5Var5, 3078, 500);
                    if (str3 != null) {
                        uu5Var5.i0(1687428187);
                        cz2 cz2VarN = ul8.N(-1006467798, new yk(str3, b3), uu5Var5);
                        Object objT6 = uu5Var5.T();
                        if (objT6 == jy1Var) {
                            objT6 = new nl1(e4aVar5, e4aVar6, (byte) 1);
                            uu5Var5.t0(objT6);
                        }
                        o7g.o(cz2VarN, (et5) objT6, null, pyk.q, null, false, null, null, uu5Var5, 3126, 500);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(1687876013);
                        uu5Var5.r(false);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 3:
                j31 j31Var = (j31) obj7;
                wd3 wd3Var = (wd3) obj6;
                e4a e4aVar7 = (e4a) obj5;
                String str4 = (String) obj8;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    sr9 sr9VarH0 = leg.H0(hoe.N(ttf.c(ttf.f(pr9Var, 1.0f), ((Boolean) uu5Var6.k(qf2.b)).booleanValue() ? 1.0f : 0.8f)), 20.0f, 0.0f, 2);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var6, 0);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarH0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var6, bo2VarA2);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var6, scbVarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var6, numValueOf);
                    tl8.K(uu5Var6);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var6, sr9VarF1);
                    if (j31Var == null) {
                        uu5Var6.i0(1664327730);
                        qf2.d(0, 30, null, uu5Var6, null, ual.d0(R.string.profile_backdrop_library, uu5Var6), null, false);
                        uu5Var = uu5Var6;
                        String str5 = ((rd3) e4aVar7.getValue()).a;
                        boolean zI = uu5Var.i(wd3Var);
                        Object objT7 = uu5Var.T();
                        if (zI || objT7 == jy1Var) {
                            objT7 = new un(1, wd3Var, wd3.class, "onQueryChange", "onQueryChange(Ljava/lang/String;)V", 0, (byte) 15);
                            uu5Var.t0(objT7);
                        }
                        String strD1 = ual.d0(R.string.share_card_screen_background_search, uu5Var);
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        gt5 gt5Var2 = (gt5) ((fu5) objT7);
                        boolean zI2 = uu5Var.i(wd3Var);
                        Object objT8 = uu5Var.T();
                        if (zI2 || objT8 == jy1Var) {
                            objT8 = new qi((Object) wd3Var, (byte) 23);
                            uu5Var.t0(objT8);
                        }
                        as4.d(str5, gt5Var2, strD1, sr9VarF, (et5) objT8, uu5Var, 3072);
                        z = false;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var6;
                        uu5Var.i0(1664803890);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        scb scbVarM3 = uu5Var.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var, uu5Var, xhdVarA);
                        tl8.P(e00Var2, uu5Var, scbVarM3);
                        tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                        tl8.P(e00Var4, uu5Var, sr9VarF2);
                        boolean zI3 = uu5Var.i(wd3Var);
                        Object objT9 = uu5Var.T();
                        if (zI3 || objT9 == jy1Var) {
                            objT9 = new yh(0, wd3Var, wd3.class, "closeTitle", "closeTitle()V", 0, (byte) 13);
                            uu5Var.t0(objT9);
                        }
                        ick.g((et5) ((fu5) objT9), null, false, null, null, null, lyb.j, uu5Var, 1572864, 62);
                        r4h.b(j31Var.c, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, 0, 24960, 110590);
                        uu5Var.r(true);
                        z = false;
                        uu5Var.r(false);
                    }
                    sr9 sr9VarJ1 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, 16.0f, 0.0f, 0.0f, 13);
                    wa9 wa9VarC = tn1.c(xe8.u, z);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarJ1);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, wa9VarC);
                    tl8.P(e00Var2, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF3);
                    if (j31Var == null) {
                        uu5Var.i0(752686077);
                        rd3 rd3Var = (rd3) e4aVar7.getValue();
                        boolean zI4 = uu5Var.i(wd3Var);
                        Object objT10 = uu5Var.T();
                        if (zI4 || objT10 == jy1Var) {
                            objT10 = new un(1, wd3Var, wd3.class, "openTitle", "openTitle(Lcom/cinopsys/movieshows/data/repository/BackgroundTitle;)V", 0, (byte) 16);
                            uu5Var.t0(objT10);
                        }
                        gt5 gt5Var3 = (gt5) ((fu5) objT10);
                        boolean zI5 = uu5Var.i(wd3Var);
                        Object objT11 = uu5Var.T();
                        if (zI5 || objT11 == jy1Var) {
                            objT11 = new yh(0, wd3Var, wd3.class, "retrySearch", "retrySearch()V", 0, (byte) 14);
                            uu5Var.t0(objT11);
                        }
                        yy1.E(rd3Var, gt5Var3, (et5) ((fu5) objT11), uu5Var, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(752809333);
                        rd3 rd3Var2 = (rd3) e4aVar7.getValue();
                        boolean zI6 = uu5Var.i(wd3Var) | uu5Var.g(j31Var);
                        Object objT12 = uu5Var.T();
                        if (zI6 || objT12 == jy1Var) {
                            objT12 = new m12(wd3Var, j31Var, (byte) 10);
                            uu5Var.t0(objT12);
                        }
                        yy1.b(rd3Var2, str4, gt5Var, (et5) objT12, uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    uu5Var.r(true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 4:
                e4a e4aVar8 = (e4a) obj5;
                b41 b41Var = (b41) obj8;
                Context context = (Context) obj7;
                e4a e4aVar9 = (e4a) obj6;
                ti8 ti8Var = (ti8) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    int i3 = 0;
                    for (Object obj9 : ((uj4) e4aVar8.getValue()).b) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        ni4 ni4Var = (ni4) obj9;
                        if (i3 > 0) {
                            uu5Var7.i0(1494673657);
                            z2 = false;
                            hoe.m(0, uu5Var7);
                        } else {
                            z2 = false;
                            uu5Var7.i0(-909739589);
                        }
                        uu5Var7.r(z2);
                        String str6 = ni4Var.a;
                        boolean z8 = ni4Var.f;
                        e4a e4aVar10 = e4aVar8;
                        j71 j71Var = new j71(str6, ni4Var.c, ni4Var.d, ni4Var.e, i3 == 0 && !z8, z8);
                        jw6 jw6VarV = ez1.v();
                        boolean zG6 = uu5Var7.g(e4aVar10) | uu5Var7.i(b41Var) | uu5Var7.i(ni4Var);
                        Object objT13 = uu5Var7.T();
                        if (zG6 || objT13 == jy1Var) {
                            objT13 = new u01((Object) b41Var, (Object) ni4Var, (Object) e4aVar10, (byte) 13);
                            uu5Var7.t0(objT13);
                        }
                        et5 et5Var6 = (et5) objT13;
                        boolean zG7 = uu5Var7.g(e4aVar10) | uu5Var7.i(context) | uu5Var7.i(b41Var) | uu5Var7.i(ni4Var);
                        Object objT14 = uu5Var7.T();
                        if (zG7 || objT14 == jy1Var) {
                            t01 t01Var = new t01((Object) context, (Object) b41Var, (Object) ni4Var, e4aVar10, (byte) 3);
                            uu5Var7.t0(t01Var);
                            objT14 = t01Var;
                        }
                        et5 et5Var7 = (et5) objT14;
                        boolean zG8 = uu5Var7.g(e4aVar9) | uu5Var7.i(ni4Var) | uu5Var7.i(ti8Var) | uu5Var7.i(b41Var);
                        Object objT15 = uu5Var7.T();
                        if (zG8 || objT15 == jy1Var) {
                            e4a e4aVar11 = e4aVar9;
                            objT15 = new t01((Object) ni4Var, (Object) ti8Var, (Object) b41Var, e4aVar11, (byte) 4);
                            e4aVar = e4aVar11;
                            uu5Var7.t0(objT15);
                        } else {
                            e4aVar = e4aVar9;
                        }
                        et5 et5Var8 = (et5) objT15;
                        if (z8) {
                            uu5Var7.i0(-908315946);
                            uu5Var7.r(false);
                            et5Var = null;
                        } else {
                            uu5Var7.i0(-908303886);
                            boolean zI7 = uu5Var7.i(b41Var) | uu5Var7.i(ni4Var);
                            Object objT16 = uu5Var7.T();
                            if (zI7 || objT16 == jy1Var) {
                                objT16 = new m12(b41Var, ni4Var, (byte) 16);
                                uu5Var7.t0(objT16);
                            }
                            uu5Var7.r(false);
                            et5Var = (et5) objT16;
                        }
                        hoe.l(j71Var, jw6VarV, et5Var6, et5Var7, et5Var8, et5Var, null, uu5Var7, 0);
                        e4aVar9 = e4aVar;
                        e4aVar8 = e4aVar10;
                        i3 = i4;
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 5:
                n85 n85Var = (n85) obj8;
                gt5 gt5Var4 = (gt5) obj7;
                gt5 gt5Var5 = (gt5) obj6;
                wt5 wt5Var = (wt5) obj5;
                gt5 gt5Var6 = (gt5) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var8.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    boolean zG9 = uu5Var8.g(gt5Var6) | uu5Var8.g(n85Var);
                    Object objT17 = uu5Var8.T();
                    if (zG9 || objT17 == jy1Var) {
                        objT17 = new ik5(gt5Var6, n85Var, (byte) 4);
                        uu5Var8.t0(objT17);
                    }
                    gq4.C(n85Var, gt5Var4, gt5Var5, wt5Var, (et5) objT17, uu5Var8, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 6:
                String str7 = (String) obj8;
                et5 et5Var9 = (et5) obj7;
                Boolean bool = (Boolean) obj6;
                et5 et5Var10 = (et5) obj5;
                et5 et5Var11 = (et5) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    uu5Var9.b0();
                    return woiVar;
                }
                pr9 pr9Var2 = pr9.q;
                sr9 sr9VarJ2 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var2, 1.0f), bf3.a0(uu5Var9), true), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var9, 0);
                int iHashCode5 = Long.hashCode(uu5Var9.U);
                scb scbVarM5 = uu5Var9.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var9, sr9VarJ2);
                u03.d.getClass();
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                e00 e00Var5 = akd.y;
                tl8.P(e00Var5, uu5Var9, bo2VarA3);
                e00 e00Var6 = akd.x;
                tl8.P(e00Var6, uu5Var9, scbVarM5);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                e00 e00Var7 = akd.z;
                tl8.P(e00Var7, uu5Var9, numValueOf2);
                tl8.K(uu5Var9);
                e00 e00Var8 = akd.w;
                tl8.P(e00Var8, uu5Var9, sr9VarF4);
                r4h.b(str7, leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var9).h, uu5Var9, 1572912, 24960, 110524);
                sr9 sr9VarH1 = leg.H0(ayc.q(ttf.f(pr9Var2, 1.0f), false, null, null, et5Var9, 15), 0.0f, 16.0f, 1);
                qg1 qg1Var = xe8.E;
                ce0 ce0Var = jn4.a;
                xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var9, 48);
                int iHashCode6 = Long.hashCode(uu5Var9.U);
                scb scbVarM6 = uu5Var9.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var9, sr9VarH1);
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                tl8.P(e00Var5, uu5Var9, xhdVarA2);
                tl8.P(e00Var6, uu5Var9, scbVarM6);
                tb2.x(iHashCode6, uu5Var9, e00Var7, uu5Var9);
                tl8.P(e00Var8, uu5Var9, sr9VarF5);
                rs6.a(cz1.i0(), null, ttf.p(pr9Var2, 24.0f), 0L, uu5Var9, 48, 8);
                ayc.k(uu5Var9, ttf.t(pr9Var2, 16.0f));
                r4h.b(ual.d0(R.string.edit_list, uu5Var9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var9).j, uu5Var9, 0, 0, 131070);
                uu5Var9.r(true);
                if (bool != null) {
                    uu5Var9.i0(-1589936211);
                    sr9 sr9VarH2 = leg.H0(ayc.q(ttf.f(pr9Var2, 1.0f), false, null, null, et5Var10, 15), 0.0f, 16.0f, 1);
                    xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var9, 48);
                    int iHashCode7 = Long.hashCode(uu5Var9.U);
                    scb scbVarM7 = uu5Var9.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var9, sr9VarH2);
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var5, uu5Var9, xhdVarA3);
                    tl8.P(e00Var6, uu5Var9, scbVarM7);
                    tb2.x(iHashCode7, uu5Var9, e00Var7, uu5Var9);
                    tl8.P(e00Var8, uu5Var9, sr9VarF6);
                    rs6.a(yy1.f0(), null, ttf.p(pr9Var2, 24.0f), 0L, uu5Var9, 48, 8);
                    ayc.k(uu5Var9, ttf.t(pr9Var2, 16.0f));
                    r4h.b(ual.d0(bool.booleanValue() ? R.string.list_progress_hide : R.string.list_progress_show, uu5Var9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var9).j, uu5Var9, 0, 0, 131070);
                    uu5Var9.r(true);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.i0(-1589107829);
                    uu5Var9.r(false);
                }
                sr9 sr9VarH3 = leg.H0(ayc.q(ttf.f(pr9Var2, 1.0f), false, null, null, et5Var11, 15), 0.0f, 16.0f, 1);
                xhd xhdVarA4 = uhd.a(ce0Var, qg1Var, uu5Var9, 48);
                int iHashCode8 = Long.hashCode(uu5Var9.U);
                scb scbVarM8 = uu5Var9.m();
                sr9 sr9VarF7 = v7h.f0(uu5Var9, sr9VarH3);
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                tl8.P(e00Var5, uu5Var9, xhdVarA4);
                tl8.P(e00Var6, uu5Var9, scbVarM8);
                tb2.x(iHashCode8, uu5Var9, e00Var7, uu5Var9);
                tl8.P(e00Var8, uu5Var9, sr9VarF7);
                rs6.a(hz1.b0(), null, ttf.p(pr9Var2, 24.0f), akd.n(uu5Var9).w, uu5Var9, 48, 0);
                ayc.k(uu5Var9, ttf.t(pr9Var2, 16.0f));
                r4h.b(ual.d0(R.string.delete_list, uu5Var9), null, akd.n(uu5Var9).w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var9).j, uu5Var9, 0, 0, 131066);
                uu5Var9.r(true);
                uu5Var9.r(true);
                return woiVar;
            case 7:
                return a(obj, obj2, obj3);
            case 8:
                String str8 = (String) obj8;
                String str9 = (String) obj7;
                String str10 = (String) obj6;
                wt5 wt5Var2 = (wt5) obj5;
                ypa ypaVar = (ypa) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    if (str8 != null) {
                        uu5Var10.i0(-105952246);
                        i = 2;
                        k2a.o(str8, false, uu5Var10, 0, 2);
                    } else {
                        i = 2;
                        uu5Var10.i0(1010478424);
                    }
                    uu5Var10.r(false);
                    if (str9 != null) {
                        uu5Var10.i0(-105950074);
                        k2a.m(str9, false, uu5Var10, 0, i);
                    } else {
                        uu5Var10.i0(1010541912);
                    }
                    uu5Var10.r(false);
                    if (str10 == null || wt5Var2 == null) {
                        uu5Var10.i0(1010687736);
                        uu5Var10.r(false);
                    } else {
                        uu5Var10.i0(1010607012);
                        k2a.n(ypaVar, str10, wt5Var2, false, uu5Var10, 0, 8);
                        uu5Var10.r(false);
                    }
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 9:
                tj2 tj2Var = (tj2) obj7;
                fta ftaVar = (fta) obj6;
                gt5 gt5Var7 = (gt5) obj4;
                String str11 = (String) obj8;
                e4a e4aVar12 = (e4a) obj5;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    String strD2 = ual.d0(R.string.liked_lists, uu5Var11);
                    jw6 jw6VarS = gq4.S();
                    boolean zQ = k2a.q(e4aVar12, "profile_liked_lists");
                    boolean zI8 = uu5Var11.i(tj2Var);
                    Object objT18 = uu5Var11.T();
                    byte b4 = 5;
                    if (zI8 || objT18 == jy1Var) {
                        objT18 = new wsa(tj2Var, (byte) 5);
                        uu5Var11.t0(objT18);
                    }
                    et5 et5Var12 = (et5) objT18;
                    if (ftaVar.i) {
                        uu5Var11.i0(-1085636642);
                        uu5Var11.r(false);
                        et5Var2 = null;
                    } else {
                        uu5Var11.i0(-1085764579);
                        boolean zG10 = uu5Var11.g(gt5Var7) | uu5Var11.g(str11) | uu5Var11.g(ftaVar);
                        Object objT19 = uu5Var11.T();
                        if (zG10 || objT19 == jy1Var) {
                            objT19 = new zi9(gt5Var7, str11, ftaVar, b4);
                            uu5Var11.t0(objT19);
                        }
                        uu5Var11.r(false);
                        et5Var2 = (et5) objT19;
                    }
                    vbb.c(strD2, jw6VarS, zQ, et5Var12, et5Var2, null, ul8.N(1998819485, new bta(ftaVar, gt5Var7), uu5Var11), uu5Var11, 1572864, 32);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 10:
                return c(obj, obj2, obj3);
            case 11:
                return e(obj, obj2, obj3);
            case 12:
                return f(obj, obj2, obj3);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return h(obj, obj2, obj3);
            case 14:
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) obj8;
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((fob) obj2).getClass();
                concurrentLinkedQueue.add(new zbd(ujcVar));
                ((aca) obj7).getClass();
                aca.a((ArrayList) obj6, concurrentLinkedQueue, (gt5) obj5, (gt5) obj4);
                return woiVar;
            case 15:
                return k(obj, obj2, obj3);
            case 16:
                return l(obj, obj2, obj3);
            case 17:
                return m(obj, obj2, obj3);
            case 18:
                return s(obj, obj2, obj3);
            case 19:
                return t(obj, obj2, obj3);
            case 20:
                return u(obj, obj2, obj3);
            case 21:
                return v(obj, obj2, obj3);
            default:
                vqi vqiVar = (vqi) obj8;
                wqi wqiVar = (wqi) obj7;
                Context context2 = (Context) obj6;
                l7k l7kVar = (l7k) obj5;
                List list = (List) obj4;
                co2 co2Var = (co2) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                co2Var.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? uu5Var12.g(co2Var) : uu5Var12.i(co2Var) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    boolean z9 = vqiVar.e;
                    tx5 tx5Var = tx5.a;
                    if (z9) {
                        uu5Var12.i0(1675992852);
                        a7e.p0(wqiVar.b, k2g.w(wj7.Z(a7e.V0(a7e.L0(tx5Var), 26.0f), 6.0f, 0.0f), xuh.y(context2, "cinopsys://progress/shows/watching")), new s5h(l7kVar.b.c(), new e6h(qt.D(13)), new no5(500), 120), 1, uu5Var12, 3072, 0);
                        uu5Var2 = uu5Var12;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var12;
                        uu5Var2.i0(1676448366);
                        uu5Var2.r(false);
                    }
                    if (list.isEmpty()) {
                        uu5Var2.i0(1676489596);
                        k2g.k(a7e.L0(new nb6(e74.a)), tm.e, ul8.N(-239230364, new d9h(wqiVar, l7kVar, b3), uu5Var2), uu5Var2, 384, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1676722158);
                        uu5Var2.r(false);
                    }
                    ArrayList arrayListD0 = ql2.D0(list, vqiVar.a);
                    int size = arrayListD0.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj10 = arrayListD0.get(i5);
                        i5++;
                        int i6 = i2 + 1;
                        if (i2 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        vbb.L(wj7.a0(a7e.L0(tx5Var), i2 == 0 ? 0.0f : 8.0f), 0, ul8.N(-556412265, new dne(vqiVar, (List) obj10, wqiVar, b2), uu5Var2), uu5Var2, 3072, 6);
                        i2 = i6;
                    }
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ tg0(j31 j31Var, wd3 wd3Var, e4a e4aVar, String str, gt5 gt5Var) {
        this.q = (byte) 3;
        this.v = j31Var;
        this.w = wd3Var;
        this.t = e4aVar;
        this.u = str;
        this.x = gt5Var;
    }

    public /* synthetic */ tg0(byte b, e4a e4aVar, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = e4aVar;
        this.w = obj3;
        this.x = obj4;
    }

    public /* synthetic */ tg0(pq2 pq2Var, yth ythVar, String str, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 2;
        this.v = pq2Var;
        this.w = ythVar;
        this.u = str;
        this.t = e4aVar;
        this.x = e4aVar2;
    }

    public /* synthetic */ tg0(ll8 ll8Var, String str, e4a e4aVar, gt5 gt5Var, gt5 gt5Var2) {
        this.q = (byte) 7;
        this.v = ll8Var;
        this.u = str;
        this.t = e4aVar;
        this.w = gt5Var;
        this.x = gt5Var2;
    }

    public /* synthetic */ tg0(e4a e4aVar, b41 b41Var, Context context, e4a e4aVar2, ti8 ti8Var) {
        this.q = (byte) 4;
        this.t = e4aVar;
        this.u = b41Var;
        this.v = context;
        this.w = e4aVar2;
        this.x = ti8Var;
    }

    public /* synthetic */ tg0(pxa pxaVar, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4) {
        this.q = (byte) 13;
        this.u = pxaVar;
        this.t = e4aVar;
        this.v = e4aVar2;
        this.w = e4aVar3;
        this.x = e4aVar4;
    }

    public /* synthetic */ tg0(qza qzaVar, tj2 tj2Var, gt5 gt5Var, nb1 nb1Var, e4a e4aVar) {
        this.q = (byte) 11;
        this.u = qzaVar;
        this.v = tj2Var;
        this.w = gt5Var;
        this.x = nb1Var;
        this.t = e4aVar;
    }

    public /* synthetic */ tg0(k9g k9gVar, cn2 cn2Var, String str, String str2, ut5 ut5Var) {
        this.q = (byte) 20;
        this.w = k9gVar;
        this.t = cn2Var;
        this.u = str;
        this.v = str2;
        this.x = ut5Var;
    }

    public /* synthetic */ tg0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = obj4;
        this.x = obj5;
    }

    public /* synthetic */ tg0(String str, kf0 kf0Var, String str2, e4a e4aVar, tme tmeVar) {
        this.q = (byte) 0;
        this.u = str;
        this.w = kf0Var;
        this.v = str2;
        this.t = e4aVar;
        this.x = tmeVar;
    }
}
