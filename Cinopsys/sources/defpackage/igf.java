package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class igf extends ojg implements gt5 {
    public final /* synthetic */ lff A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kgf y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ igf(kgf kgfVar, String str, lff lffVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = kgfVar;
        this.z = str;
        this.A = lffVar;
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
        return ((igf) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new igf(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new igf(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        lff lffVar = this.A;
        String str = this.z;
        kgf kgfVar = this.y;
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
                mv9 mv9Var = kgfVar.e;
                long jE = kgf.e(str, lffVar);
                this.x = true;
                return mv9Var.F(str, jE, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                ate ateVar = kgfVar.d;
                long jE2 = kgf.e(str, lffVar);
                this.x = true;
                return ateVar.Q(jE2, this, str) == jc3Var ? jc3Var : woiVar;
        }
    }
}
