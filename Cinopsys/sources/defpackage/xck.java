package defpackage;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class xck {
    public boolean a;
    public UUID b;
    public bdk c;
    public final Set d;

    public xck(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = this.b.toString();
        string.getClass();
        this.c = new bdk(string, (dck) null, cls.getName(), (String) null, (ln3) null, (ln3) null, 0L, 0L, 0L, (f63) null, 0, (k31) null, 0L, 0L, 0L, 0L, false, (hua) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
        this.d = cce.m0(cls.getName());
    }

    public final xck a(String str) {
        str.getClass();
        this.d.add(str);
        return d();
    }

    public final yck b() {
        yck yckVarC = c();
        f63 f63Var = this.c.j;
        boolean z = !f63Var.i.isEmpty() || f63Var.e || f63Var.c || f63Var.d;
        bdk bdkVar = this.c;
        if (bdkVar.q) {
            if (z) {
                ds.i("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (bdkVar.g > 0) {
                ds.i("Expedited jobs cannot be delayed");
                return null;
            }
        }
        String str = bdkVar.x;
        if (str == null) {
            List listM1 = xcg.m1(bdkVar.c, new String[]{"."}, 6);
            String strX1 = listM1.size() == 1 ? (String) listM1.get(0) : (String) ql2.S0(listM1);
            if (strX1.length() > 127) {
                strX1 = xcg.x1(127, strX1);
            }
            bdkVar.x = strX1;
        } else if (str.length() > 127) {
            this.c.x = xcg.x1(127, str);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        bdk bdkVar2 = this.c;
        this.c = new bdk(string, bdkVar2.b, bdkVar2.c, bdkVar2.d, new ln3(bdkVar2.e), new ln3(bdkVar2.f), bdkVar2.g, bdkVar2.h, bdkVar2.i, new f63(bdkVar2.j), bdkVar2.k, bdkVar2.l, bdkVar2.m, bdkVar2.n, bdkVar2.o, bdkVar2.p, bdkVar2.q, bdkVar2.r, bdkVar2.s, bdkVar2.u, bdkVar2.v, bdkVar2.w, bdkVar2.x, bdkVar2.y, 524288);
        return yckVarC;
    }

    public yck c() {
        if (!this.a || !this.c.j.d) {
            return new mpa(this.b, this.c, this.d);
        }
        ds.i("Cannot set backoff criteria on an idle mode job");
        return null;
    }

    public final xck e(k31 k31Var, long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.a = true;
        bdk bdkVar = this.c;
        bdkVar.l = k31Var;
        long millis = timeUnit.toMillis(j);
        String str = bdk.z;
        if (millis > 18000000) {
            df8.e().h(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            df8.e().h(str, "Backoff delay duration less than minimum value");
        }
        bdkVar.m = zsk.v(millis, 10000L, 18000000L);
        return d();
    }

    public final xck f() {
        bdk bdkVar = this.c;
        bdkVar.q = true;
        bdkVar.r = hua.q;
        return d();
    }

    public final xck g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.c.g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > this.c.g) {
            return d();
        }
        ds.i("The given initial delay is too large and will cause an overflow!");
        return null;
    }

    public final xck h(ln3 ln3Var) {
        ln3Var.getClass();
        this.c.e = ln3Var;
        return d();
    }

    public xck d() {
        return this;
    }
}
