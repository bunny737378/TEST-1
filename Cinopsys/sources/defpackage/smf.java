package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class smf extends la3 {
    public String v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wmf y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public smf(wmf wmfVar, la3 la3Var) {
        super(la3Var);
        this.y = wmfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(this, null, false);
    }
}
