package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mfd extends a2 {
    public int u;
    public int v;
    public final /* synthetic */ nfd w;

    public mfd(nfd nfdVar) {
        this.w = nfdVar;
        this.u = nfdVar.v;
        this.v = nfdVar.u;
    }

    @Override // defpackage.a2
    public final void a() {
        int i = this.u;
        if (i == 0) {
            this.q = (byte) 2;
            return;
        }
        nfd nfdVar = this.w;
        Object[] objArr = nfdVar.q;
        int i2 = this.v;
        this.t = objArr[i2];
        this.q = (byte) 1;
        this.v = (i2 + 1) % nfdVar.t;
        this.u = i - 1;
    }
}
