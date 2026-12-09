package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u7 extends la3 {
    public s6 v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w7 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(w7 w7Var, la3 la3Var) {
        super(la3Var);
        this.y = w7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.i(null, 0, this);
    }
}
