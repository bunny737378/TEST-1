package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class m98 {
    public final Uri a;
    public final String b;
    public final long c;
    public final long d;

    public m98(Uri uri, String str, long j, long j2) {
        this.a = uri;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m98)) {
            return false;
        }
        m98 m98Var = (m98) obj;
        return this.a.equals(m98Var.a) && this.b.equals(m98Var.b) && this.c == m98Var.c && this.d == m98Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "LocalBackupFile(uri=" + this.a + ", name=" + this.b + ", dateMillis=" + this.c + ", sizeBytes=" + this.d + ")";
    }
}
