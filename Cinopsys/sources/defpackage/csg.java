package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class csg extends la3 {
    public /* synthetic */ Object v;
    public int w;
    public final /* synthetic */ dsg x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csg(dsg dsgVar, ja3 ja3Var) {
        super(ja3Var);
        this.x = dsgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.w |= Integer.MIN_VALUE;
        return this.x.m(null, this);
    }
}
