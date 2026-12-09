package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dc3 extends r0 {
    public static final jy1 u = new jy1((byte) 4);
    public final String t;

    public dc3(String str) {
        super(u);
        this.t = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof dc3) && this.t.equals(((dc3) obj).t);
        }
        return true;
    }

    public final int hashCode() {
        return this.t.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("CoroutineName("), this.t, ')');
    }
}
