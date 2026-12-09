package defpackage;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Spannable;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n20 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ n20(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j;
        Typeface typefaceF0;
        byte b = this.q;
        float f = 0.0f;
        byte b2 = 16;
        woi woiVar = woi.a;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj5;
                qgi qgiVar = (qgi) obj4;
                ab9 ab9Var = (ab9) obj;
                lib libVarI = ((sa9) obj2).I(((g63) obj3).a);
                if (!ab9Var.u0() || ((Boolean) gt5Var.j(qgiVar.c.getValue())).booleanValue()) {
                    j = (((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L);
                } else {
                    j = 0;
                }
                return ab9Var.a0((int) (j >> 32), (int) (j & 4294967295L), np4.q, new r20(libVarI, (byte) 0));
            case 1:
                e4a e4aVar = (e4a) obj5;
                ea6 ea6Var = (ea6) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    i01 i01Var = (i01) e4aVar.getValue();
                    if (i01Var == null) {
                        uu5Var.i0(560323677);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(560323678);
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarG = dtk.g(ttf.v(leg.H0(pr9Var, 16.0f, 0.0f, 2), 220.0f, 0.0f, 2), khd.b(16.0f));
                        zk4 zk4Var = sl8.a;
                        sr9 sr9VarG0 = leg.G0(n86.k(sr9VarG, ea6Var, true, 16.0f, ((pl8) uu5Var.k(zk4Var)).a.p, ((pl8) uu5Var.k(zk4Var)).a.A, uu5Var, 3456), 14.0f, 6.0f);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                        u03.d.getClass();
                        uu5Var.m0();
                        boolean z = uu5Var.T;
                        za7 za7Var = ci7.l0;
                        if (z) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var, xhdVarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var, numValueOf);
                        tl8.K(uu5Var);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var, sr9VarF0);
                        if (i01Var.b != null) {
                            uu5Var.i0(1862205817);
                            qgl.a(i01Var.b, null, dtk.g(ttf.p(pr9Var, 28.0f), khd.a), s73.a, uu5Var, 1572912, 1976);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1862508718);
                            sr9 sr9VarW = v76.w(dtk.g(ttf.p(pr9Var, 28.0f), khd.a), wl2.c(0.1f, ((pl8) uu5Var.k(zk4Var)).a.q), qt.e);
                            wa9 wa9VarC = tn1.c(xe8.y, false);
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
                            rs6.a(n7b.V(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 432, 0);
                            uu5Var.r(true);
                            uu5Var.r(false);
                        }
                        ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
                        r4h.b(ual.e0(R.string.backend_switched_to, new Object[]{e77.n(i01Var.a, uu5Var)}, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, qt.D(14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 24576, 0, 262122);
                        uu5Var.r(true);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                m7a m7aVar = (m7a) obj5;
                Resources resources = (Resources) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((cs5) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    n86.b(ul8.N(520410543, new c6((Object) m7aVar, (Object) resources, (byte) 22), uu5Var2), uu5Var2, 6);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 3:
                g98 g98Var = (g98) obj;
                uu5 uu5Var3 = (uu5) obj2;
                ((Integer) obj3).getClass();
                g98Var.getClass();
                n86.b(ul8.N(-1727907369, new g5((Object) g98Var, obj5, obj4, (byte) 25), uu5Var3), uu5Var3, 6);
                return woiVar;
            case 4:
                et5 et5Var = (et5) obj5;
                m7a m7aVar2 = (m7a) obj4;
                ll0 ll0Var = (ll0) obj;
                uu5 uu5Var4 = (uu5) obj2;
                ((Integer) obj3).getClass();
                ll0Var.getClass();
                wzi wziVarA = zl9.a(uu5Var4);
                rl0 rl0Var = (rl0) d26.R(r1d.a(rl0.class), wziVarA, null, new ge2((gc0) uu5Var4.k(zl9.a), ll0Var, b2), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var4);
                boolean zI = uu5Var4.i(m7aVar2) | uu5Var4.g(et5Var);
                Object objT = uu5Var4.T();
                jy1 jy1Var = a13.a;
                if (zI || objT == jy1Var) {
                    objT = new yc2(m7aVar2, et5Var);
                    uu5Var4.t0(objT);
                }
                et5 et5Var2 = (et5) objT;
                boolean zI2 = uu5Var4.i(m7aVar2);
                Object objT2 = uu5Var4.T();
                if (zI2 || objT2 == jy1Var) {
                    objT2 = new zc2(m7aVar2, (byte) 0);
                    uu5Var4.t0(objT2);
                }
                k2g.h(rl0Var, et5Var2, (et5) objT2, uu5Var4, 0);
                return woiVar;
            case 5:
                w5a w5aVar = (w5a) obj5;
                v5a v5aVar = (v5a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    w5aVar.b.g(v5aVar, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 6:
                u2b u2bVar = (u2b) obj5;
                eh7 eh7Var = (eh7) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                boolean zH = ul8.H(u2bVar, fFloatValue);
                if (u2bVar.l().e != dsa.q && eh7Var != eh7.q) {
                    zH = !zH;
                }
                int i = u2bVar.l().b;
                float fW = i == 0 ? 0.0f : ul8.w(u2bVar) / i;
                float f2 = fW - ((int) fW);
                int iA = yg7.A(fFloatValue, u2bVar.o);
                if (dr4.z(iA, 0)) {
                    if (Math.abs(f2) <= 0.5f) {
                        float fAbs = Math.abs(fW);
                        w04 w04Var = u2bVar.o;
                        v2b v2bVar = w2b.a;
                        if (fAbs < Math.abs(Math.min(w04Var.y0(56.0f), u2bVar.n() / 2.0f) / u2bVar.n()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !zH) {
                            f = fFloatValue3;
                        } else {
                            f = fFloatValue2;
                        }
                    } else if (zH) {
                        f = fFloatValue3;
                    } else {
                        f = fFloatValue2;
                    }
                } else if (dr4.z(iA, 1)) {
                    f = fFloatValue3;
                } else if (dr4.z(iA, 2)) {
                    f = fFloatValue2;
                }
                return Float.valueOf(f);
            case 7:
                Spannable spannable = (Spannable) obj5;
                cw cwVar = (cw) obj4;
                f2g f2gVar = (f2g) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                gn5 gn5Var = f2gVar.g;
                po5 po5Var = f2gVar.d;
                if (po5Var == null) {
                    po5Var = po5.x;
                }
                fo5 fo5Var = f2gVar.e;
                int i2 = fo5Var != null ? fo5Var.a : 0;
                io5 io5Var = f2gVar.f;
                int i3 = io5Var != null ? io5Var.a : 65535;
                dw dwVar = (dw) cwVar.t;
                tki tkiVarB = ((hn5) dwVar.w).b(gn5Var, po5Var, i2, i3);
                if (tkiVarB instanceof ski) {
                    Object obj6 = ((ski) tkiVarB).q;
                    obj6.getClass();
                    typefaceF0 = (Typeface) obj6;
                } else {
                    w1 w1Var = new w1(tkiVarB, dwVar.D);
                    dwVar.D = w1Var;
                    typefaceF0 = w1Var.f0();
                }
                spannable.setSpan(new jn5(typefaceF0, (byte) 1), iIntValue4, iIntValue5, 33);
                return woiVar;
            default:
                int iIntValue6 = ((Integer) obj).intValue();
                int iIntValue7 = ((Integer) obj2).intValue();
                nlg nlgVar = (nlg) obj3;
                nlgVar.getClass();
                ((j1d) obj5).q = true;
                ((kdi) obj4).l(new ctg(cng.v, nlgVar, (String) null, iIntValue6, iIntValue7, (String) null, 100));
                return woiVar;
        }
    }
}
