package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class rgl extends wkk {
    public final AtomicLong c = new AtomicLong(-1);

    static {
        new ukk((byte) 3);
    }

    public static void c(ygl yglVar) {
        if (yglVar.p0(xgl.d) == null) {
            return;
        }
        w46.o();
    }

    @Override // defpackage.wkk
    public final void a() {
        AtomicLong atomicLong = this.c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
