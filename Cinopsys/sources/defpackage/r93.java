package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r93 {
    public static final s93 a;

    static {
        s93 y7hVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            y7hVar = (s93) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(s93.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            y7hVar = new y7h();
        } catch (Exception e2) {
            fn2.h("Storage override failed to initialize", e2);
            return;
        }
        a = y7hVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            t93.c.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
