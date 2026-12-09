package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lqh {
    public final boolean a;
    public final r4a b;
    public final f4a c = new f4a(Boolean.FALSE);
    public fy1 d;

    public lqh(boolean z, r4a r4aVar) {
        this.a = z;
        this.b = r4aVar;
    }

    public final void a() {
        fy1 fy1Var;
        this.c.b0(Boolean.FALSE);
        if (!this.a || (fy1Var = this.d) == null) {
            return;
        }
        fy1Var.a(null);
    }

    public final boolean b() {
        f4a f4aVar = this.c;
        return ((Boolean) f4aVar.t.getValue()).booleanValue() || ((Boolean) f4aVar.u.getValue()).booleanValue();
    }

    public final Object c(k4a k4aVar, ojg ojgVar) {
        ja3 ja3Var = null;
        Object objA = this.b.a(k4aVar, new f65(this, k4aVar, new d31(this, ja3Var, (byte) 10), ja3Var, (byte) 7), ojgVar);
        return objA == jc3.q ? objA : woi.a;
    }
}
