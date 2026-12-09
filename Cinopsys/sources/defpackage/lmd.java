package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lmd extends la3 {
    public int A;
    public String v;
    public String w;
    public omd x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mmd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lmd(mmd mmdVar, la3 la3Var) {
        super(la3Var);
        this.z = mmdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.d(null, null, null, this);
    }
}
