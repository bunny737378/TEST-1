package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v96 extends wr9 {
    public final ea6 q;
    public final float t;
    public final k96 u;
    public final og7 v;

    public v96(ea6 ea6Var, float f) {
        og7 og7Var = og7.a;
        ea6Var.getClass();
        og7Var.getClass();
        this.q = ea6Var;
        this.t = f;
        this.u = k96.q;
        this.v = og7Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new x96(this.q, this.t, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        x96 x96Var = (x96) rr9Var;
        x96Var.getClass();
        s76 s76Var = x96Var.G;
        ea6 ea6Var = this.q;
        ea6Var.getClass();
        ea6 ea6Var2 = x96Var.I;
        if (ea6Var != ea6Var2) {
            boolean zContains = ea6Var2.a.contains(s76Var);
            if (zContains) {
                ea6 ea6Var3 = x96Var.I;
                ea6Var3.getClass();
                s76Var.getClass();
                ea6Var3.a.remove(s76Var);
            }
            x96Var.I = ea6Var;
            if (zContains) {
                s76Var.getClass();
                ea6Var.a.add(s76Var);
            }
            if (x96Var.F) {
                x96Var.I0();
                leg.u0(x96Var);
                rn3.S(x96Var).Y(false);
            }
        }
        float f = this.t;
        x96Var.H = f;
        c4b c4bVar = s76Var.j;
        b4b b4bVar = s76Var.h;
        if (f != b4bVar.h()) {
            b4bVar.i(f);
            c4bVar.i(c4bVar.h() + 1);
        }
        f4b f4bVar = s76Var.i;
        c4b c4bVar2 = s76Var.j;
        if (!e77.i(null, f4bVar.getValue())) {
            f4bVar.setValue(null);
            c4bVar2.i(c4bVar2.h() + 1);
        }
        x96Var.J.setValue(this.u);
        x96Var.K.setValue(this.v);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v96)) {
            return false;
        }
        v96 v96Var = (v96) obj;
        return e77.i(this.q, v96Var.q) && Float.compare(this.t, v96Var.t) == 0 && this.u == v96Var.u && this.v.equals(v96Var.v);
    }

    public final int hashCode() {
        return (this.u.hashCode() + fk2.b(this.t, this.q.hashCode() * 31, 961)) * 31;
    }

    public final String toString() {
        return "HazeSourceElement(state=" + this.q + ", zIndex=" + this.t + ", key=null, inputSharing=" + this.u + ", inputSharingOutsets=" + this.v + ")";
    }
}
