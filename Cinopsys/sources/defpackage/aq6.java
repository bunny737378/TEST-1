package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class aq6 extends IOException {
    public final int q;

    public aq6(zp6 zp6Var) {
        super(zp6Var.b);
        this.q = zp6Var.c;
    }

    public static StringBuilder a(wp6 wp6Var) {
        StringBuilder sb = new StringBuilder();
        int iE = wp6Var.e();
        if (iE != 0) {
            sb.append(iE);
        }
        String strF = wp6Var.f();
        if (strF != null) {
            if (iE != 0) {
                sb.append(' ');
            }
            sb.append(strF);
        }
        hp6 hp6VarD = wp6Var.d();
        if (sb.length() > 0) {
            sb.append('\n');
        }
        String strB = hp6VarD.b();
        if (strB != null) {
            sb.append(strB);
            sb.append(' ');
        }
        sb.append(hp6VarD.c());
        return sb;
    }
}
