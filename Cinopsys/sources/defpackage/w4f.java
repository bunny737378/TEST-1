package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w4f extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ a5f B;
    public int C;
    public String v;
    public vqf w;
    public byte x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4f(a5f a5fVar, la3 la3Var) {
        super(la3Var);
        this.B = a5fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.f(null, this);
    }
}
