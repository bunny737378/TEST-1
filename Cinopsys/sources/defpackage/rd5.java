package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rd5 implements Executor {
    public static final rd5 q;
    public static final /* synthetic */ rd5[] t;

    static {
        rd5 rd5Var = new rd5("INSTANCE", 0);
        q = rd5Var;
        t = new rd5[]{rd5Var};
    }

    public static rd5 valueOf(String str) {
        return (rd5) Enum.valueOf(rd5.class, str);
    }

    public static rd5[] values() {
        return (rd5[]) t.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
