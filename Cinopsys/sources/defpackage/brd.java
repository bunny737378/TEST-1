package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class brd extends ojg implements gt5 {
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brd() {
        super(1, null);
        this.w = (byte) 1;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                ((brd) t(ja3Var)).x(woiVar);
                return woiVar;
            case 1:
                ((brd) t(ja3Var)).x(woiVar);
                return woiVar;
            default:
                ((brd) t(ja3Var)).x(woiVar);
                return mp4.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new brd(1, ja3Var, (byte) 0);
            case 1:
                return new brd(1, ja3Var, (byte) 1);
            default:
                return new brd(1, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                d26.N(obj);
                return woiVar;
            case 1:
                d26.N(obj);
                return woiVar;
            default:
                d26.N(obj);
                return mp4.q;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ brd(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
