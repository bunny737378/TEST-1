package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c54 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ ea8 B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o54 y;
    public final /* synthetic */ y9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c54(o54 o54Var, y9h y9hVar, int i, ea8 ea8Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = o54Var;
        this.z = y9hVar;
        this.A = i;
        this.B = ea8Var;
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
        return ((c54) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new c54(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new c54(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new c54(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        o54 o54Var = this.y;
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
                w44 w44Var = o54Var.c;
                this.x = true;
                Object objC = w44Var.c(this.z, this.A, this.B, zd9.q, this);
                return objC == jc3Var ? jc3Var : objC;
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
                w44 w44Var2 = o54Var.c;
                this.x = true;
                Object objC2 = w44Var2.c(this.z, this.A, this.B, zd9.t, this);
                return objC2 == jc3Var ? jc3Var : objC2;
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
                w44 w44Var3 = o54Var.c;
                this.x = true;
                Object objC3 = w44Var3.c(this.z, this.A, this.B, zd9.u, this);
                return objC3 == jc3Var ? jc3Var : objC3;
        }
    }
}
