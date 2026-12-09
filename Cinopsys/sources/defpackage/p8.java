package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p8 extends la3 {
    public x7 v;
    public t8 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ t8 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(t8 t8Var, la3 la3Var) {
        super(la3Var);
        this.y = t8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, 0, this);
    }
}
