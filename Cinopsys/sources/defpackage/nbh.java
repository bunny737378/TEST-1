package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nbh extends bpd implements Runnable {
    public final long x;

    public nbh(long j, ja3 ja3Var) {
        super(ja3Var, ja3Var.s());
        this.x = j;
    }

    @Override // defpackage.q0, defpackage.da7
    public final String i0() {
        return super.i0() + "(timeMillis=" + this.x + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        yb3 yb3Var = this.v;
        bf3.D(yb3Var);
        dc3 dc3Var = (dc3) yb3Var.R(dc3.u);
        String str = dc3Var != null ? dc3Var.t : null;
        String strK = bjb.k(this.x, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbU = lra.u("Coroutine \"", str, "\" ");
            if (strK.length() > 0) {
                strK = Character.toLowerCase(strK.charAt(0)) + strK.substring(1);
            }
            sbU.append(strK);
            strK = sbU.toString();
        }
        F(new lbh(strK, this));
    }
}
