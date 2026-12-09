package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ofd {
    public final long a = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ofd) {
            return ili.a(this.a, ((ofd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a) * 961;
    }

    public final String toString() {
        return lra.p("RippleConfiguration(color=", wl2.i(this.a), ", focus=null, rippleAlpha=null)");
    }
}
