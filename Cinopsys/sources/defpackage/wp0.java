package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wp0 extends nf3 {
    public final String a;

    public wp0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nf3)) {
            return false;
        }
        return this.a.equals(((wp0) ((nf3) obj)).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return tb2.q(new StringBuilder("Log{content="), this.a, "}");
    }
}
