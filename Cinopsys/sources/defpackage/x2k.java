package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x2k extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ z2k B;
    public int C;
    public String v;
    public Object w;
    public v4a x;
    public boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2k(z2k z2kVar, la3 la3Var) {
        super(la3Var);
        this.B = z2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.b(this, null, false);
    }
}
