package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s9j {
    public static final r9j Companion = new r9j();
    public final String a;

    public /* synthetic */ s9j(int i, String str) {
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
        return (obj instanceof s9j) && e77.i(this.a, ((s9j) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrAccountLocation(timezone=", this.a, ")");
    }
}
