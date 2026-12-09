package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q2c implements z2c {
    public final String a;

    public q2c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof q2c) && this.a.equals(((q2c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ToggleWatchedStatusFilter(status=", this.a, ")");
    }
}
