package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class poi extends ojg implements wt5 {
    public boolean w;
    public /* synthetic */ Throwable x;
    public /* synthetic */ long y;

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        poi poiVar = new poi(4, (ja3) obj4);
        poiVar.x = (Throwable) obj2;
        poiVar.y = jLongValue;
        return poiVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            Throwable th = this.x;
            long j = this.y;
            df8.e().d(qoi.a, "Cannot check for unfinished work", th);
            long jMin = Math.min(j * 30000, qoi.b);
            this.w = true;
            Object objP = bf3.p(jMin, this);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return Boolean.TRUE;
    }
}
