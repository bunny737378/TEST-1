package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u8a extends la3 {
    public int A;
    public long v;
    public long w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ w8a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8a(w8a w8aVar, la3 la3Var) {
        super(la3Var);
        this.z = w8aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.O(0L, 0L, this);
    }
}
