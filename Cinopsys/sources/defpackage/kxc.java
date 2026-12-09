package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kxc extends la3 {
    public int A;
    public String v;
    public cze w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ lxc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.z = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.C(this, null, false);
    }
}
