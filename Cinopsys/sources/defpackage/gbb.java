package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gbb {
    public final i23 a = new i23();
    public final i23 b = new i23();
    public final i23 c = new i23();
    public final n5g d;
    public final n5g e;

    public gbb() {
        n5g n5gVarA = o5g.a(null);
        this.d = n5gVarA;
        this.e = n5gVarA;
    }

    public final void a(wv0 wv0Var, String str, String str2) {
        this.a.g(wv0Var, new fbb(str, str2));
        this.b.d(wv0Var);
        this.c.d(wv0Var);
    }

    public final void b(wv0 wv0Var) {
        this.a.d(wv0Var);
        this.b.d(wv0Var);
        this.c.d(wv0Var);
    }

    public final boolean c(wv0 wv0Var, String str) {
        if (str == null) {
            return false;
        }
        fbb fbbVar = (fbb) this.a.c(wv0Var);
        return e77.i(fbbVar != null ? fbbVar.a() : null, str);
    }

    public final String d(wv0 wv0Var) {
        fbb fbbVar = (fbb) this.a.c(wv0Var);
        if (fbbVar != null) {
            return fbbVar.b();
        }
        return null;
    }
}
