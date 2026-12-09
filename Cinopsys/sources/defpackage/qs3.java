package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qs3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ ck5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs3(ck5 ck5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = ck5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((qs3) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((qs3) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ck5 ck5Var = this.x;
        switch (b) {
            case 0:
                return new qs3(ck5Var, ja3Var, (byte) 0);
            default:
                return new qs3(ck5Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ck5 ck5Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                ck5.b(ck5Var);
                break;
            default:
                d26.N(obj);
                ck5.b(ck5Var);
                break;
        }
        return woiVar;
    }
}
