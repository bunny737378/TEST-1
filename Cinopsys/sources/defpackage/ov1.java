package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ov1 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ ov1(List list, gt5 gt5Var, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.w = obj;
        this.v = obj2;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        gt5 gt5Var = (gt5) this.u;
        f5a f5aVar = (f5a) this.w;
        byte b = 2;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            qti qtiVar = (qti) this.t.get(iIntValue);
            uu5Var.i0(-863416362);
            sr9 sr9VarB = et9.b(rl7Var, true);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            lq2 lq2Var = (lq2) ((c5a) ((e4a) this.v).getValue()).e.get(Long.valueOf(qtiVar.a));
            boolean zG = uu5Var.g(qtiVar) | uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new z4a(qtiVar, gt5Var, b2);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG2 = uu5Var.g(qtiVar) | uu5Var.g(gt5Var);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new z4a(qtiVar, gt5Var, b3);
                uu5Var.t0(objT2);
            }
            et5 et5Var2 = (et5) objT2;
            boolean zI = uu5Var.i(f5aVar) | uu5Var.g(qtiVar);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == jy1Var) {
                objT3 = new a5a(f5aVar, qtiVar, b2);
                uu5Var.t0(objT3);
            }
            et5 et5Var3 = (et5) objT3;
            boolean zI2 = uu5Var.i(f5aVar) | uu5Var.g(qtiVar);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == jy1Var) {
                objT4 = new a5a(f5aVar, qtiVar, b3);
                uu5Var.t0(objT4);
            }
            et5 et5Var4 = (et5) objT4;
            boolean zI3 = uu5Var.i(f5aVar) | uu5Var.g(qtiVar);
            Object objT5 = uu5Var.T();
            if (zI3 || objT5 == jy1Var) {
                objT5 = new a5a(f5aVar, qtiVar, b);
                uu5Var.t0(objT5);
            }
            et5 et5Var5 = (et5) objT5;
            boolean zI4 = uu5Var.i(f5aVar) | uu5Var.g(qtiVar);
            Object objT6 = uu5Var.T();
            if (zI4 || objT6 == jy1Var) {
                objT6 = new a5a(f5aVar, qtiVar, (byte) 3);
                uu5Var.t0(objT6);
            }
            rqh.n(qtiVar, et5Var, et5Var2, null, false, lq2Var, et5Var3, et5Var4, false, false, null, et5Var5, (et5) objT6, uu5Var, 0, 1816);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        uv4 uv4Var = (uv4) this.v;
        l8a l8aVar = (l8a) this.u;
        wib wibVar = (wib) this.w;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        byte b = 0;
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            nx4 nx4Var = (nx4) this.t.get(iIntValue);
            uu5Var.i0(1758044108);
            mx6 mx6Var = wibVar.k;
            int i2 = nx4Var.a;
            ea8 ea8Var = nx4Var.c;
            String str = nx4Var.b;
            boolean zContains = mx6Var.contains(Integer.valueOf(i2));
            Integer num = wibVar.g;
            dyg dygVar = new dyg(num != null ? num.intValue() : 0, i2, str, ea8Var);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            hgd hgdVar = new hgd(1);
            boolean zI = uu5Var.i(l8aVar) | uu5Var.i(nx4Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new uib(l8aVar, nx4Var, b);
                uu5Var.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(o7g.v0(sr9VarF, zContains, hgdVar, (gt5) objT), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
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
            xg7.W(i2, 0, uu5Var, nx4Var.d);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (str == null) {
                str = "";
            }
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, 1572864, 24960, 110526);
            uu5 uu5Var2 = uu5Var;
            if (ea8Var == null) {
                uu5Var2.i0(1197030812);
            } else {
                uu5Var2.i0(1197030813);
                gu3 gu3Var = gu3.a;
                r4h.b(gu3.h(ea8Var, gu3.v()), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 0, 0, 131066);
                uu5Var2 = uu5Var2;
            }
            uu5Var2.r(false);
            if (r7a.e(uv4Var, dygVar)) {
                uu5Var2.i0(-99922681);
                z = true;
                xg7.g(ual.d0(R.string.needs_attention_ev_same_name, uu5Var2), true, uu5Var2, 48);
                uu5Var2.r(false);
            } else {
                z = true;
                if (r7a.d(uv4Var, dygVar)) {
                    uu5Var2.i0(-99918426);
                    xg7.g(ual.d0(R.string.needs_attention_ev_same_day, uu5Var2), true, uu5Var2, 48);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1197597927);
                    uu5Var2.r(false);
                }
            }
            uu5Var2.r(z);
            hz1.d(zContains, null, false, null, uu5Var2, 48, 60);
            uu5Var2.r(z);
            uu5Var2.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        qk7 qk7Var = (qk7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        gt5 gt5Var = (gt5) this.u;
        ut5 ut5Var = (ut5) this.v;
        a6a a6aVar = (a6a) this.w;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            jk4 jk4Var = (jk4) this.t.get(iIntValue);
            uu5Var.i0(270821754);
            q0a q0aVar = new q0a(jk4Var.a, jk4Var.b, jk4Var.c, jk4Var.d, jk4Var.f, jk4Var.h, jk4Var.n, jk4Var.i, jk4Var.j, jk4Var.k, jk4Var.l, jk4Var.m, jk4Var.p, jk4Var.q);
            sr9 sr9VarA = et9.a(qk7Var, true);
            boolean zI = uu5Var.i(a6aVar) | uu5Var.g(jk4Var) | uu5Var.g(ut5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new pac(a6aVar, jk4Var, ut5Var, (byte) 0);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.g(jk4Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                z = false;
                objT2 = new qac(gt5Var, jk4Var, (byte) 0);
                uu5Var.t0(objT2);
            } else {
                z = false;
            }
            f4c.e(q0aVar, et5Var, sr9VarA, (et5) objT2, false, false, null, null, uu5Var, 0, 240);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        qk7 qk7Var = (qk7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        gt5 gt5Var = (gt5) this.u;
        ut5 ut5Var = (ut5) this.v;
        a6a a6aVar = (a6a) this.w;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            cw1 cw1Var = (cw1) ((mx6) this.t).get(iIntValue);
            uu5Var.i0(724111122);
            q0a q0aVar = new q0a(cw1Var.a, cw1Var.b, cw1Var.c, cw1Var.d, cw1Var.f, cw1Var.h, cw1Var.i, cw1Var.k, cw1Var.l, cw1Var.m, cw1Var.n, cw1Var.o, cw1Var.p, true);
            sr9 sr9VarA = et9.a(qk7Var, true);
            boolean zI = uu5Var.i(a6aVar) | uu5Var.g(cw1Var) | uu5Var.g(ut5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new q94(a6aVar, cw1Var, ut5Var, (byte) 2);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.g(cw1Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                z = false;
                objT2 = new oac(gt5Var, cw1Var, (byte) 0);
                uu5Var.t0(objT2);
            } else {
                z = false;
            }
            f4c.e(q0aVar, et5Var, sr9VarA, (et5) objT2, false, true, null, null, uu5Var, 196608, 208);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        qk7 qk7Var = (qk7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        ut5 ut5Var = (ut5) this.v;
        ut5 ut5Var2 = (ut5) this.u;
        a6a a6aVar = (a6a) this.w;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            pk4 pk4Var = (pk4) this.t.get(iIntValue);
            uu5Var.i0(1790944488);
            m0f m0fVar = new m0f(pk4Var.a, pk4Var.b, pk4Var.c, pk4Var.d, null, pk4Var.f, null, pk4Var.h, pk4Var.o, null, null, null, null, pk4Var.i, pk4Var.j, pk4Var.k, 0, pk4Var.l, pk4Var.m, pk4Var.n, pk4Var.q, pk4Var.r, null, false, false, 130095184);
            sr9 sr9VarA = et9.a(qk7Var, true);
            boolean zI = uu5Var.i(a6aVar) | uu5Var.g(pk4Var) | uu5Var.g(ut5Var2);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new vac(a6aVar, pk4Var, ut5Var2, (byte) 0);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG = uu5Var.g(ut5Var) | uu5Var.g(pk4Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                z = false;
                objT2 = new wac(ut5Var, pk4Var, (byte) 0);
                uu5Var.t0(objT2);
            } else {
                z = false;
            }
            f4c.e(m0fVar, et5Var, sr9VarA, (et5) objT2, false, false, null, null, uu5Var, 221184, 192);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        e4a e4aVar = (e4a) this.u;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            k24 k24Var = (k24) ((mx6) this.t).get(iIntValue);
            uu5Var.i0(2113731198);
            q7b.q(rl7Var, (h9d) this.w, ((s6d) e4aVar.getValue()).a + "_" + k24Var.q, null, false, null, ul8.N(998705670, new r6d(k24Var, iIntValue, (u6d) this.v, e4aVar, (byte) 0), uu5Var), uu5Var, (i & 14) | 1572864);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            cyb cybVar = (cyb) ((mx6) this.t).get(iIntValue);
            uu5Var.i0(-200744415);
            q7b.q(rl7Var, (h9d) this.w, cybVar.q, null, false, null, ul8.N(1924087652, new r6d(cybVar, iIntValue, (i7d) this.u, (e4a) this.v, (byte) 1), uu5Var), uu5Var, (i & 14) | 1572864);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            xtc xtcVar = (xtc) ((mx6) this.t).get(iIntValue);
            uu5Var.i0(934193328);
            q7b.q(rl7Var, (h9d) this.w, xtcVar.q, null, false, null, ul8.N(-1179349668, new r6d(xtcVar, iIntValue, (e8d) this.u, (e4a) this.v, (byte) 2), uu5Var), uu5Var, (i & 14) | 1572864);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        gt5 gt5Var = (gt5) this.w;
        gt5 gt5Var2 = (gt5) this.u;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            qh9 qh9Var = (qh9) this.t.get(iIntValue);
            uu5Var.i0(-665376329);
            sr9 sr9VarB = et9.b(rl7Var, false);
            boolean zG = uu5Var.g(gt5Var2) | uu5Var.i(qh9Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new kz9(gt5Var2, qh9Var, (byte) 3);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zG2 = uu5Var.g(gt5Var) | uu5Var.i(qh9Var);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new kz9(gt5Var, qh9Var, (byte) 4);
                uu5Var.t0(objT2);
            }
            p7b.r(qh9Var, et5Var, (et5) objT2, sr9VarB, (wv0) this.v, uu5Var, 0);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        gt5 gt5Var = (gt5) this.u;
        kb0 kb0Var = (kb0) this.v;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        byte b = 1;
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            kb0 kb0Var2 = (kb0) ((ws4) this.t).get(iIntValue);
            uu5Var.i0(879182876);
            String strC0 = a7e.C0(kb0Var2, uu5Var);
            if (kb0Var2 == ((kb0) this.w)) {
                uu5Var.i0(879280990);
                strC0 = ual.e0(R.string.share_card_screen_language_app, new Object[]{strC0}, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(879393303);
                uu5Var.r(false);
            }
            String str = strC0;
            boolean z = kb0Var2 == kb0Var;
            hgd hgdVar = new hgd(3);
            boolean zG = uu5Var.g(gt5Var) | uu5Var.e(kb0Var2.ordinal());
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new rkc((Object) gt5Var, (Object) kb0Var2, (byte) 7);
                uu5Var.t0(objT);
            }
            a7e.D(str, u6e.i0(pr9.q, z, false, hgdVar, (et5) objT, 10), null, ul8.N(-1446347181, new nj6(kb0Var2, kb0Var, b), uu5Var), null, uu5Var, 3072, 20);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long j;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        List list = (List) this.v;
        String str = (String) this.u;
        e4a e4aVar = (e4a) this.w;
        byte b = 2;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            u47 u47Var = (u47) this.t.get(iIntValue);
            uu5Var.i0(-1350405806);
            u47 u47Var2 = (u47) e4aVar.getValue();
            boolean z = u47Var2 != null && u47Var2.b(iIntValue);
            jhd jhdVarB = khd.b(12.0f);
            if (z) {
                uu5Var.i0(-1429025372);
                j = ((pl8) uu5Var.k(sl8.a)).a.h;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1429024419);
                uu5Var.r(false);
                j = 0;
            }
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9.q, 1.0f), 12.0f, 0.0f, 2);
            boolean zG = uu5Var.g(e4aVar) | uu5Var.g(str) | uu5Var.i(list) | ((((i & 112) ^ 48) > 32 && uu5Var.e(iIntValue)) || (i & 48) == 32);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                pw6 pw6Var = new pw6(str, iIntValue, list, e4aVar, (byte) 1);
                uu5Var.t0(pw6Var);
                objT = pw6Var;
            }
            gjg.b(z, (et5) objT, sr9VarH0, false, jhdVarB, j, 0L, 0.0f, null, null, ul8.N(-263056548, new nj6(str, u47Var, b), uu5Var), uu5Var, 384, 1992);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            i66 i66Var = (i66) this.t.get(iIntValue);
            uu5Var.i0(673525037);
            int iOrdinal = i66Var.a.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.tips_group_tracking;
            } else if (iOrdinal == 1) {
                i2 = R.string.tips_group_discover;
            } else if (iOrdinal == 2) {
                i2 = R.string.tips_group_sync;
            } else if (iOrdinal == 3) {
                i2 = R.string.tips_group_personalize;
            } else if (iOrdinal == 4) {
                i2 = R.string.tips_group_profile;
            } else {
                if (iOrdinal != 5) {
                    qp3.c();
                    return null;
                }
                i2 = R.string.tips_group_community;
            }
            c6e.s(ual.d0(i2, uu5Var), ul8.N(-1086155914, new a8a(i66Var, (Context) this.w, (gt5) this.u, (adh) this.v, (byte) 1), uu5Var), uu5Var, 48);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        String strL;
        et5 et5Var;
        et5 et5Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        byte b = this.q;
        String str = null;
        byte b2 = 9;
        byte b3 = 8;
        byte b4 = 3;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        List list = this.t;
        Object obj5 = this.u;
        Object obj6 = this.v;
        byte b5 = 2;
        Object obj7 = this.w;
        boolean z = true;
        byte b6 = 0;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                et5 et5Var3 = (et5) obj6;
                gt5 gt5Var = (gt5) obj5;
                if ((iIntValue2 & 6) == 0) {
                    i = (uu5Var.g(rl7Var) ? (byte) 4 : (byte) 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var.Y(i & 1, (i & 147) != 146)) {
                    tv1 tv1Var = (tv1) ((mx6) list).get(iIntValue);
                    uu5Var.i0(-1125315095);
                    String strN = h8e.N(tv1Var, uu5Var);
                    z = tv1Var == ((tv1) obj7);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.e(tv1Var.ordinal()) | uu5Var.g(et5Var3);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new ah0(gt5Var, tv1Var, et5Var3, b4);
                        uu5Var.t0(objT);
                    }
                    h8e.g(0, (et5) objT, uu5Var, strN, z);
                    uu5Var.r(false);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                et5 et5Var4 = (et5) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                if ((iIntValue4 & 6) == 0) {
                    i2 = (uu5Var2.g(rl7Var2) ? (byte) 4 : (byte) 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    ew1 ew1Var = (ew1) ((mx6) list).get(iIntValue3);
                    uu5Var2.i0(756139141);
                    String strO = h8e.O(ew1Var, uu5Var2);
                    boolean z2 = ew1Var == ((ew1) obj7);
                    boolean zG2 = uu5Var2.g(gt5Var2) | uu5Var2.e(ew1Var.ordinal()) | uu5Var2.g(et5Var4);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new ah0(gt5Var2, ew1Var, et5Var4, (byte) 4);
                        uu5Var2.t0(objT2);
                    }
                    h8e.g(0, (et5) objT2, uu5Var2, strO, z2);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                et5 et5Var5 = (et5) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                if ((iIntValue6 & 6) == 0) {
                    i3 = (uu5Var3.g(rl7Var3) ? (byte) 4 : (byte) 2) | iIntValue6;
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    bx1 bx1Var = (bx1) ((mx6) list).get(iIntValue5);
                    uu5Var3.i0(-412257176);
                    String strP = h8e.P(bx1Var, uu5Var3);
                    boolean z3 = bx1Var == ((bx1) obj7);
                    boolean zG3 = uu5Var3.g(gt5Var3) | uu5Var3.e(bx1Var.ordinal()) | uu5Var3.g(et5Var5);
                    Object objT3 = uu5Var3.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new ah0(gt5Var3, bx1Var, et5Var5, (byte) 5);
                        uu5Var3.t0(objT3);
                    }
                    h8e.g(0, (et5) objT3, uu5Var3, strP, z3);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                gt5 gt5Var4 = (gt5) obj6;
                gt5 gt5Var5 = (gt5) obj7;
                gt5 gt5Var6 = (gt5) obj5;
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (uu5Var4.g(rl7Var4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                int i16 = i4;
                if (uu5Var4.Y(i16 & 1, (i16 & 147) != 146)) {
                    s22 s22Var = (s22) ((ArrayList) list).get(iIntValue7);
                    uu5Var4.i0(-384693868);
                    if9 if9Var = s22Var.a;
                    c12 c12Var = s22Var.b;
                    boolean z4 = c12Var == c12.q;
                    String str2 = if9Var.b;
                    int iOrdinal = c12Var.ordinal();
                    if (iOrdinal == 0) {
                        strL = cg5.l(uu5Var4, -1397874024, R.string.cast_credit_creator, uu5Var4, false);
                    } else if (iOrdinal == 1) {
                        strL = cg5.l(uu5Var4, -1397870688, R.string.person_department_directing, uu5Var4, false);
                    } else if (iOrdinal == 2) {
                        uu5Var4.i0(-1397863595);
                        uu5Var4.r(false);
                        strL = if9Var.c;
                    } else {
                        if (iOrdinal != 3) {
                            throw q8k.g(-1397876178, uu5Var4, false);
                        }
                        strL = cg5.l(uu5Var4, -1397867170, R.string.person_department_writing, uu5Var4, false);
                    }
                    String str3 = strL;
                    String str4 = if9Var.d;
                    if (z4) {
                        uu5Var4.i0(-383882537);
                        if (gt5Var6 == null) {
                            uu5Var4.i0(-383882538);
                            uu5Var4.r(false);
                            et5Var = null;
                        } else {
                            uu5Var4.i0(-383882537);
                            boolean zG4 = uu5Var4.g(gt5Var6) | uu5Var4.i(if9Var);
                            Object objT4 = uu5Var4.T();
                            Object obj8 = objT4;
                            if (zG4 || objT4 == jy1Var) {
                                w14 w14Var = new w14(gt5Var6, if9Var, (byte) 0);
                                uu5Var4.t0(w14Var);
                                obj8 = w14Var;
                            }
                            et5Var = (et5) obj8;
                            uu5Var4.r(false);
                        }
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-383759808);
                        if (gt5Var5 == null) {
                            uu5Var4.i0(-383759809);
                            uu5Var4.r(false);
                            et5Var = null;
                        } else {
                            uu5Var4.i0(-383759808);
                            boolean zG5 = uu5Var4.g(gt5Var5) | uu5Var4.i(if9Var);
                            Object objT5 = uu5Var4.T();
                            Object obj9 = objT5;
                            if (zG5 || objT5 == jy1Var) {
                                w14 w14Var2 = new w14(gt5Var5, if9Var, (byte) 1);
                                uu5Var4.t0(w14Var2);
                                obj9 = w14Var2;
                            }
                            uu5Var4.r(false);
                            et5Var = (et5) obj9;
                        }
                        uu5Var4.r(false);
                    }
                    et5 et5Var6 = et5Var;
                    if (gt5Var4 == null) {
                        uu5Var4.i0(-383637483);
                        uu5Var4.r(false);
                        et5Var2 = null;
                    } else {
                        uu5Var4.i0(-383637482);
                        boolean zG6 = uu5Var4.g(gt5Var4) | uu5Var4.i(s22Var);
                        Object objT6 = uu5Var4.T();
                        Object obj10 = objT6;
                        if (zG6 || objT6 == jy1Var) {
                            zh zhVar = new zh(gt5Var4, s22Var, (byte) 12);
                            uu5Var4.t0(zhVar);
                            obj10 = zhVar;
                        }
                        uu5Var4.r(false);
                        et5Var2 = (et5) obj10;
                    }
                    if (!z4) {
                        String str5 = if9Var.a;
                        if (if9Var.f == null) {
                            str = str5;
                        }
                    }
                    ry1.a(str2, str3, str4, et5Var6, et5Var2, str, if9Var.f, uu5Var4, 0, 0);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                et5 et5Var7 = (et5) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                if ((iIntValue10 & 6) == 0) {
                    i5 = (uu5Var5.g(rl7Var5) ? (byte) 4 : (byte) 2) | iIntValue10;
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                if (uu5Var5.Y(i5 & 1, (i5 & 147) != 146)) {
                    e84 e84Var = (e84) ((mx6) list).get(iIntValue9);
                    uu5Var5.i0(586894734);
                    String strI0 = ick.i0(e84Var, uu5Var5);
                    boolean z5 = e84Var == ((e84) obj7);
                    boolean zG7 = uu5Var5.g(gt5Var7) | uu5Var5.e(e84Var.ordinal()) | uu5Var5.g(et5Var7);
                    Object objT7 = uu5Var5.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new ah0(gt5Var7, e84Var, et5Var7, (byte) 6);
                        uu5Var5.t0(objT7);
                    }
                    ick.s(0, (et5) objT7, uu5Var5, strI0, z5);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                rl7 rl7Var6 = (rl7) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                et5 et5Var8 = (et5) obj6;
                gt5 gt5Var8 = (gt5) obj5;
                if ((iIntValue12 & 6) == 0) {
                    i6 = (uu5Var6.g(rl7Var6) ? (byte) 4 : (byte) 2) | iIntValue12;
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= uu5Var6.e(iIntValue11) ? 32 : 16;
                }
                if (uu5Var6.Y(i6 & 1, (i6 & 147) != 146)) {
                    la4 la4Var = (la4) ((ws4) list).get(iIntValue11);
                    uu5Var6.i0(-136105476);
                    String strJ0 = ick.j0(la4Var, uu5Var6);
                    boolean z6 = la4Var == ((la4) obj7);
                    boolean zG8 = uu5Var6.g(gt5Var8) | uu5Var6.e(la4Var.ordinal()) | uu5Var6.g(et5Var8);
                    Object objT8 = uu5Var6.T();
                    if (zG8 || objT8 == jy1Var) {
                        objT8 = new ah0(gt5Var8, la4Var, et5Var8, (byte) 7);
                        uu5Var6.t0(objT8);
                    }
                    ick.s(0, (et5) objT8, uu5Var6, strJ0, z6);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                rl7 rl7Var7 = (rl7) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                et5 et5Var9 = (et5) obj6;
                gt5 gt5Var9 = (gt5) obj5;
                if ((iIntValue14 & 6) == 0) {
                    i7 = (uu5Var7.g(rl7Var7) ? (byte) 4 : (byte) 2) | iIntValue14;
                } else {
                    i7 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i7 |= uu5Var7.e(iIntValue13) ? 32 : 16;
                }
                if (uu5Var7.Y(i7 & 1, (i7 & 147) != 146)) {
                    ma4 ma4Var = (ma4) ((ws4) list).get(iIntValue13);
                    uu5Var7.i0(-1724198560);
                    String strK0 = ick.k0(ma4Var, uu5Var7);
                    boolean z7 = ma4Var == ((ma4) obj7);
                    boolean zG9 = uu5Var7.g(gt5Var9) | uu5Var7.e(ma4Var.ordinal()) | uu5Var7.g(et5Var9);
                    Object objT9 = uu5Var7.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new ah0(gt5Var9, ma4Var, et5Var9, b3);
                        uu5Var7.t0(objT9);
                    }
                    ick.s(0, (et5) objT9, uu5Var7, strK0, z7);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                rl7 rl7Var8 = (rl7) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                et5 et5Var10 = (et5) obj6;
                gt5 gt5Var10 = (gt5) obj5;
                if ((iIntValue16 & 6) == 0) {
                    i8 = (uu5Var8.g(rl7Var8) ? (byte) 4 : (byte) 2) | iIntValue16;
                } else {
                    i8 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i8 |= uu5Var8.e(iIntValue15) ? 32 : 16;
                }
                if (uu5Var8.Y(i8 & 1, (i8 & 147) != 146)) {
                    na4 na4Var = (na4) ((mx6) list).get(iIntValue15);
                    uu5Var8.i0(1957340370);
                    String strL0 = ick.l0(na4Var, uu5Var8);
                    boolean z8 = na4Var == ((na4) obj7);
                    boolean zG10 = uu5Var8.g(gt5Var10) | uu5Var8.e(na4Var.ordinal()) | uu5Var8.g(et5Var10);
                    Object objT10 = uu5Var8.T();
                    if (zG10 || objT10 == jy1Var) {
                        objT10 = new ah0(gt5Var10, na4Var, et5Var10, b2);
                        uu5Var8.t0(objT10);
                    }
                    ick.s(0, (et5) objT10, uu5Var8, strL0, z8);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                rl7 rl7Var9 = (rl7) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                et5 et5Var11 = (et5) obj6;
                gt5 gt5Var11 = (gt5) obj5;
                if ((iIntValue18 & 6) == 0) {
                    i9 = (uu5Var9.g(rl7Var9) ? (byte) 4 : (byte) 2) | iIntValue18;
                } else {
                    i9 = iIntValue18;
                }
                if ((iIntValue18 & 48) == 0) {
                    i9 |= uu5Var9.e(iIntValue17) ? 32 : 16;
                }
                if (uu5Var9.Y(i9 & 1, (i9 & 147) != 146)) {
                    zb4 zb4Var = (zb4) ((mx6) list).get(iIntValue17);
                    uu5Var9.i0(1432187651);
                    String strM0 = ick.m0(zb4Var, uu5Var9);
                    boolean z9 = zb4Var == ((zb4) obj7);
                    boolean zG11 = uu5Var9.g(gt5Var11) | uu5Var9.e(zb4Var.ordinal()) | uu5Var9.g(et5Var11);
                    Object objT11 = uu5Var9.T();
                    if (zG11 || objT11 == jy1Var) {
                        objT11 = new ah0(gt5Var11, zb4Var, et5Var11, (byte) 10);
                        uu5Var9.t0(objT11);
                    }
                    ick.s(0, (et5) objT11, uu5Var9, strM0, z9);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                rl7 rl7Var10 = (rl7) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                et5 et5Var12 = (et5) obj6;
                gt5 gt5Var12 = (gt5) obj5;
                if ((iIntValue20 & 6) == 0) {
                    i10 = (uu5Var10.g(rl7Var10) ? (byte) 4 : (byte) 2) | iIntValue20;
                } else {
                    i10 = iIntValue20;
                }
                if ((iIntValue20 & 48) == 0) {
                    i10 |= uu5Var10.e(iIntValue19) ? 32 : 16;
                }
                if (uu5Var10.Y(i10 & 1, (i10 & 147) != 146)) {
                    jqf jqfVar = (jqf) ((ws4) list).get(iIntValue19);
                    uu5Var10.i0(-2081787146);
                    String strN0 = ick.n0(jqfVar, uu5Var10);
                    boolean z10 = jqfVar == ((jqf) obj7);
                    boolean zG12 = uu5Var10.g(gt5Var12) | uu5Var10.e(jqfVar.ordinal()) | uu5Var10.g(et5Var12);
                    Object objT12 = uu5Var10.T();
                    if (zG12 || objT12 == jy1Var) {
                        objT12 = new ah0(gt5Var12, jqfVar, et5Var12, (byte) 11);
                        uu5Var10.t0(objT12);
                    }
                    ick.q(0, (et5) objT12, uu5Var10, strN0, z10);
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                rl7 rl7Var11 = (rl7) obj;
                int iIntValue21 = ((Number) obj2).intValue();
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue22 = ((Number) obj4).intValue();
                if ((iIntValue22 & 6) == 0) {
                    i11 = (uu5Var11.g(rl7Var11) ? (byte) 4 : (byte) 2) | iIntValue22;
                } else {
                    i11 = iIntValue22;
                }
                if ((iIntValue22 & 48) == 0) {
                    i11 |= uu5Var11.e(iIntValue21) ? 32 : 16;
                }
                if (uu5Var11.Y(i11 & 1, (i11 & 147) != 146)) {
                    sk5 sk5Var = (sk5) ((mx6) list).get(iIntValue21);
                    uu5Var11.i0(1983921696);
                    ul8.d(true, null, null, qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-280115542, new hl5(sk5Var, (gt5) obj5, (sx6) obj7, (ut5) obj6), uu5Var11), uu5Var11, 199686, 22);
                    uu5Var11.r(false);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                qk7 qk7Var = (qk7) obj;
                int iIntValue23 = ((Number) obj2).intValue();
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue24 = ((Number) obj4).intValue();
                String str6 = (String) obj7;
                gt5 gt5Var13 = (gt5) obj5;
                if ((iIntValue24 & 6) == 0) {
                    i12 = (uu5Var12.g(qk7Var) ? (byte) 4 : (byte) 2) | iIntValue24;
                } else {
                    i12 = iIntValue24;
                }
                if ((iIntValue24 & 48) == 0) {
                    i12 |= uu5Var12.e(iIntValue23) ? 32 : 16;
                }
                if (uu5Var12.Y(i12 & 1, (i12 & 147) != 146)) {
                    an5 an5Var = (an5) list.get(iIntValue23);
                    uu5Var12.i0(1409965660);
                    String str7 = (String) obj7;
                    boolean zG13 = uu5Var12.g(gt5Var13) | uu5Var12.g(an5Var);
                    Object objT13 = uu5Var12.T();
                    Object obj11 = objT13;
                    if (zG13 || objT13 == jy1Var) {
                        sm5 sm5Var = new sm5(gt5Var13, an5Var, (byte) 0);
                        uu5Var12.t0(sm5Var);
                        obj11 = sm5Var;
                    }
                    et5 et5Var13 = (et5) obj11;
                    boolean zG14 = uu5Var12.g(an5Var) | uu5Var12.g(str6);
                    Object objT14 = uu5Var12.T();
                    Object obj12 = objT14;
                    if (zG14 || objT14 == jy1Var) {
                        tm5 tm5Var = new tm5(an5Var, str6, (e4a) obj6);
                        uu5Var12.t0(tm5Var);
                        obj12 = tm5Var;
                    }
                    gq4.n(an5Var, str7, et5Var13, (et5) obj12, uu5Var12, 0);
                    uu5Var12.r(false);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                return a(obj, obj2, obj3, obj4);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                rl7 rl7Var12 = (rl7) obj;
                int iIntValue25 = ((Number) obj2).intValue();
                uu5 uu5Var13 = (uu5) obj3;
                int iIntValue26 = ((Number) obj4).intValue();
                l8a l8aVar = (l8a) obj7;
                if ((iIntValue26 & 6) == 0) {
                    i13 = (uu5Var13.g(rl7Var12) ? (byte) 4 : (byte) 2) | iIntValue26;
                } else {
                    i13 = iIntValue26;
                }
                if ((iIntValue26 & 48) == 0) {
                    i13 |= uu5Var13.e(iIntValue25) ? 32 : 16;
                }
                if (uu5Var13.Y(i13 & 1, (i13 & 147) != 146)) {
                    yk0 yk0Var = (yk0) ((mx6) list).get(iIntValue25);
                    uu5Var13.i0(1756938223);
                    boolean zI = uu5Var13.i(l8aVar) | uu5Var13.i(yk0Var);
                    Object objT15 = uu5Var13.T();
                    Object obj13 = objT15;
                    if (zI || objT15 == jy1Var) {
                        z7a z7aVar = new z7a(l8aVar, yk0Var, b6);
                        uu5Var13.t0(z7aVar);
                        obj13 = z7aVar;
                    }
                    uh7.C((et5) obj13, rl7Var12.a(pr9.q, ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5)), ul8.N(870184603, new a8a(yk0Var, l8aVar, (e4a) obj5, (e4a) obj6, (byte) 0), uu5Var13), uu5Var13, 384);
                    uu5Var13.r(false);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 14:
                return c(obj, obj2, obj3, obj4);
            case 15:
                rl7 rl7Var13 = (rl7) obj;
                int iIntValue27 = ((Number) obj2).intValue();
                uu5 uu5Var14 = (uu5) obj3;
                int iIntValue28 = ((Number) obj4).intValue();
                if ((iIntValue28 & 6) == 0) {
                    i14 = (uu5Var14.g(rl7Var13) ? (byte) 4 : (byte) 2) | iIntValue28;
                } else {
                    i14 = iIntValue28;
                }
                if ((iIntValue28 & 48) == 0) {
                    i14 |= uu5Var14.e(iIntValue27) ? 32 : 16;
                }
                if (uu5Var14.Y(i14 & 1, (i14 & 147) != 146)) {
                    rvb rvbVar = (rvb) list.get(iIntValue27);
                    uu5Var14.i0(-215901723);
                    lyb.e(rvbVar, (ut5) obj7, (ut5) obj6, (gt5) obj5, false, uu5Var14, 0);
                    uu5Var14.r(false);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 16:
                return e(obj, obj2, obj3, obj4);
            case 17:
                return f(obj, obj2, obj3, obj4);
            case 18:
                return h(obj, obj2, obj3, obj4);
            case 19:
                return k(obj, obj2, obj3, obj4);
            case 20:
                return l(obj, obj2, obj3, obj4);
            case 21:
                return m(obj, obj2, obj3, obj4);
            case 22:
                return s(obj, obj2, obj3, obj4);
            case 23:
                return t(obj, obj2, obj3, obj4);
            case 24:
                return u(obj, obj2, obj3, obj4);
            case 25:
                return v(obj, obj2, obj3, obj4);
            default:
                rl7 rl7Var14 = (rl7) obj;
                int iIntValue29 = ((Number) obj2).intValue();
                uu5 uu5Var15 = (uu5) obj3;
                int iIntValue30 = ((Number) obj4).intValue();
                e4a e4aVar = (e4a) obj6;
                gt5 gt5Var14 = (gt5) obj5;
                fui fuiVar = (fui) obj7;
                if ((iIntValue30 & 6) == 0) {
                    i15 = iIntValue30 | (uu5Var15.g(rl7Var14) ? 4 : 2);
                } else {
                    i15 = iIntValue30;
                }
                if ((iIntValue30 & 48) == 0) {
                    i15 |= uu5Var15.e(iIntValue29) ? 32 : 16;
                }
                int i17 = i15;
                if (uu5Var15.Y(i17 & 1, (i17 & 147) != 146)) {
                    qti qtiVar = (qti) list.get(iIntValue29);
                    uu5Var15.i0(-107659662);
                    lq2 lq2Var = (lq2) ((aui) e4aVar.getValue()).g.get(Long.valueOf(qtiVar.a));
                    boolean z11 = ((aui) e4aVar.getValue()).i;
                    boolean zContainsKey = ((aui) e4aVar.getValue()).h.containsKey(Long.valueOf(qtiVar.a));
                    boolean zG15 = uu5Var15.g(qtiVar) | uu5Var15.g(gt5Var14);
                    Object objT16 = uu5Var15.T();
                    Object obj14 = objT16;
                    if (zG15 || objT16 == jy1Var) {
                        z4a z4aVar = new z4a(qtiVar, gt5Var14, b3);
                        uu5Var15.t0(z4aVar);
                        obj14 = z4aVar;
                    }
                    et5 et5Var14 = (et5) obj14;
                    boolean zG16 = uu5Var15.g(qtiVar) | uu5Var15.g(gt5Var14);
                    Object objT17 = uu5Var15.T();
                    Object obj15 = objT17;
                    if (zG16 || objT17 == jy1Var) {
                        z4a z4aVar2 = new z4a(qtiVar, gt5Var14, b2);
                        uu5Var15.t0(z4aVar2);
                        obj15 = z4aVar2;
                    }
                    et5 et5Var15 = (et5) obj15;
                    boolean zI2 = uu5Var15.i(fuiVar) | uu5Var15.g(qtiVar);
                    Object objT18 = uu5Var15.T();
                    Object obj16 = objT18;
                    if (zI2 || objT18 == jy1Var) {
                        yti ytiVar = new yti(fuiVar, qtiVar, b6);
                        uu5Var15.t0(ytiVar);
                        obj16 = ytiVar;
                    }
                    et5 et5Var16 = (et5) obj16;
                    boolean zI3 = uu5Var15.i(fuiVar) | uu5Var15.g(qtiVar);
                    Object objT19 = uu5Var15.T();
                    Object obj17 = objT19;
                    if (zI3 || objT19 == jy1Var) {
                        yti ytiVar2 = new yti(fuiVar, qtiVar, z ? (byte) 1 : (byte) 0);
                        uu5Var15.t0(ytiVar2);
                        obj17 = ytiVar2;
                    }
                    et5 et5Var17 = (et5) obj17;
                    boolean zI4 = uu5Var15.i(fuiVar) | uu5Var15.g(qtiVar);
                    Object objT20 = uu5Var15.T();
                    Object obj18 = objT20;
                    if (zI4 || objT20 == jy1Var) {
                        yti ytiVar3 = new yti(fuiVar, qtiVar, b5);
                        uu5Var15.t0(ytiVar3);
                        obj18 = ytiVar3;
                    }
                    rqh.n(qtiVar, et5Var14, et5Var15, null, false, lq2Var, et5Var16, et5Var17, z11, zContainsKey, (et5) obj18, null, null, uu5Var15, 0, 6168);
                    uu5Var15.r(false);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ ov1(List list, Object obj, Object obj2, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.w = obj;
        this.v = obj2;
        this.u = gt5Var;
    }

    public /* synthetic */ ov1(List list, Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = list;
        this.w = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
