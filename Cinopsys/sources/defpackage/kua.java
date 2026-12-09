package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kua extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ mua B;
    public int C;
    public String v;
    public ojg w;
    public byte x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kua(mua muaVar, la3 la3Var) {
        super(la3Var);
        this.B = muaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.d(null, null, this);
    }
}
