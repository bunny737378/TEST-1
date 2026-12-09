package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w93 {
    public static final Logger a = Logger.getLogger(w93.class.getName());
    public static final x93 b;

    static {
        x93 x93Var;
        try {
            x93Var = (x93) n7b.U(Class.forName("io.opentelemetry.opencensusshim.OpenTelemetryContextManager", true, x93.class.getClassLoader()), x93.class);
        } catch (ClassNotFoundException e) {
            a.log(Level.FINE, "Couldn't load full implementation for OpenTelemetry context manager, now loading original implementation.", (Throwable) e);
            x93Var = new x93();
        }
        b = x93Var;
    }

    public static vjk a() {
        b.getClass();
        Logger logger = t93.c;
        ((y7h) r93.a).getClass();
        t93 t93Var = (t93) y7h.b.get();
        if (t93Var == null) {
            t93Var = t93.d;
        }
        if (t93Var == null) {
            t93Var = t93.d;
        }
        return new vjk(t93Var);
    }
}
