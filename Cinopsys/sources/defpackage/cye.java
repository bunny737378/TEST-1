package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cye extends la3 {
    public String v;
    public bze w;
    public /* synthetic */ Object x;
    public final /* synthetic */ bze y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cye(bze bzeVar, la3 la3Var) {
        super(la3Var);
        this.y = bzeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.I(null, this);
    }
}
