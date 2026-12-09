package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ey5 {
    public final boolean a;

    public ey5(int i, boolean z) {
        this.a = (i & 2) != 0 ? false : z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ey5) && this.a == ((ey5) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return (((Boolean.hashCode(this.a) + 38347) * 31) + 1237) * 31;
    }

    public final String toString() {
        return bvc.j("GlassAccessibilitySettings(reduceTransparency=false, increaseContrast=", ", showBorders=false, reducedTransparencyFallbackColor=null)", this.a);
    }
}
