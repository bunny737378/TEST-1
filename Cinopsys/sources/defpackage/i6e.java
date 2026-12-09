package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i6e {
    public final Object a;
    public final vt5 b;
    public final vt5 c;
    public final Object d;
    public final ojg e;
    public final vt5 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ k6e i;

    public i6e(k6e k6eVar, Object obj, vt5 vt5Var, vt5 vt5Var2, Object obj2, ojg ojgVar, vt5 vt5Var3) {
        this.i = k6eVar;
        this.a = obj;
        this.b = vt5Var;
        this.c = vt5Var2;
        this.d = obj2;
        this.e = ojgVar;
        this.f = vt5Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof r5e) {
            ((r5e) obj).h(this.h, this.i.q);
            return;
        }
        md4 md4Var = obj instanceof md4 ? (md4) obj : null;
        if (md4Var != null) {
            md4Var.a();
        }
    }
}
