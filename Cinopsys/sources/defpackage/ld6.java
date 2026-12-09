package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ld6 extends la3 {
    public String v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ vd6 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld6(vd6 vd6Var, la3 la3Var) {
        super(la3Var);
        this.y = vd6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.k(null, this);
    }
}
