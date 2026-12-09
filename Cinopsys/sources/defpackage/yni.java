package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class yni implements Executor {
    public static final yni q;
    public static final Handler t;
    public static final /* synthetic */ yni[] u;

    static {
        yni yniVar = new yni("INSTANCE", 0);
        q = yniVar;
        u = new yni[]{yniVar};
        t = new Handler(Looper.getMainLooper());
    }

    public static yni valueOf(String str) {
        return (yni) Enum.valueOf(yni.class, str);
    }

    public static yni[] values() {
        return (yni[]) u.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        t.post(runnable);
    }
}
