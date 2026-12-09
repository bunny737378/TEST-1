package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ l0a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pz9(l0a l0aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = l0aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((pz9) v((ja3) obj2, (tdb) obj)).x(woiVar);
                break;
            case 1:
                ((pz9) v((ja3) obj2, (deb) obj)).x(woiVar);
                break;
            default:
                ((pz9) v((ja3) obj2, (deb) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.x;
        switch (b) {
            case 0:
                return new pz9(l0aVar, ja3Var, (byte) 0);
            case 1:
                return new pz9(l0aVar, ja3Var, (byte) 1);
            default:
                return new pz9(l0aVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        l0a l0aVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                l0aVar.V();
                break;
            case 1:
                d26.N(obj);
                l0aVar.V();
                break;
            default:
                d26.N(obj);
                l0aVar.V();
                break;
        }
        return woiVar;
    }
}
