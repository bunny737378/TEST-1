package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aof extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ cof w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aof(cof cofVar, la3 la3Var) {
        super(la3Var);
        this.w = cofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(null, null, this);
    }
}
