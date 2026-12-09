package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class whk implements x11 {
    public final /* synthetic */ h36 a;

    public whk(h36 h36Var) {
        this.a = h36Var;
    }

    @Override // defpackage.x11
    public final void a(boolean z) {
        cjk cjkVar = this.a.E;
        cjkVar.sendMessage(cjkVar.obtainMessage(1, Boolean.valueOf(z)));
    }
}
