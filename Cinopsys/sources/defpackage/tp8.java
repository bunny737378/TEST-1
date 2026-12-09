package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tp8 extends la3 {
    public String v;
    public wp8 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wp8 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp8(wp8 wp8Var, la3 la3Var) {
        super(la3Var);
        this.y = wp8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.l(null, this);
    }
}
