package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j6d implements wt5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ hc3 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ cyf D;
    public final /* synthetic */ List q;
    public final /* synthetic */ h9d t;
    public final /* synthetic */ List u;
    public final /* synthetic */ int v;
    public final /* synthetic */ deb w;
    public final /* synthetic */ String x;
    public final /* synthetic */ deb y;
    public final /* synthetic */ n6d z;

    public j6d(List list, h9d h9dVar, List list2, int i, deb debVar, String str, deb debVar2, n6d n6dVar, e4a e4aVar, hc3 hc3Var, String str2, cyf cyfVar) {
        this.q = list;
        this.t = h9dVar;
        this.u = list2;
        this.v = i;
        this.w = debVar;
        this.x = str;
        this.y = debVar2;
        this.z = n6dVar;
        this.A = e4aVar;
        this.B = hc3Var;
        this.C = str2;
        this.D = cyfVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        int i2 = i;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uc ucVar = (uc) this.q.get(iIntValue);
            uu5Var.i0(-142467295);
            q7b.q(rl7Var, this.t, ucVar.q, null, false, null, ul8.N(-591773720, new i6d(this.u, iIntValue, ucVar, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D), uu5Var), uu5Var, (i2 & 14) | 1572864);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
