package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xzj extends la3 {
    public final /* synthetic */ k0k A;
    public int B;
    public String v;
    public rl5 w;
    public rl5 x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xzj(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.A = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        Object objG = this.A.g(null, this);
        return objG == jc3.q ? objG : new dcd(objG);
    }
}
