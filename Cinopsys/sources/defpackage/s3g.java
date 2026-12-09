package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s3g implements uc2 {
    public static final r3g Companion = new r3g();
    public final String a;

    public /* synthetic */ s3g(int i, String str) {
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
        return (obj instanceof s3g) && e77.i(this.a, ((s3g) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("SpoilersSettingsKey(highlightId=", this.a, ")");
    }

    public s3g(String str) {
        this.a = str;
    }
}
