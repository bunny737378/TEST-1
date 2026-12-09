package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class pgl extends wkk {
    public static final ukk d = new ukk((byte) 2);
    public final AtomicLong c = new AtomicLong(2147483647L);

    public static wkk c(ygl yglVar, pkk pkkVar) {
        Integer num = (Integer) yglVar.p0(xgl.b);
        if (num == null) {
            return null;
        }
        pgl pglVar = (pgl) d.r(pkkVar, yglVar);
        return pglVar.c.incrementAndGet() >= ((long) num.intValue()) ? pglVar : wkk.a;
    }

    @Override // defpackage.wkk
    public final void a() {
        this.c.set(0L);
    }
}
