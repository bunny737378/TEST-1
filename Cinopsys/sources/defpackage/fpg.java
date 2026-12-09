package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fpg extends la3 {
    public /* synthetic */ Object v;
    public int w;
    public final /* synthetic */ cpg x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpg(cpg cpgVar, ja3 ja3Var) {
        super(ja3Var);
        this.x = cpgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.w |= Integer.MIN_VALUE;
        return this.x.m(null, this);
    }
}
