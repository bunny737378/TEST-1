package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kqd extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ lqd w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqd(lqd lqdVar, la3 la3Var) {
        super(la3Var);
        this.w = lqdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(0, null, this);
    }
}
