package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gci extends la3 {
    public String v;
    public rl5 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ sci y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gci(sci sciVar, la3 la3Var) {
        super(la3Var);
        this.y = sciVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objG = this.y.g(null, this);
        return objG == jc3.q ? objG : new dcd(objG);
    }
}
