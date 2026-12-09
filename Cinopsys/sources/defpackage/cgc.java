package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cgc implements mwi {
    public boolean a = false;
    public boolean b = false;
    public na5 c;
    public final bgc d;

    public cgc(bgc bgcVar) {
        this.d = bgcVar;
    }

    @Override // defpackage.mwi
    public final mwi b(String str) {
        if (this.a) {
            throw new cq4("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.i(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.mwi
    public final mwi c(boolean z) {
        if (this.a) {
            throw new cq4("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.c(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
