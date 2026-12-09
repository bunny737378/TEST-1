package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qw8 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ rw8 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw8(rw8 rw8Var, la3 la3Var) {
        super(la3Var);
        this.w = rw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this, null, null);
    }
}
