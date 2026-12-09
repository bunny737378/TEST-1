package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ th9 u;
    public final /* synthetic */ m9c v;
    public final /* synthetic */ i1g w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ et5 y;

    public /* synthetic */ c3c(List list, th9 th9Var, m9c m9cVar, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = th9Var;
        this.v = m9cVar;
        this.w = i1gVar;
        this.x = gt5Var;
        this.y = et5Var;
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
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.sort_by, uu5Var), null, false);
                    p7e.a(null, ul8.N(1275938536, new c3c(this.t, this.u, this.v, this.w, this.x, this.y, (byte) 1), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (m9c m9cVar : this.t) {
                        String strD0 = ual.d0(aab.X(m9cVar, this.u), uu5Var2);
                        if (m9cVar == this.v) {
                            i1gVar = this.w;
                            z = true;
                        } else {
                            i1gVar = i1g.t;
                            z = false;
                        }
                        gt5 gt5Var = this.x;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(m9cVar.ordinal());
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new ly9((Object) gt5Var, (Object) m9cVar, (byte) 23);
                            uu5Var2.t0(objT);
                        }
                        p7b.C(strD0, z, i1gVar, (et5) objT, this.y, null, false, null, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
