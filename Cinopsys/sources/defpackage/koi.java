package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class koi {
    public j27 a;
    public j27 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    public final void a(c4h c4hVar) {
        j27 j27Var;
        c4h c4hVar2;
        this.e = false;
        j27 j27Var2 = this.a;
        if (e77.i(c4hVar, j27Var2 != null ? (c4h) j27Var2.u : null)) {
            return;
        }
        String str = c4hVar.a.t;
        j27 j27Var3 = this.a;
        boolean zI = e77.i(str, (j27Var3 == null || (c4hVar2 = (c4h) j27Var3.u) == null) ? null : c4hVar2.a.t);
        j27 j27Var4 = this.a;
        if (zI) {
            if (j27Var4 != null) {
                j27Var4.u = c4hVar;
                return;
            }
            return;
        }
        this.a = new j27((Object) j27Var4, (Object) c4hVar, (byte) 28);
        this.b = null;
        int length = c4hVar.a.t.length() + this.c;
        this.c = length;
        if (length > 100000) {
            j27 j27Var5 = this.a;
            if ((j27Var5 != null ? (j27) j27Var5.t : null) != null) {
                while (true) {
                    if (j27Var5 == null) {
                        j27Var = null;
                    } else {
                        j27 j27Var6 = (j27) j27Var5.t;
                        if (j27Var6 != null) {
                            j27Var = (j27) j27Var6.t;
                        } else {
                            j27Var = null;
                        }
                    }
                    if (j27Var == null) {
                        break;
                    } else {
                        j27Var5 = (j27) j27Var5.t;
                    }
                }
                if (j27Var5 != null) {
                    j27Var5.t = null;
                }
            }
        }
    }
}
