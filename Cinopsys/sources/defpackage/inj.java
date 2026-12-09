package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class inj extends la3 {
    public String v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ rnj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public inj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.y = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.i(0L, this, null);
    }
}
