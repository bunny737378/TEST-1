package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yoe extends la3 {
    public String v;
    public v4a w;
    public /* synthetic */ Object x;
    public final /* synthetic */ cpe y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoe(cpe cpeVar, la3 la3Var) {
        super(la3Var);
        this.y = cpeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(null, this);
    }
}
