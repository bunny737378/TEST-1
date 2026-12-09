package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wg6 implements bh6 {
    public final boolean a;

    public wg6(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wg6) && this.a == ((wg6) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("NotificationPermissionResult(granted=", ")", this.a);
    }
}
