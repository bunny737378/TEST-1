package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z3d extends la3 {
    public l4d v;
    public g4d w;
    public /* synthetic */ Object x;
    public final /* synthetic */ g4d y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3d(g4d g4dVar, la3 la3Var) {
        super(la3Var);
        this.y = g4dVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, this);
    }
}
