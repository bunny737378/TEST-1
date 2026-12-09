package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ih {
    public final boolean a;
    public final boolean b;
    public final float c;

    public ih(float f, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) obj;
        return this.a == ihVar.a && this.b == ihVar.b && cf4.c(this.c, ihVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(bvc.o("AdaptiveChrome(canUseNavigationRail=", this.a, ", useNavigationRail=", this.b, ", contentMaxWidth="), cf4.d(this.c), ")");
    }
}
