package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z9e {
    public final String a;
    public final String b;
    public final boolean c;

    public z9e(String str, String str2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9e)) {
            return false;
        }
        z9e z9eVar = (z9e) obj;
        return e77.i(this.a, z9eVar.a) && this.b.equals(z9eVar.b) && this.c == z9eVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(tb2.t("ServiceManaged(name=", this.a, ", settingsUrl=", this.b, ", hasUsername="), this.c, ")");
    }
}
