package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e5h {
    public static final e5h c = new e5h(2, false);
    public static final e5h d = new e5h(1, true);
    public final int a;
    public final boolean b;

    public e5h(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5h)) {
            return false;
        }
        e5h e5hVar = (e5h) obj;
        return this.a == e5hVar.a && this.b == e5hVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        if (equals(c)) {
            return "TextMotion.Static";
        }
        return equals(d) ? "TextMotion.Animated" : "Invalid";
    }
}
