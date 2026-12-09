package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fo2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ go2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo2(go2 go2Var, ja3 ja3Var) {
        super(ja3Var);
        this.w = go2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.m(null, this);
    }
}
