package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x74 implements Executor {
    public static final x74 q;
    public static final /* synthetic */ x74[] t;

    static {
        x74 x74Var = new x74("INSTANCE", 0);
        q = x74Var;
        t = new x74[]{x74Var};
    }

    public static x74 valueOf(String str) {
        return (x74) Enum.valueOf(x74.class, str);
    }

    public static x74[] values() {
        return (x74[]) t.clone();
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
