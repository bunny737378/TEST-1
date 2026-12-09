package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ezf extends y5g {
    public Object c;

    public ezf(long j, Object obj) {
        super(j);
        this.c = obj;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        this.c = ((ezf) y5gVar).c;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return new ezf(xyf.h().g(), this.c);
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new ezf(j, this.c);
    }
}
