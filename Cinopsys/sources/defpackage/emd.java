package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class emd extends la3 {
    public int A;
    public String v;
    public Object w;
    public v4a x;
    public /* synthetic */ Object y;
    public final /* synthetic */ fmd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emd(fmd fmdVar, la3 la3Var) {
        super(la3Var);
        this.z = fmdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, this);
    }
}
