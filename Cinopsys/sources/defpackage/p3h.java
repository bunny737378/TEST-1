package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p3h extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ s3h w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3h(s3h s3hVar, ja3 ja3Var) {
        super(ja3Var);
        this.w = s3hVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.w(null, false, this);
    }
}
