package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n6i extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ f7i x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n6i(f7i f7iVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = f7iVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((n6i) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        f7i f7iVar = this.x;
        switch (b) {
            case 0:
                return new n6i(f7iVar, ja3Var, (byte) 0);
            case 1:
                return new n6i(f7iVar, ja3Var, (byte) 1);
            case 2:
                return new n6i(f7iVar, ja3Var, (byte) 2);
            default:
                return new n6i(f7iVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        dlc dlcVar = dlc.t;
        dlc dlcVar2 = dlc.q;
        f7i f7iVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                q0b q0bVar = f7iVar.r;
                return q0bVar.c.a(dlcVar, q0bVar.d, 172800000L);
            case 1:
                d26.N(obj);
                q0b q0bVar2 = f7iVar.r;
                return q0bVar2.c.a(dlcVar2, q0bVar2.d, 172800000L);
            case 2:
                d26.N(obj);
                q0b q0bVar3 = f7iVar.r;
                return q0bVar3.c.a(dlcVar, q0bVar3.d, 172800000L);
            default:
                d26.N(obj);
                q0b q0bVar4 = f7iVar.r;
                return q0bVar4.c.a(dlcVar2, q0bVar4.d, 172800000L);
        }
    }
}
