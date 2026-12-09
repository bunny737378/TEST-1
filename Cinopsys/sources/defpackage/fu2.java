package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fu2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ yth x;
    public final /* synthetic */ gt5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu2(yth ythVar, gt5 gt5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = ythVar;
        this.y = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((fu2) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((fu2) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        gt5 gt5Var = this.y;
        yth ythVar = this.x;
        switch (b) {
            case 0:
                return new fu2(ythVar, gt5Var, ja3Var, (byte) 0);
            default:
                return new fu2(ythVar, gt5Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        gt5 gt5Var = this.y;
        yth ythVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (ythVar.i > 0) {
                    gt5Var.j(new Long(ythVar.a));
                }
                break;
            default:
                d26.N(obj);
                if (ythVar.i > 0) {
                    gt5Var.j(new Long(ythVar.a));
                }
                break;
        }
        return woiVar;
    }
}
