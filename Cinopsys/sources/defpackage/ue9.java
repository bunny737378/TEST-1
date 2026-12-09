package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ue9 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue9(byte b) {
        super(3, null);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                ue9 ue9Var = new ue9(b2, (ja3) obj3, (byte) 0);
                ue9Var.x = zBooleanValue;
                return ue9Var.x(woiVar);
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                ue9 ue9Var2 = new ue9(b2, (ja3) obj3, (byte) 1);
                ue9Var2.x = zBooleanValue2;
                return ue9Var2.x(woiVar);
            case 2:
                boolean zBooleanValue3 = bool.booleanValue();
                ue9 ue9Var3 = new ue9(b2, (ja3) obj3, (byte) 2);
                ue9Var3.x = zBooleanValue3;
                return ue9Var3.x(woiVar);
            case 3:
                boolean zBooleanValue4 = bool.booleanValue();
                ue9 ue9Var4 = new ue9(b2, (ja3) obj3, b2);
                ue9Var4.x = zBooleanValue4;
                return ue9Var4.x(woiVar);
            default:
                boolean zBooleanValue5 = bool.booleanValue();
                ue9 ue9Var5 = new ue9(b2, (ja3) obj3, (byte) 4);
                ue9Var5.x = zBooleanValue5;
                return ue9Var5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        boolean z = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                break;
            case 1:
                d26.N(obj);
                break;
            case 2:
                d26.N(obj);
                break;
            case 3:
                d26.N(obj);
                break;
            default:
                d26.N(obj);
                break;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue9(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
