package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class apf extends la3 {
    public final /* synthetic */ lpf A;
    public int B;
    public String v;
    public mv9 w;
    public long x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public apf(lpf lpfVar, la3 la3Var) {
        super(la3Var);
        this.A = lpfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(this);
    }
}
