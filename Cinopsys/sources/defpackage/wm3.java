package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class wm3 implements Closeable {
    public lgc q;
    public vgl t;
    public lgc u;
    public tg3 v;
    public lgc w;
    public lgc x;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((ijd) this.w.get()).close();
    }
}
