package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r1k extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ k2k B;
    public int C;
    public boolean v;
    public boolean w;
    public Object x;
    public chc y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1k(k2k k2kVar, la3 la3Var) {
        super(la3Var);
        this.B = k2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.B(false, false, this);
    }
}
