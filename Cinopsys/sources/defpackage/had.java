package defpackage;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class had extends Thread {
    public final byte q;

    public had(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.q = (byte) 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.q);
        super.run();
    }
}
