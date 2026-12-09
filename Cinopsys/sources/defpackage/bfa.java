package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bfa extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bfa(Object obj, int i, int i2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = obj;
        this.y = i;
        this.z = i2;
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
        }
        return ((bfa) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        switch (b) {
            case 0:
                return new bfa((kfa) obj, this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new bfa((lxc) obj, this.y, this.z, ja3Var, (byte) 1);
            default:
                return new bfa((b4k) obj, this.y, this.z, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.z;
        int i2 = this.y;
        Object obj2 = this.A;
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
                q0e q0eVar = (q0e) ((kfa) obj2).o.getValue();
                this.x = true;
                Object objG = q0eVar.g(i2, i, this);
                return objG == jc3Var ? jc3Var : objG;
            case 1:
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
                q0e q0eVar2 = (q0e) ((lxc) obj2).r.getValue();
                this.x = true;
                Object objG2 = q0eVar2.g(i2, i, this);
                return objG2 == jc3Var ? jc3Var : objG2;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                b4k b4kVar = (b4k) obj2;
                zmh zmhVar = b4kVar.b;
                hhi hhiVar = b4kVar.c;
                String strK = hhiVar.i() ? hhiVar.k() : null;
                this.x = true;
                Object objI = zmhVar.i(i2, i, this, strK);
                return objI == jc3Var ? jc3Var : objI;
        }
    }
}
