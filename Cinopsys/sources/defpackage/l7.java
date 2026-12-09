package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7() {
        super(2, null);
        this.w = (byte) 2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        int iIntValue = ((Number) obj).intValue();
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((l7) v(ja3Var, Integer.valueOf(iIntValue))).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = 2;
        switch (this.w) {
            case 0:
                l7 l7Var = new l7(b, ja3Var, (byte) 0);
                l7Var.x = ((Number) obj).intValue();
                return l7Var;
            case 1:
                l7 l7Var2 = new l7(b, ja3Var, (byte) 1);
                l7Var2.x = ((Number) obj).intValue();
                return l7Var2;
            case 2:
                l7 l7Var3 = new l7(b, ja3Var, b);
                l7Var3.x = ((Number) obj).intValue();
                return l7Var3;
            default:
                l7 l7Var4 = new l7(b, ja3Var, (byte) 3);
                l7Var4.x = ((Number) obj).intValue();
                return l7Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                return Boolean.valueOf(i > 0);
            case 1:
                d26.N(obj);
                return Boolean.valueOf(i == 0);
            case 2:
                d26.N(obj);
                return Boolean.valueOf(i > 0);
            default:
                d26.N(obj);
                return Boolean.valueOf(i <= 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l7(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
