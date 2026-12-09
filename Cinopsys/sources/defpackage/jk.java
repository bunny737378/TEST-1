package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jk implements qk {
    public final boolean a;

    public jk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jk) && this.a == ((jk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetInAppTrailerPlayer(enabled=", ")", this.a);
    }
}
