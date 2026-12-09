package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q8a extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ s8a w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8a(s8a s8aVar, la3 la3Var) {
        super(la3Var);
        this.w = s8aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(0L, 0L, this);
    }
}
