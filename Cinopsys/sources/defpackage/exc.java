package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class exc extends la3 {
    public wh9 v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lxc y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.y = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.v(this, null, null);
    }
}
