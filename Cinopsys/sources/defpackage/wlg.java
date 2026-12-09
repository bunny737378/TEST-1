package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wlg extends la3 {
    public vtg v;
    public rmg w;
    public /* synthetic */ Object x;
    public final /* synthetic */ kmg y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wlg(kmg kmgVar, la3 la3Var) {
        super(la3Var);
        this.y = kmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.h(null, null, this);
    }
}
