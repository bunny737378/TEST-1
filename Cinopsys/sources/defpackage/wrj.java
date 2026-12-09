package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wrj {
    public static final vrj Companion = new vrj();
    public final String a;

    public /* synthetic */ wrj(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, urj.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wrj) && e77.i(this.a, ((wrj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrLogoutRequest(refreshToken=", this.a, ")");
    }

    public wrj(String str) {
        str.getClass();
        this.a = str;
    }
}
