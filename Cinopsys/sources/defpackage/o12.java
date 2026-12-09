package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o12 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ck5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o12(boolean z, ck5 ck5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = z;
        this.y = ck5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 1:
                return ((o12) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 3:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 4:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 5:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 6:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 7:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            default:
                ((o12) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new o12(this.x, this.y, ja3Var, (byte) 0);
            case 1:
                return new o12(this.y, ja3Var);
            case 2:
                return new o12(this.x, this.y, ja3Var, (byte) 2);
            case 3:
                return new o12(this.x, this.y, ja3Var, (byte) 3);
            case 4:
                return new o12(this.x, this.y, ja3Var, (byte) 4);
            case 5:
                return new o12(this.x, this.y, ja3Var, (byte) 5);
            case 6:
                return new o12(this.x, this.y, ja3Var, (byte) 6);
            case 7:
                return new o12(this.x, this.y, ja3Var, (byte) 7);
            default:
                return new o12(this.x, this.y, ja3Var, (byte) 8);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ck5 ck5Var = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 1:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    if (ck5Var == null) {
                        return woiVar;
                    }
                    this.x = true;
                    Object objP = bf3.p(300L, this);
                    jc3 jc3Var = jc3.q;
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ck5.b(ck5Var);
                return woiVar;
            case 2:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 3:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 4:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 5:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 6:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            case 7:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
            default:
                d26.N(obj);
                if (this.x) {
                    ck5.b(ck5Var);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o12(ck5 ck5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = ck5Var;
    }
}
