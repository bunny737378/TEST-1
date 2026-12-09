package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ w9(qb1 qb1Var, y71 y71Var, int i, et5 et5Var, sr9 sr9Var, int i2) {
        this.q = (byte) 0;
        this.v = qb1Var;
        this.w = y71Var;
        this.t = i;
        this.x = et5Var;
        this.y = sr9Var;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iK = nal.K(i | 1);
                pa.a((qb1) obj6, (y71) obj5, this.t, (et5) obj4, (sr9) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                lt4.j((gv6) obj6, (String) obj5, (vx5) obj4, this.t, (cm2) obj3, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                pu7.b((mx6) obj6, this.t, (Integer) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                pyk.e((List) obj6, this.t, (vt5) obj5, (ut5) obj4, (gt5) obj3, (uu5) obj, iK4);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ w9(gv6 gv6Var, String str, vx5 vx5Var, int i, cm2 cm2Var, int i2) {
        this.q = (byte) 1;
        this.v = gv6Var;
        this.w = str;
        this.x = vx5Var;
        this.t = i;
        this.y = cm2Var;
        this.u = i2;
    }

    public /* synthetic */ w9(List list, int i, Object obj, qt5 qt5Var, Object obj2, int i2, byte b) {
        this.q = b;
        this.v = list;
        this.t = i;
        this.w = obj;
        this.x = qt5Var;
        this.y = obj2;
        this.u = i2;
    }
}
