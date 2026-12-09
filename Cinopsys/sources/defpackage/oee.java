package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oee implements pfe {
    public final boolean a;

    public oee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oee) && this.a == ((oee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetLiquidGlass(enabled=", ")", this.a);
    }
}
