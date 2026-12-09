package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yu2 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;
    public /* synthetic */ boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu2(int i, ja3 ja3Var, byte b) {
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
                yu2 yu2Var = new yu2(i, (ja3) obj3, (byte) 0);
                yu2Var.x = zBooleanValue;
                yu2Var.y = zBooleanValue2;
                return yu2Var.x(woiVar);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                yu2 yu2Var2 = new yu2(i, (ja3) obj3, (byte) 1);
                yu2Var2.x = zBooleanValue3;
                yu2Var2.y = zBooleanValue4;
                return yu2Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = true;
        switch (this.w) {
            case 0:
                boolean z2 = this.x;
                boolean z3 = this.y;
                d26.N(obj);
                return Boolean.valueOf(z2 && z3);
            default:
                boolean z4 = this.x;
                boolean z5 = this.y;
                d26.N(obj);
                if (!z4 && !z5) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
