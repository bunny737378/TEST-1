package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x2j implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w2j t;

    public /* synthetic */ x2j(w2j w2jVar, byte b) {
        this.q = b;
        this.t = w2jVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        w2j w2jVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    qg1 qg1Var = xe8.E;
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarG0 = leg.G0(pr9Var, 8.0f, 4.0f);
                    xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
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
                    jw6 jw6VarT = sqh.t();
                    zk4 zk4Var = sl8.a;
                    rs6.a(jw6VarT, null, ttf.p(pr9Var, 12.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 432, 0);
                    r4h.b(bjb.j((w2jVar.a * 100) / w2jVar.b, "%"), leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, 1572912, 0, 131000);
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    r4h.b(ual.V(R.plurals.comment_watch_progress, w2jVar.b, new Object[]{Integer.valueOf(w2jVar.a), Integer.valueOf(w2jVar.b)}, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 262142);
                }
                break;
        }
        return woiVar;
    }
}
