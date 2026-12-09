package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u8d extends ojg implements ut5 {
    public final /* synthetic */ bk7 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ z8d y;
    public final /* synthetic */ bk7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u8d(z8d z8dVar, bk7 bk7Var, bk7 bk7Var2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z8dVar;
        this.z = bk7Var;
        this.A = bk7Var2;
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
        return ((u8d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new u8d(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new u8d(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bk7 bk7Var = this.A;
        bk7 bk7Var2 = this.z;
        z8d z8dVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return z8dVar.f(bk7Var2, bk7Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return z8dVar.f(bk7Var2, bk7Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
