package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b14 {
    public final plc a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public b14(plc plcVar, int i, int i2) {
        qt.h("Null dependency anInterface.", plcVar);
        this.a = plcVar;
        this.b = i;
        this.c = i2;
    }

    public static b14 a(plc plcVar) {
        return new b14(plcVar, 1, 0);
    }

    public static b14 b(Class cls) {
        return new b14(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b14)) {
            return false;
        }
        b14 b14Var = (b14) obj;
        return this.a.equals(b14Var.a) && this.b == b14Var.b && this.c == b14Var.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        if (b == 1) {
            str = "required";
        } else {
            str = b == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str2 = "direct";
        } else if (b2 == 1) {
            str2 = "provider";
        } else {
            if (b2 != 2) {
                throw new AssertionError(bjb.C(b2, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return tb2.q(sb, str2, "}");
    }

    public b14(int i, int i2, Class cls) {
        this(plc.a(cls), i, i2);
    }
}
