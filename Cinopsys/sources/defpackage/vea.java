package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vea extends la3 {
    public int A;
    public String v;
    public int w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ kfa z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vea(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.z = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.n(0, 0, this, null);
    }
}
