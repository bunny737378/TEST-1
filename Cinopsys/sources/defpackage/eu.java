package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eu implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;

    public /* synthetic */ eu(et5 et5Var, long j, int i) {
        this.q = (byte) 3;
        this.u = et5Var;
        this.t = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        long j = this.t;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                sr9 sr9Var = (sr9) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else if (j != 9205357640488583168L) {
                    uu5Var.i0(-1244013944);
                    sr9 sr9VarN = ttf.n(sr9Var, ff4.b(j), ff4.a(j), 0.0f, 0.0f, 12);
                    wa9 wa9VarC = tn1.c(xe8.v, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarN);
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
                    u6e.h(0, 1, uu5Var, null);
                    uu5Var.r(true);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1243644858);
                    u6e.h(0, 0, uu5Var, sr9Var);
                    uu5Var.r(false);
                }
                return woiVar;
            case 1:
                sbk sbkVar = (sbk) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rs6.a(cz1.f0(), (String) sbkVar.a.p(Integer.valueOf(R.string.achievement_map_close), new Object[0]), null, this.t, uu5Var2, 0, 4);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                zz zzVar = (zz) obj3;
                uu5 uu5Var3 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var3.i0(-587130941);
                fv7 fv7Var = new fv7(bn1.O(new wl2(wl2.c(0.3f, ((wl2) zzVar.getValue()).a)), new wl2(wl2.c(0.15f, ((wl2) zzVar.getValue()).a)), new wl2(j), new wl2(j)), null, 0L, 1150681088L);
                uu5Var3.r(false);
                return fv7Var;
            default:
                ((Integer) obj2).getClass();
                lri.e((et5) obj3, j, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ eu(long j, Object obj, byte b) {
        this.q = b;
        this.t = j;
        this.u = obj;
    }

    public /* synthetic */ eu(sbk sbkVar, long j) {
        this.q = (byte) 1;
        this.u = sbkVar;
        this.t = j;
    }
}
