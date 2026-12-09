package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class voh {
    public static final uoh Companion = new uoh();
    public final Boolean a;

    public /* synthetic */ voh(int i, Boolean bool) {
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
        return (obj instanceof voh) && e77.i(this.a, ((voh) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "TokenCacheEntry(isAutoRenewing=" + this.a + ')';
    }

    public voh(Boolean bool) {
        this.a = bool;
    }
}
