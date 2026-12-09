package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j01 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ k01 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j01(k01 k01Var, la3 la3Var) {
        super(la3Var);
        this.w = k01Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(false, this);
    }
}
