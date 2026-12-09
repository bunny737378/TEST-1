package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wt2 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;

    public /* synthetic */ wt2(jw6 jw6Var, boolean z, boolean z2, int i) {
        this.v = jw6Var;
        this.t = z;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        boolean z2 = this.u;
        switch (b) {
            case 0:
                yth ythVar = (yth) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarE = bv3.e(pr9Var, null, 3);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarE);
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
                    long j = ythVar.a;
                    String str = ythVar.b;
                    String strC = op2.c(Long.valueOf(j), str, uu5Var);
                    boolean zX0 = xcg.X0(str);
                    boolean z3 = this.t;
                    if (!zX0 && (z3 || z2)) {
                        uu5Var.i0(1035133274);
                        cz1.C(strC, true, ttf.f(pr9Var, 1.0f), z3 && !z2, uu5Var, 432);
                        uu5Var.r(false);
                    } else if (xcg.X0(str)) {
                        uu5Var.i0(1035739789);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1035482644);
                        b40 b40VarB = op2.b(strC, uu5Var);
                        zk4 zk4Var = sl8.a;
                        r4h.c(b40VarB, null, wl2.c(0.75f, ((pl8) uu5Var.k(zk4Var)).a.q), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 262138);
                        uu5Var = uu5Var;
                        uu5Var.r(false);
                    }
                    euh euhVar = ythVar.n;
                    if (euhVar == null) {
                        uu5Var.i0(1035778972);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1035778973);
                        uu5 uu5Var2 = uu5Var;
                        hz1.i(euhVar, z3, leg.J0(pr9Var, 0.0f, !xcg.X0(str) ? 6.0f : 0.0f, 0.0f, 0.0f, 13), 200.0f, 170.0f, uu5Var2, 27648, 0);
                        uu5Var = uu5Var2;
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            case 1:
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    String strD0 = ual.d0(z ? R.string.edit_list : R.string.create_new_list, uu5Var3);
                    String strD1 = ual.d0(R.string.custom_list_editor_subtitle, uu5Var3);
                    ym4 ym4Var = z2 ? (ym4) e4aVar.getValue() : null;
                    boolean zG = uu5Var3.g(e4aVar);
                    Object objT = uu5Var3.T();
                    if (zG || objT == a13.a) {
                        objT = new d6(e4aVar, (byte) 24);
                        uu5Var3.t0(objT);
                    }
                    in4.g(strD0, strD1, ym4Var, (gt5) objT, null, uu5Var3, 0);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                g06.e((jw6) obj3, z, z2, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                mhg.f(z, z2, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ wt2(yth ythVar, boolean z, boolean z2) {
        this.v = ythVar;
        this.t = z;
        this.u = z2;
    }

    public /* synthetic */ wt2(boolean z, e4a e4aVar, boolean z2) {
        this.t = z;
        this.v = e4aVar;
        this.u = z2;
    }

    public /* synthetic */ wt2(boolean z, boolean z2, sr9 sr9Var, int i) {
        this.t = z;
        this.u = z2;
        this.v = sr9Var;
    }
}
