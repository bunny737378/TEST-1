package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pmd extends ln6 {
    public final boolean x;

    public pmd(jn6 jn6Var, fp6 fp6Var, up6 up6Var, byte[] bArr) {
        super(jn6Var);
        this.t = new qmd(this, fp6Var);
        this.u = new rmd(this, bArr, up6Var);
        rqh.u(ul8.t(up6Var), bArr.length, fp6Var.g());
        this.x = true;
    }

    @Override // defpackage.ln6
    public final boolean b() {
        return this.x;
    }
}
