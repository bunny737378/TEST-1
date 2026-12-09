package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gh2 extends la3 {
    public String v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ih2 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh2(ih2 ih2Var, la3 la3Var) {
        super(la3Var);
        this.y = ih2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, this);
    }
}
