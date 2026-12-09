package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class dk implements qk {
    public final Uri a;

    public dk(Uri uri) {
        this.a = uri;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof dk) && this.a.equals(((dk) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ExportLegacyBackup(uri=" + this.a + ")";
    }
}
