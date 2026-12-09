package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gpe extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ipe B;
    public int C;
    public float v;
    public float w;
    public long x;
    public long y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gpe(ipe ipeVar, la3 la3Var) {
        super(la3Var);
        this.B = ipeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.d(this);
    }
}
