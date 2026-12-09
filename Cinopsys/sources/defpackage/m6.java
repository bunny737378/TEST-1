package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class m6 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public /* synthetic */ Serializable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m6(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                m6 m6Var = new m6(i, (ja3) obj4, (byte) 0);
                m6Var.x = iIntValue;
                m6Var.y = iIntValue2;
                m6Var.z = (Integer) obj3;
                return m6Var.x(woiVar);
            default:
                int iIntValue3 = ((Number) obj2).intValue();
                int iIntValue4 = ((Number) obj3).intValue();
                m6 m6Var2 = new m6(i, (ja3) obj4, (byte) 1);
                m6Var2.z = (k3b) obj;
                m6Var2.x = iIntValue3;
                m6Var2.y = iIntValue4;
                return m6Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                int i = this.x;
                int i2 = this.y;
                Integer num = (Integer) this.z;
                d26.N(obj);
                return new Integer(Math.max(i + i2, num != null ? num.intValue() : 0));
            default:
                k3b k3bVar = (k3b) this.z;
                int i3 = this.x;
                int i4 = this.y;
                d26.N(obj);
                int iIntValue = ((Number) k3bVar.q).intValue();
                int iIntValue2 = ((Number) k3bVar.t).intValue();
                return new h3j(iIntValue2 + i4, iIntValue2, i4, iIntValue, 0, i3, 48, 0);
        }
    }
}
