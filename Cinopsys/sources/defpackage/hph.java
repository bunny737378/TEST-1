package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hph extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ jph w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hph(jph jphVar, ja3 ja3Var) {
        super(ja3Var);
        this.w = jphVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.h(this);
    }
}
