package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p94 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ ea4 x;
    public final /* synthetic */ cw1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p94(ea4 ea4Var, cw1 cw1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = ea4Var;
        this.y = cw1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((p94) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((p94) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cw1 cw1Var = this.y;
        ea4 ea4Var = this.x;
        switch (b) {
            case 0:
                return new p94(ea4Var, cw1Var, ja3Var, (byte) 0);
            default:
                return new p94(ea4Var, cw1Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        cw1 cw1Var = this.y;
        ea4 ea4Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                ea4Var.p(new o84(cw1Var.a));
                break;
            default:
                d26.N(obj);
                ea4Var.p(new o84(cw1Var.a));
                break;
        }
        return woiVar;
    }
}
