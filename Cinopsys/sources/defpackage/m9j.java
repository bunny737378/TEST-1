package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m9j {
    public static final l9j Companion = new l9j();
    public final String a;

    public /* synthetic */ m9j(int i, String str) {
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
        return (obj instanceof m9j) && e77.i(this.a, ((m9j) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrAccountImages(avatar=", this.a, ")");
    }
}
