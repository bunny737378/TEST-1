package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e3g extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ i3g w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3g(i3g i3gVar, la3 la3Var) {
        super(la3Var);
        this.w = i3gVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(false, this);
    }
}
