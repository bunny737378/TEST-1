package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k54 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ xs9 B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o54 y;
    public final /* synthetic */ y9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k54(o54 o54Var, y9h y9hVar, int i, xs9 xs9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = o54Var;
        this.z = y9hVar;
        this.A = i;
        this.B = xs9Var;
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
            case 1:
                break;
        }
        return ((k54) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new k54(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new k54(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new k54(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        xs9 xs9Var = this.B;
        int i = this.A;
        y9h y9hVar = this.z;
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
                Object objI = w44.i(w44Var, y9hVar, i, xs9Var, this);
                return objI == jc3Var ? jc3Var : objI;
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
                Object objJ = w44.j(w44Var2, y9hVar, i, xs9Var, this);
                return objJ == jc3Var ? jc3Var : objJ;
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
                Object objK = w44.k(w44Var3, y9hVar, i, xs9Var, this);
                return objK == jc3Var ? jc3Var : objK;
        }
    }
}
