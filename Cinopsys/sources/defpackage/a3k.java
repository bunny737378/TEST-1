package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a3k extends la3 {
    public String v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ b3k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3k(b3k b3kVar, la3 la3Var) {
        super(la3Var);
        this.y = b3kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.r(null, null, null, null, null, this);
    }
}
