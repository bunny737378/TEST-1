package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n6 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n6(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        Number number = (Number) obj;
        switch (b) {
            case 0:
                int iIntValue = number.intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                int iIntValue3 = ((Number) obj3).intValue();
                n6 n6Var = new n6(i, (ja3) obj4, (byte) 0);
                n6Var.x = iIntValue;
                n6Var.y = iIntValue2;
                n6Var.z = iIntValue3;
                return n6Var.x(woiVar);
            default:
                int iIntValue4 = number.intValue();
                int iIntValue5 = ((Number) obj2).intValue();
                int iIntValue6 = ((Number) obj3).intValue();
                n6 n6Var2 = new n6(i, (ja3) obj4, (byte) 1);
                n6Var2.x = iIntValue4;
                n6Var2.y = iIntValue5;
                n6Var2.z = iIntValue6;
                return n6Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                int i = this.x;
                int i2 = this.y;
                int i3 = this.z;
                d26.N(obj);
                return new iji(new Integer(i), new Integer(i2), new Integer(i3));
            default:
                int i4 = this.x;
                int i5 = this.y;
                int i6 = this.z;
                d26.N(obj);
                return new iji(new Integer(i4), new Integer(i5), new Integer(i6));
        }
    }
}
