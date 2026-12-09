package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qj6 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ yj2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj6(boolean z, yj2 yj2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = yj2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((qj6) v(ja3Var, hc3Var)).x(woiVar);
            default:
                ((qj6) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new qj6(this.y, ja3Var);
            default:
                return new qj6(this.x, this.y, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        yj2 yj2Var = this.y;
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
                l1d l1dVar = new l1d();
                float fH = yj2Var.b.h();
                l1dVar.q = fH;
                x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
                kj4 kj4Var = new kj4(yj2Var, l1dVar, (byte) 7);
                this.x = true;
                Object objR = v76.r(fH, 0.0f, x3gVarE0, kj4Var, this, 4);
                jc3 jc3Var = jc3.q;
                return objR == jc3Var ? jc3Var : woiVar;
            default:
                d26.N(obj);
                if (!this.x) {
                    yj2Var.f(0.0f);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj6(yj2 yj2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = yj2Var;
    }
}
