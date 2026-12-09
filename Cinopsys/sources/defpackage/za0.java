package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class za0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ za0(String str, cr3 cr3Var, boolean z, boolean z2) {
        this.q = (byte) 1;
        this.v = str;
        this.w = cr3Var;
        this.t = z;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k2g.d((ha0) obj4, this.t, this.u, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                String str = (String) obj4;
                cr3 cr3Var = (cr3) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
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
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new as3((byte) 2);
                        uu5Var.t0(objT);
                    }
                    r4h.b(str, a8e.a(pr9Var, (gt5) objT), ((wl2) lsf.a(this.u ? cr3Var.j : this.t ? cr3Var.i : cr3Var.g, jn4.i0(3, uu5Var), null, uu5Var, 0, 12).getValue()).a, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 261112);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                hi9.d((List) obj4, this.t, this.u, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ za0(Object obj, boolean z, boolean z2, qt5 qt5Var, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.t = z;
        this.u = z2;
        this.w = qt5Var;
    }
}
