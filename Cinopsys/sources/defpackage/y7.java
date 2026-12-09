package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y7 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ t8 x;
    public final /* synthetic */ boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7(t8 t8Var, boolean z, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = t8Var;
        this.y = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((y7) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new y7(this.x, this.y, ja3Var, (byte) 0);
            default:
                return new y7(this.x, this.y, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        boolean z = this.y;
        t8 t8Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                x7 x7Var = t8.h;
                t8Var.getClass();
                return new Integer(z ? 1 : 0);
            default:
                d26.N(obj);
                x7 x7Var2 = t8.h;
                t8Var.getClass();
                return new Integer(z ? 1 : 0);
        }
    }
}
