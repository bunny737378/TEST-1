package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jyj extends la3 {
    public long v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lyj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jyj(lyj lyjVar, la3 la3Var) {
        super(la3Var);
        this.y = lyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objD = this.y.d(null, this);
        return objD == jc3.q ? objD : new dcd(objD);
    }
}
