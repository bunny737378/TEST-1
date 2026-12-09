package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class t93 {
    public static final Logger c = Logger.getLogger(t93.class.getName());
    public static final t93 d = new t93();
    public final vcb a;
    public final int b;

    public t93(t93 t93Var, vcb vcbVar) {
        t93Var.getClass();
        this.a = vcbVar;
        int i = t93Var.b + 1;
        this.b = i;
        if (i == 1000) {
            c.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public t93() {
        this.a = null;
        this.b = 0;
    }
}
