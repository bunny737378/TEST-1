package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hw7 {
    public static final jhd a = khd.b(16.0f);
    public static final List b = bn1.O(new k3b(new wl2(-67705254568787968L), new wl2(-65542626866102272L)), new k3b(new wl2(-19953816761794560L), new wl2(-51223712707379200L)), new k3b(new wl2(-2922454661988352L), new wl2(-28653195710431232L)), new k3b(new wl2(-37089907344146432L), new wl2(-63583335800111104L)), new k3b(new wl2(-66005620045643776L), new wl2(-70599547130216448L)), new k3b(new wl2(-10371182083702784L), new wl2(-49531744700858368L)));

    public static final void a(List list, uu5 uu5Var, int i) {
        yz yzVar;
        uu5Var.k0(602805593);
        byte b2 = 2;
        int i2 = (uu5Var.g(list) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tb2.g(uu5Var);
            }
            ea6 ea6Var = (ea6) objT;
            Object objT2 = uu5Var.T();
            Object obj2 = objT2;
            if (objT2 == obj) {
                em1 em1Var = new em1();
                em1Var.a.setValue(Boolean.TRUE);
                em1Var.e = 0.0f;
                uu5Var.t0(em1Var);
                obj2 = em1Var;
            }
            em1 em1Var2 = (em1) obj2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(sm1.q);
                uu5Var.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = tl8.B(sh9.q);
                uu5Var.t0(objT4);
            }
            e4a e4aVar2 = (e4a) objT4;
            Object objT5 = uu5Var.T();
            if (objT5 == obj) {
                objT5 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT5);
            }
            e4a e4aVar3 = (e4a) objT5;
            Object objT6 = uu5Var.T();
            if (objT6 == obj) {
                objT6 = bf3.a(0.0f);
                uu5Var.t0(objT6);
            }
            yz yzVar2 = (yz) objT6;
            Object objT7 = uu5Var.T();
            if (objT7 == obj) {
                objT7 = bf3.a(0.0f);
                uu5Var.t0(objT7);
            }
            yz yzVar3 = (yz) objT7;
            boolean zI = uu5Var.i(yzVar2) | uu5Var.i(yzVar3);
            Object objT8 = uu5Var.T();
            if (zI || objT8 == obj) {
                yzVar = yzVar3;
                Object jiVar = new ji(em1Var2, yzVar2, yzVar, e4aVar3, e4aVar, (ja3) null);
                uu5Var.t0(jiVar);
                objT8 = jiVar;
            } else {
                yzVar = yzVar3;
            }
            jn4.h((ut5) objT8, uu5Var, woi.a);
            ick.c(n86.a.a(Boolean.TRUE), ul8.N(1447119385, new fl1(yzVar2, ea6Var, em1Var2, list, yzVar, e4aVar, e4aVar3, e4aVar2, (byte) 5), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x77(list, i, b2);
        }
    }

    public static final void b(gri griVar, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(2093123681);
        int i3 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            et5 et5VarZ = qgl.Z(16, et5Var, uu5Var, (i3 >> 3) & 112);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 48);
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
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (zBooleanValue) {
                uu5Var.i0(1769282469);
                uu5Var.r(false);
                i2 = R.string.whats_new_got_it;
            } else {
                uu5Var.i0(1769117177);
                rpe.y(et5Var2, null, false, null, null, null, ul8.N(681079333, new t6((Object) griVar, (byte) 19), uu5Var), uu5Var, ((i3 >> 9) & 14) | 805306368, 510);
                uu5Var.r(false);
                i2 = griVar.e;
            }
            u6e.m(3200, ((i3 << 3) & 896) | 24576, zBooleanValue ? et5Var2 : et5VarZ, uu5Var, new xj7(1.0f, true), ual.d0(i2, uu5Var), z);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bb(griVar, z, et5Var, et5Var2, i, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v18 */
    public static final void c(gri griVar, List list, xqe xqeVar, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        ?? r8;
        et5 et5Var3 = et5Var;
        et5 et5Var4 = et5Var2;
        list.getClass();
        xqeVar.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        uu5Var.k0(116927085);
        int i2 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.g(xqeVar) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192) | (uu5Var.i(et5Var4) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z2 = (i2 & 896) == 256;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == obj) {
                objT2 = new nq6((byte) 6, (ja3) null, (Object) xqeVar, (Object) e4aVar);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, xqeVar);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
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
            sr9 sr9VarW = v76.w(dtk.g(ttf.h(ttf.f(leg.F0(pr9Var, 12.0f), 1.0f), 216.0f), a), ((pl8) uu5Var.k(sl8.a)).a.H, qt.e);
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = new et6((byte) 28);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT3);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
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
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var.i0(-1308184802);
                a(list, uu5Var, (i2 >> 3) & 14);
                r8 = 0;
            } else {
                r8 = 0;
                uu5Var.i0(-1899003015);
            }
            uu5Var.r(r8);
            uu5Var.r(true);
            sr9 sr9VarH0 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, r8);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            int i3 = ((i2 >> 9) & 14) | 432;
            u6e.u(120, i3, ul8.N(625006949, new ab(griVar, (byte) 8), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u6e.u(180, i3, ul8.N(-1769941476, new ab(griVar, (byte) 9), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 20.0f));
            u6e.u(240, i3, ihk.v, uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            et5Var3 = et5Var;
            et5Var4 = et5Var2;
            u6e.u(300, i3, ul8.N(-1553901154, new bb(griVar, z, et5Var3, et5Var4), uu5Var), uu5Var, z);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(griVar, (Object) list, (Object) xqeVar, z, et5Var3, et5Var4, i, (byte) 8);
        }
    }

    public static final void d(String str, k3b k3bVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(1352112417);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(k3bVar) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, sr9Var);
            boolean z = (i2 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new wr3(k3bVar, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarR = bv3.r(sr9VarH, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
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
            if (str != null) {
                uu5Var.i0(1299569928);
                hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                hv6Var.c = str;
                qgl.a(hv6Var.a(), null, ttf.d(pr9.q, 1.0f), s73.a, uu5Var, 1573296, 1976);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1299824903);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(str, k3bVar, sr9Var, i, (byte) 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(List list, sr9 sr9Var, uu5 uu5Var, int i) {
        byte b2;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        qg1 qg1Var = xe8.D;
        uu5Var.k0(484013708);
        int i2 = (uu5Var.g(list) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        boolean z = true;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF0 = leg.F0(ttf.w(ttf.f(sr9Var, 1.0f), qg1Var, true), 8.0f);
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            uu5Var.i0(-2069478645);
            int i3 = 0;
            while (i3 < 8) {
                xhd xhdVarA = uhd.a(new ee0(8.0f, z, new ds()), qg1Var, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, pr9.q);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF2);
                uu5Var.i0(-1060013944);
                int i4 = 0;
                while (i4 < 3) {
                    int i5 = ((i3 * 3) + i4) % 12;
                    String str = (String) ql2.N0(i5, list);
                    List list2 = b;
                    d(str, (k3b) list2.get(i5 % list2.size()), d26.f(0.6666667f, new xj7(1.0f, true), false), uu5Var, 0);
                    i4++;
                    e00Var = e00Var;
                }
                uu5Var.r(false);
                uu5Var.r(true);
                i3++;
                z = true;
                e00Var = e00Var;
            }
            boolean z3 = z;
            uu5Var.r(false);
            uu5Var.r(z3);
            b2 = z3;
        } else {
            b2 = 1;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new td(list, sr9Var, i, b2);
        }
    }
}
