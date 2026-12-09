package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cyj {
    public static final byj Companion = new byj();
    public final String a;

    public /* synthetic */ cyj(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, ayj.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cyj) && e77.i(this.a, ((cyj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrRefreshRequest(refreshToken=", this.a, ")");
    }

    public cyj(String str) {
        this.a = str;
    }
}
