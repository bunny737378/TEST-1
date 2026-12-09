package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uvf implements uc2 {
    public static final tvf Companion = new tvf();
    public final String a;

    public /* synthetic */ uvf(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, svf.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uvf) && e77.i(this.a, ((uvf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("SmartListDetailKey(localId=", this.a, ")");
    }

    public uvf(String str) {
        this.a = str;
    }
}
