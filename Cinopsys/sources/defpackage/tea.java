package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tea extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ kfa B;
    public int C;
    public String v;
    public cea w;
    public int x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tea(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.B = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.k(null, 0, false, false, this);
    }
}
