package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e0a extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ String x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0a(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        String str = (String) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                new e0a(i, ja3Var, (byte) 0).x = str;
                d26.N(woiVar);
                break;
            default:
                new e0a(i, ja3Var, (byte) 1).x = str;
                d26.N(woiVar);
                break;
        }
        return str;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                break;
            default:
                d26.N(obj);
                break;
        }
        return str;
    }
}
