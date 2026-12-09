package defpackage;

import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qib implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ bw6 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ float x;
    public final /* synthetic */ String y;
    public final /* synthetic */ b4b z;

    public /* synthetic */ qib(bw6 bw6Var, et5 et5Var, gt5 gt5Var, e4a e4aVar, float f, String str, b4b b4bVar, byte b) {
        this.q = b;
        this.t = bw6Var;
        this.u = et5Var;
        this.v = gt5Var;
        this.w = e4aVar;
        this.x = f;
        this.y = str;
        this.z = b4bVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:28:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:39:0x020f  */
    /* JADX WARN: Code duplicated, block: B:42:0x024b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0251  */
    /* JADX WARN: Code duplicated, block: B:46:0x026c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0274  */
    /* JADX WARN: Code duplicated, block: B:50:0x0281  */
    /* JADX WARN: Code duplicated, block: B:52:0x0285  */
    /* JADX WARN: Code duplicated, block: B:55:0x0292  */
    /* JADX WARN: Code duplicated, block: B:59:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0312  */
    /* JADX WARN: Code duplicated, block: B:69:0x0346  */
    /* JADX WARN: Code duplicated, block: B:70:0x0351  */
    /* JADX WARN: Code duplicated, block: B:73:0x0369  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jy1 jy1Var;
        jy1 jy1Var2;
        boolean z;
        boolean zH;
        Object objT;
        Object z3gVar;
        fje fjeVar;
        Object objT2;
        e4a e4aVar;
        za7 za7Var;
        sr9 sr9VarV;
        float f;
        Object objT3;
        boolean zG;
        Object objT4;
        Object objT5;
        b4b b4bVar;
        Object objT6;
        e4a e4aVar2;
        Object objT7;
        byte b = this.q;
        jy1 jy1Var3 = a13.a;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    View view = (View) uu5Var.k(st.f);
                    boolean zI = uu5Var.i(view);
                    Object objT8 = uu5Var.T();
                    if (zI || objT8 == jy1Var3) {
                        objT8 = new ok5(view, (byte) 19);
                        uu5Var.t0(objT8);
                    }
                    jn4.p((et5) objT8, uu5Var);
                    gjg.a(ttf.d(pr9.q, 1.0f), null, -72057594037927936L, 0L, 0.0f, 0.0f, null, ul8.N(1764244167, new qib(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (byte) 1), uu5Var), uu5Var, 12583302, 122);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    WeakHashMap weakHashMap = mak.w;
                    sr9 sr9VarA0 = h8e.A0(h8e.A0(sr9VarD, e9e.j(uu5Var2).f), e9e.j(uu5Var2).e);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    boolean z2 = uu5Var2.T;
                    za7 za7Var2 = ci7.l0;
                    if (z2) {
                        uu5Var2.l(za7Var2);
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
                    sr9 sr9VarF1 = leg.F0(ttf.f(pr9Var, 1.0f), 8.0f);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var2);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    cz2 cz2Var = pyk.O;
                    et5 et5Var = this.u;
                    rpe.y(et5Var, null, false, null, null, null, cz2Var, uu5Var2, 805306368, 510);
                    String strD0 = ual.d0(R.string.image_source_adjust, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, new xj7(1.0f, true), -4294967296L, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, 384, 0, 130040);
                    gt5 gt5Var = this.v;
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(et5Var);
                    Object objT9 = uu5Var2.T();
                    e4a e4aVar3 = this.w;
                    if (!zG2) {
                        jy1Var = jy1Var3;
                        if (objT9 == jy1Var) {
                        }
                        jy1Var2 = jy1Var;
                        rpe.y((et5) objT9, null, false, null, null, null, pyk.P, uu5Var2, 805306368, 510);
                        uu5Var2.r(true);
                        r4h.b(ual.d0(R.string.placement_hint, uu5Var2), leg.H0(pr9Var, 24.0f, 0.0f, 2), wl2.c(0.7f, -4294967296L), null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 432, 0, 130040);
                        if (this.t == bw6.q) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zH = uu5Var2.h(z);
                        objT = uu5Var2.T();
                        if (zH || objT == jy1Var2) {
                            if (z) {
                                z3gVar = khd.a;
                            } else {
                                z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                            }
                            objT = z3gVar;
                            uu5Var2.t0(objT);
                        }
                        fjeVar = (fje) objT;
                        objT2 = uu5Var2.T();
                        if (objT2 == jy1Var2) {
                            objT2 = tl8.B(new a57(0L));
                            uu5Var2.t0(objT2);
                        }
                        e4aVar = (e4a) objT2;
                        sr9 sr9VarH = dtk.h(ttf.f(new xj7(1.0f, true), 1.0f));
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarH);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            za7Var = za7Var2;
                            uu5Var2.l(za7Var);
                        } else {
                            za7Var = za7Var2;
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, wa9VarC);
                        tl8.P(e00Var2, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF3);
                        sr9 sr9VarH0 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
                        if (z) {
                            sr9VarV = ttf.v(pr9Var, 0.0f, 360.0f, 1);
                        } else {
                            sr9VarV = pr9Var;
                        }
                        sr9 sr9VarF = ttf.f(sr9VarH0.K(sr9VarV), 1.0f);
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = this.x;
                        }
                        sr9 sr9VarF4 = d26.f(f, sr9VarF, false);
                        objT3 = uu5Var2.T();
                        if (objT3 == jy1Var2) {
                            objT3 = new ixa(e4aVar, (byte) 4);
                            uu5Var2.t0(objT3);
                        }
                        sr9 sr9VarK = d77.k(sr9VarF4, (gt5) objT3);
                        zG = uu5Var2.g(fjeVar);
                        objT4 = uu5Var2.T();
                        if (zG || objT4 == jy1Var2) {
                            objT4 = new o69(fjeVar, (byte) 16);
                            uu5Var2.t0(objT4);
                        }
                        sr9 sr9VarD2 = ual.d(bv3.s(sr9VarK, (gt5) objT4), 1.0f, wl2.c(0.6f, -4294967296L), fjeVar);
                        wa9 wa9VarC2 = tn1.c(xe8.u, false);
                        int iHashCode4 = Long.hashCode(uu5Var2.U);
                        scb scbVarM4 = uu5Var2.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarD2);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, wa9VarC2);
                        tl8.P(e00Var2, uu5Var2, scbVarM4);
                        tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF5);
                        ev6 ev6Var = (ev6) e4aVar3.getValue();
                        sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                        objT5 = uu5Var2.T();
                        b4bVar = this.z;
                        if (objT5 == jy1Var2) {
                            objT5 = new ew4(b4bVar, (byte) 6);
                            uu5Var2.t0(objT5);
                        }
                        dr4.l(this.y, ev6Var, null, sr9VarD3, (gt5) objT5, uu5Var2, 28032, 0);
                        uu5Var2.r(true);
                        sr9 sr9VarH1 = leg.H0(yn1.a.b(pr9Var), 24.0f, 0.0f, 2);
                        objT6 = uu5Var2.T();
                        if (objT6 == jy1Var2) {
                            e4aVar2 = e4aVar3;
                            objT6 = new kk0(b4bVar, e4aVar, e4aVar2, (byte) 2);
                            uu5Var2.t0(objT6);
                        } else {
                            e4aVar2 = e4aVar3;
                        }
                        tn1.a(0, uu5Var2, rjg.b(sr9VarH1, woiVar, (PointerInputEventHandler) objT6));
                        uu5Var2.r(true);
                        objT7 = uu5Var2.T();
                        if (objT7 == jy1Var2) {
                            objT7 = new my9(e4aVar2, (byte) 26);
                            uu5Var2.t0(objT7);
                        }
                        rpe.y((et5) objT7, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 16.0f, 7), false, null, null, null, pyk.Q, uu5Var2, 805306422, 508);
                        uu5Var2.r(true);
                    } else {
                        jy1Var = jy1Var3;
                    }
                    objT9 = new ic5((byte) 3, et5Var, gt5Var, e4aVar3);
                    uu5Var2.t0(objT9);
                    jy1Var2 = jy1Var;
                    rpe.y((et5) objT9, null, false, null, null, null, pyk.P, uu5Var2, 805306368, 510);
                    uu5Var2.r(true);
                    r4h.b(ual.d0(R.string.placement_hint, uu5Var2), leg.H0(pr9Var, 24.0f, 0.0f, 2), wl2.c(0.7f, -4294967296L), null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 432, 0, 130040);
                    if (this.t == bw6.q) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zH = uu5Var2.h(z);
                    objT = uu5Var2.T();
                    if (zH) {
                        if (z) {
                            z3gVar = khd.a;
                        } else {
                            z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                        }
                        objT = z3gVar;
                        uu5Var2.t0(objT);
                    } else {
                        if (z) {
                            z3gVar = khd.a;
                        } else {
                            z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                        }
                        objT = z3gVar;
                        uu5Var2.t0(objT);
                    }
                    fjeVar = (fje) objT;
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var2) {
                        objT2 = tl8.B(new a57(0L));
                        uu5Var2.t0(objT2);
                    }
                    e4aVar = (e4a) objT2;
                    sr9 sr9VarH2 = dtk.h(ttf.f(new xj7(1.0f, true), 1.0f));
                    wa9 wa9VarC3 = tn1.c(xe8.y, false);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarH2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        za7Var = za7Var2;
                        uu5Var2.l(za7Var);
                    } else {
                        za7Var = za7Var2;
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC3);
                    tl8.P(e00Var2, uu5Var2, scbVarM5);
                    tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF6);
                    sr9 sr9VarH3 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
                    if (z) {
                        sr9VarV = ttf.v(pr9Var, 0.0f, 360.0f, 1);
                    } else {
                        sr9VarV = pr9Var;
                    }
                    sr9 sr9VarF7 = ttf.f(sr9VarH3.K(sr9VarV), 1.0f);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = this.x;
                    }
                    sr9 sr9VarF8 = d26.f(f, sr9VarF7, false);
                    objT3 = uu5Var2.T();
                    if (objT3 == jy1Var2) {
                        objT3 = new ixa(e4aVar, (byte) 4);
                        uu5Var2.t0(objT3);
                    }
                    sr9 sr9VarK2 = d77.k(sr9VarF8, (gt5) objT3);
                    zG = uu5Var2.g(fjeVar);
                    objT4 = uu5Var2.T();
                    if (zG) {
                        objT4 = new o69(fjeVar, (byte) 16);
                        uu5Var2.t0(objT4);
                    } else {
                        objT4 = new o69(fjeVar, (byte) 16);
                        uu5Var2.t0(objT4);
                    }
                    sr9 sr9VarD4 = ual.d(bv3.s(sr9VarK2, (gt5) objT4), 1.0f, wl2.c(0.6f, -4294967296L), fjeVar);
                    wa9 wa9VarC4 = tn1.c(xe8.u, false);
                    int iHashCode6 = Long.hashCode(uu5Var2.U);
                    scb scbVarM6 = uu5Var2.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var2, sr9VarD4);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC4);
                    tl8.P(e00Var2, uu5Var2, scbVarM6);
                    tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF9);
                    ev6 ev6Var2 = (ev6) e4aVar3.getValue();
                    sr9 sr9VarD5 = ttf.d(pr9Var, 1.0f);
                    objT5 = uu5Var2.T();
                    b4bVar = this.z;
                    if (objT5 == jy1Var2) {
                        objT5 = new ew4(b4bVar, (byte) 6);
                        uu5Var2.t0(objT5);
                    }
                    dr4.l(this.y, ev6Var2, null, sr9VarD5, (gt5) objT5, uu5Var2, 28032, 0);
                    uu5Var2.r(true);
                    sr9 sr9VarH4 = leg.H0(yn1.a.b(pr9Var), 24.0f, 0.0f, 2);
                    objT6 = uu5Var2.T();
                    if (objT6 == jy1Var2) {
                        e4aVar2 = e4aVar3;
                        objT6 = new kk0(b4bVar, e4aVar, e4aVar2, (byte) 2);
                        uu5Var2.t0(objT6);
                    } else {
                        e4aVar2 = e4aVar3;
                    }
                    tn1.a(0, uu5Var2, rjg.b(sr9VarH4, woiVar, (PointerInputEventHandler) objT6));
                    uu5Var2.r(true);
                    objT7 = uu5Var2.T();
                    if (objT7 == jy1Var2) {
                        objT7 = new my9(e4aVar2, (byte) 26);
                        uu5Var2.t0(objT7);
                    }
                    rpe.y((et5) objT7, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 16.0f, 7), false, null, null, null, pyk.Q, uu5Var2, 805306422, 508);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
