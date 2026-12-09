package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class lde implements pfe {
    public final Uri a;

    public lde(Uri uri) {
        this.a = uri;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lde) && this.a.equals(((lde) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RequestLocalRestore(uri=" + this.a + ")";
    }
}
