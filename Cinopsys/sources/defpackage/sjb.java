package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sjb {
    public final String a;
    public final Object b = new Object();
    public spe c;

    public sjb(String str) {
        this.a = str;
    }

    public final spe a() {
        spe speVar;
        synchronized (this.b) {
            speVar = this.c;
            if (speVar == null) {
                speVar = new spe(this.a);
                this.c = speVar;
            }
        }
        return speVar;
    }
}
