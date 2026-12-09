package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class abi extends la3 {
    public Integer v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ obi y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abi(obi obiVar, la3 la3Var) {
        super(la3Var);
        this.y = obiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.q(0, this, null, null);
    }
}
