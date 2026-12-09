package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fsj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ etj y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fsj(etj etjVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = etjVar;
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
        return ((fsj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        etj etjVar = this.y;
        switch (b) {
            case 0:
                return new fsj(etjVar, ja3Var, (byte) 0);
            default:
                return new fsj(etjVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        etj etjVar = this.y;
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
                ob8 ob8Var = etjVar.m;
                this.x = true;
                vh9 vh9Var = wh9.Companion;
                Object objM0 = leg.M0(this, new cb8(ob8Var, null, (byte) 0), ob8Var.a, false, true);
                return objM0 == jc3Var ? jc3Var : objM0;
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
                ob8 ob8Var2 = etjVar.m;
                this.x = true;
                vh9 vh9Var2 = wh9.Companion;
                Object objM1 = leg.M0(this, new cb8(ob8Var2, null, (byte) 1), ob8Var2.a, false, true);
                return objM1 == jc3Var ? jc3Var : objM1;
        }
    }
}
