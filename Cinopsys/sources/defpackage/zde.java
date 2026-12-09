package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zde implements pfe {
    public final boolean a;

    public zde(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zde) && this.a == ((zde) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetFestiveEnabled(enabled=", ")", this.a);
    }
}
