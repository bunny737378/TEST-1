package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class voj {
    public static final uoj Companion = new uoj();
    public final String a;

    public /* synthetic */ voj(int i, String str) {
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
        return (obj instanceof voj) && e77.i(this.a, ((voj) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrListOwnerImages(avatar=", this.a, ")");
    }
}
