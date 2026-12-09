package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wu7 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof wu7) {
            return this.a == ((wu7) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "LineHeightStyle.Mode.Fixed";
        }
        if (i == 1) {
            return "LineHeightStyle.Mode.Minimum";
        }
        if (i == 2) {
            return "LineHeightStyle.Mode.Tight";
        }
        return i == 3 ? "LineHeightStyle.Mode.PerLine" : "Invalid";
    }
}
