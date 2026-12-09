package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hof extends la3 {
    public j1d v;
    public ijf w;
    public /* synthetic */ Object x;
    public final /* synthetic */ rof y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.y = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.j(this);
    }
}
