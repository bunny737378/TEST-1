package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qvb implements uc2 {
    public static final pvb Companion = new pvb();
    public final String a;

    public /* synthetic */ qvb(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qvb) && e77.i(this.a, ((qvb) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("ProfileKey(userSlug=", this.a, ")");
    }

    public qvb(String str) {
        this.a = str;
    }
}
