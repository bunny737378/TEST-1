package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vzf implements zzf {
    public final String a;

    public vzf(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vzf) && e77.i(this.a, ((vzf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("RemoveFollower(userSlug=", this.a, ")");
    }
}
