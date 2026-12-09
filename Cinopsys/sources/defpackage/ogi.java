package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ogi extends ojg implements ut5 {
    public float w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qgi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogi(qgi qgiVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = qgiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ogi) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ogi ogiVar = new ogi(this.z, ja3Var);
        ogiVar.y = obj;
        return ogiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        float fH;
        hc3 hc3Var = (hc3) this.y;
        boolean z = this.x;
        byte b = 1;
        if (!z) {
            d26.N(obj);
            fH = v76.H(hc3Var.i());
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fH = this.w;
            d26.N(obj);
        }
        while (bv3.C(hc3Var)) {
            p5a p5aVar = new p5a(this.z, fH, b);
            this.y = hc3Var;
            this.w = fH;
            this.x = true;
            yb3 yb3Var = this.t;
            yb3Var.getClass();
            Object objK = rn3.B(yb3Var).K(this, p5aVar);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}
