package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h6d implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ hc3 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ l8d D;
    public final /* synthetic */ cyf E;
    public final /* synthetic */ List q;
    public final /* synthetic */ int t;
    public final /* synthetic */ uc u;
    public final /* synthetic */ int v;
    public final /* synthetic */ deb w;
    public final /* synthetic */ String x;
    public final /* synthetic */ deb y;
    public final /* synthetic */ n6d z;

    public h6d(List list, int i, uc ucVar, int i2, deb debVar, String str, deb debVar2, n6d n6dVar, e4a e4aVar, hc3 hc3Var, String str2, l8d l8dVar, cyf cyfVar) {
        this.q = list;
        this.t = i;
        this.u = ucVar;
        this.v = i2;
        this.w = debVar;
        this.x = str;
        this.y = debVar2;
        this.z = n6dVar;
        this.A = e4aVar;
        this.B = hc3Var;
        this.C = str2;
        this.D = l8dVar;
        this.E = cyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String strE0;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            Integer num = (Integer) ql2.N0(this.t, this.q);
            boolean z = num != null && num.intValue() <= this.v;
            deb debVar = this.w;
            uc ucVar = this.u;
            if (debVar.contains(ucVar)) {
                uu5Var.i0(1435862843);
                strE0 = ual.e0(R.string.reorder_action_unsupported, new Object[]{this.x}, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1436001847);
                uu5Var.r(false);
                strE0 = null;
            }
            boolean z2 = !this.y.contains(ucVar);
            boolean zG = uu5Var.g(this.A) | uu5Var.i(this.B) | uu5Var.g(this.C);
            n6d n6dVar = this.z;
            boolean zI = zG | uu5Var.i(n6dVar) | uu5Var.e(ucVar.ordinal());
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new h93(this.B, n6dVar, ucVar, this.A, this.E, this.C, (byte) 1);
                uu5Var.t0(objT);
            }
            q7b.a(ucVar, num, z, strE0, z2, (gt5) objT, f8d.c(this.D, uu5Var, 1), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
