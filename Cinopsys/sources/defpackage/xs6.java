package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xs6 {
    public final String a;

    public xs6(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xs6) && e77.i(this.a, ((xs6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() + (zs6.u.hashCode() * 31);
    }

    public final String toString() {
        return "Extracted(mode=" + zs6.u + ", id=" + this.a + ")";
    }
}
