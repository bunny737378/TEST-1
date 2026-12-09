package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class kde implements pfe {
    public final Uri a;

    public kde(Uri uri) {
        this.a = uri;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kde) && this.a.equals(((kde) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RequestLocalDelete(uri=" + this.a + ")";
    }
}
