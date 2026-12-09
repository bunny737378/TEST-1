package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ce1 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ngd B;
    public int C;
    public ngd v;
    public bjd w;
    public Object x;
    public int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce1(ngd ngdVar, la3 la3Var) {
        super(la3Var);
        this.B = ngdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return ngd.l(this.B, null, 0, 0, this);
    }
}
