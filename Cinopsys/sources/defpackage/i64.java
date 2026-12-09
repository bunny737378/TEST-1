package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i64 {
    public static final h64 Companion = new h64();
    public final Boolean a;

    public /* synthetic */ i64(int i, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i64) && e77.i(this.a, ((i64) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "DiagnosticsSettings(enabled=" + this.a + ')';
    }
}
