package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j9f extends la3 {
    public String v;
    public k9f w;
    public /* synthetic */ Object x;
    public final /* synthetic */ k9f y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9f(k9f k9fVar, la3 la3Var) {
        super(la3Var);
        this.y = k9fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, this);
    }
}
