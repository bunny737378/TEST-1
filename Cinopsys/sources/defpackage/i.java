package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final k4d a;
    public final URL b;

    public i(k4d k4dVar, URL url) {
        this.a = k4dVar;
        this.b = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a.equals(iVar.a) && this.b.equals(iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedSource(handle=" + this.a + ", url=" + this.b + ')';
    }
}
