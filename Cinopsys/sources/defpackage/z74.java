package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z74 implements Executor {
    public static final z74 q;
    public static final /* synthetic */ z74[] t;

    static {
        z74 z74Var = new z74("INSTANCE", 0);
        q = z74Var;
        t = new z74[]{z74Var};
    }

    public static z74 valueOf(String str) {
        return (z74) Enum.valueOf(z74.class, str);
    }

    public static z74[] values() {
        return (z74[]) t.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
