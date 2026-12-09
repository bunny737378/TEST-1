package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zae extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ bbe w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zae(bbe bbeVar, la3 la3Var) {
        super(la3Var);
        this.w = bbeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(null, this);
    }
}
