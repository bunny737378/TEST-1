package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v14 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ short v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v14(v2 v2Var, v2 v2Var2, v2 v2Var3, boolean z, sr9 sr9Var, List list, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, gt5 gt5Var3, int i, int i2) {
        this.w = v2Var;
        this.x = v2Var2;
        this.y = v2Var3;
        this.t = z;
        this.u = sr9Var;
        this.z = list;
        this.A = gt5Var;
        this.B = gt5Var2;
        this.D = et5Var;
        this.C = gt5Var3;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                ry1.i((v2) obj10, (v2) obj9, (v2) obj8, this.t, this.u, (List) obj7, (gt5) obj6, (gt5) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.v | 1);
                avc.a((Integer) obj10, this.t, (Integer) obj9, (String) obj8, (String) obj7, (Integer) obj6, (tdb) obj5, this.u, (Integer) obj4, (Double) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v14(Integer num, boolean z, Integer num2, String str, String str2, Integer num3, tdb tdbVar, sr9 sr9Var, Integer num4, Double d, int i) {
        this.w = num;
        this.t = z;
        this.x = num2;
        this.y = str;
        this.z = str2;
        this.A = num3;
        this.B = tdbVar;
        this.u = sr9Var;
        this.C = num4;
        this.D = d;
        this.v = i;
    }
}
