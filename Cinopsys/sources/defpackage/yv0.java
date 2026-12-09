package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yv0 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv0(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                yv0 yv0Var = new yv0(i, (ja3) obj3, (byte) 0);
                yv0Var.x = zBooleanValue;
                yv0Var.y = zBooleanValue2;
                return yv0Var.x(woiVar);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                yv0 yv0Var2 = new yv0(i, (ja3) obj3, (byte) 1);
                yv0Var2.x = zBooleanValue3;
                yv0Var2.y = zBooleanValue4;
                return yv0Var2.x(woiVar);
            default:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                yv0 yv0Var3 = new yv0(i, (ja3) obj3, (byte) 2);
                yv0Var3.x = zBooleanValue5;
                yv0Var3.y = zBooleanValue6;
                return yv0Var3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.x;
                boolean z2 = this.y;
                d26.N(obj);
                return Boolean.valueOf(z && !z2);
            case 1:
                boolean z3 = this.x;
                boolean z4 = this.y;
                d26.N(obj);
                return new rhe(z3, z4);
            default:
                boolean z5 = this.x;
                boolean z6 = this.y;
                d26.N(obj);
                return new k3b(Boolean.valueOf(z5), Boolean.valueOf(z6));
        }
    }
}
