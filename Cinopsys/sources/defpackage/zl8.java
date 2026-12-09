package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zl8 extends ojg implements gt5 {
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl8(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                ((zl8) t(ja3Var)).x(woiVar);
                break;
            case 1:
                ((zl8) t(ja3Var)).x(woiVar);
                break;
            default:
                ((zl8) t(ja3Var)).x(woiVar);
                break;
        }
        return null;
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new zl8(1, ja3Var, (byte) 0);
            case 1:
                return new zl8(1, ja3Var, (byte) 1);
            default:
                return new zl8(1, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                d26.N(obj);
                break;
            case 1:
                d26.N(obj);
                break;
            default:
                d26.N(obj);
                break;
        }
        return null;
    }
}
