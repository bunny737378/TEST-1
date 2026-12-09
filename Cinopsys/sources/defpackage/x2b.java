package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x2b extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ y2b w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2b(y2b y2bVar, la3 la3Var) {
        super(la3Var);
        this.w = y2bVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, 0.0f, this);
    }
}
