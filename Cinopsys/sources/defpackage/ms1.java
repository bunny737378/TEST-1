package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ms1 extends la3 {
    public int v;
    public ps1 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ps1 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(ps1 ps1Var, la3 la3Var) {
        super(la3Var);
        this.y = ps1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(0, this);
    }
}
