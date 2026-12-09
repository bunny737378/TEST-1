package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qz1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qz1(ir5 ir5Var, int i, jq jqVar, int i2, boolean z, gt5 gt5Var, wt5 wt5Var, cz2 cz2Var, int i3) {
        this.y = ir5Var;
        this.t = i;
        this.z = jqVar;
        this.u = i2;
        this.w = z;
        this.x = gt5Var;
        this.A = wt5Var;
        this.B = cz2Var;
        this.v = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(this.v | 1);
                tz1.a((ir5) obj6, this.t, (jq) obj5, this.u, this.w, this.x, (wt5) obj4, (cz2) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                z6e.t((String) obj6, (w0f) obj5, (List) obj4, this.t, this.u, this.v, this.w, (yd9) obj3, this.x, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qz1(String str, w0f w0fVar, List list, int i, int i2, int i3, boolean z, yd9 yd9Var, gt5 gt5Var, int i4) {
        this.y = str;
        this.z = w0fVar;
        this.A = list;
        this.t = i;
        this.u = i2;
        this.v = i3;
        this.w = z;
        this.B = yd9Var;
        this.x = gt5Var;
    }
}
