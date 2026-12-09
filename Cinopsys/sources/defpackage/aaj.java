package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aaj {
    public static final z9j Companion = new z9j();
    public final String a;

    public /* synthetic */ aaj(int i, String str) {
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
        return (obj instanceof aaj) && e77.i(this.a, ((aaj) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrActivitySection(all=", this.a, ")");
    }
}
