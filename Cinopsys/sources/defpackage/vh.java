package defpackage;

import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vh implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ vh(ut5 ut5Var, aa3 aa3Var, vt5 vt5Var, et5 et5Var) {
        this.q = (byte) 11;
        this.t = ut5Var;
        this.u = aa3Var;
        this.v = vt5Var;
        this.w = et5Var;
    }

    private final Object A(Object obj, Object obj2, Object obj3) {
        List list = (List) this.t;
        qhb qhbVar = (qhb) this.v;
        gt5 gt5Var = (gt5) this.w;
        e4a e4aVar = (e4a) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        boolean z = false;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            ArrayList arrayListF1 = ql2.f1(bn1.N(null), list);
            int size = arrayListF1.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                qhb qhbVar2 = (qhb) arrayListF1.get(i);
                boolean zE = uu5Var.e(qhbVar2 == null ? -1 : qhbVar2.ordinal()) | uu5Var.e(qhbVar == null ? -1 : qhbVar.ordinal());
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (zE || objT == jy1Var) {
                    objT = new xva(qhbVar2, qhbVar, (byte) 2);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarB = a8e.b(pr9.q, z, (gt5) objT);
                cz2 cz2VarN = ul8.N(-1529141945, new om5(qhbVar2, (byte) 14), uu5Var);
                boolean zG = uu5Var.g(gt5Var) | uu5Var.e(qhbVar2 != null ? qhbVar2.ordinal() : -1);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new zi9(gt5Var, qhbVar2, e4aVar, (byte) 9);
                    uu5Var.t0(objT2);
                }
                o7g.o(cz2VarN, (et5) objT2, sr9VarB, null, ul8.N(707481675, new jja(qhbVar2, qhbVar, (byte) 5), uu5Var), false, null, null, uu5Var, 24582, 488);
                i = i2;
                z = z;
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        mx6 mx6Var = (mx6) this.t;
        bx1 bx1Var = (bx1) this.u;
        gt5 gt5Var = (gt5) this.v;
        et5 et5Var = (et5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
            qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.calendar_show_type, uu5Var), null, false);
            sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
            ee0 ee0Var = new ee0(1.0f, true, new ds());
            boolean zI = uu5Var.i(mx6Var) | uu5Var.e(bx1Var.ordinal()) | uu5Var.g(gt5Var) | uu5Var.g(et5Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new mf(mx6Var, (Enum) bx1Var, gt5Var, et5Var, (byte) 3);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarG, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24576, 0, 1006);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        gvc gvcVar = (gvc) this.t;
        Integer num = (Integer) this.u;
        Integer num2 = (Integer) this.v;
        ut5 ut5Var = (ut5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        boolean zY = uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16);
        woi woiVar = woi.a;
        if (!zY) {
            uu5Var.b0();
            return woiVar;
        }
        if (gvcVar != null && num != null && num2 != null && ut5Var != null) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 0.0f, 13));
            boolean zG = uu5Var.g(ut5Var) | uu5Var.g(num) | uu5Var.g(num2);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new u01((Object) ut5Var, (Object) num, (Object) num2, (byte) 19);
                uu5Var.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarH, false, null, null, (et5) objT, 15), 8.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 48);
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
            String strR0 = ql2.R0(ze0.M0(new String[]{gvcVar.g, gvcVar.a}), " · ", null, null, null, 62);
            zk4 zk4Var = sl8.a;
            r4h.b(strR0, new xj7(1.0f, true), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 1572864, 24960, 110524);
            rs6.a(lt4.H(), ual.d0(R.string.open_episode, uu5Var), ttf.p(pr9Var, 20.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 0, 0);
            uu5Var.r(true);
        }
        return woiVar;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        h75 h75Var = (h75) this.t;
        gt5 gt5Var = (gt5) this.u;
        e1g e1gVar = (e1g) this.v;
        ck5 ck5Var = (ck5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        byte b = 0;
        byte b2 = 1;
        boolean zY = uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16);
        woi woiVar = woi.a;
        if (!zY) {
            uu5Var.b0();
            return woiVar;
        }
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new qs3(ck5Var, null, b2);
            uu5Var.t0(objT);
        }
        jn4.h((ut5) objT, uu5Var, woiVar);
        String str = h75Var.z;
        boolean zG = uu5Var.g(gt5Var);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            objT2 = new u65(gt5Var, b);
            uu5Var.t0(objT2);
        }
        gt5 gt5Var2 = (gt5) objT2;
        boolean zG2 = uu5Var.g(e1gVar) | uu5Var.g(gt5Var);
        Object objT3 = uu5Var.T();
        if (zG2 || objT3 == jy1Var) {
            objT3 = new m12(e1gVar, gt5Var, (byte) 24);
            uu5Var.t0(objT3);
        }
        n7b.G(str, gt5Var2, (et5) objT3, ck5Var, ual.d0(R.string.search_titles_placeholder, uu5Var), 40.0f, leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7), uu5Var, 1772544);
        return woiVar;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        mx6 mx6Var = (mx6) this.t;
        e84 e84Var = (e84) this.u;
        gt5 gt5Var = (gt5) this.v;
        et5 et5Var = (et5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
            qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.anime_type, uu5Var), null, false);
            sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
            ee0 ee0Var = new ee0(1.0f, true, new ds());
            boolean zI = uu5Var.i(mx6Var) | uu5Var.e(e84Var.ordinal()) | uu5Var.g(gt5Var) | uu5Var.g(et5Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new mf(mx6Var, (Enum) e84Var, gt5Var, et5Var, (byte) 12);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarG, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24576, 0, 1006);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        mx6 mx6Var = (mx6) this.t;
        na4 na4Var = (na4) this.u;
        gt5 gt5Var = (gt5) this.v;
        et5 et5Var = (et5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
            qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.movie_type, uu5Var), null, false);
            sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
            ee0 ee0Var = new ee0(1.0f, true, new ds());
            boolean zI = uu5Var.i(mx6Var) | uu5Var.e(na4Var.ordinal()) | uu5Var.g(gt5Var) | uu5Var.g(et5Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new mf(mx6Var, (Enum) na4Var, gt5Var, et5Var, (byte) 13);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarG, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24576, 0, 1006);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0164  */
    private final Object k(Object obj, Object obj2, Object obj3) {
        jy1 jy1Var;
        boolean zG;
        Object objT;
        e4a e4aVar = (e4a) this.u;
        mx6 mx6Var = (mx6) this.t;
        gt5 gt5Var = (gt5) this.v;
        et5 et5Var = (et5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
            String strD0 = ual.d0(R.string.filter_watch_providers, uu5Var);
            String strD1 = ual.d0(R.string.clear_all, uu5Var);
            boolean z = !((Set) e4aVar.getValue()).isEmpty();
            boolean zG2 = uu5Var.g(e4aVar);
            Object objT2 = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (zG2 || objT2 == jy1Var2) {
                objT2 = new l94(e4aVar, (byte) 22);
                uu5Var.t0(objT2);
            }
            qf2.d(0, 2, (et5) objT2, uu5Var, null, strD0, strD1, z);
            v56 v56Var = new v56(4);
            sr9 sr9VarI = b3.i(1.0f, ttf.j(ttf.f(pr9Var, 1.0f), 0.0f, 420.0f, 1), false);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(8.0f, true, new ds());
            boolean zI = uu5Var.i(mx6Var) | uu5Var.g(e4aVar);
            Object objT3 = uu5Var.T();
            if (zI) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT3 == jy1Var) {
                }
                jy1 jy1Var3 = jy1Var;
                jn4.n(v56Var, sr9VarI, null, null, ee0Var2, ee0Var, null, false, null, null, (gt5) objT3, uu5Var, 1769472, 1948);
                zG = uu5Var.g(gt5Var) | uu5Var.g(e4aVar) | uu5Var.g(et5Var);
                objT = uu5Var.T();
                if (zG || objT == jy1Var3) {
                    objT = new ic5((byte) 0, et5Var, gt5Var, e4aVar);
                    uu5Var.t0(objT);
                }
                qf2.c((et5) objT, uu5Var, 0);
                uu5Var.r(true);
            }
            objT3 = new zh1(mx6Var, e4aVar, (byte) 25);
            uu5Var.t0(objT3);
            jy1 jy1Var4 = jy1Var;
            jn4.n(v56Var, sr9VarI, null, null, ee0Var2, ee0Var, null, false, null, null, (gt5) objT3, uu5Var, 1769472, 1948);
            zG = uu5Var.g(gt5Var) | uu5Var.g(e4aVar) | uu5Var.g(et5Var);
            objT = uu5Var.T();
            if (zG) {
                objT = new ic5((byte) 0, et5Var, gt5Var, e4aVar);
                uu5Var.t0(objT);
            } else {
                objT = new ic5((byte) 0, et5Var, gt5Var, e4aVar);
                uu5Var.t0(objT);
            }
            qf2.c((et5) objT, uu5Var, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        mx6 mx6Var = (mx6) this.t;
        zb4 zb4Var = (zb4) this.u;
        gt5 gt5Var = (gt5) this.v;
        et5 et5Var = (et5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
            qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.show_type, uu5Var), null, false);
            sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
            ee0 ee0Var = new ee0(1.0f, true, new ds());
            boolean zI = uu5Var.i(mx6Var) | uu5Var.e(zb4Var.ordinal()) | uu5Var.g(gt5Var) | uu5Var.g(et5Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new mf(mx6Var, (Enum) zb4Var, gt5Var, et5Var, (byte) 14);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarG, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24576, 0, 1006);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        j27 j27Var = (j27) this.t;
        rke rkeVar = (rke) this.u;
        d17 d17Var = (d17) this.v;
        rke rkeVar2 = (rke) this.w;
        int iIntValue = ((Integer) obj).intValue();
        uu5 uu5Var = (uu5) obj2;
        int iIntValue2 = ((Integer) obj3).intValue();
        if ((iIntValue2 & 6) == 0) {
            iIntValue2 |= uu5Var.e(iIntValue) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
            hf5 hf5VarS = j27Var.s(iIntValue);
            lie lieVarQ = j27Var.Q(iIntValue);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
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
            ch2.d(rkeVar, d17Var, 3, 936, hf5VarS, false, 0, false, null, uu5Var, 3072, 480);
            if (lieVarQ != null) {
                bvc.p(72.0f, 484262461, uu5Var, uu5Var, pr9Var);
                ch2.i(rkeVar2, d17Var, lieVarQ, hf5VarS, null, false, uu5Var, 0, 48);
                uu5Var = uu5Var;
                uu5Var.r(false);
            } else {
                uu5Var.i0(484385469);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        ej9 ej9Var = (ej9) this.t;
        do7 do7Var = (do7) this.w;
        au6 au6Var = (au6) this.u;
        s7g s7gVar = (s7g) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            gk7.g(ej9Var.c, ej9Var.e, do7Var, au6Var, wpa.e(pr9.q, 0, s7gVar), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        kj9 kj9Var = (kj9) this.t;
        ej9 ej9Var = (ej9) this.u;
        li9 li9Var = (li9) this.v;
        a6a a6aVar = (a6a) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            xg7.c(kj9Var, uu5Var, 0);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
            uu5Var.i0(1866165966);
            Iterator<E> it = kj9Var.b.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                jy1 jy1Var = a13.a;
                if (!zHasNext) {
                    uu5Var.r(false);
                    uu5Var.i0(1866193959);
                    for (qj9 qj9Var : kj9Var.a.d) {
                        v30 v30Var = ej9Var.e;
                        boolean zG = uu5Var.g(qj9Var) | uu5Var.i(a6aVar) | uu5Var.g(li9Var);
                        Object objT = uu5Var.T();
                        if (zG || objT == jy1Var) {
                            objT = new u01((Object) qj9Var, (Object) a6aVar, (Object) li9Var, (byte) 29);
                            uu5Var.t0(objT);
                        }
                        xg7.L(qj9Var, v30Var, (et5) objT, uu5Var, 0);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                    break;
                }
                pj9 pj9Var = (pj9) it.next();
                if (pj9Var instanceof oj9) {
                    uu5Var.i0(281453056);
                    ne6 ne6Var = ((oj9) pj9Var).a;
                    xg7.K(ne6Var, kj9Var.f.u.containsKey(yg7.b0(ne6Var)), ej9Var, li9Var, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    if (!(pj9Var instanceof nj9)) {
                        throw q8k.g(281451754, uu5Var, false);
                    }
                    uu5Var.i0(135250855);
                    nj9 nj9Var = (nj9) pj9Var;
                    String str = ((ne6) ql2.K0(nj9Var.a)).a;
                    uu5Var.f0(281460704, str);
                    oid oidVar = (oid) jk8.R(str, kj9Var.c);
                    v30 v30Var2 = ej9Var.e;
                    boolean zI = uu5Var.i(pj9Var) | uu5Var.i(a6aVar) | uu5Var.g(li9Var);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new u01((Object) nj9Var, (Object) a6aVar, (Object) li9Var, (byte) 28);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zI2 = uu5Var.i(a6aVar) | uu5Var.g(li9Var);
                    Object objT3 = uu5Var.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new fu6((Object) a6aVar, (Object) li9Var, (byte) 20);
                        uu5Var.t0(objT3);
                    }
                    hi9.a(nj9Var, oidVar, v30Var2, et5Var, (gt5) objT3, uu5Var, 0);
                    uu5Var.r(false);
                    uu5Var.r(false);
                }
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        int i;
        zk0 zk0Var = (zk0) this.t;
        un9 un9Var = zk0Var.a;
        String str = (String) this.v;
        l8a l8aVar = (l8a) this.w;
        e4a e4aVar = (e4a) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        byte b = 1;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            Collection<yk0> collection = zk0Var.b;
            k3b k3bVarS0 = xg7.s0(un9Var, str, uu5Var);
            String str2 = (String) k3bVarS0.q;
            String str3 = (String) k3bVarS0.t;
            String strL = null;
            if (collection == null || !collection.isEmpty()) {
                i = 0;
                for (yk0 yk0Var : collection) {
                    if (xg7.v0(yk0Var, (qfg) ((b8a) e4aVar.getValue()).d.get(yk0Var.a)) && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            if (un9Var == un9.u && i >= 2) {
                uu5Var.i0(1543722231);
                strL = ual.e0(R.string.needs_attention_save_count, new Object[]{Integer.valueOf(i)}, uu5Var);
                uu5Var.r(false);
            } else if (un9Var != un9.v || ((k0) collection).b() < 2) {
                uu5Var.i0(611014111);
                uu5Var.r(false);
            } else {
                strL = cg5.l(uu5Var, 1543727664, R.string.needs_attention_retry_all, uu5Var, false);
            }
            String str4 = strL;
            boolean zI = uu5Var.i(zk0Var) | uu5Var.i(l8aVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new ly9(zk0Var, l8aVar, b);
                uu5Var.t0(objT);
            }
            xg7.G(str2, str3, str4, (et5) objT, uu5Var, 0, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        sui suiVar = (sui) this.t;
        String str = (String) this.u;
        String str2 = (String) this.v;
        String str3 = (String) this.w;
        uu5 uu5Var2 = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (suiVar.l) {
                uu5Var2.i0(273073055);
                uh7.D(0, uu5Var2, ual.d0(R.string.profile_follows_you, uu5Var2));
            } else {
                uu5Var2.i0(-124617030);
            }
            uu5Var2.r(false);
            if (str == null) {
                uu5Var2.i0(-124579087);
                uu5Var2.r(false);
                uu5Var = uu5Var2;
            } else {
                uu5Var2.i0(-124579086);
                uu5Var = uu5Var2;
                uh7.r(dtk.n(), str, ual.e0(R.string.profile_member_since_desc, new Object[]{str}, uu5Var2), uu5Var, 0, 0);
                uu5Var.r(false);
            }
            if (str2 == null) {
                uu5Var.i0(-124299839);
            } else {
                uu5Var.i0(-124299838);
                uh7.r(q7b.N(), str2, null, uu5Var, 0, 4);
            }
            uu5Var.r(false);
            if (str3 == null) {
                uu5Var.i0(-124209288);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-124209287);
                uh7.r(gq4.V(), str3, ual.e0(R.string.profile_last_active_desc, new Object[]{str3}, uu5Var), uu5Var, 0, 0);
                uu5Var.r(false);
            }
            utb utbVar = suiVar.m;
            if (utbVar == null) {
                uu5Var.i0(-123769584);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-123769583);
                float fU = zsk.u(utbVar.b, 0, 100) / 100.0f;
                boolean zD = uu5Var.d(fU);
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (zD || objT == jy1Var) {
                    objT = new x22(fU, (byte) 19);
                    uu5Var.t0(objT);
                }
                pr9 pr9Var = pr9.q;
                sr9 sr9VarB = a8e.b(pr9Var, true, (gt5) objT);
                xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
                String str4 = utbVar.a;
                zk4 zk4Var = sl8.a;
                uu5 uu5Var3 = uu5Var;
                r4h.b(str4, new xj7(1.0f, false), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var3, 0, 24960, 110584);
                long j = ((pl8) uu5Var3.k(zk4Var)).a.a;
                long j2 = ((pl8) uu5Var3.k(zk4Var)).a.H;
                sr9 sr9VarH = ttf.h(ttf.t(pr9Var, 56.0f), 4.0f);
                boolean zD2 = uu5Var3.d(fU);
                Object objT2 = uu5Var3.T();
                if (zD2 || objT2 == jy1Var) {
                    objT2 = new h24(fU, (byte) 1);
                    uu5Var3.t0(objT2);
                }
                et5 et5Var = (et5) objT2;
                Object objT3 = uu5Var3.T();
                if (objT3 == jy1Var) {
                    objT3 = new c7a((byte) 21);
                    uu5Var3.t0(objT3);
                }
                r4c.c(et5Var, sr9VarH, j, j2, 0, 0.0f, (gt5) objT3, uu5Var3, 1572912, 48);
                uu5Var3.r(true);
                uu5Var3.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        return woi.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        gt5 gt5Var = (gt5) this.t;
        gt5 gt5Var2 = (gt5) this.u;
        gt5 gt5Var3 = (gt5) this.v;
        pxa pxaVar = (pxa) this.w;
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
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            boolean zG = uu5Var.g(pxaVar) | uu5Var.g(gt5Var) | uu5Var.g(gt5Var2) | uu5Var.g(gt5Var3);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new mf((byte) 27, gt5Var, (Object) pxaVar, (Object) gt5Var2, (Object) gt5Var3);
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1003);
            bvc.s(pr9Var, 20.0f, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        String str = (String) this.t;
        bgb bgbVar = (bgb) this.u;
        gt5 gt5Var = (gt5) this.v;
        gt5 gt5Var2 = (gt5) this.w;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            teb tebVar = bgbVar.c;
            List list = tebVar != null ? tebVar.d : null;
            if (list == null) {
                list = mp4.q;
            }
            boolean z = bgbVar.j;
            boolean zG = uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new py9(gt5Var, (byte) 19);
                uu5Var.t0(objT);
            }
            vbb.a(str, list, z, (et5) objT, gt5Var2, null, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        bgb bgbVar = (bgb) this.u;
        gt5 gt5Var = (gt5) this.v;
        ad5 ad5Var = (ad5) this.w;
        ea6 ea6Var = (ea6) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 8.0f, 16.0f, 8.0f, 1);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            fc5 fc5Var = bgbVar.f;
            boolean zG = uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new u65(gt5Var, (byte) 14);
                uu5Var.t0(objT);
            }
            vbb.j(fc5Var, (gt5) objT, ad5Var, new xj7(1.0f, true), uu5Var, 384);
            if (bgbVar.b().isEmpty()) {
                uu5Var.i0(1020288357);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1019991408);
                List listB = bgbVar.b();
                qhb qhbVar = bgbVar.g;
                qhb qhbVar2 = (qhbVar == null || !bgbVar.b().contains(qhbVar)) ? null : qhbVar;
                boolean zG2 = uu5Var.g(gt5Var);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == jy1Var) {
                    objT2 = new u65(gt5Var, (byte) 15);
                    uu5Var.t0(objT2);
                }
                vbb.K(listB, qhbVar2, (gt5) objT2, ea6Var, null, uu5Var, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object z(Object obj, Object obj2, Object obj3) {
        List list = (List) this.t;
        gt5 gt5Var = (gt5) this.u;
        gt5 gt5Var2 = (gt5) this.v;
        sr9 sr9Var = (sr9) this.w;
        rl7 rl7Var = (rl7) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        rl7Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(rl7Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            vbb.g(list, gt5Var, gt5Var2, rl7Var.a(sr9Var, ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5)), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v19, types: [mx6] */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        uu5 uu5Var2;
        Collection collection;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        final byte b2 = 2;
        woi woiVar = woi.a;
        Object obj4 = this.w;
        Object obj5 = this.v;
        byte b3 = 9;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ea6 ea6Var = (ea6) obj7;
                e4a e4aVar = (e4a) obj6;
                li liVar = (li) obj5;
                do7 do7Var = (do7) obj4;
                q1b q1bVar = (q1b) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                q1bVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var3.g(q1bVar) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var3.b0();
                    return woiVar;
                }
                sr9 sr9VarW = v76.w(n86.l(leg.E0(ttf.d(pr9Var, 1.0f), m26.j(q1bVar, uu5Var3)), ea6Var, 0.0f, uu5Var3), ((pl8) uu5Var3.k(sl8.a)).a.n, qt.e);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                int iHashCode = Long.hashCode(uu5Var3.U);
                scb scbVarM = uu5Var3.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarW);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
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
                ayc.k(uu5Var3, ttf.h(pr9Var, m26.k(q1bVar, uu5Var3)));
                s1b s1bVar = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                ee0 ee0Var = new ee0(8.0f, true, new ds());
                boolean zG = uu5Var3.g(e4aVar) | uu5Var3.i(liVar);
                Object objT = uu5Var3.T();
                if (zG || objT == jy1Var) {
                    objT = new z(e4aVar, liVar, (byte) 7);
                    uu5Var3.t0(objT);
                }
                gk7.d(null, null, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var3, 24960, 0, 1003);
                if (((ei) e4aVar.getValue()).c().isEmpty()) {
                    uu5Var3.i0(-914818537);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-915289427);
                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 8.0f, 0.0f, 2);
                    xhd xhdVarA = uhd.a(jn4.b, xe8.D, uu5Var3, 6);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarH0);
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
                    boolean zI = uu5Var3.i(liVar);
                    Object objT2 = uu5Var3.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new yh(0, liVar, li.class, "toggleSelectAll", "toggleSelectAll()V", 0, (byte) 1);
                        uu5Var3.t0(objT2);
                    }
                    rpe.y((et5) ((fu5) objT2), null, false, null, null, null, ul8.N(328086823, new wb(e4aVar, (byte) 1), uu5Var3), uu5Var3, 805306368, 510);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                }
                Object obj8 = ((ei) e4aVar.getValue()).e;
                if (((ei) e4aVar.getValue()).f) {
                    uu5Var3.i0(-1692074937);
                    up4.a(ual.d0(R.string.error_failed_fetch_list_items, uu5Var3), 0.0f, null, ul8.N(-1381480073, new f6(liVar, (byte) 2), uu5Var3), uu5Var3, 3120, 4);
                    uu5Var3.r(false);
                } else if (obj8 == null) {
                    uu5Var3.i0(-1692061973);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarD);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var, uu5Var3, wa9VarC);
                    tl8.P(e00Var2, uu5Var3, scbVarM3);
                    tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                    tl8.P(e00Var4, uu5Var3, sr9VarF2);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var3, 0, 63);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                } else if (((k0) obj8).isEmpty()) {
                    uu5Var3.i0(-1692057694);
                    up4.a(ual.d0(R.string.add_from_lists_empty, uu5Var3), 0.0f, null, null, uu5Var3, 48, 12);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-913968114);
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 16.0f, 7);
                    boolean zI2 = uu5Var3.i(obj8) | uu5Var3.g(e4aVar) | uu5Var3.i(liVar);
                    Object objT3 = uu5Var3.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new f5(obj8, (Object) liVar, (Object) e4aVar, (byte) 4);
                        uu5Var3.t0(objT3);
                    }
                    gk7.b(sr9VarD2, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT3, uu5Var3, 390, 0, 1016);
                    uu5Var3.r(false);
                }
                uu5Var3.r(true);
                return woiVar;
            case 1:
                kzf kzfVar = (kzf) obj6;
                t00 t00Var = (t00) obj5;
                cz2 cz2Var = (cz2) obj4;
                u20 u20Var = (u20) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? uu5Var4.g(u20Var) : uu5Var4.i(u20Var) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    boolean zG2 = uu5Var4.g(kzfVar) | uu5Var4.i(obj7) | uu5Var4.i(t00Var);
                    Object objT4 = uu5Var4.T();
                    if (zG2 || objT4 == jy1Var) {
                        objT4 = new f5(kzfVar, obj7, t00Var, b3);
                        uu5Var4.t0(objT4);
                    }
                    jn4.d(u20Var, obj7, (gt5) objT4, uu5Var4);
                    y3a y3aVar = t00Var.d;
                    u20Var.getClass();
                    y3aVar.m(obj7, ((v20) u20Var).b);
                    Object objT5 = uu5Var4.T();
                    if (objT5 == jy1Var) {
                        objT5 = new m00(u20Var);
                        uu5Var4.t0(objT5);
                    }
                    cz2Var.n((m00) objT5, obj7, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 2:
                e4a e4aVar2 = (e4a) obj6;
                eb0 eb0Var = (eb0) obj7;
                l76 l76Var = (l76) obj5;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    bb0 bb0Var = (bb0) e4aVar2.getValue();
                    if (bb0Var == null) {
                        uu5Var5.i0(-1484539549);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-1484539548);
                        boolean zI3 = uu5Var5.i(l76Var) | uu5Var5.i(eb0Var);
                        Object objT6 = uu5Var5.T();
                        if (zI3 || objT6 == jy1Var) {
                            objT6 = new z(l76Var, eb0Var, (byte) 17);
                            uu5Var5.t0(objT6);
                        }
                        gt5 gt5Var2 = (gt5) objT6;
                        boolean zG3 = uu5Var5.g(gt5Var);
                        Object objT7 = uu5Var5.T();
                        if (zG3 || objT7 == jy1Var) {
                            objT7 = new ab0(gt5Var, (byte) 0);
                            uu5Var5.t0(objT7);
                        }
                        k2g.b(bb0Var, gt5Var2, (et5) objT7, uu5Var5, 0);
                        uu5Var5.r(false);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 3:
                String str = (String) obj7;
                mg0 mg0Var = (mg0) obj5;
                dw6 dw6Var = (dw6) obj4;
                e4a e4aVar3 = (e4a) obj6;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var6.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    if (str != null) {
                        uu5Var6.i0(1480871948);
                        boolean zI4 = uu5Var6.i(mg0Var) | uu5Var6.e(dw6Var.ordinal());
                        Object objT8 = uu5Var6.T();
                        if (zI4 || objT8 == jy1Var) {
                            objT8 = new e5(mg0Var, dw6Var, (byte) 13);
                            uu5Var6.t0(objT8);
                        }
                        rpe.y((et5) objT8, null, false, null, null, null, dok.t, uu5Var6, 805306368, 510);
                        uu5Var = uu5Var6;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var6;
                        uu5Var.i0(1481093939);
                        uu5Var.r(false);
                    }
                    boolean zE = uu5Var.e(dw6Var.ordinal());
                    Object objT9 = uu5Var.T();
                    if (zE || objT9 == jy1Var) {
                        objT9 = new e5(dw6Var, e4aVar3, (byte) 14);
                        uu5Var.t0(objT9);
                    }
                    ick.g((et5) objT9, null, false, null, null, null, dok.u, uu5Var, 1572864, 62);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 4:
                wv0 wv0Var = (wv0) obj7;
                b40 b40Var = (b40) obj6;
                cz2 cz2Var2 = (cz2) obj5;
                cz2 cz2Var3 = (cz2) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    sr9 sr9VarH1 = leg.H0(ttf.f(pr9Var, 1.0f), 22.0f, 0.0f, 2);
                    be0 be0Var = jn4.c;
                    pg1 pg1Var = xe8.G;
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var7, 0);
                    int iHashCode4 = Long.hashCode(uu5Var7.U);
                    scb scbVarM4 = uu5Var7.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var7, sr9VarH1);
                    u03.d.getClass();
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var7, bo2VarA2);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var7, scbVarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var7, numValueOf2);
                    tl8.K(uu5Var7);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var7, sr9VarF3);
                    u6e.r(wv0Var, b40Var, cz2Var2, uu5Var7, 0, 0);
                    sr9 sr9VarD3 = cg5.d(pr9Var, 16.0f, uu5Var7, pr9Var, 1.0f);
                    do2 do2Var = do2.a;
                    sr9 sr9VarJ0 = leg.J0(bf3.c0(do2Var.b(1.0f, sr9VarD3, false), bf3.a0(uu5Var7), true), 0.0f, 0.0f, 0.0f, 28.0f, 7);
                    bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var7, 0);
                    int iHashCode5 = Long.hashCode(uu5Var7.U);
                    scb scbVarM5 = uu5Var7.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var7, sr9VarJ0);
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(e00Var5, uu5Var7, bo2VarA3);
                    tl8.P(e00Var6, uu5Var7, scbVarM5);
                    tb2.x(iHashCode5, uu5Var7, e00Var7, uu5Var7);
                    tl8.P(e00Var8, uu5Var7, sr9VarF4);
                    cz2Var3.g(do2Var, uu5Var7, 6);
                    uu5Var7.r(true);
                    uu5Var7.r(true);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 5:
                cz2 cz2Var4 = (cz2) obj7;
                wv0 wv0Var2 = (wv0) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var8.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    sr9 sr9VarJ1 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 22.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 28.0f, 7);
                    be0 be0Var2 = jn4.c;
                    pg1 pg1Var2 = xe8.G;
                    bo2 bo2VarA4 = zn2.a(be0Var2, pg1Var2, uu5Var8, 0);
                    int iHashCode6 = Long.hashCode(uu5Var8.U);
                    scb scbVarM6 = uu5Var8.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var8, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var8, bo2VarA4);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var8, scbVarM6);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var8, numValueOf3);
                    tl8.K(uu5Var8);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var8, sr9VarF5);
                    sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var8), true);
                    bo2 bo2VarA5 = zn2.a(be0Var2, pg1Var2, uu5Var8, 0);
                    int iHashCode7 = Long.hashCode(uu5Var8.U);
                    scb scbVarM7 = uu5Var8.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var8, sr9VarC0);
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(e00Var9, uu5Var8, bo2VarA5);
                    tl8.P(e00Var10, uu5Var8, scbVarM7);
                    tb2.x(iHashCode7, uu5Var8, e00Var11, uu5Var8);
                    tl8.P(e00Var12, uu5Var8, sr9VarF6);
                    u6e.r(wv0Var2, new b40(str2), null, uu5Var8, 0, 4);
                    ayc.k(uu5Var8, ttf.h(pr9Var, 14.0f));
                    r4h.b(str3, null, ((pl8) uu5Var8.k(sl8.a)).a.s, null, qt.C(13.5d), null, null, 0L, null, null, qt.D(20), 0, false, 0, 0, null, null, uu5Var8, 24576, 48, 260074);
                    b3.t(uu5Var8, true, pr9Var, 20.0f, uu5Var8);
                    fk2.t(0, cz2Var4, uu5Var8, true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 6:
                v2 v2Var = (v2) obj7;
                final gt5 gt5Var3 = (gt5) obj6;
                final gt5 gt5Var4 = (gt5) obj5;
                final gt5 gt5Var5 = (gt5) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    int i = 0;
                    for (Object obj9 : v2Var) {
                        int i2 = i + 1;
                        if (i < 0) {
                            bn1.b0();
                            throw null;
                        }
                        final m98 m98Var = (m98) obj9;
                        if (i > 0) {
                            uu5Var9.i0(-244786654);
                            hoe.m(0, uu5Var9);
                        } else {
                            uu5Var9.i0(1001565618);
                        }
                        uu5Var9.r(false);
                        String string = m98Var.a.toString();
                        string.getClass();
                        j71 j71Var = new j71(string, m98Var.c, m98Var.d, null, i == 0, false);
                        jw6 jw6VarV = gq4.V();
                        boolean zG4 = uu5Var9.g(gt5Var3) | uu5Var9.i(m98Var);
                        Object objT10 = uu5Var9.T();
                        Object obj10 = objT10;
                        if (zG4 || objT10 == jy1Var) {
                            final boolean z = false ? 1 : 0;
                            et5 et5Var = new et5() { // from class: u31
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b4 = z;
                                    woi woiVar2 = woi.a;
                                    m98 m98Var2 = m98Var;
                                    gt5 gt5Var6 = gt5Var3;
                                    switch (b4) {
                                        case 0:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        case 1:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        default:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                    }
                                    return woiVar2;
                                }
                            };
                            uu5Var9.t0(et5Var);
                            obj10 = et5Var;
                        }
                        et5 et5Var2 = (et5) obj10;
                        boolean zG5 = uu5Var9.g(gt5Var4) | uu5Var9.i(m98Var);
                        Object objT11 = uu5Var9.T();
                        Object obj11 = objT11;
                        if (zG5 || objT11 == jy1Var) {
                            final byte b4 = 1;
                            et5 et5Var3 = new et5() { // from class: u31
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b5 = b4;
                                    woi woiVar2 = woi.a;
                                    m98 m98Var2 = m98Var;
                                    gt5 gt5Var6 = gt5Var4;
                                    switch (b5) {
                                        case 0:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        case 1:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        default:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                    }
                                    return woiVar2;
                                }
                            };
                            uu5Var9.t0(et5Var3);
                            obj11 = et5Var3;
                        }
                        et5 et5Var4 = (et5) obj11;
                        boolean zG6 = uu5Var9.g(gt5Var5) | uu5Var9.i(m98Var);
                        Object objT12 = uu5Var9.T();
                        if (zG6 || objT12 == jy1Var) {
                            objT12 = new et5() { // from class: u31
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b5 = b2;
                                    woi woiVar2 = woi.a;
                                    m98 m98Var2 = m98Var;
                                    gt5 gt5Var6 = gt5Var5;
                                    switch (b5) {
                                        case 0:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        case 1:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                        default:
                                            gt5Var6.j(m98Var2.a);
                                            break;
                                    }
                                    return woiVar2;
                                }
                            };
                            uu5Var9.t0(objT12);
                        }
                        hoe.l(j71Var, jw6VarV, et5Var2, et5Var4, null, (et5) objT12, null, uu5Var9, 24576);
                        i = i2;
                    }
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 7:
                et5 et5Var5 = (et5) obj7;
                et5 et5Var6 = (et5) obj5;
                et5 et5Var7 = (et5) obj4;
                e4a e4aVar4 = (e4a) obj6;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    if (et5Var5 != null) {
                        uu5Var10.i0(-564331303);
                        cz2 cz2Var5 = wpa.h;
                        boolean zG7 = uu5Var10.g(et5Var5);
                        Object objT13 = uu5Var10.T();
                        if (zG7 || objT13 == jy1Var) {
                            objT13 = new pa0(et5Var5, e4aVar4, (byte) 1);
                            uu5Var10.t0(objT13);
                        }
                        o7g.o(cz2Var5, (et5) objT13, null, wpa.i, null, false, null, null, uu5Var10, 3078, 500);
                        uu5Var2 = uu5Var10;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var10;
                        uu5Var2.i0(-564050691);
                        uu5Var2.r(false);
                    }
                    if (et5Var6 != null) {
                        uu5Var2.i0(-564004222);
                        cz2 cz2Var6 = wpa.j;
                        boolean zG8 = uu5Var2.g(et5Var6);
                        Object objT14 = uu5Var2.T();
                        if (zG8 || objT14 == jy1Var) {
                            objT14 = new pa0(et5Var6, e4aVar4, (byte) 2);
                            uu5Var2.t0(objT14);
                        }
                        o7g.o(cz2Var6, (et5) objT14, null, wpa.k, null, false, null, null, uu5Var2, 3078, 500);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-563701507);
                        uu5Var2.r(false);
                    }
                    if (et5Var7 != null) {
                        uu5Var2.i0(-563653767);
                        cz2 cz2Var7 = wpa.l;
                        boolean zG9 = uu5Var2.g(et5Var7);
                        Object objT15 = uu5Var2.T();
                        if (zG9 || objT15 == jy1Var) {
                            objT15 = new pa0(et5Var7, e4aVar4, (byte) 3);
                            uu5Var2.t0(objT15);
                        }
                        o7g.o(cz2Var7, (et5) objT15, null, wpa.m, null, false, null, null, uu5Var2, 3078, 500);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-563250147);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 8:
                mx6 mx6Var = (mx6) obj7;
                tv1 tv1Var = (tv1) obj6;
                gt5 gt5Var6 = (gt5) obj5;
                et5 et5Var8 = (et5) obj4;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    sr9 sr9VarJ2 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var11, 0);
                    int iHashCode8 = Long.hashCode(uu5Var11.U);
                    scb scbVarM8 = uu5Var11.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var11, sr9VarJ2);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, bo2VarA6);
                    tl8.P(akd.x, uu5Var11, scbVarM8);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode8));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF7);
                    qf2.d(0, 30, null, uu5Var11, null, ual.d0(R.string.calendar_media_type, uu5Var11), null, false);
                    sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
                    ee0 ee0Var2 = new ee0(1.0f, true, new ds());
                    boolean zI5 = uu5Var11.i(mx6Var) | uu5Var11.e(tv1Var.ordinal()) | uu5Var11.g(gt5Var6) | uu5Var11.g(et5Var8);
                    Object objT16 = uu5Var11.T();
                    if (zI5 || objT16 == jy1Var) {
                        mf mfVar = new mf(mx6Var, (Enum) tv1Var, gt5Var6, et5Var8, (byte) 5);
                        uu5Var11.t0(mfVar);
                        objT16 = mfVar;
                    }
                    gk7.b(sr9VarG, null, null, ee0Var2, null, null, false, null, null, (gt5) objT16, uu5Var11, 24576, 0, 1006);
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 9:
                mx6 mx6Var2 = (mx6) obj7;
                ew1 ew1Var = (ew1) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                et5 et5Var9 = (et5) obj4;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var12.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    sr9 sr9VarJ3 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA7 = zn2.a(jn4.c, xe8.G, uu5Var12, 0);
                    int iHashCode9 = Long.hashCode(uu5Var12.U);
                    scb scbVarM9 = uu5Var12.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var12, sr9VarJ3);
                    u03.d.getClass();
                    uu5Var12.m0();
                    if (uu5Var12.T) {
                        uu5Var12.l(za7Var);
                    } else {
                        uu5Var12.w0();
                    }
                    tl8.P(akd.y, uu5Var12, bo2VarA7);
                    tl8.P(akd.x, uu5Var12, scbVarM9);
                    tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode9));
                    tl8.K(uu5Var12);
                    tl8.P(akd.w, uu5Var12, sr9VarF8);
                    qf2.d(0, 30, null, uu5Var12, null, ual.d0(R.string.calendar_movie_type, uu5Var12), null, false);
                    sr9 sr9VarG2 = dtk.g(pr9Var, p7e.a);
                    ee0 ee0Var3 = new ee0(1.0f, true, new ds());
                    boolean zI6 = uu5Var12.i(mx6Var2) | uu5Var12.e(ew1Var.ordinal()) | uu5Var12.g(gt5Var7) | uu5Var12.g(et5Var9);
                    Object objT17 = uu5Var12.T();
                    if (zI6 || objT17 == jy1Var) {
                        mf mfVar2 = new mf(mx6Var2, (Enum) ew1Var, gt5Var7, et5Var9, (byte) 4);
                        uu5Var12.t0(mfVar2);
                        objT17 = mfVar2;
                    }
                    gk7.b(sr9VarG2, null, null, ee0Var3, null, null, false, null, null, (gt5) objT17, uu5Var12, 24576, 0, 1006);
                    uu5Var12.r(true);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 10:
                return a(obj, obj2, obj3);
            case 11:
                ut5 ut5Var = (ut5) obj7;
                aa3 aa3Var = (aa3) obj6;
                vt5 vt5Var = (vt5) obj5;
                et5 et5Var10 = (et5) obj4;
                y93 y93Var = (y93) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= uu5Var13.g(y93Var) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    String str4 = (String) ut5Var.p(uu5Var13, 0);
                    if (xcg.X0(str4)) {
                        m17.c("Label must not be blank");
                    }
                    aa3Var.getClass();
                    wpa.p.r(str4, Boolean.TRUE, y93Var, vt5Var, et5Var10, uu5Var13, Integer.valueOf((iIntValue11 << 9) & 7168));
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 12:
                return c(obj, obj2, obj3);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return e(obj, obj2, obj3);
            case 14:
                return f(obj, obj2, obj3);
            case 15:
                return h(obj, obj2, obj3);
            case 16:
                return k(obj, obj2, obj3);
            case 17:
                return l(obj, obj2, obj3);
            case 18:
                return m(obj, obj2, obj3);
            case 19:
                List list = (List) obj7;
                oid oidVar = (oid) obj5;
                gt5 gt5Var8 = (gt5) obj4;
                e4a e4aVar5 = (e4a) obj6;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var14.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    hi9.d(list, !oidVar.d, ((Boolean) e4aVar5.getValue()).booleanValue(), gt5Var8, uu5Var14, 0);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 20:
                return s(obj, obj2, obj3);
            case 21:
                return t(obj, obj2, obj3);
            case 22:
                return u(obj, obj2, obj3);
            case 23:
                return v(obj, obj2, obj3);
            case 24:
                return w(obj, obj2, obj3);
            case 25:
                return x(obj, obj2, obj3);
            case 26:
                return y(obj, obj2, obj3);
            case 27:
                return z(obj, obj2, obj3);
            case 28:
                return A(obj, obj2, obj3);
            default:
                Collection collection2 = (mx6) obj7;
                evc evcVar = (evc) obj6;
                Integer num = (Integer) obj5;
                gt5 gt5Var9 = (gt5) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= uu5Var15.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var15.Y(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    if (collection2.isEmpty()) {
                        collection = dvf.t;
                    } else {
                        int iB = cf4.b((ao1Var.c() / ((k0) collection2).b()) + 0.0f, 24.0f);
                        collection = collection2;
                        if (iB < 0) {
                            collection = dvf.t;
                        }
                    }
                    ?? r23 = collection;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA8 = zn2.a(jn4.c, xe8.G, uu5Var15, 0);
                    int iHashCode10 = Long.hashCode(uu5Var15.U);
                    scb scbVarM10 = uu5Var15.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var15, sr9VarF);
                    u03.d.getClass();
                    uu5Var15.m0();
                    if (uu5Var15.T) {
                        uu5Var15.l(za7Var);
                    } else {
                        uu5Var15.w0();
                    }
                    tl8.P(akd.y, uu5Var15, bo2VarA8);
                    tl8.P(akd.x, uu5Var15, scbVarM10);
                    tl8.P(akd.z, uu5Var15, Integer.valueOf(iHashCode10));
                    tl8.K(uu5Var15);
                    tl8.P(akd.w, uu5Var15, sr9VarF9);
                    boolean zG10 = uu5Var15.g(gt5Var9) | uu5Var15.g(num);
                    Object objT18 = uu5Var15.T();
                    if (zG10 || objT18 == jy1Var) {
                        objT18 = new jvc(gt5Var9, num, (byte) 0);
                        uu5Var15.t0(objT18);
                    }
                    gt5 gt5Var10 = (gt5) objT18;
                    boolean zG11 = uu5Var15.g(gt5Var9);
                    Object objT19 = uu5Var15.T();
                    if (zG11 || objT19 == jy1Var) {
                        objT19 = new n9c(gt5Var9, b2);
                        uu5Var15.t0(objT19);
                    }
                    aab.E(evcVar, r23, num, gt5Var10, (gt5) objT19, ttf.h(ttf.f(pr9Var, 1.0f), ((k0) r23).isEmpty() ? 150.0f : 166.0f), uu5Var15, 0);
                    aab.c(evcVar, num, leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13), uu5Var15, 384);
                    uu5Var15.r(true);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ vh(ej9 ej9Var, do7 do7Var, au6 au6Var, s7g s7gVar) {
        this.q = (byte) 20;
        this.t = ej9Var;
        this.w = do7Var;
        this.u = au6Var;
        this.v = s7gVar;
    }

    public /* synthetic */ vh(e4a e4aVar, Object obj, Object obj2, qt5 qt5Var, byte b) {
        this.q = b;
        this.u = e4aVar;
        this.t = obj;
        this.v = obj2;
        this.w = qt5Var;
    }

    public /* synthetic */ vh(bgb bgbVar, gt5 gt5Var, ad5 ad5Var, ea6 ea6Var) {
        this.q = (byte) 26;
        this.u = bgbVar;
        this.v = gt5Var;
        this.w = ad5Var;
        this.t = ea6Var;
    }

    public /* synthetic */ vh(Object obj, Object obj2, Object obj3, e4a e4aVar, byte b) {
        this.q = b;
        this.t = obj;
        this.v = obj2;
        this.w = obj3;
        this.u = e4aVar;
    }

    public /* synthetic */ vh(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }
}
