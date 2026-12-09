package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xdk extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ zdk w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdk(zdk zdkVar, ja3 ja3Var) {
        super(ja3Var);
        this.w = zdkVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this);
    }
}
