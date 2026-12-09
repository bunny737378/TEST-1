package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y88 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ d98 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y88(d98 d98Var, la3 la3Var) {
        super(la3Var);
        this.w = d98Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objH = this.w.h(null, this);
        return objH == jc3.q ? objH : new dcd(objH);
    }
}
