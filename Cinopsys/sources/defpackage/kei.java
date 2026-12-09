package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kei extends la3 {
    public int A;
    public String v;
    public String w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ lei z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kei(lei leiVar, la3 la3Var) {
        super(la3Var);
        this.z = leiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(null, null, null, this);
    }
}
