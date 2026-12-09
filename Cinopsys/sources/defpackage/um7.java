package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class um7 {
    public final Object a;
    public final vm7 b;
    public int d;
    public um7 e;
    public boolean f;
    public int c = -1;
    public final f4b g = tl8.B(null);

    public um7(Object obj, vm7 vm7Var) {
        this.a = obj;
        this.b = vm7Var;
    }

    public final um7 a() {
        if (this.f) {
            m17.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.q.add(this);
            um7 um7Var = (um7) this.g.getValue();
            if (um7Var != null) {
                um7Var.a();
            } else {
                um7Var = null;
            }
            this.e = um7Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            m17.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.q.remove(this);
            um7 um7Var = this.e;
            if (um7Var != null) {
                um7Var.b();
            }
            this.e = null;
        }
    }
}
