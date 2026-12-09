package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dci extends la3 {
    public long v;
    public uxh w;
    public /* synthetic */ Object x;
    public final /* synthetic */ sci y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dci(sci sciVar, la3 la3Var) {
        super(la3Var);
        this.y = sciVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objH = this.y.h(0L, this);
        return objH == jc3.q ? objH : new dcd(objH);
    }
}
