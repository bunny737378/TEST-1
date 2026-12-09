package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k4k {
    public static final j4k Companion = new j4k();
    public final String a;

    public /* synthetic */ k4k(int i, String str) {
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
        return (obj instanceof k4k) && e77.i(this.a, ((k4k) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrUserImages(avatar=", this.a, ")");
    }
}
