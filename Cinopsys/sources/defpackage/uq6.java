package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uq6 {
    public Long a;
    public Long b;
    public Long c;

    static {
        eki ekiVarC;
        r1d.a(uq6.class);
        try {
            ekiVarC = r1d.c(uq6.class);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        if (ekiVarC != null && (ekiVarC.c & 1) != 0) {
            vbd.r(ekiVarC, " must have isNullable set to true", "TypeInfo for nullable kotlinType ");
        } else if (xcg.X0("TimeoutConfiguration")) {
            ds.i("Name can't be blank");
        }
    }

    public uq6() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        ds.i("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uq6.class != obj.getClass()) {
            return false;
        }
        uq6 uq6Var = (uq6) obj;
        return e77.i(this.a, uq6Var.a) && e77.i(this.b, uq6Var.b) && e77.i(this.c, uq6Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }
}
