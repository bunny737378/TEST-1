package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g6b implements c5b {
    public static final f6b Companion = new f6b();
    public final Boolean a;

    public /* synthetic */ g6b(int i, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = Boolean.TRUE;
        } else {
            this.a = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g6b) && e77.i(this.a, ((g6b) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "PartialWebViewComponent(visible=" + this.a + ')';
    }
}
