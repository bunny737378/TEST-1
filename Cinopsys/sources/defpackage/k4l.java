package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k4l implements Runnable {
    public final /* synthetic */ String q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ long v;
    public final /* synthetic */ w5l w;

    public k4l(w5l w5lVar, String str, String str2, String str3, long j) {
        this.q = str;
        this.t = str2;
        this.u = str3;
        this.v = j;
        this.w = w5lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sbl sblVar = this.w.f;
        String str = this.t;
        String str2 = this.q;
        if (str2 == null) {
            sblVar.g().P();
            String str3 = sblVar.Z;
            if (str3 == null || str3.equals(str)) {
                sblVar.Z = str;
                sblVar.Y = null;
                return;
            }
            return;
        }
        v0l v0lVar = new v0l(this.u, str2, this.v, false, 0L, 0L);
        sblVar.g().P();
        String str4 = sblVar.Z;
        if (str4 != null) {
            str4.equals(str);
        }
        sblVar.Z = str;
        sblVar.Y = v0lVar;
    }
}
