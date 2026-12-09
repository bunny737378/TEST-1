package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aef extends la3 {
    public String v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ qef y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.y = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.n(this, null, false);
    }
}
