package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class edc extends ojg implements yt5 {
    public /* synthetic */ boolean A;
    public /* synthetic */ rcc B;
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ List y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ edc(ja3 ja3Var, byte b) {
        super(6, ja3Var);
        this.w = b;
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        Boolean bool = (Boolean) obj4;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                edc edcVar = new edc((ja3) obj6, (byte) 0);
                edcVar.x = list;
                edcVar.y = list2;
                edcVar.z = list3;
                edcVar.A = zBooleanValue;
                edcVar.B = (rcc) obj5;
                return edcVar.x(woiVar);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                edc edcVar2 = new edc((ja3) obj6, (byte) 1);
                edcVar2.x = list;
                edcVar2.y = list2;
                edcVar2.z = list3;
                edcVar2.A = zBooleanValue2;
                edcVar2.B = (rcc) obj5;
                return edcVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        List list = this.x;
        List list2 = this.y;
        List list3 = this.z;
        switch (b) {
            case 0:
                boolean z = this.A;
                rcc rccVar = this.B;
                d26.N(obj);
                if (z) {
                    return null;
                }
                return new ucc(list, list2, list3, rccVar.a, rccVar.b, rccVar.c, rccVar.d, rccVar.e);
            default:
                boolean z2 = this.A;
                rcc rccVar2 = this.B;
                d26.N(obj);
                if (z2) {
                    return null;
                }
                return new ucc(list, list2, list3, rccVar2.a, rccVar2.b, rccVar2.c, rccVar2.d, rccVar2.e);
        }
    }
}
