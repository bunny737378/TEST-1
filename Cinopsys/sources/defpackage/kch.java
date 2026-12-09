package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kch extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kch(boolean z, boolean z2, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = z2;
        this.z = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((kch) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new kch(this.x, this.y, this.z, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        e4a e4aVar = this.z;
        if (!z) {
            d26.N(obj);
            if (!this.x || this.y) {
                zk4 zk4Var = lch.a;
                e4aVar.setValue(Boolean.FALSE);
            } else {
                this.w = true;
                Object objP = bf3.p(2000L, this);
                jc3 jc3Var = jc3.q;
                if (objP == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        zk4 zk4Var2 = lch.a;
        e4aVar.setValue(Boolean.TRUE);
        return woi.a;
    }
}
