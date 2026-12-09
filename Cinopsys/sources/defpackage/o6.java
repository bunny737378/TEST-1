package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class o6 extends ojg implements xt5 {
    public final /* synthetic */ r6 A;
    public /* synthetic */ tui w;
    public /* synthetic */ iji x;
    public /* synthetic */ iji y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(r6 r6Var, ja3 ja3Var) {
        super(5, ja3Var);
        this.A = r6Var;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj4).intValue();
        o6 o6Var = new o6(this.A, (ja3) obj5);
        o6Var.w = (tui) obj;
        o6Var.x = (iji) obj2;
        o6Var.y = (iji) obj3;
        o6Var.z = iIntValue;
        return o6Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        tui tuiVar = this.w;
        iji ijiVar = this.x;
        iji ijiVar2 = this.y;
        int i = this.z;
        d26.N(obj);
        int iIntValue = ((Number) ijiVar.q).intValue();
        int iIntValue2 = ((Number) ijiVar.t).intValue();
        int iIntValue3 = ((Number) ijiVar.u).intValue();
        int iIntValue4 = ((Number) ijiVar2.q).intValue();
        int iIntValue5 = ((Number) ijiVar2.t).intValue();
        int iIntValue6 = ((Number) ijiVar2.u).intValue();
        if (tuiVar == null) {
            return dvf.t;
        }
        eu7 eu7Var = this.A.c;
        Integer num = new Integer(iIntValue2);
        Integer num2 = new Integer(iIntValue5);
        Integer num3 = new Integer(iIntValue6);
        eu7Var.getClass();
        v2<gu7> v2Var = eu7.a(tuiVar, iIntValue, iIntValue3, iIntValue4, false, num, num2, i, num3).a;
        ArrayList arrayList = new ArrayList();
        for (gu7 gu7Var : v2Var) {
            Integer num4 = gu7Var.b;
            int i2 = gu7Var.c;
            zsi zsiVar = (num4 == null || i2 <= 0) ? null : new zsi(gu7Var.a, num4.intValue(), i2, gu7Var.d);
            if (zsiVar != null) {
                arrayList.add(zsiVar);
            }
        }
        return ayc.k0(arrayList);
    }
}
