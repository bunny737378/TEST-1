package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bo extends ojg implements gt5 {
    public final /* synthetic */ id5 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ go y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo(go goVar, float f, id5 id5Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = goVar;
        this.z = f;
        this.A = id5Var;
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
        return ((bo) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new bo(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new bo(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        float f = this.z;
        go goVar = this.y;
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
                yz yzVar = goVar.C;
                Float f2 = new Float(f);
                this.x = true;
                Object objA = yz.a(yzVar, f2, this.A, null, null, this, 12);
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
                yz yzVar2 = goVar.C;
                Float f3 = new Float(f);
                this.x = true;
                Object objA2 = yz.a(yzVar2, f3, this.A, null, null, this, 12);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
