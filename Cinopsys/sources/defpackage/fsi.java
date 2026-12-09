package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fsi implements wb3 {
    public final fsi q;
    public final mp3 t;

    public fsi(fsi fsiVar, mp3 mp3Var) {
        this.q = fsiVar;
        this.t = mp3Var;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    public final void a(eo3 eo3Var) {
        if (this.t == eo3Var) {
            ds.r("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        fsi fsiVar = this.q;
        if (fsiVar != null) {
            fsiVar.a(eo3Var);
        }
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return xe8.b0;
    }
}
