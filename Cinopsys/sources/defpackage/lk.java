package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lk implements qk {
    public final boolean a;

    public lk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lk) && this.a == ((lk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowGradients(enabled=", ")", this.a);
    }
}
