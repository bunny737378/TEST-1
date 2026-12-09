package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class mo4 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = uqh.a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (io4.d()) {
                io4.a().e();
            }
        } finally {
            int i2 = uqh.a;
            Trace.endSection();
        }
    }
}
