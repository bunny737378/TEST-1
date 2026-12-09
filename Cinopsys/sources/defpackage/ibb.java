package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ibb extends la3 {
    public int A;
    public jbb v;
    public jgb w;
    public jgb x;
    public /* synthetic */ Object y;
    public final /* synthetic */ jbb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibb(jbb jbbVar, la3 la3Var) {
        super(la3Var);
        this.z = jbbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return jbb.b(this.z, null, this);
    }
}
