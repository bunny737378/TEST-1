package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f0j extends xuh {
    public boolean i = false;
    public int j = 0;
    public final /* synthetic */ g0j k;

    public f0j(g0j g0jVar) {
        this.k = g0jVar;
    }

    @Override // defpackage.xuh, defpackage.h0j
    public final void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        xuh xuhVar = this.k.d;
        if (xuhVar != null) {
            xuhVar.b();
        }
    }

    @Override // defpackage.h0j
    public final void c() {
        int i = this.j + 1;
        this.j = i;
        g0j g0jVar = this.k;
        if (i == g0jVar.a.size()) {
            xuh xuhVar = g0jVar.d;
            if (xuhVar != null) {
                xuhVar.c();
            }
            this.j = 0;
            this.i = false;
            g0jVar.e = false;
        }
    }
}
