package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u3k extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ b4k w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3k(b4k b4kVar, la3 la3Var) {
        super(la3Var);
        this.w = b4kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(null, this);
    }
}
