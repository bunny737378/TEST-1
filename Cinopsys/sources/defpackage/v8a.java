package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v8a extends la3 {
    public long v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w8a y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8a(w8a w8aVar, la3 la3Var) {
        super(la3Var);
        this.y = w8aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.P0(0L, this);
    }
}
