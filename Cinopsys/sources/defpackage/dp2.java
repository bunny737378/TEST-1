package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dp2 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ dp2(boolean z, gt5 gt5Var, boolean z2) {
        this.t = z;
        this.u = gt5Var;
        this.v = z2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.v;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 12.0f, 4.0f);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
                    String strD0 = ual.d0(R.string.contains_spoilers, uu5Var);
                    t5h t5hVar = akd.o(uu5Var).n;
                    boolean z2 = this.t;
                    if (z2) {
                        uu5Var.i0(-1965258061);
                        j = akd.n(uu5Var).a;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1965163542);
                        j = akd.n(uu5Var).s;
                        uu5Var.r(false);
                    }
                    r4h.b(strD0, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                    ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
                    hoe.s(z2, this.u, q7b.i0(pr9Var, 0.8f, 0.8f), !z, h7e.K(akd.n(uu5Var).b, akd.n(uu5Var).a, akd.n(uu5Var).A, akd.n(uu5Var).r, uu5Var, 65484), uu5Var, 384, 72);
                    uu5Var.r(true);
                }
                break;
            default:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                boolean z3 = this.t;
                gt5 gt5Var = this.u;
                if (z3) {
                    gt5Var.j(new vue(str, zBooleanValue));
                } else if (!z) {
                    gt5Var.j(new dte(str, zBooleanValue));
                } else {
                    gt5Var.j(new jte(str, zBooleanValue));
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ dp2(boolean z, boolean z2, gt5 gt5Var) {
        this.t = z;
        this.v = z2;
        this.u = gt5Var;
    }
}
