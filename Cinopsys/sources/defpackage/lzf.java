package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lzf extends y5g {
    public udb c;
    public int d;

    public lzf(long j, udb udbVar) {
        super(j);
        this.c = udbVar;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        lzf lzfVar = (lzf) y5gVar;
        synchronized (ul8.d) {
            this.c = lzfVar.c;
            this.d = lzfVar.d;
        }
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return new lzf(xyf.h().g(), this.c);
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new lzf(j, this.c);
    }
}
