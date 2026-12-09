package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tkb extends b4 {
    public boolean a;
    public boolean b;
    public wkb c;
    public String d;
    public float e;

    @Override // defpackage.b4
    public final void a(qgk qgkVar, float f) {
        qgkVar.getClass();
        this.e = f;
    }

    @Override // defpackage.b4
    public final void b(qgk qgkVar, wkb wkbVar) {
        qgkVar.getClass();
        if (wkbVar == wkb.u) {
            this.c = wkbVar;
        }
    }

    @Override // defpackage.b4
    public final void d(qgk qgkVar, xkb xkbVar) {
        qgkVar.getClass();
        int iOrdinal = xkbVar.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                this.b = true;
                return;
            } else if (iOrdinal != 4) {
                return;
            }
        }
        this.b = false;
    }

    @Override // defpackage.b4
    public final void e(qgk qgkVar, String str) {
        qgkVar.getClass();
        this.d = str;
    }
}
