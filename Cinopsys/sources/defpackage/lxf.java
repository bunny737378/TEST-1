package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lxf {
    public final String a;
    public final boolean b;

    public lxf(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lxf)) {
            return false;
        }
        lxf lxfVar = (lxf) obj;
        return e77.i(this.a, lxfVar.a) && this.b == lxfVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SmartListRecipeValue(text=" + this.a + ", excluded=" + this.b + ")";
    }
}
