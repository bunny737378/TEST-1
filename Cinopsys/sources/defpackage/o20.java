package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o20 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ o20(eh ehVar, y9h y9hVar, gt5 gt5Var, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, int i) {
        this.q = (byte) 4;
        this.u = ehVar;
        this.v = y9hVar;
        this.x = gt5Var;
        this.y = t8gVar;
        this.z = k9gVar;
        this.A = et5Var;
        this.w = sr9Var;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        Object obj9 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ul8.b((wi5) obj9, (f4a) obj8, (sr9) obj7, (wr4) obj6, (h15) obj5, (String) obj4, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ok0.a((List) obj9, (uj0) obj8, (Map) obj7, (w81) obj6, (sbk) obj5, (s1b) obj4, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                us3.a((sr9) obj7, (cz2) obj3, (cz2) obj9, (cz2) obj8, (cr3) obj6, (t5h) obj5, (cz2) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                h6e.n((mx6) obj9, (ea8) obj8, this.t, (Integer) obj7, (et5) obj6, (t8g) obj5, (et5) obj4, (xj7) obj3, (uu5) obj, iK);
                break;
            case 4:
                ((Integer) obj2).getClass();
                h6e.U((eh) obj9, (y9h) obj8, (gt5) obj6, (t8g) obj5, (k9g) obj4, (et5) obj3, (sr9) obj7, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                qkg.a((wv0) obj9, (kie) obj8, (rkg) obj7, (et5) obj6, (et5) obj5, (et5) obj4, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ o20(mx6 mx6Var, ea8 ea8Var, int i, Integer num, et5 et5Var, t8g t8gVar, et5 et5Var2, xj7 xj7Var, int i2) {
        this.q = (byte) 3;
        this.u = mx6Var;
        this.v = ea8Var;
        this.t = i;
        this.w = num;
        this.x = et5Var;
        this.y = t8gVar;
        this.z = et5Var2;
        this.A = xj7Var;
    }

    public /* synthetic */ o20(sr9 sr9Var, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cr3 cr3Var, t5h t5hVar, cz2 cz2Var4, int i) {
        this.q = (byte) 2;
        this.w = sr9Var;
        this.A = cz2Var;
        this.u = cz2Var2;
        this.v = cz2Var3;
        this.x = cr3Var;
        this.y = t5hVar;
        this.z = cz2Var4;
        this.t = i;
    }

    public /* synthetic */ o20(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, qt5 qt5Var, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
        this.z = obj6;
        this.A = qt5Var;
        this.t = i;
    }
}
