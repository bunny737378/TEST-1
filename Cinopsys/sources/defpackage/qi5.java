package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qi5 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qi5(sr9 sr9Var, de0 de0Var, ge0 ge0Var, qg1 qg1Var, int i, g gVar, cz2 cz2Var, int i2) {
        this.v = sr9Var;
        this.w = de0Var;
        this.x = ge0Var;
        this.y = qg1Var;
        this.t = i;
        this.z = gVar;
        this.A = cz2Var;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(this.u | 1);
                dq4.b(this.v, (de0) obj7, (ge0) obj6, (qg1) obj5, this.t, (g) obj4, (cz2) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                h6e.I((String) obj7, this.t, (ywf) obj6, (String) obj5, this.u, (et5) obj4, (List) obj3, this.v, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qi5(String str, int i, ywf ywfVar, String str2, int i2, et5 et5Var, List list, sr9 sr9Var, int i3) {
        this.w = str;
        this.t = i;
        this.x = ywfVar;
        this.y = str2;
        this.u = i2;
        this.z = et5Var;
        this.A = list;
        this.v = sr9Var;
    }
}
