package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gxc extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ lxc B;
    public int C;
    public String v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.B = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.y(null, 0, 0, false, this);
    }
}
