package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ldd extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ odd w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldd(odd oddVar, la3 la3Var) {
        super(la3Var);
        this.w = oddVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(null, this);
    }
}
