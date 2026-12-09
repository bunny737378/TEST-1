package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t1k extends la3 {
    public boolean v;
    public k2k w;
    public /* synthetic */ Object x;
    public final /* synthetic */ k2k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1k(k2k k2kVar, la3 la3Var) {
        super(la3Var);
        this.y = k2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(false, this);
    }
}
