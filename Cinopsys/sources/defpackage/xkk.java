package defpackage;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class xkk extends wkk {
    public static final ukk d = new ukk((byte) 1);
    public static final m35 e = new m35((byte) 3);
    public final AtomicInteger c = new AtomicInteger();

    public static wkk c(ygl yglVar, pkk pkkVar) {
        Integer num = (Integer) yglVar.p0(xgl.c);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        xkk xkkVar = (xkk) d.r(pkkVar, yglVar);
        int iNextInt = ((Random) e.get()).nextInt(num.intValue());
        AtomicInteger atomicInteger = xkkVar.c;
        return (iNextInt == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) > 0 ? xkkVar : wkk.a;
    }

    @Override // defpackage.wkk
    public final void a() {
        this.c.decrementAndGet();
    }
}
