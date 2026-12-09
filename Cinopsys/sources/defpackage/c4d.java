package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c4d extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ h4d w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4d(h4d h4dVar, la3 la3Var) {
        super(la3Var);
        this.w = h4dVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.g(this);
    }
}
