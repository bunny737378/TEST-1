package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dph extends la3 {
    public String v;
    public v4a w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jph y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dph(jph jphVar, ja3 ja3Var) {
        super(ja3Var);
        this.y = jphVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, this);
    }
}
