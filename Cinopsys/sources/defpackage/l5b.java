package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class l5b implements c5b {
    public static final k5b Companion = new k5b();
    public final Boolean a;

    public /* synthetic */ l5b(int i, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l5b) && e77.i(this.a, ((l5b) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "PartialPackageComponent(visible=" + this.a + ')';
    }
}
