package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kn2 implements e4h {
    public final long a;

    public kn2(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        k17.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.e4h
    public final float a() {
        return wl2.d(this.a);
    }

    @Override // defpackage.e4h
    public final long b() {
        return this.a;
    }

    @Override // defpackage.e4h
    public final xo1 c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kn2) && ili.a(this.a, ((kn2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return lra.p("ColorStyle(value=", wl2.i(this.a), ")");
    }
}
