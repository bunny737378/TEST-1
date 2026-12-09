package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class frj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ mrj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frj(mrj mrjVar, la3 la3Var) {
        super(la3Var);
        this.w = mrjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, this);
    }
}
