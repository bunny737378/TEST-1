package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xuc implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ ArrayList v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ xuc(ecb ecbVar, y9h y9hVar, ea8 ea8Var, gt5 gt5Var, t8g t8gVar, k9g k9gVar, et5 et5Var, boolean z, ArrayList arrayList, et5 et5Var2, sr9 sr9Var, zd9 zd9Var, int i) {
        this.x = ecbVar;
        this.y = y9hVar;
        this.z = ea8Var;
        this.A = gt5Var;
        this.B = t8gVar;
        this.C = k9gVar;
        this.t = et5Var;
        this.u = z;
        this.v = arrayList;
        this.D = et5Var2;
        this.E = sr9Var;
        this.F = zd9Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        Object obj3 = this.F;
        Object obj4 = this.E;
        Object obj5 = this.D;
        Object obj6 = this.C;
        Object obj7 = this.B;
        Object obj8 = this.A;
        Object obj9 = this.z;
        Object obj10 = this.y;
        Object obj11 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(49);
                int iK2 = nal.K(i);
                avc.d(this.v, this.t, (tdb) obj11, (Integer) obj9, (Double) obj4, (Integer) obj8, (tdb) obj10, (Integer) obj7, this.u, (Integer) obj6, (Integer) obj5, (Double) obj3, (uu5) obj, iK, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                h6e.Y((ecb) obj11, (y9h) obj10, (ea8) obj9, (gt5) obj8, (t8g) obj7, (k9g) obj6, this.t, this.u, this.v, (et5) obj5, (sr9) obj4, (zd9) obj3, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xuc(ArrayList arrayList, et5 et5Var, tdb tdbVar, Integer num, Double d, Integer num2, tdb tdbVar2, Integer num3, boolean z, Integer num4, Integer num5, Double d2, int i, int i2) {
        this.v = arrayList;
        this.t = et5Var;
        this.x = tdbVar;
        this.z = num;
        this.E = d;
        this.A = num2;
        this.y = tdbVar2;
        this.B = num3;
        this.u = z;
        this.C = num4;
        this.D = num5;
        this.F = d2;
        this.w = i2;
    }
}
