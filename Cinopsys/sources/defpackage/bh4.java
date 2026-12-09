package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bh4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ sg4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh4(sg4 sg4Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = sg4Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((bh4) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((bh4) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 2:
                ((bh4) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((bh4) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        sg4 sg4Var = this.x;
        switch (b) {
            case 0:
                return new bh4(sg4Var, ja3Var, (byte) 0);
            case 1:
                return new bh4(sg4Var, ja3Var, (byte) 1);
            case 2:
                return new bh4(sg4Var, ja3Var, (byte) 2);
            default:
                return new bh4(sg4Var, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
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
            default:
                d26.N(obj);
                break;
        }
        return woiVar;
    }
}
