package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vgh extends la3 {
    public int v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jhh y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgh(jhh jhhVar, la3 la3Var) {
        super(la3Var);
        this.y = jhhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(0, this, null);
    }
}
