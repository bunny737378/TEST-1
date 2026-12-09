package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ndf {
    public final String a;
    public final boolean b;

    public ndf(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndf)) {
            return false;
        }
        ndf ndfVar = (ndf) obj;
        return e77.i(this.a, ndfVar.a) && this.b == ndfVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Refusal(error=" + this.a + ", rateLimited=" + this.b + ")";
    }
}
