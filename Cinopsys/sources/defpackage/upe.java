package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class upe extends la3 {
    public String v;
    public tpe w;
    public /* synthetic */ Object x;
    public final /* synthetic */ vpe y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public upe(vpe vpeVar, ja3 ja3Var) {
        super(ja3Var);
        this.y = vpeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(null, null, this);
    }
}
