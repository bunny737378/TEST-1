package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r1i extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ b2i w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1i(b2i b2iVar, la3 la3Var) {
        super(la3Var);
        this.w = b2iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(0, this, null, null, null);
    }
}
