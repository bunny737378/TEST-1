package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q8g {
    public final x44 a;
    public final mx6 b;
    public final s7g c;
    public final t8g d;
    public final k9g e;
    public final l8g f;
    public final gt5 g;
    public final et5 h;
    public final ea8 i;
    public final dab j;

    public q8g(x44 x44Var, mx6 mx6Var, s7g s7gVar, t8g t8gVar, k9g k9gVar, l8g l8gVar, gt5 gt5Var, et5 et5Var, ea8 ea8Var) {
        mx6Var.getClass();
        s7gVar.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        l8gVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        ea8Var.getClass();
        this.a = x44Var;
        this.b = mx6Var;
        this.c = s7gVar;
        this.d = t8gVar;
        this.e = k9gVar;
        this.f = l8gVar;
        this.g = gt5Var;
        this.h = et5Var;
        this.i = ea8Var;
        this.j = hz1.r0(x44Var);
    }

    public final y9h a() {
        return this.a.b().a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8g)) {
            return false;
        }
        q8g q8gVar = (q8g) obj;
        return this.a.equals(q8gVar.a) && e77.i(this.b, q8gVar.b) && e77.i(this.c, q8gVar.c) && e77.i(this.d, q8gVar.d) && e77.i(this.e, q8gVar.e) && e77.i(this.f, q8gVar.f) && e77.i(this.g, q8gVar.g) && e77.i(this.h, q8gVar.h) && e77.i(this.i, q8gVar.i);
    }

    public final int hashCode() {
        return this.i.q.hashCode() + fk2.c((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fk2.d(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.h);
    }

    public final String toString() {
        return "StatsPage(state=" + this.a + ", sections=" + this.b + ", entrance=" + this.c + ", palette=" + this.d + ", type=" + this.e + ", nav=" + this.f + ", onAction=" + this.g + ", onOpenCalendar=" + this.h + ", today=" + this.i + ")";
    }
}
