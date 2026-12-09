package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tkk extends wkk {
    public final /* synthetic */ wkk c;
    public final /* synthetic */ wkk d;

    public tkk(wkk wkkVar, wkk wkkVar2) {
        this.c = wkkVar;
        this.d = wkkVar2;
    }

    @Override // defpackage.wkk
    public final void a() {
        wkk wkkVar = this.d;
        try {
            this.c.a();
        } finally {
            wkkVar.a();
        }
    }
}
