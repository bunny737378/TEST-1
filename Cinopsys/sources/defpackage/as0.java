package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class as0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qub t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ as0(qub qubVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = qubVar;
        this.u = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        qub qubVar = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.image_source_automatic, uu5Var), null, false);
                    String strD0 = ual.d0(R.string.cover_rule_explainer, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 12.0f, 7), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 48, 0, 131064);
                    p7e.a(null, ul8.N(886456965, new as0(qubVar, gt5Var, b2), uu5Var), uu5Var, 48, 1);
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
                    for (qub qubVar2 : qub.u) {
                        boolean z = qubVar2 == qubVar;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(qubVar2.ordinal());
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new e5(gt5Var, qubVar2, (byte) 16);
                            uu5Var2.t0(objT);
                        }
                        hoe.q(qubVar2, z, (et5) objT, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
