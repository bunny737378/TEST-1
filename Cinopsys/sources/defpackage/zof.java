package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zof extends la3 {
    public ih0 v;
    public String w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lpf y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zof(lpf lpfVar, la3 la3Var) {
        super(la3Var);
        this.y = lpfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, null, null, this);
    }
}
