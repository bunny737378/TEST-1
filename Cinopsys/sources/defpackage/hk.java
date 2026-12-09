package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hk implements qk {
    public final boolean a;

    public hk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hk) && this.a == ((hk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetHapticsEnabled(enabled=", ")", this.a);
    }
}
