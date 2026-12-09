package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ti8 extends ual {
    public final ug g;

    public ti8(ug ugVar) {
        this.g = ugVar;
    }

    @Override // defpackage.ual
    public final void P(Object obj, hg hgVar) {
        zg zgVar = this.g.a;
        if (zgVar != null) {
            zgVar.P(obj, hgVar);
        } else {
            ds.r("Launcher has not been initialized");
        }
    }
}
