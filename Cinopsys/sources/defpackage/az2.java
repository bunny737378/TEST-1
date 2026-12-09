package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class az2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ az2(cz2 cz2Var, String str, Boolean bool, y93 y93Var, Object obj, Object obj2, int i) {
        this.q = (byte) 0;
        this.u = cz2Var;
        this.v = str;
        this.w = bool;
        this.x = y93Var;
        this.y = obj;
        this.z = obj2;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.t;
        Object obj3 = this.z;
        Object obj4 = this.y;
        woi woiVar = woi.a;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i) | 1;
                ((cz2) obj8).k((String) obj7, (Boolean) obj6, (y93) obj5, this.y, this.z, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                q7b.u((cmd) obj8, (gt5) obj7, (gt5) obj6, (vt5) obj5, (gt5) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ome omeVar = (ome) obj8;
                Map map = (Map) obj6;
                ((Integer) obj2).intValue();
                int iK2 = nal.K(i | 1);
                q6e.b(iK2, (dz1) obj7, (gt5) obj4, (ut5) obj3, (uu5) obj, (sr9) obj5, omeVar, map);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                h6e.o((mx6) obj8, (mx6) obj7, this.t, (ea8) obj6, (gt5) obj5, (t8g) obj4, (et5) obj3, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                oah.i((sr9) obj8, (go) obj7, (u9h) obj6, (wa9) obj5, (jhd) obj4, (jhd) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ az2(mx6 mx6Var, mx6 mx6Var2, int i, ea8 ea8Var, gt5 gt5Var, t8g t8gVar, et5 et5Var, int i2) {
        this.q = (byte) 3;
        this.u = mx6Var;
        this.v = mx6Var2;
        this.t = i;
        this.w = ea8Var;
        this.x = gt5Var;
        this.y = t8gVar;
        this.z = et5Var;
    }

    public /* synthetic */ az2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
        this.z = obj6;
        this.t = i;
    }
}
