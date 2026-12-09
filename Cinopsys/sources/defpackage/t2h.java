package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t2h extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ z2h x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t2h(z2h z2hVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = z2hVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                ((t2h) t(ja3Var)).x(woiVar);
                break;
            case 1:
                ((t2h) t(ja3Var)).x(woiVar);
                break;
            case 2:
                ((t2h) t(ja3Var)).x(woiVar);
                break;
            default:
                ((t2h) t(ja3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        z2h z2hVar = this.x;
        switch (b) {
            case 0:
                return new t2h(z2hVar, ja3Var, (byte) 0);
            case 1:
                return new t2h(z2hVar, ja3Var, (byte) 1);
            case 2:
                return new t2h(z2hVar, ja3Var, (byte) 2);
            default:
                return new t2h(z2hVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        z2h z2hVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                z2hVar.A = false;
                break;
            case 1:
                d26.N(obj);
                z2hVar.c();
                break;
            case 2:
                d26.N(obj);
                z2hVar.a(z2hVar.A);
                break;
            default:
                d26.N(obj);
                z2hVar.o();
                break;
        }
        return woiVar;
    }
}
