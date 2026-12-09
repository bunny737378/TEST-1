package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ez4 extends ac3 {
    public static final /* synthetic */ int x = 0;
    public long u;
    public boolean v;
    public je0 w;

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        s06.s(i);
        return this;
    }

    public final void j0(boolean z) {
        long j = this.u - (z ? 4294967296L : 1L);
        this.u = j;
        if (j > 0 || !this.v) {
            return;
        }
        shutdown();
    }

    public final void k0(qc4 qc4Var) {
        je0 je0Var = this.w;
        if (je0Var == null) {
            je0Var = new je0();
            this.w = je0Var;
        }
        je0Var.addLast(qc4Var);
    }

    public final void l0(boolean z) {
        this.u = (z ? 4294967296L : 1L) + this.u;
        if (z) {
            return;
        }
        this.v = true;
    }

    public abstract long m0();

    public final boolean n0() {
        qc4 qc4Var;
        je0 je0Var = this.w;
        if (je0Var == null || (qc4Var = (qc4) je0Var.u()) == null) {
            return false;
        }
        qc4Var.run();
        return true;
    }

    public abstract void shutdown();
}
