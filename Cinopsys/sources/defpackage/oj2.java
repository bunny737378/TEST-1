package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oj2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ rj2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj2(rj2 rj2Var, la3 la3Var) {
        super(la3Var);
        this.w = rj2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(this, null, false);
    }
}
