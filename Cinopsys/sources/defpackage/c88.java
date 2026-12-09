package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c88 {
    public final cla q;
    public boolean t;
    public int u = -1;
    public final /* synthetic */ d3a v;

    public c88(d3a d3aVar, cla claVar) {
        this.v = d3aVar;
        this.q = claVar;
    }

    public final void a(boolean z) {
        if (z != this.t) {
            this.t = z;
            int i = z ? 1 : -1;
            d3a d3aVar = this.v;
            int i2 = d3aVar.c;
            d3aVar.c = i + i2;
            if (!d3aVar.d) {
                d3aVar.d = true;
                while (true) {
                    try {
                        int i3 = d3aVar.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            d3aVar.e();
                        } else if (z3) {
                            d3aVar.f();
                        }
                        i2 = i3;
                    } catch (Throwable th) {
                        d3aVar.d = false;
                        throw th;
                    }
                }
                d3aVar.d = false;
            }
            if (this.t) {
                d3aVar.c(this);
            }
        }
    }

    public boolean d(ns7 ns7Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void b() {
    }
}
