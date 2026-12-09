package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ha0 {
    public final String a;
    public final boolean b;

    public ha0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha0)) {
            return false;
        }
        ha0 ha0Var = (ha0) obj;
        return this.a.equals(ha0Var.a) && this.b == ha0Var.b;
    }

    public final int hashCode() {
        return ((Boolean.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + 1231;
    }

    public final String toString() {
        return "AppIcon(key=" + this.a + ", isFree=" + this.b + ", released=true)";
    }
}
