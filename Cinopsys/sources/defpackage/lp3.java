package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lp3 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ boolean B;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mp3 y;
    public final /* synthetic */ m1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp3(mp3 mp3Var, m1d m1dVar, Object obj, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = mp3Var;
        this.z = m1dVar;
        this.A = obj;
        this.B = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((lp3) v((ja3) obj2, (xb5) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        lp3 lp3Var = new lp3(this.y, this.z, this.A, this.B, ja3Var);
        lp3Var.x = obj;
        return lp3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        xb5 xb5Var = (xb5) this.x;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.y.getClass();
            kp3 kp3Var = new kp3(this.z, this.y, xb5Var, this.A, this.B, null);
            this.x = null;
            this.w = true;
            Object objH = dtk.H(this, kp3Var);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
