package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zgk extends b4 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ahk b;
    public final /* synthetic */ boolean c;

    public zgk(String str, ahk ahkVar, boolean z) {
        this.a = str;
        this.b = ahkVar;
        this.c = z;
    }

    @Override // defpackage.b4
    public final void c(qgk qgkVar) {
        qgkVar.getClass();
        String str = this.a;
        if (str != null) {
            if (this.b.t.getCanPlay$core_release() && this.c) {
                ((wgk) qgkVar).c(0.0f, str);
            } else {
                wgk wgkVar = (wgk) qgkVar;
                wgkVar.b(wgkVar.a, "cueVideo", str, Float.valueOf(0.0f));
            }
        }
        wgk wgkVar2 = (wgk) qgkVar;
        synchronized (wgkVar2.c) {
            wgkVar2.d.remove(this);
        }
    }
}
