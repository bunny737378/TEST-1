package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wri extends dsi {
    public final long a;
    public final long b;

    public wri(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wri)) {
            return false;
        }
        wri wriVar = (wri) obj;
        return this.a == wriVar.a && this.b == wriVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "DownloadProgress(bytesDownloaded=", ", totalBytesToDownload="), this.b, ")");
    }
}
