package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ybh {
    public final g85 a;
    public final ech b;
    public final fch c;
    public final byte d;
    public final int e;
    public final c85 f;

    public /* synthetic */ ybh(g85 g85Var, ech echVar, fch fchVar, int i, int i2, c85 c85Var, int i3) {
        this(g85Var, echVar, fchVar, i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? c85.q : c85Var);
    }

    public final g85 a() {
        return this.a;
    }

    public final ech b() {
        return this.b;
    }

    public final fch c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ybh)) {
            return false;
        }
        ybh ybhVar = (ybh) obj;
        return this.a == ybhVar.a && this.b == ybhVar.b && this.c == ybhVar.c && this.d == ybhVar.d && this.e == ybhVar.e && this.f == ybhVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.b(this.e, bjb.b(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "Tip(feature=" + this.a + ", host=" + this.b + ", needs=" + this.c + ", minVisits=" + ((int) this.d) + ", minDays=" + this.e + ", action=" + this.f + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ybh(g85 g85Var, ech echVar, fch fchVar, int i, int i2, c85 c85Var) {
        this.a = g85Var;
        this.b = echVar;
        this.c = fchVar;
        this.d = i;
        this.e = i2;
        this.f = c85Var;
    }
}
