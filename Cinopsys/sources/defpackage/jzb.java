package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jzb implements z2c {
    public final wt7 a;

    public jzb(wt7 wt7Var) {
        this.a = wt7Var;
    }

    public final wt7 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jzb) && this.a == ((jzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeLikedListsSortOption(option=" + this.a + ")";
    }
}
