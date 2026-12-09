package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tzf implements zzf {
    public final String a;

    public tzf(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tzf) && e77.i(this.a, ((tzf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("FollowUser(userSlug=", this.a, ")");
    }
}
