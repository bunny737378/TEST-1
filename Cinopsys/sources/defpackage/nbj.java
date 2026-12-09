package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nbj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ubj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbj(ubj ubjVar, la3 la3Var) {
        super(la3Var);
        this.w = ubjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objE = this.w.e(null, null, this);
        return objE == jc3.q ? objE : new dcd(objE);
    }
}
