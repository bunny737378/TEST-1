package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hja implements uc2 {
    public static final gja Companion = new gja();
    public final String a;

    public /* synthetic */ hja(int i, String str) {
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
        return (obj instanceof hja) && e77.i(this.a, ((hja) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("NotificationSettingsKey(highlightId=", this.a, ")");
    }

    public hja(String str) {
        this.a = str;
    }
}
