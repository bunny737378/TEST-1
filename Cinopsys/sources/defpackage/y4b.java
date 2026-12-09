package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y4b implements c5b {
    public static final x4b Companion = new x4b();
    public final Boolean a;

    public /* synthetic */ y4b(int i, Boolean bool) {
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
        return (obj instanceof y4b) && e77.i(this.a, ((y4b) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "PartialButtonComponent(visible=" + this.a + ')';
    }
}
