package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r72 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ d82 B;
    public int C;
    public l82 v;
    public wv0 w;
    public ze x;
    public y01 y;
    public cag z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r72(d82 d82Var, la3 la3Var) {
        super(la3Var);
        this.B = d82Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        Object objB = this.B.b(null, this);
        return objB == jc3.q ? objB : new dcd(objB);
    }
}
