package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m07 implements d5g {
    public final /* synthetic */ o07 A;
    public Object q;
    public Object t;
    public final zji u;
    public final f4b v;
    public cyg w;
    public boolean x;
    public boolean y;
    public long z;

    public m07(o07 o07Var, Object obj, Object obj2, zji zjiVar, l07 l07Var) {
        this.A = o07Var;
        this.q = obj;
        this.t = obj2;
        this.u = zjiVar;
        this.v = tl8.B(obj);
        this.w = new cyg(l07Var, zjiVar, this.q, this.t, null);
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return this.v.getValue();
    }
}
