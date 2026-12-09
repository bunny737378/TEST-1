package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zg0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ tme x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg0(tme tmeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = tmeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((zg0) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((zg0) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new zg0(this.x, ja3Var, (byte) 0);
            default:
                return new zg0(this.x, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        tme tmeVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                tmeVar.g();
                break;
            default:
                d26.N(obj);
                if (!tmeVar.y) {
                    tmeVar.y = true;
                    i53.A(e9e.r(tmeVar), null, null, new l26(tmeVar, null, (byte) 24), 3);
                }
                break;
        }
        return woiVar;
    }
}
