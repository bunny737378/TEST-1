package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kva extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ uva B;
    public int C;
    public boolean v;
    public ojg w;
    public o1d x;
    public Object y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kva(uva uvaVar, la3 la3Var) {
        super(la3Var);
        this.B = uvaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(false, null, this);
    }
}
