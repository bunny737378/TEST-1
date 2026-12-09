package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gp8 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ hp8 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp8(hp8 hp8Var, la3 la3Var) {
        super(la3Var);
        this.w = hp8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this);
    }
}
