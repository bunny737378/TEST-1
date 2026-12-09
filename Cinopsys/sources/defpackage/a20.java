package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a20 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ a20(int i, int i2, t8g t8gVar, sr9 sr9Var, int i3) {
        this.q = (byte) 5;
        this.t = i;
        this.u = i2;
        this.v = t8gVar;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        int i2 = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                vx4 vx4Var = (vx4) obj4;
                zz zzVar = (zz) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
                    v76.d(vx4Var, null, ayc.o0(150, i2, null, 4), "episodeWatchIcon", ul8.N(-114400743, new g20(ual.d0(R.string.mark_as_unwatched, uu5Var), ual.d0(R.string.mark_as_watched, uu5Var), zzVar, i), uu5Var), uu5Var, 27648, 2);
                    uu5Var.r(true);
                }
                break;
            case 1:
                ((Integer) obj2).intValue();
                yy1.y((t48) obj4, (gt5) obj3, i2, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                gq4.z((qx3) obj4, (v2) obj3, i2, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                dok.a((ued) obj4, i2, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                tne.a((xn1) obj4, i2, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                o7g.H(this.t, this.u, (t8g) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ a20(Object obj, int i, Object obj2, int i2, byte b) {
        this.q = b;
        this.v = obj;
        this.t = i;
        this.w = obj2;
        this.u = i2;
    }

    public /* synthetic */ a20(Object obj, Object obj2, int i, int i2, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = i;
        this.u = i2;
    }
}
