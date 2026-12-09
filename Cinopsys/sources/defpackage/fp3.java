package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fp3 extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ mp3 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ ut5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp3(mp3 mp3Var, mfc mfcVar, boolean z, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = mp3Var;
        this.y = z;
        this.z = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((fp3) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new fp3(this.x, null, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        ep3 ep3Var = new ep3(this.y, this.x, this.z, null);
        this.w = true;
        Object objH = dtk.H(this, ep3Var);
        jc3 jc3Var = jc3.q;
        return objH == jc3Var ? jc3Var : objH;
    }
}
