package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z5i extends la3 {
    public int A;
    public int B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ f7i E;
    public int F;
    public String v;
    public ojg w;
    public gt5 x;
    public ut5 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5i(f7i f7iVar, la3 la3Var) {
        super(la3Var);
        this.E = f7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.f(null, null, null, null, this);
    }
}
