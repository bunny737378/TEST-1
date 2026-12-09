package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k0e extends la3 {
    public String v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ q0e y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0e(q0e q0eVar, la3 la3Var) {
        super(la3Var);
        this.y = q0eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(this, null, false);
    }
}
