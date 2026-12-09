package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c0k extends la3 {
    public String v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ k0k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0k(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.y = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        Object objA = this.y.a(null, this);
        return objA == jc3.q ? objA : new dcd(objA);
    }
}
