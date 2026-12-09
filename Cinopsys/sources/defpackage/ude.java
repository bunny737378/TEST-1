package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ude implements pfe {
    public final boolean a;

    public ude(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ude) && this.a == ((ude) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetCrashReportingEnabled(enabled=", ")", this.a);
    }
}
