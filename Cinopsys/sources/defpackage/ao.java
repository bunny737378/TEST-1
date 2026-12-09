package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ao extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ go w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(go goVar, la3 la3Var) {
        super(la3Var);
        this.w = goVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.h(null, this);
    }
}
