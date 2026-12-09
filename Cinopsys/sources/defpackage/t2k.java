package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t2k extends la3 {
    public String v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ v2k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2k(v2k v2kVar, la3 la3Var) {
        super(la3Var);
        this.y = v2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(0L, this, null);
    }
}
