package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yph extends xuh {
    public boolean i = false;
    public final /* synthetic */ byte j;
    public final /* synthetic */ zph k;

    /* JADX WARN: Multi-variable type inference failed */
    public yph(zph zphVar, int i) {
        this.k = zphVar;
        this.j = i;
    }

    @Override // defpackage.xuh, defpackage.h0j
    public final void a() {
        this.i = true;
    }

    @Override // defpackage.xuh, defpackage.h0j
    public final void b() {
        this.k.a.setVisibility(0);
    }

    @Override // defpackage.h0j
    public final void c() {
        if (this.i) {
            return;
        }
        this.k.a.setVisibility(this.j);
    }
}
