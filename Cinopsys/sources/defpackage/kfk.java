package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class kfk extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ mfk w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfk(mfk mfkVar, la3 la3Var) {
        super(la3Var);
        this.w = mfkVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.i(this);
    }
}
