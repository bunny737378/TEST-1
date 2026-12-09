package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class gde implements pfe {
    public final Uri a;

    public gde(Uri uri) {
        this.a = uri;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gde) && this.a.equals(((gde) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PickLocalBackupFolder(uri=" + this.a + ")";
    }
}
