package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hc5 implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ hc5(e4a e4aVar, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, mx6 mx6Var, String str, String str2) {
        this.v = e4aVar;
        this.t = z;
        this.u = z2;
        this.w = gt5Var;
        this.x = et5Var;
        this.y = mx6Var;
        this.z = str;
        this.A = str2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z;
        pr9 pr9Var;
        e4a e4aVar;
        boolean z2;
        byte b = this.q;
        jy1 jy1Var = a13.a;
        boolean z3 = this.u;
        woi woiVar = woi.a;
        Object obj4 = this.v;
        Object obj5 = this.A;
        Object obj6 = this.y;
        Object obj7 = this.w;
        Object obj8 = this.z;
        Object obj9 = this.x;
        switch (b) {
            case 0:
                e4a e4aVar2 = (e4a) obj4;
                gt5 gt5Var = (gt5) obj7;
                et5 et5Var = (et5) obj9;
                mx6 mx6Var = (mx6) obj6;
                String str = (String) obj8;
                String str2 = (String) obj5;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var2, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z4 = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z4) {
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
                    String strD0 = ual.d0(R.string.filter_genres, uu5Var);
                    String strD1 = ual.d0(R.string.clear_all, uu5Var);
                    boolean z5 = !((List) e4aVar2.getValue()).isEmpty();
                    boolean zG = uu5Var.g(e4aVar2);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new l94(e4aVar2, (byte) 23);
                        uu5Var.t0(objT);
                    }
                    qf2.d(0, 2, (et5) objT, uu5Var, null, strD0, strD1, z5);
                    boolean z6 = this.t;
                    if (!z6 || z3) {
                        z = false;
                        pr9Var = pr9Var2;
                        uu5Var.i0(2087122949);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(2086825566);
                        String strD2 = ual.d0(R.string.filter_exclude_hint, uu5Var);
                        zk4 zk4Var = sl8.a;
                        pr9Var = pr9Var2;
                        r4h.b(strD2, leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 8.0f, 7), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                        z = false;
                        uu5Var.r(false);
                    }
                    if (z3) {
                        uu5Var.i0(2087162257);
                        sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 100.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, z);
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        scb scbVarM2 = uu5Var.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH);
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
                        r4c.a(null, ((pl8) uu5Var.k(sl8.a)).a.a, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 61);
                        uu5Var.r(true);
                        uu5Var.r(false);
                        e4aVar = e4aVar2;
                    } else {
                        uu5Var.i0(2087537636);
                        e4aVar = e4aVar2;
                        dq4.a(bf3.c0(b3.i(1.0f, ttf.j(ttf.f(pr9Var, 1.0f), 0.0f, 400.0f, 1), z), bf3.a0(uu5Var), true), new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1069444381, new wg2((Object) mx6Var, (Object) str, (Object) str2, (Object) e4aVar, z6, (byte) 4), uu5Var), uu5Var, 1573296, 56);
                        uu5Var.r(false);
                    }
                    boolean zG2 = uu5Var.g(gt5Var) | uu5Var.g(e4aVar) | uu5Var.g(et5Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        z2 = true;
                        objT2 = new ic5((byte) 1, et5Var, gt5Var, e4aVar);
                        uu5Var.t0(objT2);
                    } else {
                        z2 = true;
                    }
                    qf2.c((et5) objT2, uu5Var, 0);
                    uu5Var.r(z2);
                }
                break;
            case 1:
                c4h c4hVar = (c4h) obj4;
                vbd vbdVar = (vbd) obj7;
                c3a c3aVar = (c3a) obj9;
                cz2 cz2Var = (cz2) obj6;
                s0h s0hVar = (s0h) obj8;
                fje fjeVar = (fje) obj5;
                ut5 ut5Var = (ut5) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.i(ut5Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    g gVar = g.R;
                    String str3 = c4hVar.a.t;
                    boolean z7 = this.t;
                    boolean z8 = this.u;
                    gVar.h(str3, ut5Var, z7, false, vbdVar, c3aVar, z8, null, cz2Var, null, null, s0hVar, null, ul8.N(1409265477, new bva(z7, z8, c3aVar, s0hVar, fjeVar, (byte) 1), uu5Var2), uu5Var2, (iIntValue2 << 3) & 112);
                }
                break;
            default:
                et5 et5Var2 = (et5) obj9;
                String str4 = (String) obj8;
                gt5 gt5Var2 = (gt5) obj7;
                et5 et5Var3 = (et5) obj6;
                et5 et5Var4 = (et5) obj5;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    jw6 jw6VarZ = ez1.z();
                    boolean zG3 = uu5Var3.g(et5Var2);
                    Object objT3 = uu5Var3.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new pa0(et5Var2, e4aVar3, (byte) 24);
                        uu5Var3.t0(objT3);
                    }
                    h6e.m(R.string.share_card_screen_save, jw6VarZ, this.t, (et5) objT3, uu5Var3, 0, 0);
                    if (str4 != null) {
                        uu5Var3.i0(-634682085);
                        jw6 jw6VarA = ck7.A();
                        boolean zG4 = uu5Var3.g(gt5Var2) | uu5Var3.g(str4);
                        Object objT4 = uu5Var3.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new tj3(gt5Var2, str4, e4aVar3, (byte) 1);
                            uu5Var3.t0(objT4);
                        }
                        h6e.m(R.string.share_card_screen_share_link, jw6VarA, false, (et5) objT4, uu5Var3, 0, 4);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-634461055);
                        uu5Var3.r(false);
                    }
                    jw6 jw6VarN = as4.N();
                    boolean zG5 = uu5Var3.g(et5Var3);
                    Object objT5 = uu5Var3.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new pa0(et5Var3, e4aVar3, (byte) 25);
                        uu5Var3.t0(objT5);
                    }
                    h6e.m(R.string.share_card_screen_language, jw6VarN, false, (et5) objT5, uu5Var3, 0, 4);
                    if (!z3) {
                        uu5Var3.i0(-634031519);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-634230446);
                        jw6 jw6VarB = rpe.h;
                        if (jw6VarB == null) {
                            iw6 iw6Var = new iw6("Outlined.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar = new h1g(-72057594037927936L);
                            q6b q6bVar = new q6b();
                            q6bVar.j(4.0f, 8.0f);
                            q6bVar.g(4.0f);
                            q6bVar.h(8.0f, 4.0f);
                            ee6.o(q6bVar, 4.0f, 4.0f, 4.0f);
                            cg5.B(q6bVar, 10.0f, 20.0f, 4.0f, -4.0f);
                            q6bVar.g(-4.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            q6bVar.j(4.0f, 20.0f);
                            q6bVar.g(4.0f);
                            q6bVar.o(-4.0f);
                            q6bVar.h(4.0f, 16.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            q6bVar.j(4.0f, 14.0f);
                            q6bVar.g(4.0f);
                            q6bVar.o(-4.0f);
                            q6bVar.h(4.0f, 10.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            cg5.B(q6bVar, 10.0f, 14.0f, 4.0f, -4.0f);
                            q6bVar.g(-4.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            q6bVar.j(16.0f, 4.0f);
                            q6bVar.o(4.0f);
                            q6bVar.g(4.0f);
                            q6bVar.h(20.0f, 4.0f);
                            q6bVar.g(-4.0f);
                            q6bVar.c();
                            q6bVar.j(10.0f, 8.0f);
                            q6bVar.g(4.0f);
                            tb2.C(q6bVar, 14.0f, 4.0f, -4.0f, 4.0f);
                            cg5.B(q6bVar, 16.0f, 14.0f, 4.0f, -4.0f);
                            q6bVar.g(-4.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            q6bVar.j(16.0f, 20.0f);
                            q6bVar.g(4.0f);
                            q6bVar.o(-4.0f);
                            q6bVar.g(-4.0f);
                            q6bVar.o(4.0f);
                            q6bVar.c();
                            iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                            jw6VarB = iw6Var.b();
                            rpe.h = jw6VarB;
                        }
                        jw6 jw6Var = jw6VarB;
                        boolean zG6 = uu5Var3.g(et5Var4);
                        Object objT6 = uu5Var3.T();
                        if (zG6 || objT6 == jy1Var) {
                            objT6 = new pa0(et5Var4, e4aVar3, (byte) 26);
                            uu5Var3.t0(objT6);
                        }
                        h6e.m(R.string.app_icon_title, jw6Var, false, (et5) objT6, uu5Var3, 0, 4);
                        uu5Var3.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hc5(c4h c4hVar, boolean z, vbd vbdVar, c3a c3aVar, boolean z2, cz2 cz2Var, s0h s0hVar, fje fjeVar) {
        this.v = c4hVar;
        this.t = z;
        this.w = vbdVar;
        this.x = c3aVar;
        this.u = z2;
        this.y = cz2Var;
        this.z = s0hVar;
        this.A = fjeVar;
    }

    public /* synthetic */ hc5(boolean z, et5 et5Var, String str, gt5 gt5Var, et5 et5Var2, boolean z2, et5 et5Var3, e4a e4aVar) {
        this.t = z;
        this.x = et5Var;
        this.z = str;
        this.w = gt5Var;
        this.y = et5Var2;
        this.u = z2;
        this.A = et5Var3;
        this.v = e4aVar;
    }
}
