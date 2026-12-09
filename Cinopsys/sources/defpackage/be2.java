package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class be2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ bch x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be2(bch bchVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = bchVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((be2) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((be2) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((be2) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new be2(this.x, ja3Var, (byte) 0);
            case 1:
                return new be2(this.x, ja3Var, (byte) 1);
            default:
                return new be2(this.x, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bch bchVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (bchVar != null) {
                    bchVar.d(g85.M);
                }
                break;
            case 1:
                d26.N(obj);
                if (bchVar != null) {
                    bchVar.d(g85.q);
                }
                break;
            default:
                d26.N(obj);
                if (bchVar != null) {
                    bchVar.d(g85.N);
                }
                break;
        }
        return woiVar;
    }
}
