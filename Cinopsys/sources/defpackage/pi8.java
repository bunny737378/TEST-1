package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pi8 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ String x;
    public /* synthetic */ String y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pi8(int i, ja3 ja3Var, byte b) {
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
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                pi8 pi8Var = new pi8(i, (ja3) obj4, (byte) 0);
                pi8Var.z = zBooleanValue;
                pi8Var.x = (String) obj2;
                pi8Var.y = (String) obj3;
                return pi8Var.x(woiVar);
            default:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                pi8 pi8Var2 = new pi8(i, (ja3) obj4, (byte) 1);
                pi8Var2.x = (String) obj;
                pi8Var2.y = (String) obj2;
                pi8Var2.z = zBooleanValue2;
                return pi8Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.z;
                String str = this.x;
                String str2 = this.y;
                d26.N(obj);
                return new iji(Boolean.valueOf(z), str, str2 != null ? c17.a(str2) : null);
            default:
                String str3 = this.x;
                String str4 = this.y;
                boolean z2 = this.z;
                d26.N(obj);
                if (str4 != null) {
                    return ck7.I(str4);
                }
                if (z2) {
                    return str3;
                }
                return null;
        }
    }
}
