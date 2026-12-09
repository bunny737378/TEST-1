package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cbi extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ obi w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbi(obi obiVar, la3 la3Var) {
        super(la3Var);
        this.w = obiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.s(0, this, null, null, null);
    }
}
