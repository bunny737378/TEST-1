package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ip0 extends rf3 {
    public final long a;
    public final String b;
    public final kp0 c;
    public final vp0 d;
    public final wp0 e;
    public final aq0 f;

    public ip0(long j, String str, kp0 kp0Var, vp0 vp0Var, wp0 wp0Var, aq0 aq0Var) {
        this.a = j;
        this.b = str;
        this.c = kp0Var;
        this.d = vp0Var;
        this.e = wp0Var;
        this.f = aq0Var;
    }

    public final hp0 a() {
        hp0 hp0Var = new hp0();
        hp0Var.a = this.a;
        hp0Var.b = this.b;
        hp0Var.c = this.c;
        hp0Var.d = this.d;
        hp0Var.e = this.e;
        hp0Var.f = this.f;
        hp0Var.g = (byte) 1;
        return hp0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rf3)) {
            return false;
        }
        ip0 ip0Var = (ip0) ((rf3) obj);
        if (this.a != ip0Var.a || !this.b.equals(ip0Var.b) || !this.c.equals(ip0Var.c) || !this.d.equals(ip0Var.d)) {
            return false;
        }
        wp0 wp0Var = ip0Var.e;
        wp0 wp0Var2 = this.e;
        if (wp0Var2 == null) {
            if (wp0Var != null) {
                return false;
            }
        } else if (!wp0Var2.equals(wp0Var)) {
            return false;
        }
        aq0 aq0Var = ip0Var.f;
        aq0 aq0Var2 = this.f;
        if (aq0Var2 == null) {
            return aq0Var == null;
        }
        return aq0Var2.equals(aq0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        wp0 wp0Var = this.e;
        int iHashCode2 = (iHashCode ^ (wp0Var == null ? 0 : wp0Var.hashCode())) * 1000003;
        aq0 aq0Var = this.f;
        return iHashCode2 ^ (aq0Var != null ? aq0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
