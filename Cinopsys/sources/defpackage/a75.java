package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a75 extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qx3 y;
    public final /* synthetic */ gt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a75(qx3 qx3Var, e4a e4aVar, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = qx3Var;
        this.A = e4aVar;
        this.z = gt5Var;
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
        return ((a75) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new a75(this.y, this.A, this.z, ja3Var);
            case 1:
                return new a75(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new a75(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.A;
        gt5 gt5Var = this.z;
        qx3 qx3Var = this.y;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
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
                ba0 ba0VarW = e77.W(new z34(qx3Var, (byte) 3));
                z65 z65Var = new z65(e4aVar, gt5Var);
                this.x = true;
                return ba0VarW.a(z65Var, this) == jc3Var ? jc3Var : woiVar;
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
                ba0 ba0VarW2 = e77.W(new z34(qx3Var, (byte) 6));
                z65 z65Var2 = new z65(gt5Var, e4aVar, b2);
                this.x = true;
                return ba0VarW2.a(z65Var2, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                ba0 ba0VarW3 = e77.W(new z34(qx3Var, (byte) 14));
                z65 z65Var3 = new z65(gt5Var, e4aVar, (byte) 2);
                this.x = true;
                return ba0VarW3.a(z65Var3, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a75(qx3 qx3Var, gt5 gt5Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qx3Var;
        this.z = gt5Var;
        this.A = e4aVar;
    }
}
