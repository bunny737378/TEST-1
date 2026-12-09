package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kk3 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ long C;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qk3 y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk3(byte b, int i, long j, ja3 ja3Var, qk3 qk3Var, wh9 wh9Var, String str) {
        super(1, ja3Var);
        this.w = b;
        this.y = qk3Var;
        this.z = wh9Var;
        this.A = i;
        this.B = str;
        this.C = j;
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
        return ((kk3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new kk3((byte) 0, this.A, this.C, ja3Var, this.y, this.z, this.B);
            case 1:
                return new kk3((byte) 1, this.A, this.C, ja3Var, this.y, this.z, this.B);
            case 2:
                return new kk3((byte) 2, this.A, this.C, ja3Var, this.y, this.z, this.B);
            default:
                return new kk3((byte) 3, this.A, this.C, ja3Var, this.y, this.z, this.B);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = true;
                qk3 qk3Var = this.y;
                qk3Var.getClass();
                return jk3.e(qk3Var, this.z, this.A, this.B, this.C, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = true;
                qk3 qk3Var2 = this.y;
                qk3Var2.getClass();
                return jk3.f(qk3Var2, this.z, this.A, this.B, this.C, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = true;
                qk3 qk3Var3 = this.y;
                qk3Var3.getClass();
                return jk3.c(qk3Var3, this.z, this.A, this.B, this.C, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.x = true;
                qk3 qk3Var4 = this.y;
                qk3Var4.getClass();
                return jk3.d(qk3Var4, this.z, this.A, this.B, this.C, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
