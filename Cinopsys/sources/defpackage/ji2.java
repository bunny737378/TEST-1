package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ji2 extends wr9 {
    public final go q;
    public final boolean t;
    public final int u;
    public final id5 v;

    public ji2(go goVar, boolean z, int i, id5 id5Var) {
        this.q = goVar;
        this.t = z;
        this.u = i;
        this.v = id5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ni2(this.q, this.t, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ni2 ni2Var = (ni2) rr9Var;
        go goVar = this.q;
        ni2Var.I = goVar;
        ni2Var.J = this.t;
        id5 id5Var = this.v;
        ni2Var.L = id5Var;
        int i = ni2Var.K;
        int i2 = this.u;
        if (i == i2) {
            return;
        }
        ni2Var.K = i2;
        i53.A(ni2Var.h1(), null, null, new a0((byte) 23, (ja3) null, (Object) goVar, (Object) id5Var), 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji2)) {
            return false;
        }
        ji2 ji2Var = (ji2) obj;
        return e77.i(this.q, ji2Var.q) && this.t == ji2Var.t && this.u == ji2Var.u && e77.i(this.v, ji2Var.v);
    }

    public final int hashCode() {
        return this.v.hashCode() + bjb.b(this.u, tb2.d(this.q.hashCode() * 31, 31, this.t), 31);
    }

    public final String toString() {
        String str;
        int i = this.u;
        if (i == 0) {
            str = "Hour";
        } else {
            str = i == 1 ? "Minute" : "";
        }
        return "ClockDialModifier(state=" + this.q + ", autoSwitchToMinute=" + this.t + ", selection=" + str + ", animationSpec=" + this.v + ")";
    }
}
