package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d38 extends la3 {
    public String v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ g38 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d38(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.y = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objR = this.y.r(null, this);
        return objR == jc3.q ? objR : new dcd(objR);
    }
}
