package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kk implements qk {
    public final boolean a;

    public kk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kk) && this.a == ((kk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetIncludeAdult(enabled=", ")", this.a);
    }
}
