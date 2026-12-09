package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v75 extends ojg implements xt5 {
    public /* synthetic */ iji A;
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ List y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v75(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 5;
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        iji ijiVar = (iji) obj4;
        ja3 ja3Var = (ja3) obj5;
        switch (b) {
            case 0:
                v75 v75Var = new v75(i, ja3Var, (byte) 0);
                v75Var.x = list;
                v75Var.y = list2;
                v75Var.z = list3;
                v75Var.A = ijiVar;
                return v75Var.x(woiVar);
            default:
                v75 v75Var2 = new v75(i, ja3Var, (byte) 1);
                v75Var2.x = list;
                v75Var2.y = list2;
                v75Var2.z = list3;
                v75Var2.A = ijiVar;
                return v75Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                List list = this.x;
                List list2 = this.y;
                List list3 = this.z;
                iji ijiVar = this.A;
                d26.N(obj);
                return new j75(list, list2, list3, (List) ijiVar.q, (List) ijiVar.t, (List) ijiVar.u);
            default:
                List list4 = this.x;
                List list5 = this.y;
                List list6 = this.z;
                iji ijiVar2 = this.A;
                d26.N(obj);
                return new qxa(list4, list5, list6, (List) ijiVar2.q, (List) ijiVar2.t, (List) ijiVar2.u);
        }
    }
}
