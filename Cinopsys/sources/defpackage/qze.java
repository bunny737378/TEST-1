package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qze extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ l0f w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qze(l0f l0fVar, la3 la3Var) {
        super(la3Var);
        this.w = l0fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.j(false, this);
    }
}
