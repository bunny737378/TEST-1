package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class afa extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kfa y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ afa(kfa kfaVar, String str, int i, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = kfaVar;
        this.z = str;
        this.A = i;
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
        return ((afa) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new afa(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new afa(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.A;
        String str = this.z;
        kfa kfaVar = this.y;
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
                q0e q0eVar = (q0e) kfaVar.o.getValue();
                this.x = true;
                Object objD = q0eVar.d(i, this, str);
                return objD == jc3Var ? jc3Var : objD;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                rud rudVar = kfaVar.e;
                this.x = true;
                obj = rudVar.h(i, this, str);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                xzd xzdVar = (xzd) obj;
                if (xzdVar != null) {
                    return xzdVar.e;
                }
                return null;
        }
    }
}
