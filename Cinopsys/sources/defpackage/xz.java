package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xz extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xz(Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                ((xz) t(ja3Var)).x(woiVar);
                return woiVar;
            case 1:
                return ((xz) t(ja3Var)).x(woiVar);
            case 2:
                ((xz) t(ja3Var)).x(woiVar);
                return woiVar;
            default:
                return ((xz) t(ja3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.x;
        switch (b) {
            case 0:
                return new xz((yz) obj, ja3Var, (byte) 0);
            case 1:
                return new xz((Integer) obj, ja3Var, (byte) 1);
            case 2:
                return new xz((w0h) obj, ja3Var, (byte) 2);
            default:
                return new xz((String) obj, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                ((yz) obj2).c();
                return woiVar;
            case 1:
                d26.N(obj);
                return (Integer) obj2;
            case 2:
                d26.N(obj);
                ((w0h) obj2).M.t.setValue(Boolean.FALSE);
                return woiVar;
            default:
                d26.N(obj);
                return bn1.P((String) obj2);
        }
    }
}
