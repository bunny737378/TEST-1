package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sif extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ gjf B;
    public int C;
    public emf v;
    public x3f w;
    public whf x;
    public whf y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.B = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.p(null, false, null, this);
    }
}
