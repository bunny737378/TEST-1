package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cig extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ bjg w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cig(bjg bjgVar, ja3 ja3Var) {
        super(ja3Var);
        this.w = bjgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this);
    }
}
