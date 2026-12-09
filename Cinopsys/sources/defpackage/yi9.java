package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yi9 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ ej9 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ li9 v;
    public final /* synthetic */ sr9 w;

    public /* synthetic */ yi9(ej9 ej9Var, et5 et5Var, li9 li9Var, sr9 sr9Var, int i) {
        this.t = ej9Var;
        this.u = et5Var;
        this.v = li9Var;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        float fD;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ea6 ea6VarQ = n86.q(uu5Var);
                    do7 do7VarA = fo7.a(0, 3, uu5Var);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = jn4.B(uu5Var);
                        uu5Var.t0(objT);
                    }
                    hc3 hc3Var = (hc3) objT;
                    ej9 ej9Var = this.t;
                    s7g s7gVarK = wpa.k(do7VarA, !ej9Var.c.isEmpty(), uu5Var);
                    w04 w04Var = (w04) uu5Var.k(x13.e);
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = tl8.B(null);
                        uu5Var.t0(objT2);
                    }
                    e4a e4aVar = (e4a) objT2;
                    cf4 cf4Var = (cf4) e4aVar.getValue();
                    if (cf4Var == null) {
                        uu5Var.i0(-2075328247);
                        WeakHashMap weakHashMap = mak.w;
                        fD = nal.c(e9e.j(uu5Var).f, uu5Var).d() + 56.0f + 0.0f;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2075328773);
                        uu5Var.r(false);
                        fD = cf4Var.q;
                    }
                    float f = fD;
                    sr9 sr9VarD = ttf.d(this.w, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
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
                    pr9 pr9Var = pr9.q;
                    tn1.a(0, uu5Var, v76.w(n86.l(ttf.d(pr9Var, 1.0f), ea6VarQ, -2.0f, uu5Var), ((t8g) uu5Var.k(w8g.a)).m, qt.e));
                    zk4 zk4Var = ki9.a;
                    uu5Var.i0(-1535367425);
                    Boolean bool = (Boolean) uu5Var.k(e37.a);
                    bool.getClass();
                    s7g s7gVar = bool.booleanValue() ? null : s7gVarK;
                    uu5Var.r(false);
                    ggc ggcVarA = zk4Var.a(s7gVar);
                    et5 et5Var = this.u;
                    li9 li9Var = this.v;
                    ick.c(ggcVarA, ul8.N(370389941, new q34(ea6VarQ, f, do7VarA, ej9Var, et5Var, li9Var, s7gVarK, hc3Var), uu5Var), uu5Var, 56);
                    et5 et5Var2 = li9Var.a;
                    boolean zG = uu5Var.g(w04Var);
                    Object objT3 = uu5Var.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new dj9(w04Var, e4aVar, (byte) 0);
                        uu5Var.t0(objT3);
                    }
                    xg7.o(ea6VarQ, do7VarA, et5Var2, d77.k(pr9Var, (gt5) objT3), uu5Var, 0);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                xg7.m(this.t, this.u, this.v, this.w, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yi9(ej9 ej9Var, sr9 sr9Var, li9 li9Var, et5 et5Var) {
        this.t = ej9Var;
        this.w = sr9Var;
        this.v = li9Var;
        this.u = et5Var;
    }
}
