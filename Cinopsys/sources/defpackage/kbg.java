package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kbg extends la3 {
    public final /* synthetic */ nbg A;
    public int B;
    public int v;
    public String w;
    public Integer x;
    public Integer y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbg(nbg nbgVar, la3 la3Var) {
        super(la3Var);
        this.A = nbgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.e(0, this);
    }
}
