package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g6i extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g6i(byte b, int i, ja3 ja3Var, f7i f7iVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = i;
        this.z = f7iVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((g6i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        f7i f7iVar = this.z;
        int i = this.y;
        switch (b) {
            case 0:
                return new g6i((byte) 0, i, ja3Var, f7iVar);
            default:
                return new g6i((byte) 1, i, ja3Var, f7iVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        f7i f7iVar = this.z;
        int i = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f6i f6iVar = new f6i(f7iVar, null, (byte) 0);
                this.x = true;
                Object objA = ayc.A(i, f6iVar, this);
                return objA == jc3Var ? jc3Var : objA;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f6i f6iVar2 = new f6i(f7iVar, null, (byte) 1);
                this.x = true;
                Object objA2 = ayc.A(i, f6iVar2, this);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
