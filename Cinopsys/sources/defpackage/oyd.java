package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class oyd implements wt5 {
    public final /* synthetic */ gt5 A;
    public final /* synthetic */ List q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ oj8 u;
    public final /* synthetic */ String v;
    public final /* synthetic */ tdb w;
    public final /* synthetic */ tdb x;
    public final /* synthetic */ tdb y;
    public final /* synthetic */ gt5 z;

    public oyd(List list, boolean z, oj8 oj8Var, String str, tdb tdbVar, tdb tdbVar2, tdb tdbVar3, gt5 gt5Var, gt5 gt5Var2) {
        this.q = list;
        this.t = z;
        this.u = oj8Var;
        this.v = str;
        this.w = tdbVar;
        this.x = tdbVar2;
        this.y = tdbVar3;
        this.z = gt5Var;
        this.A = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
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
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            int i3 = i & 126;
            nx4 nx4Var = (nx4) this.q.get(iIntValue);
            uu5Var.i0(-1366708250);
            sr9 sr9VarF = syd.F(rl7Var, this.t);
            int i4 = nx4Var.a;
            Map map = (Map) this.u.u;
            if (map != null) {
                Integer num = (Integer) map.get(Integer.valueOf(i4));
                int iIntValue3 = num != null ? num.intValue() : 6;
                i2 = (iIntValue3 <= 6 ? iIntValue3 : 6) * 40;
            } else {
                i2 = 0;
            }
            syd.n(sr9VarF, nx4Var, iIntValue, i2, this.v, this.w, this.x, this.y, this.z, this.A, uu5Var, (i3 << 3) & 896);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
