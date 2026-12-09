package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e0k extends la3 {
    public long v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ k0k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0k(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.y = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objQ = this.y.q(0L, this, null);
        return objQ == jc3.q ? objQ : new dcd(objQ);
    }
}
