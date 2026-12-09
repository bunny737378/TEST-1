package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class e63 {
    public final Uri a;
    public final boolean b;

    public e63(boolean z, Uri uri) {
        this.a = uri;
        this.b = z;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!e63.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        e63 e63Var = (e63) obj;
        return this.a.equals(e63Var.a) && this.b == e63Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
