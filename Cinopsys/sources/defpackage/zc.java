package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ deb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc(deb debVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = debVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((zc) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((zc) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                zc zcVar = new zc(this.y, ja3Var, (byte) 0);
                zcVar.x = obj;
                return zcVar;
            default:
                zc zcVar2 = new zc(this.y, ja3Var, (byte) 1);
                zcVar2.x = obj;
                return zcVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(id.e, ql2.R0(this.y, ",", null, null, new k5((byte) 25), 30));
                break;
            default:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                deb debVar = this.y;
                if (!debVar.isEmpty()) {
                    t3aVar2.e(nuc.g, ql2.R0(debVar, ",", null, null, new ysc((byte) 1), 30));
                } else {
                    t3aVar2.d(nuc.g);
                }
                break;
        }
        return woiVar;
    }
}
