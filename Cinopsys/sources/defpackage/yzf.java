package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yzf implements zzf {
    public final String a;

    public yzf(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yzf) && e77.i(this.a, ((yzf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UnfollowUser(userSlug=", this.a, ")");
    }
}
