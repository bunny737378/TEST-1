package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yo0 extends af3 {
    public final ap0 a;

    public yo0(ap0 ap0Var) {
        this.a = ap0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof af3)) {
            return false;
        }
        return this.a.equals(((yo0) ((af3) obj)).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return "ProfilingManagerInfo{profilingTrigger=" + this.a + "}";
    }
}
