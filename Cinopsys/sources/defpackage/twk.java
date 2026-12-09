package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class twk implements Executor {
    public static final twk q;
    public static final /* synthetic */ twk[] t;

    static {
        twk twkVar = new twk("INSTANCE", 0);
        q = twkVar;
        t = new twk[]{twkVar};
    }

    public static twk[] values() {
        return (twk[]) t.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
