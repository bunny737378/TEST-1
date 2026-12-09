package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class azf extends y5g {
    public float c;

    public azf(float f, long j) {
        super(j);
        this.c = f;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        this.c = ((azf) y5gVar).c;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return c(xyf.h().g());
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new azf(this.c, j);
    }
}
