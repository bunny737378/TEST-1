package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mk implements qk {
    public final boolean a;

    public mk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mk) && this.a == ((mk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowWatchlistInWatching(enabled=", ")", this.a);
    }
}
