package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u7i extends la3 {
    public String v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ x7i y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7i(x7i x7iVar, la3 la3Var) {
        super(la3Var);
        this.y = x7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objD = this.y.d(null, this);
        return objD == jc3.q ? objD : new dcd(objD);
    }
}
