package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bej extends la3 {
    public String v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ oej y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bej(oej oejVar, la3 la3Var) {
        super(la3Var);
        this.y = oejVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.r(null, null, 0, null, this);
    }
}
