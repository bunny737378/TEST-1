package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class peg extends la3 {
    public int v;
    public r92 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ r92 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public peg(r92 r92Var, la3 la3Var) {
        super(la3Var);
        this.y = r92Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(0, this);
    }
}
