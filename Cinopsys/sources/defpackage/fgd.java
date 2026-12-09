package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fgd implements tz6 {
    public final boolean a;
    public final float b;
    public final long c;
    public final fje d;
    public final boolean e;

    public fgd(boolean z, float f, long j, fje fjeVar, boolean z2) {
        if (fjeVar == null) {
            cf4 cf4Var = cf4.c(f, Float.NaN) ? null : new cf4(f);
            fjeVar = cf4Var != null ? khd.b(cf4Var.q) : null;
            if (fjeVar == null) {
                fjeVar = qt.e;
            }
        }
        this.a = z;
        this.b = f;
        this.c = j;
        this.d = fjeVar;
        this.e = z2;
    }

    @Override // defpackage.tz6
    public final pz3 a(u57 u57Var) {
        return new h04(u57Var, this.a, this.b, new g04(this, (byte) 3), this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgd)) {
            return false;
        }
        fgd fgdVar = (fgd) obj;
        return this.a == fgdVar.a && cf4.c(this.b, fgdVar.b) && ili.a(this.c, fgdVar.c) && e77.i(this.d, fgdVar.d) && this.e == fgdVar.e;
    }

    @Override // defpackage.tz6
    public final int hashCode() {
        return ((((Boolean.hashCode(this.e) + ((((this.d.hashCode() + bjb.d(fk2.b(this.b, Boolean.hashCode(this.a) * 31, 961), 31, this.c)) * 31) + 1231) * 31)) * 31) + 1231) * 31) + 1231;
    }
}
