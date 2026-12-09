package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ok implements qk {
    public final boolean a;

    public ok(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ok) && this.a == ((ok) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetTraktDataRemoval(enabled=", ")", this.a);
    }
}
