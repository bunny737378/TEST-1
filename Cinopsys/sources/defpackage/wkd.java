package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wkd implements uc2 {
    public static final vkd Companion = new vkd();
    public final String a;

    public /* synthetic */ wkd(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, ukd.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wkd) && e77.i(this.a, ((wkd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("SavedFilterDetailKey(localId=", this.a, ")");
    }

    public wkd(String str) {
        this.a = str;
    }
}
