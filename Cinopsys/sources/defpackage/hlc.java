package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hlc extends p4 {
    public final byte[] c;

    public hlc(String str) {
        super(jlc.v, str);
        this.c = edg.v0(str);
    }

    @Override // defpackage.p4
    public final int n() {
        return this.c.length;
    }

    @Override // defpackage.p4
    public final void u(ni1 ni1Var) {
        for (byte b : this.c) {
            ni1Var.c(b, 8);
        }
    }
}
