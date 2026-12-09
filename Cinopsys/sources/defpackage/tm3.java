package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tm3 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ gt5 B;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public final /* synthetic */ ugd y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm3(ja3 ja3Var, ugd ugdVar, boolean z, boolean z2, gt5 gt5Var) {
        super(2, ja3Var);
        this.y = ugdVar;
        this.z = z;
        this.A = z2;
        this.B = gt5Var;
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
        return ((tm3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new tm3(this.y, this.z, this.A, this.B, ja3Var);
            default:
                return new tm3(ja3Var, this.y, this.z, this.A, this.B);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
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
                boolean z2 = this.A;
                boolean z3 = this.z;
                ugd ugdVar = this.y;
                sm3 sm3Var = new sm3(z2, z3, ugdVar, null, this.B, (byte) 0);
                this.x = true;
                Object objQ = ugdVar.q(z3, sm3Var, this);
                return objQ == jc3Var ? jc3Var : objQ;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean z5 = this.A;
                boolean z6 = this.z;
                ugd ugdVar2 = this.y;
                sm3 sm3Var2 = new sm3(z5, z6, ugdVar2, null, this.B, (byte) 1);
                this.x = true;
                Object objQ2 = ugdVar2.q(z6, sm3Var2, this);
                return objQ2 == jc3Var ? jc3Var : objQ2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm3(ugd ugdVar, boolean z, boolean z2, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = ugdVar;
        this.z = z;
        this.A = z2;
        this.B = gt5Var;
    }
}
