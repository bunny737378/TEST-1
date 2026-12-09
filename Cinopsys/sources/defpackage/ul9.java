package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ul9 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ul9(float f, ea6 ea6Var, String str, String str2, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, int i) {
        this.q = (byte) 2;
        this.t = f;
        this.w = ea6Var;
        this.x = str;
        this.y = str2;
        this.u = et5Var;
        this.z = et5Var2;
        this.A = et5Var3;
        this.B = et5Var4;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.y;
        Object obj6 = this.z;
        Object obj7 = this.u;
        Object obj8 = this.x;
        Object obj9 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                uh7.s((v2) obj9, (t8g) obj8, (et5) obj7, (sr9) obj5, (Float) obj6, this.t, (xl9) obj4, (dvf) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                vbb.U((List) obj9, (mx6) obj8, this.t, (gt5) obj5, (gt5) obj6, (et5) obj7, (gt5) obj4, (gt5) obj3, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                syd.s(this.t, (ea6) obj9, (String) obj8, (String) obj5, (et5) obj7, (et5) obj6, (et5) obj4, (et5) obj3, (uu5) obj, iK3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                o2e.u((mx6) obj9, (tdb) obj8, (tdb) obj7, (gt5) obj6, (sr9) obj5, (gt5) obj4, (ml7) obj3, this.t, (uu5) obj, iK4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK5 = nal.K(i | 1);
                o2e.t((mx6) obj9, (tdb) obj8, (tdb) obj7, (gt5) obj6, (sr9) obj5, (gt5) obj4, (do7) obj3, this.t, (uu5) obj, iK5);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ul9(v2 v2Var, t8g t8gVar, et5 et5Var, sr9 sr9Var, Float f, float f2, xl9 xl9Var, dvf dvfVar, int i) {
        this.q = (byte) 0;
        this.w = v2Var;
        this.x = t8gVar;
        this.u = et5Var;
        this.y = sr9Var;
        this.z = f;
        this.t = f2;
        this.A = xl9Var;
        this.B = dvfVar;
        this.v = i;
    }

    public /* synthetic */ ul9(mx6 mx6Var, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, yqd yqdVar, float f, int i, byte b) {
        this.q = b;
        this.w = mx6Var;
        this.x = tdbVar;
        this.u = tdbVar2;
        this.z = gt5Var;
        this.y = sr9Var;
        this.A = gt5Var2;
        this.B = yqdVar;
        this.t = f;
        this.v = i;
    }

    public /* synthetic */ ul9(List list, mx6 mx6Var, float f, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, gt5 gt5Var3, gt5 gt5Var4, int i) {
        this.q = (byte) 1;
        this.w = list;
        this.x = mx6Var;
        this.t = f;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.u = et5Var;
        this.A = gt5Var3;
        this.B = gt5Var4;
        this.v = i;
    }
}
