package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cr2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ fr2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr2(fr2 fr2Var, la3 la3Var) {
        super(la3Var);
        this.w = fr2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, this);
    }
}
