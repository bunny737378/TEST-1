package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class mcb extends xck {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcb(Class cls, long j, TimeUnit timeUnit) {
        super(cls);
        timeUnit.getClass();
        bdk bdkVar = this.c;
        long millis = timeUnit.toMillis(j);
        String str = bdk.z;
        long j2 = 900000;
        if (millis < 900000) {
            df8.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
            millis = 900000;
        }
        long j3 = millis;
        if (millis < 900000) {
            df8.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        } else {
            j2 = millis;
        }
        bdkVar.h = j2;
        if (j3 < 300000) {
            df8.e().h(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j3 > bdkVar.h) {
            df8.e().h(str, "Flex duration greater than interval duration; Changed to " + millis);
        }
        bdkVar.i = zsk.v(j3, 300000L, bdkVar.h);
    }

    @Override // defpackage.xck
    public final yck c() {
        if (this.a && this.c.j.d) {
            ds.i("Cannot set backoff criteria on an idle mode job");
            return null;
        }
        bdk bdkVar = this.c;
        if (!bdkVar.q) {
            return new ncb(this.b, bdkVar, this.d);
        }
        ds.i("PeriodicWorkRequests cannot be expedited");
        return null;
    }

    @Override // defpackage.xck
    public final xck d() {
        return this;
    }
}
