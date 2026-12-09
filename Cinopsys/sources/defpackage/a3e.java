package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a3e extends la3 {
    public int v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ z3e y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3e(z3e z3eVar, la3 la3Var) {
        super(la3Var);
        this.y = z3eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.l(0, this);
    }
}
