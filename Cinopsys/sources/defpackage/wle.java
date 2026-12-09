package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wle extends ojg implements gt5 {
    public final /* synthetic */ kb0 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cme y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wle(cme cmeVar, String str, kb0 kb0Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = cmeVar;
        this.z = str;
        this.A = kb0Var;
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
        return ((wle) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new wle(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new wle(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        kb0 kb0Var = this.A;
        String str = this.z;
        cme cmeVar = this.y;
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
                zmh zmhVar = cmeVar.i;
                String str2 = kb0Var.u;
                this.x = true;
                Object objN = zmh.n(zmhVar, str, str2, this, 2);
                return objN == jc3Var ? jc3Var : objN;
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
                zmh zmhVar2 = cmeVar.i;
                String str3 = kb0Var.u;
                this.x = true;
                Object objP = zmh.p(zmhVar2, str, str3, this, 2);
                return objP == jc3Var ? jc3Var : objP;
        }
    }
}
