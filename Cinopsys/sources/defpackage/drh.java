package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class drh {
    public static final vqh a;

    static {
        vqh vqhVar;
        Logger logger = Logger.getLogger(drh.class.getName());
        ClassLoader classLoader = vqh.class.getClassLoader();
        try {
            vqhVar = (vqh) n7b.U(Class.forName("io.opentelemetry.opencensusshim.OpenTelemetryTraceComponentImpl", true, classLoader), vqh.class);
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Couldn't load full implementation for OpenTelemetry TraceComponent, now trying to load original implementation.", (Throwable) e);
            try {
                vqhVar = (vqh) n7b.U(Class.forName("io.opencensus.impl.trace.TraceComponentImpl", true, classLoader), vqh.class);
            } catch (ClassNotFoundException e2) {
                logger.log(Level.FINE, "Couldn't load full implementation for TraceComponent, now trying to load lite implementation.", (Throwable) e2);
                try {
                    vqhVar = (vqh) n7b.U(Class.forName("io.opencensus.impllite.trace.TraceComponentImplLite", true, classLoader), vqh.class);
                } catch (ClassNotFoundException e3) {
                    logger.log(Level.FINE, "Couldn't load lite implementation for TraceComponent, now using default implementation for TraceComponent.", (Throwable) e3);
                    vqhVar = new vqh();
                }
            }
        }
        a = vqhVar;
    }
}
