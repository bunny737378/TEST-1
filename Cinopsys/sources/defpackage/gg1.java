package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gg1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gg1(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((gg1) v((ja3) obj2, (String) obj)).x(woiVar);
                return null;
            default:
                ((gg1) v((ja3) obj2, (sg5) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new gg1(2, ja3Var, (byte) 0);
            default:
                return new gg1(2, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                d26.N(obj);
                return null;
            default:
                d26.N(obj);
                return woi.a;
        }
    }
}
