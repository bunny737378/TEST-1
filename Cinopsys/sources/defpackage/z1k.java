package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z1k extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ k2k w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1k(k2k k2kVar, la3 la3Var) {
        super(la3Var);
        this.w = k2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.G(this, null, false);
    }
}
