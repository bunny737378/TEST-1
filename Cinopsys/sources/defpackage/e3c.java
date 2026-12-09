package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ z78 u;
    public final /* synthetic */ i1g v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ et5 x;

    public /* synthetic */ e3c(List list, z78 z78Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = z78Var;
        this.v = i1gVar;
        this.w = gt5Var;
        this.x = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        i1g i1gVar;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    for (z78 z78Var : this.t) {
                        String strD0 = ual.d0(aab.d0(z78Var), uu5Var);
                        if (z78Var == this.u) {
                            i1gVar = this.v;
                            z = true;
                        } else {
                            i1gVar = i1g.t;
                            z = false;
                        }
                        gt5 gt5Var = this.w;
                        boolean zG = uu5Var.g(gt5Var) | uu5Var.e(z78Var.ordinal());
                        Object objT = uu5Var.T();
                        if (zG || objT == a13.a) {
                            objT = new ly9((Object) gt5Var, (Object) z78Var, (byte) 20);
                            uu5Var.t0(objT);
                        }
                        p7b.C(strD0, z, i1gVar, (et5) objT, this.x, null, false, null, uu5Var, 0);
                    }
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var2, null, ual.d0(R.string.sort_by, uu5Var2), null, false);
                    p7e.a(null, ul8.N(-555553711, new e3c(this.t, this.u, this.v, this.w, this.x, (byte) 0), uu5Var2), uu5Var2, 48, 1);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
