package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class i93 implements ut5 {
    public final /* synthetic */ x73 q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ p93 u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ hc3 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ l8d y;
    public final /* synthetic */ cyf z;

    public i93(x73 x73Var, boolean z, p93 p93Var, e4a e4aVar, hc3 hc3Var, String str, l8d l8dVar, cyf cyfVar) {
        this.q = x73Var;
        this.t = z;
        this.u = p93Var;
        this.v = e4aVar;
        this.w = hc3Var;
        this.x = str;
        this.y = l8dVar;
        this.z = cyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jw6 jw6VarS;
        int i;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            x73 x73Var = this.q;
            int iOrdinal = x73Var.ordinal();
            if (iOrdinal == 0) {
                jw6VarS = uh7.S();
            } else if (iOrdinal == 1) {
                jw6VarS = qqh.f();
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                jw6VarS = k2g.D();
            }
            int iOrdinal2 = x73Var.ordinal();
            if (iOrdinal2 == 0) {
                i = R.string.movies;
            } else if (iOrdinal2 == 1) {
                i = R.string.shows;
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    return null;
                }
                i = R.string.anime;
            }
            String strD0 = ual.d0(i, uu5Var);
            boolean zG = uu5Var.g(this.v) | uu5Var.i(this.w) | uu5Var.g(this.x);
            p93 p93Var = this.u;
            boolean zI = zG | uu5Var.i(p93Var) | uu5Var.e(x73Var.ordinal());
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                h93 h93Var = new h93(this.w, p93Var, x73Var, this.v, this.z, this.x, (byte) 0);
                uu5Var.t0(h93Var);
                objT = h93Var;
            }
            ry1.f(jw6VarS, strD0, this.t, (gt5) objT, f8d.c(this.y, uu5Var, 1), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
